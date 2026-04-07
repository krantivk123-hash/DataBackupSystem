package com.backup;

import com.backup.data.BackupData;
import com.backup.io.BackupManager;

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BackupManager manager = new BackupManager();

        Map<String, Object> data = new HashMap<>();
        data.put("users_count", 1500);
        data.put("db_size", 2450.75);

        String id = manager.createBackup("Sample Backup", data);
        System.out.println("Backup ID: " + id);

        manager.listAllVersions().forEach(System.out::println);
    }
}
