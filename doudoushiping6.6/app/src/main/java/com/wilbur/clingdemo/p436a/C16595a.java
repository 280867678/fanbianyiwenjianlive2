package com.wilbur.clingdemo.p436a;

import android.content.Context;
import android.os.Environment;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* renamed from: com.wilbur.clingdemo.a.a */
/* loaded from: classes5.dex */
public class C16595a {

    /* renamed from: a */
    public static final String f52133a = "/msi/";

    /* renamed from: b */
    public static final String f52134b = "ic_launcher.png";

    /* renamed from: c */
    public static final String f52135c = m22308a() + f52133a + f52134b;

    /* renamed from: d */
    public static final String f52136d = "/msi/.videothumb";

    /* renamed from: e */
    public static final String f52137e = "/msi/downloadimages/";

    /* renamed from: a */
    public static String m22308a() {
        return Environment.getExternalStorageState().equals("mounted") ? Environment.getExternalStorageDirectory().toString() : "";
    }

    /* renamed from: a */
    public static void m22305a(boolean z) {
        if ("mounted".equals(Environment.getExternalStorageState())) {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            File file = new File(externalStorageDirectory.getPath() + f52136d);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
    }

    /* renamed from: a */
    public static String m22306a(String str) {
        int lastIndexOf;
        return (str == null || -1 == (lastIndexOf = str.lastIndexOf("."))) ? "" : str.substring(lastIndexOf);
    }

    /* renamed from: b */
    public static String m22304b(String str) {
        return new File(str).getName();
    }

    /* renamed from: a */
    public static boolean m22307a(Context context, String str, String str2) {
        try {
            InputStream open = context.getResources().getAssets().open(str);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str2));
            byte[] bArr = new byte[8192];
            while (true) {
                int read = open.read(bArr);
                if (read != -1) {
                    bufferedOutputStream.write(bArr, 0, read);
                } else {
                    open.close();
                    bufferedOutputStream.close();
                    return true;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }
}
