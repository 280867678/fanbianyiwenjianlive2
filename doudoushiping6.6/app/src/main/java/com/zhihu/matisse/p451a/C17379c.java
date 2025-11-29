package com.zhihu.matisse.p451a;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.zhihu.matisse.a.c */
/* loaded from: classes5.dex */
public class C17379c {

    /* renamed from: a */
    static final String f55206a = "CompressHelper";

    /* renamed from: b */
    private static final int f55207b = -1;

    /* renamed from: c */
    private static final int f55208c = 4096;

    private C17379c() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static File m18566a(String str) {
        if (C17380d.m18552a(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: b */
    public static boolean m18560b(String str) {
        return m18570a(m18566a(str));
    }

    /* renamed from: a */
    public static boolean m18570a(File file) {
        return file != null && file.exists();
    }

    /* renamed from: a */
    public static boolean m18565a(String str, String str2) {
        return m18569a(m18566a(str), str2);
    }

    /* renamed from: a */
    public static boolean m18569a(File file, String str) {
        if (file == null || !file.exists() || C17380d.m18552a(str)) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        File file2 = new File(file.getParent() + File.separator + str);
        return !file2.exists() && file.renameTo(file2);
    }

    /* renamed from: c */
    public static boolean m18557c(String str) {
        return m18563b(m18566a(str));
    }

    /* renamed from: b */
    public static boolean m18563b(File file) {
        return m18570a(file) && file.isDirectory();
    }

    /* renamed from: d */
    public static boolean m18556d(String str) {
        return m18558c(m18566a(str));
    }

    /* renamed from: c */
    public static boolean m18558c(File file) {
        return m18570a(file) && file.isFile();
    }

    /* renamed from: b */
    public static File m18562b(File file, String str) {
        File file2 = new File(file.getParent(), str);
        if (!file2.equals(file)) {
            if (file2.exists() && file2.delete()) {
                Log.d("FileUtil", "Delete old " + str + " file");
            }
            if (file.renameTo(file2)) {
                Log.d("FileUtil", "Rename file to " + str);
            }
        }
        return file2;
    }

    /* renamed from: a */
    public static File m18571a(Context context, Uri uri) throws IOException {
        FileOutputStream fileOutputStream;
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        String b = m18564b(context, uri);
        String[] e = m18555e(b);
        File b2 = m18562b(File.createTempFile(e[0], e[1]), b);
        b2.deleteOnExit();
        try {
            fileOutputStream = new FileOutputStream(b2);
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            fileOutputStream = null;
        }
        if (openInputStream != null) {
            m18568a(openInputStream, fileOutputStream);
            openInputStream.close();
        }
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
        return b2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static String[] m18555e(String str) {
        String str2;
        int lastIndexOf = str.lastIndexOf(".");
        if (lastIndexOf != -1) {
            String substring = str.substring(0, lastIndexOf);
            str2 = str.substring(lastIndexOf);
            str = substring;
        } else {
            str2 = "";
        }
        return new String[]{str, str2};
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
        if (r8 == null) goto L19;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m18564b(android.content.Context r8, android.net.Uri r9) {
        /*
            java.lang.String r0 = r9.getScheme()
            java.lang.String r1 = "content"
            boolean r0 = r0.equals(r1)
            r1 = 0
            if (r0 == 0) goto L42
            android.content.ContentResolver r2 = r8.getContentResolver()
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r3 = r9
            android.database.Cursor r8 = r2.query(r3, r4, r5, r6, r7)
            if (r8 == 0) goto L3d
            boolean r0 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            if (r0 == 0) goto L3d
            java.lang.String r0 = "_display_name"
            int r0 = r8.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.lang.String r0 = r8.getString(r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r1 = r0
            goto L3d
        L2e:
            r9 = move-exception
            goto L37
        L30:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L2e
            if (r8 == 0) goto L42
            goto L3f
        L37:
            if (r8 == 0) goto L3c
            r8.close()
        L3c:
            throw r9
        L3d:
            if (r8 == 0) goto L42
        L3f:
            r8.close()
        L42:
            if (r1 != 0) goto L57
            java.lang.String r1 = r9.getPath()
            java.lang.String r8 = java.io.File.separator
            int r8 = r1.lastIndexOf(r8)
            r9 = -1
            if (r8 == r9) goto L57
            int r8 = r8 + 1
            java.lang.String r1 = r1.substring(r8)
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zhihu.matisse.p451a.C17379c.m18564b(android.content.Context, android.net.Uri):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static String m18559c(Context context, Uri uri) {
        Cursor query = context.getContentResolver().query(uri, null, null, null, null);
        if (query == null) {
            return uri.getPath();
        }
        query.moveToFirst();
        String string = query.getString(query.getColumnIndex("_data"));
        query.close();
        return string;
    }

    /* renamed from: a */
    static int m18568a(InputStream inputStream, OutputStream outputStream) throws IOException {
        long b = m18561b(inputStream, outputStream);
        if (b > 2147483647L) {
            return -1;
        }
        return (int) b;
    }

    /* renamed from: b */
    static long m18561b(InputStream inputStream, OutputStream outputStream) throws IOException {
        return m18567a(inputStream, outputStream, new byte[4096]);
    }

    /* renamed from: a */
    static long m18567a(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        long j = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                return j;
            }
            outputStream.write(bArr, 0, read);
            j += read;
        }
    }
}
