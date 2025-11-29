package com.yalantis.ucrop.p339c;

import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.weipa.model.ChatMessageBean;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* compiled from: FileUtils.java */
/* renamed from: com.yalantis.ucrop.c.e */
/* loaded from: classes2.dex */
public class C6952e {

    /* renamed from: a */
    private static final String f35020a = "FileUtils";

    private C6952e() {
    }

    /* renamed from: a */
    public static boolean m4145a(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /* renamed from: b */
    public static boolean m4143b(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /* renamed from: c */
    public static boolean m4142c(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /* renamed from: d */
    public static boolean m4141d(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
        if (r7 != null) goto L_0x002f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
        if (r7 == null) goto L_0x0054;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m4146a(android.content.Context r7, android.net.Uri r8, java.lang.String r9, java.lang.String[] r10) {
        /*
            java.lang.String r0 = "_data"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            r0 = 0
            android.content.ContentResolver r1 = r7.getContentResolver()     // Catch: all -> 0x0033, IllegalArgumentException -> 0x0036
            r6 = 0
            r2 = r8
            r4 = r9
            r5 = r10
            android.database.Cursor r7 = r1.query(r2, r3, r4, r5, r6)     // Catch: all -> 0x0033, IllegalArgumentException -> 0x0036
            if (r7 == 0) goto L_0x002d
            boolean r8 = r7.moveToFirst()     // Catch: IllegalArgumentException -> 0x002b, all -> 0x0055
            if (r8 == 0) goto L_0x002d
            java.lang.String r8 = "_data"
            int r8 = r7.getColumnIndexOrThrow(r8)     // Catch: IllegalArgumentException -> 0x002b, all -> 0x0055
            java.lang.String r8 = r7.getString(r8)     // Catch: IllegalArgumentException -> 0x002b, all -> 0x0055
            if (r7 == 0) goto L_0x002a
            r7.close()
        L_0x002a:
            return r8
        L_0x002b:
            r8 = move-exception
            goto L_0x0038
        L_0x002d:
            if (r7 == 0) goto L_0x0054
        L_0x002f:
            r7.close()
            goto L_0x0054
        L_0x0033:
            r8 = move-exception
            r7 = r0
            goto L_0x0056
        L_0x0036:
            r8 = move-exception
            r7 = r0
        L_0x0038:
            java.lang.String r9 = "FileUtils"
            java.util.Locale r10 = java.util.Locale.getDefault()     // Catch: all -> 0x0055
            java.lang.String r1 = "getDataColumn: _data - [%s]"
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: all -> 0x0055
            r3 = 0
            java.lang.String r8 = r8.getMessage()     // Catch: all -> 0x0055
            r2[r3] = r8     // Catch: all -> 0x0055
            java.lang.String r8 = java.lang.String.format(r10, r1, r2)     // Catch: all -> 0x0055
            android.util.Log.i(r9, r8)     // Catch: all -> 0x0055
            if (r7 == 0) goto L_0x0054
            goto L_0x002f
        L_0x0054:
            return r0
        L_0x0055:
            r8 = move-exception
        L_0x0056:
            if (r7 == 0) goto L_0x005b
            r7.close()
        L_0x005b:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis.ucrop.p339c.C6952e.m4146a(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static String m4147a(Context context, Uri uri) {
        Uri uri2 = null;
        if (!(Build.VERSION.SDK_INT >= 19) || !DocumentsContract.isDocumentUri(context, uri)) {
            if (FirebaseAnalytics.C4375b.f24926N.equalsIgnoreCase(uri.getScheme())) {
                if (m4141d(uri)) {
                    return uri.getLastPathSegment();
                }
                return m4146a(context, uri, null, null);
            } else if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        } else if (m4145a(uri)) {
            String[] split = DocumentsContract.getDocumentId(uri).split(":");
            if ("primary".equalsIgnoreCase(split[0])) {
                return Environment.getExternalStorageDirectory() + "/" + split[1];
            }
        } else if (m4143b(uri)) {
            String documentId = DocumentsContract.getDocumentId(uri);
            if (!TextUtils.isEmpty(documentId)) {
                try {
                    return m4146a(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue()), null, null);
                } catch (NumberFormatException e) {
                    Log.i(f35020a, e.getMessage());
                    return null;
                }
            }
        } else if (m4142c(uri)) {
            String[] split2 = DocumentsContract.getDocumentId(uri).split(":");
            String str = split2[0];
            if (ChatMessageBean.TYPE_IMG.equals(str)) {
                uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            } else if ("video".equals(str)) {
                uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            } else if ("audio".equals(str)) {
                uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            }
            return m4146a(context, uri2, "_id=?", new String[]{split2[1]});
        }
        return null;
    }

    /* renamed from: a */
    public static void m4144a(@NonNull String str, @NonNull String str2) throws IOException {
        FileChannel fileChannel;
        Throwable th;
        FileChannel channel;
        if (!str.equalsIgnoreCase(str2)) {
            FileChannel fileChannel2 = null;
            try {
                channel = new FileInputStream(new File(str)).getChannel();
                try {
                    fileChannel = new FileOutputStream(new File(str2)).getChannel();
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel2 = channel;
                    fileChannel = null;
                }
            } catch (Throwable th3) {
                th = th3;
                fileChannel = null;
            }
            try {
                channel.transferTo(0L, channel.size(), fileChannel);
                channel.close();
                if (channel != null) {
                    channel.close();
                }
                if (fileChannel != null) {
                    fileChannel.close();
                }
            } catch (Throwable th4) {
                th = th4;
                fileChannel2 = channel;
                if (fileChannel2 != null) {
                    fileChannel2.close();
                }
                if (fileChannel != null) {
                    fileChannel.close();
                }
                throw th;
            }
        }
    }
}
