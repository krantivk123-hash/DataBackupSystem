package com.backup.io;

import com.backup.data.BackupData;

import java.io.*;
import java.util.*;

public class BackupManager {

    private static final String DIR = "backups/";

    public BackupManager() {
        new File(DIR).mkdirs();
    }

    public String createBackup(String desc, Map<String, Object> data) throws Exception {
        BackupData backup = new BackupData(data);

        String file = DIR + "backup_" + System.currentTimeMillis();

        backup.saveBinary(file + ".dat");
        backup.saveCompressed(file + ".gz");

        return backup.getId();
    }

    public List<BackupData> listAllVersions() throws Exception {
        List<BackupData> list = new ArrayList<>();
        File dir = new File(DIR);

        for(File f : dir.listFiles()) {
            if(f.getName().endsWith(".dat")) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
                list.add((BackupData) ois.readObject());
                ois.close();
            }
        }
        return list;
    }
}
