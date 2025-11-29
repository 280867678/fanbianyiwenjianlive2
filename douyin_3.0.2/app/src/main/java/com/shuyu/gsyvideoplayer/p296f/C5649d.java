package com.shuyu.gsyvideoplayer.p296f;

import android.graphics.Bitmap;
import android.os.Environment;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* compiled from: FileUtils.java */
/* renamed from: com.shuyu.gsyvideoplayer.f.d */
/* loaded from: classes2.dex */
public class C5649d {

    /* renamed from: a */
    public static final String f30132a = "GSYVideo";

    /* renamed from: b */
    public static final String f30133b = "GSYVideoTest";

    /* renamed from: c */
    private static final String f30134c = Environment.getExternalStorageDirectory().getPath();

    /* renamed from: a */
    public static String m5566a(String str) {
        return f30134c + File.separator + str + File.separator;
    }

    /* renamed from: a */
    public static String m5569a() {
        String a = m5566a(f30132a);
        File file = new File(a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return a;
    }

    /* renamed from: b */
    public static String m5565b() {
        String a = m5566a(f30133b);
        File file = new File(a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return a;
    }

    /* renamed from: a */
    public static void m5567a(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (!file2.isDirectory() && file2.exists()) {
                    try {
                        file2.delete();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m5568a(Bitmap bitmap, File file) {
        if (bitmap != null) {
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(file));
                bitmap.recycle();
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }
    }
}
