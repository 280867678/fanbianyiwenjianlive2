package com.xiaomi.push;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.io.File;
import java.util.HashMap;

/* renamed from: com.xiaomi.push.jj */
/* loaded from: classes3.dex */
public class C17082jj {

    /* renamed from: a */
    private static final HashMap<String, String> f54427a = new HashMap<>();

    static {
        f54427a.put("FFD8FF", "jpg");
        f54427a.put("89504E47", "png");
        f54427a.put("47494638", "gif");
        f54427a.put("474946", "gif");
        f54427a.put("424D", "bmp");
    }

    /* renamed from: a */
    public static long m19627a(File file) {
        long j = 0;
        try {
            File[] listFiles = file.listFiles();
            for (int i = 0; i < listFiles.length; i++) {
                j += listFiles[i].isDirectory() ? m19627a(listFiles[i]) : listFiles[i].length();
            }
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
        }
        return j;
    }
}
