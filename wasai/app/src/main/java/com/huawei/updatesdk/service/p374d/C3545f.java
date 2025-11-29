package com.huawei.updatesdk.service.p374d;

import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.huawei.updatesdk.service.d.f */
/* loaded from: classes.dex */
public class C3545f {
    /* renamed from: a */
    public static boolean m7504a(File file, File file2) {
        boolean z = false;
        if (!file.renameTo(file2)) {
            if (!m7502b(file, file2)) {
                C3484a.m7777d("PkgManageUtils", "can not copy the file to new Path");
                return false;
            }
            z = true;
        }
        if (z && !file.delete()) {
            C3484a.m7777d("PkgManageUtils", "can not delete old file");
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m7503a(InputStream inputStream, File file) {
        try {
            if (file.exists() && !file.delete()) {
                C3484a.m7779b("PkgManageUtils", "destFile delete error.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[4096];
            while (true) {
                int read = inputStream.read(bArr);
                if (read >= 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    try {
                        break;
                    } catch (IOException e) {
                        C3484a.m7780a("PkgManageUtils", "", e);
                    }
                }
            }
            fileOutputStream.flush();
            try {
                fileOutputStream.getFD().sync();
            } catch (IOException e2) {
                C3484a.m7780a("PkgManageUtils", "", e2);
            }
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e3) {
                C3484a.m7780a("PkgManageUtils", "", e3);
                return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: b */
    private static boolean m7502b(File file, File file2) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            boolean a = m7503a(fileInputStream, file2);
            fileInputStream.close();
            return a;
        } catch (IOException unused) {
            C3484a.m7777d("PkgManageUtils", "copyFile IOException");
            return false;
        }
    }
}
