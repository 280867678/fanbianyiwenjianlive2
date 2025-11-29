package com.blankj.utilcode.util;

import java.io.File;
import java.io.IOException;

/* renamed from: com.blankj.utilcode.util.g */
/* loaded from: classes.dex */
public final class C3455g {

    /* renamed from: a */
    private static final String f13903a = System.getProperty("line.separator");

    /* renamed from: a */
    public static boolean m15294a(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: b */
    public static boolean m15293b(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m15294a(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public static File m15292c(String str) {
        if (C3449c0.m15344B(str)) {
            return null;
        }
        return new File(str);
    }
}
