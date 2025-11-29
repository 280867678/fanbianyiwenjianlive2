package com.shuyu.gsyvideoplayer.p325f;

import android.graphics.Bitmap;
import android.os.Environment;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* compiled from: FileUtils.java */
/* renamed from: com.shuyu.gsyvideoplayer.f.d */
/* loaded from: classes2.dex */
public class C6721d {

    /* renamed from: a */
    public static final String f33765a = "GSYVideo";

    /* renamed from: b */
    public static final String f33766b = "GSYVideoTest";

    /* renamed from: c */
    private static final String f33767c = Environment.getExternalStorageDirectory().getPath();

    /* renamed from: a */
    public static String m5487a(String str) {
        return f33767c + File.separator + str + File.separator;
    }

    /* renamed from: a */
    public static String m5490a() {
        String a = m5487a(f33765a);
        File file = new File(a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return a;
    }

    /* renamed from: b */
    public static String m5486b() {
        String a = m5487a(f33766b);
        File file = new File(a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return a;
    }

    /* renamed from: a */
    public static void m5488a(File file) {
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
    public static void m5489a(Bitmap bitmap, File file) {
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
