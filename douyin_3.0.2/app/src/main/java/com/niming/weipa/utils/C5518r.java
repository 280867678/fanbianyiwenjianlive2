package com.niming.weipa.utils;

import android.graphics.Bitmap;
import android.os.Environment;
import android.util.Log;
import com.blankj.utilcode.util.C1681ah;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: ImageUtils.java */
/* renamed from: com.niming.weipa.utils.r */
/* loaded from: classes2.dex */
public class C5518r {

    /* renamed from: a */
    private static final String f29172a = "Image%s.jpg";

    /* renamed from: b */
    private static final String f29173b = "%s/%s";

    /* renamed from: c */
    private static String f29174c = "ImageUtils";

    /* renamed from: a */
    public static String m6390a(Bitmap bitmap, int i) {
        if (bitmap == null) {
            Log.e(f29174c, "saveToSD--->bmp is null");
            return "";
        } else if (!Environment.getExternalStorageState().equals("mounted")) {
            return "";
        } else {
            String format = String.format(f29173b, C1681ah.m27036t(), String.format(f29172a, new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date(System.currentTimeMillis()))));
            String str = f29174c;
            Log.d(str, "saveToSD--->file path:" + format);
            File file = new File(format);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            String str2 = f29174c;
            Log.d(str2, "saveToSD--->file AbsolutePath:" + format);
            try {
                try {
                    m6388a(bitmap, format, i);
                } catch (FileNotFoundException e2) {
                    e2.printStackTrace();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                return format;
            } finally {
                bitmap.recycle();
            }
        }
    }

    /* renamed from: a */
    public static String m6391a() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return "";
        }
        String format = String.format(f29173b, C1681ah.m27036t(), String.format(f29172a, new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date(System.currentTimeMillis()))));
        File file = new File(format);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return format;
    }

    /* renamed from: a */
    public static void m6388a(Bitmap bitmap, String str, int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 100;
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        if (i != 0) {
            while (byteArrayOutputStream.toByteArray().length / 1024 > i) {
                byteArrayOutputStream.reset();
                i2 -= 10;
                bitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
            }
        }
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        Log.d(f29174c, "compressAndGenImage--->文件大小：" + byteArrayOutputStream.size() + "，压缩比例：" + i2);
        fileOutputStream.flush();
        fileOutputStream.close();
    }

    /* renamed from: a */
    public static void m6389a(Bitmap bitmap, String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        String str2 = f29174c;
        Log.d(str2, "compressAndGenImage--->文件大小：" + byteArrayOutputStream.size() + "，压缩比例：70");
        fileOutputStream.flush();
        fileOutputStream.close();
    }
}
