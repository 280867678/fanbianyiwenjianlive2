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

/* renamed from: com.crashlytics.android.core.ah */
/* loaded from: classes2.dex */
final class C4197ah {
    private C4197ah() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m56573a(File file) {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] a = m56570a(fileInputStream);
                CommonUtils.m17909a((Closeable) fileInputStream);
                return a;
            } catch (FileNotFoundException unused) {
                CommonUtils.m17909a((Closeable) fileInputStream);
                return null;
            } catch (IOException unused2) {
                CommonUtils.m17909a((Closeable) fileInputStream);
                return null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                CommonUtils.m17909a((Closeable) fileInputStream2);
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

    /* renamed from: a */
    private static byte[] m56570a(InputStream inputStream) throws IOException {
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

    /* renamed from: a */
    private static File m56571a(File file, String str) {
        File[] listFiles;
        for (File file2 : file.listFiles()) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static byte[] m56569b(File file) {
        File a = m56571a(file, ".dmp");
        return a == null ? new byte[0] : m56565d(a);
    }

    /* renamed from: d */
    private static byte[] m56565d(File file) {
        return m56573a(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m56572a(File file, Context context) throws IOException {
        File a = m56571a(file, ".maps");
        if (a != null) {
            return m56566c(a, context);
        }
        File a2 = m56571a(file, ".binary_libs");
        if (a2 != null) {
            return m56568b(a2, context);
        }
        return null;
    }

    /* renamed from: b */
    private static byte[] m56568b(File file, Context context) throws IOException {
        byte[] a = m56573a(file);
        if (a == null || a.length == 0) {
            return null;
        }
        return m56574a(context, new String(a));
    }

    /* renamed from: c */
    private static byte[] m56566c(File file, Context context) throws IOException {
        Throwable th;
        BufferedReader bufferedReader;
        if (!file.exists()) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                byte[] a = new C4224c(context, new C4216at()).m56499a(bufferedReader);
                CommonUtils.m17909a(bufferedReader);
                return a;
            } catch (Throwable th2) {
                th = th2;
                CommonUtils.m17909a(bufferedReader);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static byte[] m56567c(File file) {
        File a = m56571a(file, ".device_info");
        if (a == null) {
            return null;
        }
        return m56573a(a);
    }

    /* renamed from: a */
    private static byte[] m56574a(Context context, String str) throws IOException {
        return new C4224c(context, new C4216at()).m56497a(str);
    }
}
