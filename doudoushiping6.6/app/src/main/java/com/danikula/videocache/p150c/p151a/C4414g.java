package com.danikula.videocache.p150c.p151a;

import java.io.File;

/* renamed from: com.danikula.videocache.c.a.g */
/* loaded from: classes2.dex */
public class C4414g {

    /* renamed from: a */
    private File f12892a;

    /* renamed from: b */
    private String f12893b;

    /* renamed from: a */
    public void m55889a() {
    }

    /* renamed from: a */
    public void m55888a(long j) {
    }

    /* renamed from: c */
    public void m55885c() {
    }

    /* renamed from: d */
    public void m55884d() {
    }

    /* renamed from: e */
    public void m55883e() {
    }

    public C4414g(File file, String str) {
        this.f12892a = file;
        this.f12893b = str;
    }

    /* renamed from: f */
    private void m55882f() {
        File file = this.f12892a;
        if (file != null && file.listFiles() == null) {
        }
    }

    /* renamed from: b */
    public long m55886b() {
        File[] listFiles;
        File file = this.f12892a;
        if (!(file == null || (listFiles = file.listFiles()) == null)) {
            int i = 0;
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    i = (int) (i + m55887a(new File(file2.getAbsolutePath())));
                }
            }
            return i;
        }
        return 0;
    }

    /* renamed from: a */
    private long m55887a(File file) {
        long j = 0;
        if (file != null && file.exists()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return 0L;
            }
            for (File file2 : listFiles) {
                if (file2 != null && file2.exists() && file2.isFile()) {
                    j += file2.length();
                }
            }
        }
        return j;
    }
}
