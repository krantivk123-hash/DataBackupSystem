package com.backup.data;

import java.io.*;
import java.util.*;
import java.util.zip.GZIPOutputStream;

public class BackupData implements Serializable {
    private String id;
    private Date time;
    private Map<String, Object> data;

    public BackupData(Map<String, Object> data) {
        this.id = UUID.randomUUID().toString();
        this.time = new Date();
        this.data = data;
    }

    public void saveBinary(String path) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path));
        oos.writeObject(this);
        oos.close();
    }

    public void saveCompressed(String path) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(
            new GZIPOutputStream(new FileOutputStream(path)));
        oos.writeObject(this);
        oos.close();
    }

    public String getId() { return id; }
    public Date getTime() { return time; }
}
