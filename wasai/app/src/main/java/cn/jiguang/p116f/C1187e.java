package cn.jiguang.p116f;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import cn.jiguang.p097bc.C1037c;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

@TargetApi(19)
/* renamed from: cn.jiguang.f.e */
/* loaded from: classes.dex */
public class C1187e {

    /* renamed from: a */
    private static String f6131a;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:10:0x005f
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private static android.net.Uri m19435a(android.content.Context r7, java.lang.String r8, boolean r9) {
        /*
            r0 = 0
            java.lang.String r4 = "_display_name=?"
            r1 = 1
            java.lang.String[] r5 = new java.lang.String[r1]     // Catch: Throwable -> 0x0071
            r1 = 0
            r5[r1] = r8     // Catch: Throwable -> 0x0071
            java.lang.String r1 = "_id"
            java.lang.String[] r3 = new java.lang.String[]{r1}     // Catch: Throwable -> 0x0071
            android.content.Context r1 = r7.getApplicationContext()     // Catch: Throwable -> 0x0071
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: Throwable -> 0x0071
            android.net.Uri r2 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: Throwable -> 0x0071
            r6 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6)     // Catch: Throwable -> 0x0071
            if (r1 == 0) goto L_0x0063
            int r2 = r1.getCount()     // Catch: Throwable -> 0x0061
            if (r2 <= 0) goto L_0x0058
            r1.moveToFirst()     // Catch: Throwable -> 0x0061
            java.lang.String r7 = "_id"
            int r7 = r1.getColumnIndex(r7)     // Catch: Throwable -> 0x0061
            int r7 = r1.getInt(r7)     // Catch: Throwable -> 0x0061
            android.net.Uri r8 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: Throwable -> 0x0061
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: Throwable -> 0x0061
            android.net.Uri r0 = android.net.Uri.withAppendedPath(r8, r7)     // Catch: Throwable -> 0x0061
            java.lang.String r7 = "MediaStoreUtils"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0061
            r8.<init>()     // Catch: Throwable -> 0x0061
            java.lang.String r9 = "getUriByImageMediaStore uri is "
            r8.append(r9)     // Catch: Throwable -> 0x0061
            java.lang.String r9 = r0.toString()     // Catch: Throwable -> 0x0061
            r8.append(r9)     // Catch: Throwable -> 0x0061
            java.lang.String r8 = r8.toString()     // Catch: Throwable -> 0x0061
            cn.jiguang.p097bc.C1037c.m20344c(r7, r8)     // Catch: Throwable -> 0x0061
            goto L_0x0063
        L_0x0058:
            if (r9 == 0) goto L_0x0063
            android.net.Uri r0 = m19430e(r7, r8)     // Catch: Throwable -> 0x0061
            goto L_0x0063
        L_0x005f:
            r7 = move-exception
            goto L_0x006b
        L_0x0061:
            goto L_0x0072
        L_0x0063:
            if (r1 == 0) goto L_0x0075
        L_0x0065:
            r1.close()
            goto L_0x0075
        L_0x0069:
            r7 = move-exception
            r1 = r0
        L_0x006b:
            if (r1 == 0) goto L_0x0070
            r1.close()
        L_0x0070:
            throw r7
        L_0x0071:
            r1 = r0
        L_0x0072:
            if (r1 == 0) goto L_0x0075
            goto L_0x0065
        L_0x0075:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p116f.C1187e.m19435a(android.content.Context, java.lang.String, boolean):android.net.Uri");
    }

    /* renamed from: a */
    public static String m19437a(Context context, String str) {
        InputStream inputStream;
        Uri uri;
        if (context == null || TextUtils.isEmpty(str)) {
            C1037c.m20344c("MediaStoreUtils", "context or fileName or content is null");
            return "";
        }
        m19439a(context);
        String c = m19432c(context, str);
        String str2 = "";
        try {
            uri = (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) ? m19429f(context, c) : m19435a(context, c, true);
            try {
            } catch (Throwable unused) {
                inputStream = null;
            }
        } catch (Throwable unused2) {
            uri = null;
            inputStream = null;
        }
        if (uri != null) {
            inputStream = context.getApplicationContext().getContentResolver().openInputStream(uri);
            try {
            } catch (Throwable unused3) {
                if (uri != null) {
                    try {
                        C1037c.m20344c("MediaStoreUtils", "readContentByMediaStore delete uri result is " + context.getApplicationContext().getContentResolver().delete(uri, null, null));
                    } finally {
                        C1191i.m19397a((Closeable) inputStream);
                    }
                }
                return str2;
            }
            if (inputStream != null) {
                str2 = C1184c.m19454a(inputStream);
                C1037c.m20344c("MediaStoreUtils", "readContentByMediaStore data is " + str2);
                return str2;
            }
            throw new IOException("Failed to get input stream.");
        }
        throw new IOException("Failed to read a MediaStore record.");
    }

    /* renamed from: a */
    private static String m19434a(String str) {
        try {
            File file = new File(f6131a + File.separator + str);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            return file.getAbsolutePath();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static void m19439a(Context context) {
        StringBuilder sb;
        String str;
        if (context == null) {
            C1037c.m20344c("MediaStoreUtils", "context is null");
        } else if (TextUtils.isEmpty(f6131a)) {
            if (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
                sb = new StringBuilder();
                sb.append(Environment.getExternalStorageDirectory().getAbsolutePath());
                sb.append(File.separator);
                str = ".jpush";
            } else {
                sb = new StringBuilder();
                sb.append(Environment.DIRECTORY_PICTURES);
                sb.append(File.separator);
                str = "jpush";
            }
            sb.append(str);
            f6131a = sb.toString();
        }
    }

    /* renamed from: a */
    private static void m19438a(Context context, Uri uri) {
        C1037c.m20344c("MediaStoreUtils", "updatePending uri is " + uri.toString());
        try {
            ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_pending", (Integer) 0);
            contentResolver.update(uri, contentValues, null, null);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m19436a(android.content.Context r8, java.lang.String r9, java.lang.String r10) {
        /*
            r0 = 0
            if (r8 == 0) goto L_0x00c0
            boolean r1 = android.text.TextUtils.isEmpty(r9)
            if (r1 != 0) goto L_0x00c0
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            if (r1 == 0) goto L_0x0011
            goto L_0x00c0
        L_0x0011:
            m19439a(r8)
            java.lang.String r9 = m19432c(r8, r9)
            r1 = 1
            r2 = 0
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: Throwable -> 0x008f
            r4 = 29
            if (r3 < r4) goto L_0x002d
            android.content.pm.ApplicationInfo r3 = r8.getApplicationInfo()     // Catch: Throwable -> 0x008f
            int r3 = r3.targetSdkVersion     // Catch: Throwable -> 0x008f
            if (r3 < r4) goto L_0x002d
            android.net.Uri r3 = m19435a(r8, r9, r1)     // Catch: Throwable -> 0x008f
            goto L_0x0031
        L_0x002d:
            android.net.Uri r3 = m19429f(r8, r9)     // Catch: Throwable -> 0x008f
        L_0x0031:
            if (r3 == 0) goto L_0x0084
            android.content.Context r5 = r8.getApplicationContext()     // Catch: Throwable -> 0x0082
            android.content.ContentResolver r5 = r5.getContentResolver()     // Catch: Throwable -> 0x0082
            java.io.OutputStream r5 = r5.openOutputStream(r3)     // Catch: Throwable -> 0x0082
            if (r5 == 0) goto L_0x007a
            byte[] r10 = r10.getBytes()     // Catch: Throwable -> 0x0091
            r5.write(r10)     // Catch: Throwable -> 0x0091
            r5.flush()     // Catch: Throwable -> 0x0091
            java.lang.String r10 = "MediaStoreUtils"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0091
            r6.<init>()     // Catch: Throwable -> 0x0091
            java.lang.String r7 = "saveFile file is "
            r6.append(r7)     // Catch: Throwable -> 0x0091
            r6.append(r9)     // Catch: Throwable -> 0x0091
            java.lang.String r9 = " success!"
            r6.append(r9)     // Catch: Throwable -> 0x0091
            java.lang.String r9 = r6.toString()     // Catch: Throwable -> 0x0091
            cn.jiguang.p097bc.C1037c.m20344c(r10, r9)     // Catch: Throwable -> 0x0091
            int r9 = android.os.Build.VERSION.SDK_INT     // Catch: Throwable -> 0x0078
            if (r9 < r4) goto L_0x00bc
            android.content.pm.ApplicationInfo r9 = r8.getApplicationInfo()     // Catch: Throwable -> 0x0078
            int r9 = r9.targetSdkVersion     // Catch: Throwable -> 0x0078
            if (r9 < r4) goto L_0x00bc
            if (r3 == 0) goto L_0x00bc
            m19438a(r8, r3)     // Catch: Throwable -> 0x0078
            goto L_0x00bc
        L_0x0078:
            goto L_0x0092
        L_0x007a:
            java.io.IOException r9 = new java.io.IOException     // Catch: Throwable -> 0x0091
            java.lang.String r10 = "Failed to get output stream."
            r9.<init>(r10)     // Catch: Throwable -> 0x0091
            throw r9     // Catch: Throwable -> 0x0091
        L_0x0082:
            r5 = r2
            goto L_0x0091
        L_0x0084:
            java.io.IOException r9 = new java.io.IOException     // Catch: Throwable -> 0x0082
            java.lang.String r10 = "Failed to create new MediaStore record."
            r9.<init>(r10)     // Catch: Throwable -> 0x0082
            throw r9     // Catch: Throwable -> 0x0082
        L_0x008c:
            r8 = move-exception
            r5 = r2
            goto L_0x00b8
        L_0x008f:
            r3 = r2
            r5 = r3
        L_0x0091:
            r1 = 0
        L_0x0092:
            if (r3 == 0) goto L_0x00bc
            android.content.Context r8 = r8.getApplicationContext()     // Catch: all -> 0x00b7
            android.content.ContentResolver r8 = r8.getContentResolver()     // Catch: all -> 0x00b7
            int r8 = r8.delete(r3, r2, r2)     // Catch: all -> 0x00b7
            java.lang.String r9 = "MediaStoreUtils"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: all -> 0x00b7
            r10.<init>()     // Catch: all -> 0x00b7
            java.lang.String r0 = "saveFile delete uri result is "
            r10.append(r0)     // Catch: all -> 0x00b7
            r10.append(r8)     // Catch: all -> 0x00b7
            java.lang.String r8 = r10.toString()     // Catch: all -> 0x00b7
            cn.jiguang.p097bc.C1037c.m20344c(r9, r8)     // Catch: all -> 0x00b7
            goto L_0x00bc
        L_0x00b7:
            r8 = move-exception
        L_0x00b8:
            cn.jiguang.p116f.C1191i.m19397a(r5)
            throw r8
        L_0x00bc:
            cn.jiguang.p116f.C1191i.m19397a(r5)
            return r1
        L_0x00c0:
            java.lang.String r8 = "MediaStoreUtils"
            java.lang.String r9 = "context or fileName or content is null"
            cn.jiguang.p097bc.C1037c.m20344c(r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p116f.C1187e.m19436a(android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    /* renamed from: b */
    public static void m19433b(Context context, String str) {
        Uri uri;
        if (context == null || TextUtils.isEmpty(str)) {
            C1037c.m20344c("MediaStoreUtils", "context or fileName or content is null");
            return;
        }
        m19439a(context);
        try {
            uri = (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) ? null : m19435a(context, m19432c(context, str), false);
            try {
                if (uri != null) {
                    C1037c.m20344c("MediaStoreUtils", "deleteFileByMediaStore delete uri result is " + context.getApplicationContext().getContentResolver().delete(uri, null, null));
                    return;
                }
                throw new IOException("Failed to delete a MediaStore record.");
            } catch (Throwable unused) {
                if (uri != null) {
                    C1037c.m20344c("MediaStoreUtils", "deleteFileByMediaStore delete uri result is " + context.getApplicationContext().getContentResolver().delete(uri, null, null));
                }
            }
        } catch (Throwable unused2) {
            uri = null;
        }
    }

    /* renamed from: c */
    private static String m19432c(Context context, String str) {
        String str2;
        StringBuilder sb;
        if (context == null || TextUtils.isEmpty(str)) {
            C1037c.m20344c("MediaStoreUtils", "context or fileName is null");
            return "";
        }
        if (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            sb = new StringBuilder();
            sb.append(".");
            sb.append(str);
            str2 = ".bat";
        } else {
            sb = new StringBuilder();
            sb.append(str);
            str2 = ".png";
        }
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: d */
    private static Uri m19431d(Context context, String str) {
        Uri uri = null;
        try {
            String a = m19434a(str);
            ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("_data", a);
            contentValues.put("mime_type", "text/plain");
            uri = contentResolver.insert(MediaStore.Files.getContentUri("external"), contentValues);
            C1037c.m20344c("MediaStoreUtils", "createFileByMediaFile uri is " + uri.toString());
            return uri;
        } catch (Throwable unused) {
            return uri;
        }
    }

    /* renamed from: e */
    private static Uri m19430e(Context context, String str) {
        Uri uri = null;
        try {
            ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", "image/png");
            contentValues.put("relative_path", f6131a);
            contentValues.put("is_pending", (Integer) 1);
            uri = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            C1037c.m20344c("MediaStoreUtils", "createImageByMediaStore uri is " + uri.toString());
            return uri;
        } catch (Throwable unused) {
            return uri;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:9:0x0060
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: f */
    private static android.net.Uri m19429f(android.content.Context r7, java.lang.String r8) {
        /*
            r0 = 0
            java.lang.String r4 = "_display_name=?"
            r1 = 1
            java.lang.String[] r5 = new java.lang.String[r1]     // Catch: Throwable -> 0x0072
            r1 = 0
            r5[r1] = r8     // Catch: Throwable -> 0x0072
            android.content.Context r1 = r7.getApplicationContext()     // Catch: Throwable -> 0x0072
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: Throwable -> 0x0072
            java.lang.String r2 = "external"
            android.net.Uri r2 = android.provider.MediaStore.Files.getContentUri(r2)     // Catch: Throwable -> 0x0072
            r3 = 0
            r6 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6)     // Catch: Throwable -> 0x0072
            if (r1 == 0) goto L_0x0064
            int r2 = r1.getCount()     // Catch: Throwable -> 0x0062
            if (r2 <= 0) goto L_0x005b
            r1.moveToFirst()     // Catch: Throwable -> 0x0062
            java.lang.String r7 = "_id"
            int r7 = r1.getColumnIndex(r7)     // Catch: Throwable -> 0x0062
            int r7 = r1.getInt(r7)     // Catch: Throwable -> 0x0062
            java.lang.String r8 = "external"
            android.net.Uri r8 = android.provider.MediaStore.Files.getContentUri(r8)     // Catch: Throwable -> 0x0062
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: Throwable -> 0x0062
            android.net.Uri r0 = android.net.Uri.withAppendedPath(r8, r7)     // Catch: Throwable -> 0x0062
            java.lang.String r7 = "MediaStoreUtils"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0062
            r8.<init>()     // Catch: Throwable -> 0x0062
            java.lang.String r2 = "getUriByFileMediaStore uri is "
            r8.append(r2)     // Catch: Throwable -> 0x0062
            java.lang.String r2 = r0.toString()     // Catch: Throwable -> 0x0062
            r8.append(r2)     // Catch: Throwable -> 0x0062
            java.lang.String r8 = r8.toString()     // Catch: Throwable -> 0x0062
            cn.jiguang.p097bc.C1037c.m20344c(r7, r8)     // Catch: Throwable -> 0x0062
            goto L_0x0064
        L_0x005b:
            android.net.Uri r0 = m19431d(r7, r8)     // Catch: Throwable -> 0x0062
            goto L_0x0064
        L_0x0060:
            r7 = move-exception
            goto L_0x006c
        L_0x0062:
            goto L_0x0073
        L_0x0064:
            if (r1 == 0) goto L_0x0076
        L_0x0066:
            r1.close()
            goto L_0x0076
        L_0x006a:
            r7 = move-exception
            r1 = r0
        L_0x006c:
            if (r1 == 0) goto L_0x0071
            r1.close()
        L_0x0071:
            throw r7
        L_0x0072:
            r1 = r0
        L_0x0073:
            if (r1 == 0) goto L_0x0076
            goto L_0x0066
        L_0x0076:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p116f.C1187e.m19429f(android.content.Context, java.lang.String):android.net.Uri");
    }
}
