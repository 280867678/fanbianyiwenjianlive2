package com.xiaomi.push;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.io.File;
import java.util.HashMap;

/* renamed from: com.xiaomi.push.x */
/* loaded from: classes2.dex */
public class C6753x {

    /* renamed from: a */
    private static final HashMap<String, String> f26122a = new HashMap<>();

    static {
        f26122a.put("FFD8FF", "jpg");
        f26122a.put("89504E47", "png");
        f26122a.put("47494638", "gif");
        f26122a.put("474946", "gif");
        f26122a.put("424D", "bmp");
    }

    /* renamed from: a */
    public static long m408a(File file) {
        long j = 0;
        try {
            File[] listFiles = file.listFiles();
            for (int i = 0; i < listFiles.length; i++) {
                j += listFiles[i].isDirectory() ? m408a(listFiles[i]) : listFiles[i].length();
            }
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
        }
        return j;
    }
}
