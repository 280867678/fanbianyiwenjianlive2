package com.crashlytics.android.core;

import android.content.Context;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: NativeFileUtils.java */
/* loaded from: classes.dex */
final class e0 {
    private static byte[] a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] b(File file) {
        File a = a(file, ".dmp");
        return a == null ? new byte[0] : c(a);
    }

    private static byte[] c(File file) {
        return d(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] d(File file) {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] a = a(fileInputStream);
                CommonUtils.a((Closeable) fileInputStream);
                return a;
            } catch (FileNotFoundException unused) {
                CommonUtils.a((Closeable) fileInputStream);
                return null;
            } catch (IOException unused2) {
                CommonUtils.a((Closeable) fileInputStream);
                return null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                CommonUtils.a((Closeable) fileInputStream2);
                throw th;
            }
        } catch (FileNotFoundException unused3) {
            fileInputStream = null;
        } catch (IOException unused4) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static byte[] c(File file, Context context) throws IOException {
        Throwable th;
        BufferedReader bufferedReader;
        if (!file.exists()) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                byte[] a = new c(context, new q0()).a(bufferedReader);
                CommonUtils.a(bufferedReader);
                return a;
            } catch (Throwable th2) {
                th = th2;
                CommonUtils.a(bufferedReader);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] b(File file, Context context) throws IOException {
        File a = a(file, ".maps");
        if (a != null) {
            return c(a, context);
        }
        File a2 = a(file, ".binary_libs");
        if (a2 != null) {
            return a(a2, context);
        }
        return null;
    }

    private static File a(File file, String str) {
        File[] listFiles;
        for (File file2 : file.listFiles()) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    private static byte[] a(File file, Context context) throws IOException {
        byte[] d = d(file);
        if (d == null || d.length == 0) {
            return null;
        }
        return a(context, new String(d));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(File file) {
        File a = a(file, ".device_info");
        if (a == null) {
            return null;
        }
        return d(a);
    }

    private static byte[] a(Context context, String str) throws IOException {
        return new c(context, new q0()).a(str);
    }
}
