package com.niming.weipa.utils;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.weipa.model.ChatMessageBean;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FileUtils.java */
/* renamed from: com.niming.weipa.utils.p */
/* loaded from: classes2.dex */
public class C6561p {

    /* renamed from: a */
    private static final String f32686a = "FileUtils";

    /* renamed from: b */
    private static final boolean f32687b = false;

    /* renamed from: c */
    private static final int f32688c = 8192;

    private C6561p() {
    }

    /* renamed from: a */
    public static boolean m6484a(String str) {
        if (str == null) {
            return false;
        }
        return new File(str).exists();
    }

    /* renamed from: a */
    public static boolean m6480a(String[] strArr) {
        for (String str : strArr) {
            if (!m6484a(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static String m6477b(String str) {
        int lastIndexOf = str.lastIndexOf("/");
        return lastIndexOf < 0 ? str : str.substring(lastIndexOf + 1, str.length());
    }

    /* renamed from: c */
    public static String m6473c(String str) {
        int length = str.length();
        int lastIndexOf = str.lastIndexOf(47);
        if (lastIndexOf == -1 || str.charAt(length - 1) == '/') {
            return str;
        }
        if (str.indexOf(47) == lastIndexOf && str.charAt(0) == '/') {
            return str.substring(0, lastIndexOf + 1);
        }
        return str.substring(0, lastIndexOf);
    }

    /* renamed from: d */
    public static String m6469d(String str) {
        int lastIndexOf;
        return (str != null && (lastIndexOf = str.lastIndexOf(46)) > -1) ? str.substring(lastIndexOf + 1) : "";
    }

    /* renamed from: a */
    public static String m6485a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return sb.toString();
            }
            sb.append(readLine);
            sb.append("\n");
        }
    }

    /* renamed from: a */
    public static void m6482a(String str, String str2, List<String> list) throws IOException {
        Throwable th;
        Exception e;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                File c = m6472c(str, str2);
                if (c != null) {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(c));
                    for (int i = 0; i < list.size(); i++) {
                        try {
                            bufferedOutputStream2.write(list.get(i).getBytes());
                            bufferedOutputStream2.write("\n".getBytes());
                        } catch (Exception e2) {
                            e = e2;
                            bufferedOutputStream = bufferedOutputStream2;
                            Log.e(f32686a, "writeLinesToFile failed!", e);
                            m6488a(bufferedOutputStream);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedOutputStream = bufferedOutputStream2;
                            m6488a(bufferedOutputStream);
                            throw th;
                        }
                    }
                    m6488a(bufferedOutputStream2);
                    return;
                }
                throw new Exception("create file failed");
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: e */
    public static List<String> m6467e(String str) throws IOException {
        Throwable th;
        Exception e;
        ArrayList arrayList = new ArrayList();
        File file = new File(str);
        if (!file.exists()) {
            return arrayList;
        }
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        arrayList.add(readLine);
                    } catch (Exception e2) {
                        e = e2;
                        bufferedReader = bufferedReader2;
                        Log.e(f32686a, "readLinesFromFile failed!", e);
                        m6488a(bufferedReader);
                        return arrayList;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        m6488a(bufferedReader);
                        throw th;
                    }
                }
                m6488a(bufferedReader2);
            } catch (Exception e3) {
                e = e3;
            }
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static boolean m6488a(Closeable closeable) {
        if (closeable == null) {
            return true;
        }
        try {
            closeable.close();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static void m6483a(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            m6476b(str, str2);
        } else if (file.isDirectory()) {
            m6468d(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m6476b(java.lang.String r3, java.lang.String r4) {
        /*
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: all -> 0x0048, IOException -> 0x004b
            r1.<init>(r3)     // Catch: all -> 0x0048, IOException -> 0x004b
            boolean r1 = r1.exists()     // Catch: all -> 0x0048, IOException -> 0x004b
            if (r1 == 0) goto L_0x0037
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x0048, IOException -> 0x004b
            r1.<init>(r3)     // Catch: all -> 0x0048, IOException -> 0x004b
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: all -> 0x002f, IOException -> 0x0033
            r3.<init>(r4)     // Catch: all -> 0x002f, IOException -> 0x0033
            r4 = 8192(0x2000, float:1.14794E-41)
            byte[] r4 = new byte[r4]     // Catch: all -> 0x002b, IOException -> 0x002d
        L_0x001a:
            int r0 = r1.read(r4)     // Catch: all -> 0x002b, IOException -> 0x002d
            r2 = -1
            if (r0 == r2) goto L_0x0026
            r2 = 0
            r3.write(r4, r2, r0)     // Catch: all -> 0x002b, IOException -> 0x002d
            goto L_0x001a
        L_0x0026:
            r3.flush()     // Catch: all -> 0x002b, IOException -> 0x002d
            r0 = r1
            goto L_0x0038
        L_0x002b:
            r4 = move-exception
            goto L_0x0031
        L_0x002d:
            r4 = move-exception
            goto L_0x0035
        L_0x002f:
            r4 = move-exception
            r3 = r0
        L_0x0031:
            r0 = r1
            goto L_0x0066
        L_0x0033:
            r4 = move-exception
            r3 = r0
        L_0x0035:
            r0 = r1
            goto L_0x004d
        L_0x0037:
            r3 = r0
        L_0x0038:
            if (r0 == 0) goto L_0x0042
            r0.close()     // Catch: IOException -> 0x003e
            goto L_0x0042
        L_0x003e:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0042:
            if (r3 == 0) goto L_0x0064
            r3.close()     // Catch: IOException -> 0x0060
            goto L_0x0064
        L_0x0048:
            r4 = move-exception
            r3 = r0
            goto L_0x0066
        L_0x004b:
            r4 = move-exception
            r3 = r0
        L_0x004d:
            r4.printStackTrace()     // Catch: all -> 0x0065
            if (r0 == 0) goto L_0x005a
            r0.close()     // Catch: IOException -> 0x0056
            goto L_0x005a
        L_0x0056:
            r4 = move-exception
            r4.printStackTrace()
        L_0x005a:
            if (r3 == 0) goto L_0x0064
            r3.close()     // Catch: IOException -> 0x0060
            goto L_0x0064
        L_0x0060:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0064:
            return
        L_0x0065:
            r4 = move-exception
        L_0x0066:
            if (r0 == 0) goto L_0x0070
            r0.close()     // Catch: IOException -> 0x006c
            goto L_0x0070
        L_0x006c:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0070:
            if (r3 == 0) goto L_0x007a
            r3.close()     // Catch: IOException -> 0x0076
            goto L_0x007a
        L_0x0076:
            r3 = move-exception
            r3.printStackTrace()
        L_0x007a:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.utils.C6561p.m6476b(java.lang.String, java.lang.String):void");
    }

    /* renamed from: f */
    public static void m6466f(String str) {
        File c = m6472c(str, ".nomedia");
        if (c != null) {
            try {
                c.createNewFile();
            } catch (IOException unused) {
                Log.e(f32686a, "createNoMediaFile:  failed to create nomedia file");
            }
        }
    }

    /* renamed from: c */
    public static File m6472c(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        if (!m6465g(str)) {
            Log.e(f32686a, "create parent directory failed, " + str);
            return null;
        }
        return new File(str + "/" + str2);
    }

    /* renamed from: g */
    public static boolean m6465g(String str) {
        File file = new File(str);
        return file.exists() ? file.isDirectory() : file.mkdirs();
    }

    /* renamed from: h */
    public static boolean m6464h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return m6487a(new File(str));
    }

    /* renamed from: a */
    public static boolean m6487a(File file) {
        if (file != null) {
            return file.delete();
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m6478b(File file) {
        File[] listFiles;
        if (file == null || !file.exists() || !file.isDirectory()) {
            return false;
        }
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                m6478b(file2);
            }
            file2.delete();
        }
        return file.delete();
    }

    /* renamed from: i */
    public static boolean m6463i(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return m6478b(new File(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m6468d(java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.utils.C6561p.m6468d(java.lang.String, java.lang.String):void");
    }

    /* renamed from: j */
    public static List<String> m6462j(String str) {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = new File(str).listFiles();
        for (int i = 0; i < listFiles.length; i++) {
            if (!listFiles[i].isDirectory()) {
                arrayList.add(listFiles[i].getAbsolutePath());
            } else {
                arrayList.addAll(m6462j(listFiles[i].getAbsolutePath()));
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public static String m6461k(String str) {
        int lastIndexOf = str.lastIndexOf("/");
        int lastIndexOf2 = str.lastIndexOf(".");
        if (lastIndexOf != -1 && lastIndexOf2 != -1) {
            return str.substring(lastIndexOf + 1, lastIndexOf2);
        }
        if (lastIndexOf != -1 || str.contains("/") || lastIndexOf2 == -1) {
            return null;
        }
        return str.substring(0, lastIndexOf2);
    }

    /* renamed from: c */
    public static void m6474c(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null || listFiles.length == 0) {
                file.delete();
                return;
            }
            for (File file2 : listFiles) {
                m6474c(file2);
            }
            file.delete();
            return;
        }
        file.delete();
    }

    /* renamed from: l */
    public static List<String> m6460l(String str) {
        ArrayList arrayList = new ArrayList();
        File file = new File(str);
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            for (File file2 : listFiles) {
                arrayList.addAll(m6460l(file2.getAbsolutePath()));
            }
        } else {
            arrayList.add(file.getAbsolutePath());
        }
        return arrayList;
    }

    /* renamed from: d */
    public static String m6470d(File file) {
        String str = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    str = str + readLine;
                } else {
                    bufferedReader.close();
                    return str;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static boolean m6486a(File file, String str) {
        try {
            new FileWriter(file).write(str);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static void m6481a(String str, String str2, boolean z) {
        try {
            FileWriter fileWriter = new FileWriter(str, z);
            fileWriter.write(str2);
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m6491a(Context context, Uri uri) {
        Uri uri2 = null;
        if (!(Build.VERSION.SDK_INT >= 19) || !DocumentsContract.isDocumentUri(context, uri)) {
            if (FirebaseAnalytics.C4375b.f24926N.equalsIgnoreCase(uri.getScheme())) {
                if (m6471d(uri)) {
                    return uri.getLastPathSegment();
                }
                return m6490a(context, uri, null, null);
            } else if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        } else if (m6489a(uri)) {
            String[] split = DocumentsContract.getDocumentId(uri).split(":");
            if ("primary".equalsIgnoreCase(split[0])) {
                return Environment.getExternalStorageDirectory() + "/" + split[1];
            }
        } else if (m6479b(uri)) {
            return m6490a(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
        } else {
            if (m6475c(uri)) {
                String[] split2 = DocumentsContract.getDocumentId(uri).split(":");
                String str = split2[0];
                if (ChatMessageBean.TYPE_IMG.equals(str)) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str)) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(str)) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return m6490a(context, uri2, "_id=?", new String[]{split2[1]});
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m6490a(Context context, Uri uri, String str, String[] strArr) {
        Throwable th;
        Cursor cursor;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                        if (cursor != null) {
                            cursor.close();
                        }
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    /* renamed from: a */
    public static boolean m6489a(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /* renamed from: b */
    public static boolean m6479b(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /* renamed from: c */
    public static boolean m6475c(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /* renamed from: d */
    public static boolean m6471d(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }
}
