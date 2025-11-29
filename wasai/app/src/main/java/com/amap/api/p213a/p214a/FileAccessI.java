package com.amap.api.p213a.p214a;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.amap.api.a.a.ax */
/* loaded from: classes.dex */
class FileAccessI {

    /* renamed from: a */
    RandomAccessFile f8704a;

    public FileAccessI() throws IOException {
        this("", 0L);
    }

    public FileAccessI(String str, long j) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
            } catch (IOException e) {
                SDKLogHandler.m14807c(e, "FileAccessI", "create");
                e.printStackTrace();
            }
        }
        this.f8704a = new RandomAccessFile(str, "rw");
        this.f8704a.seek(j);
    }

    /* renamed from: a */
    public synchronized int m16029a(byte[] bArr) throws IOException {
        this.f8704a.write(bArr);
        return bArr.length;
    }

    /* renamed from: a */
    public void m16030a() {
        RandomAccessFile randomAccessFile = this.f8704a;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f8704a = null;
        }
    }
}
