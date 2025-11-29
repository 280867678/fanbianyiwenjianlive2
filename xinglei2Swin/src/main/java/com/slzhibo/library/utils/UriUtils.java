package com.slzhibo.library.utils;

import android.net.Uri;
import android.os.Build.VERSION;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import com.blankj.utilcode.util.Utils;
import java.io.File;

public final class UriUtils {
    public static java.io.File uri2File(@androidx.annotation.NonNull android.net.Uri r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.utils.UriUtils.uri2File(android.net.Uri):java.io.File
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r1 = r17;
        r0 = r17.toString();
        r2 = "UriUtils";
        android.util.Log.d(r2, r0);
        r0 = r17.getAuthority();
        r3 = r17.getScheme();
        r4 = r17.getPath();
        r5 = android.os.Build.VERSION.SDK_INT;
        r6 = 24;
        if (r5 < r6) goto L_0x006a;
        if (r4 == 0) goto L_0x006a;
        r5 = "/external/";
        r5 = r4.startsWith(r5);
        if (r5 == 0) goto L_0x006a;
        r5 = new java.io.File;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r7 = android.os.Environment.getExternalStorageDirectory();
        r7 = r7.getAbsolutePath();
        r6.append(r7);
        r7 = "/external";
        r8 = "";
        r7 = r4.replace(r7, r8);
        r6.append(r7);
        r6 = r6.toString();
        r5.<init>(r6);
        r6 = r5.exists();
        if (r6 == 0) goto L_0x006a;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r17.toString();
        r0.append(r1);
        r1 = " -> /external";
        r0.append(r1);
        r0 = r0.toString();
        android.util.Log.d(r2, r0);
        return r5;
        r5 = "file";
        r5 = r5.equals(r3);
        r6 = 0;
        if (r5 == 0) goto L_0x0094;
        if (r4 == 0) goto L_0x007b;
        r0 = new java.io.File;
        r0.<init>(r4);
        return r0;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r17.toString();
        r0.append(r1);
        r1 = " parse failed. -> 0";
        r0.append(r1);
        r0 = r0.toString();
        android.util.Log.d(r2, r0);
        return r6;
        r4 = android.os.Build.VERSION.SDK_INT;
        r5 = 19;
        r7 = "content";
        if (r4 < r5) goto L_0x02d0;
        r4 = com.blankj.utilcode.util.Utils.getApp();
        r4 = android.provider.DocumentsContract.isDocumentUri(r4, r1);
        if (r4 == 0) goto L_0x02d0;
        r4 = "com.android.externalstorage.documents";
        r4 = r4.equals(r0);
        r5 = ":";
        r8 = 1;
        r9 = 0;
        if (r4 == 0) goto L_0x01f3;
        r0 = android.provider.DocumentsContract.getDocumentId(r17);
        r0 = r0.split(r5);
        r3 = r0[r9];
        r4 = "primary";
        r4 = r4.equalsIgnoreCase(r3);
        r5 = "/";
        if (r4 == 0) goto L_0x00e4;
        r1 = new java.io.File;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = android.os.Environment.getExternalStorageDirectory();
        r2.append(r3);
        r2.append(r5);
        r0 = r0[r8];
        r2.append(r0);
        r0 = r2.toString();
        r1.<init>(r0);
        return r1;
        r4 = com.blankj.utilcode.util.Utils.getApp();
        r7 = "storage";
        r4 = r4.getSystemService(r7);
        r4 = (android.os.storage.StorageManager) r4;
        r7 = "android.os.storage.StorageVolume";
        r7 = java.lang.Class.forName(r7);
        r10 = r4.getClass();
        r11 = "getVolumeList";
        r12 = new java.lang.Class[r9];
        r10 = r10.getMethod(r11, r12);
        r11 = "getUuid";
        r12 = new java.lang.Class[r9];
        r11 = r7.getMethod(r11, r12);
        r12 = "getState";
        r13 = new java.lang.Class[r9];
        r12 = r7.getMethod(r12, r13);
        r13 = "getPath";
        r14 = new java.lang.Class[r9];
        r13 = r7.getMethod(r13, r14);
        r14 = "isPrimary";
        r15 = new java.lang.Class[r9];
        r14 = r7.getMethod(r14, r15);
        r15 = "isEmulated";
        r6 = new java.lang.Class[r9];
        r6 = r7.getMethod(r15, r6);
        r7 = new java.lang.Object[r9];
        r4 = r10.invoke(r4, r7);
        r7 = java.lang.reflect.Array.getLength(r4);
        r10 = 0;
        if (r10 >= r7) goto L_0x01d9;
        r15 = java.lang.reflect.Array.get(r4, r10);
        r8 = "mounted";
        r16 = r4;
        r4 = new java.lang.Object[r9];
        r4 = r12.invoke(r15, r4);
        r4 = r8.equals(r4);
        if (r4 != 0) goto L_0x015c;
        r4 = "mounted_ro";
        r8 = new java.lang.Object[r9];
        r8 = r12.invoke(r15, r8);
        r4 = r4.equals(r8);
        if (r4 == 0) goto L_0x015a;
        goto L_0x015c;
        r4 = 0;
        goto L_0x015d;
        r4 = 1;
        if (r4 != 0) goto L_0x0160;
        goto L_0x01ae;
        r4 = new java.lang.Object[r9];
        r4 = r14.invoke(r15, r4);
        r4 = (java.lang.Boolean) r4;
        r4 = r4.booleanValue();
        if (r4 == 0) goto L_0x017d;
        r4 = new java.lang.Object[r9];
        r4 = r6.invoke(r15, r4);
        r4 = (java.lang.Boolean) r4;
        r4 = r4.booleanValue();
        if (r4 == 0) goto L_0x017d;
        goto L_0x01ae;
        r4 = new java.lang.Object[r9];
        r4 = r11.invoke(r15, r4);
        r4 = (java.lang.String) r4;
        if (r4 == 0) goto L_0x01ae;
        r4 = r4.equals(r3);
        if (r4 == 0) goto L_0x01ae;
        r3 = new java.io.File;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r6 = new java.lang.Object[r9];
        r6 = r13.invoke(r15, r6);
        r4.append(r6);
        r4.append(r5);
        r5 = 1;
        r0 = r0[r5];
        r4.append(r0);
        r0 = r4.toString();
        r3.<init>(r0);
        return r3;
        r10 = r10 + 1;
        r4 = r16;
        r8 = 1;
        goto L_0x0135;
    L_0x01b4:
        r0 = move-exception;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = r17.toString();
        r3.append(r4);
        r4 = " parse failed. ";
        r3.append(r4);
        r0 = r0.toString();
        r3.append(r0);
        r0 = " -> 1_0";
        r3.append(r0);
        r0 = r3.toString();
        android.util.Log.d(r2, r0);
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r17.toString();
        r0.append(r1);
        r1 = " parse failed. -> 1_0";
        r0.append(r1);
        r0 = r0.toString();
        android.util.Log.d(r2, r0);
        r1 = 0;
        return r1;
        r4 = "com.android.providers.downloads.documents";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x024c;
        r0 = android.provider.DocumentsContract.getDocumentId(r17);
        r3 = android.text.TextUtils.isEmpty(r0);
        if (r3 != 0) goto L_0x0232;
        r3 = "content://downloads/public_downloads";
        r3 = android.net.Uri.parse(r3);
        r4 = java.lang.Long.valueOf(r0);
        r4 = r4.longValue();
        r3 = android.content.ContentUris.withAppendedId(r3, r4);
        r4 = "1_1";
        r0 = getFileFromUri(r3, r4);
        return r0;
        r3 = "raw:";
        r3 = r0.startsWith(r3);
        if (r3 == 0) goto L_0x0232;
        r1 = new java.io.File;
        r2 = 4;
        r0 = r0.substring(r2);
        r1.<init>(r0);
        return r1;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r17.toString();
        r0.append(r1);
        r1 = " parse failed. -> 1_1";
        r0.append(r1);
        r0 = r0.toString();
        android.util.Log.d(r2, r0);
        r1 = 0;
        return r1;
        r4 = "com.android.providers.media.documents";
        r0 = r4.equals(r0);
        if (r0 == 0) goto L_0x02a9;
        r0 = android.provider.DocumentsContract.getDocumentId(r17);
        r0 = r0.split(r5);
        r3 = r0[r9];
        r4 = "image";
        r4 = r4.equals(r3);
        if (r4 == 0) goto L_0x026a;
        r1 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        r2 = 1;
        goto L_0x0280;
        r4 = "video";
        r4 = r4.equals(r3);
        if (r4 == 0) goto L_0x0275;
        r1 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        goto L_0x0268;
        r4 = "audio";
        r3 = r4.equals(r3);
        if (r3 == 0) goto L_0x028f;
        r1 = android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        goto L_0x0268;
        r3 = new java.lang.String[r2];
        r0 = r0[r2];
        r3[r9] = r0;
        r0 = "_id=?";
        r2 = "1_2";
        r0 = getFileFromUri(r1, r0, r3, r2);
        return r0;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r17.toString();
        r0.append(r1);
        r1 = " parse failed. -> 1_2";
        r0.append(r1);
        r0 = r0.toString();
        android.util.Log.d(r2, r0);
        r1 = 0;
        return r1;
        r0 = r7.equals(r3);
        if (r0 == 0) goto L_0x02b6;
        r0 = "1_3";
        r0 = getFileFromUri(r1, r0);
        return r0;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r17.toString();
        r0.append(r1);
        r1 = " parse failed. -> 1_4";
        r0.append(r1);
        r0 = r0.toString();
        android.util.Log.d(r2, r0);
        r1 = 0;
        return r1;
        r0 = r7.equals(r3);
        if (r0 == 0) goto L_0x02dd;
        r0 = "2";
        r0 = getFileFromUri(r1, r0);
        return r0;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r17.toString();
        r0.append(r1);
        r1 = " parse failed. -> 3";
        r0.append(r1);
        r0 = r0.toString();
        android.util.Log.d(r2, r0);
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.UriUtils.uri2File(android.net.Uri):java.io.File");
    }

    private UriUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static Uri file2Uri(@NonNull File file) {
        if (VERSION.SDK_INT < 24) {
            return Uri.fromFile(file);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Utils.getApp().getPackageName());
        stringBuilder.append(".utilcode.provider");
        return FileProvider.getUriForFile(Utils.getApp(), stringBuilder.toString(), file);
    }

    private static File getFileFromUri(Uri uri, String str) {
        return getFileFromUri(uri, null, null, str);
    }

    private static java.io.File getFileFromUri(android.net.Uri r7, java.lang.String r8, java.lang.String[] r9, java.lang.String r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.blankj.utilcode.util.Utils.getApp();
        r1 = r0.getContentResolver();
        r0 = "_data";
        r3 = new java.lang.String[]{r0};
        r6 = 0;
        r2 = r7;
        r4 = r8;
        r5 = r9;
        r8 = r1.query(r2, r3, r4, r5, r6);
        r9 = 0;
        r1 = "UriUtils";
        if (r8 != 0) goto L_0x0037;
    L_0x001b:
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r7 = r7.toString();
        r8.append(r7);
        r7 = " parse failed(cursor is null). -> ";
        r8.append(r7);
        r8.append(r10);
        r7 = r8.toString();
        android.util.Log.d(r1, r7);
        return r9;
    L_0x0037:
        r2 = r8.moveToFirst();	 Catch:{ Exception -> 0x0099 }
        if (r2 == 0) goto L_0x0078;	 Catch:{ Exception -> 0x0099 }
    L_0x003d:
        r0 = r8.getColumnIndex(r0);	 Catch:{ Exception -> 0x0099 }
        r2 = -1;	 Catch:{ Exception -> 0x0099 }
        if (r0 <= r2) goto L_0x0051;	 Catch:{ Exception -> 0x0099 }
    L_0x0044:
        r2 = new java.io.File;	 Catch:{ Exception -> 0x0099 }
        r0 = r8.getString(r0);	 Catch:{ Exception -> 0x0099 }
        r2.<init>(r0);	 Catch:{ Exception -> 0x0099 }
        r8.close();
        return r2;
    L_0x0051:
        r2 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0099 }
        r2.<init>();	 Catch:{ Exception -> 0x0099 }
        r3 = r7.toString();	 Catch:{ Exception -> 0x0099 }
        r2.append(r3);	 Catch:{ Exception -> 0x0099 }
        r3 = " parse failed(columnIndex: ";	 Catch:{ Exception -> 0x0099 }
        r2.append(r3);	 Catch:{ Exception -> 0x0099 }
        r2.append(r0);	 Catch:{ Exception -> 0x0099 }
        r0 = " is wrong). -> ";	 Catch:{ Exception -> 0x0099 }
        r2.append(r0);	 Catch:{ Exception -> 0x0099 }
        r2.append(r10);	 Catch:{ Exception -> 0x0099 }
        r0 = r2.toString();	 Catch:{ Exception -> 0x0099 }
        android.util.Log.d(r1, r0);	 Catch:{ Exception -> 0x0099 }
        r8.close();
        return r9;
    L_0x0078:
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0099 }
        r0.<init>();	 Catch:{ Exception -> 0x0099 }
        r2 = r7.toString();	 Catch:{ Exception -> 0x0099 }
        r0.append(r2);	 Catch:{ Exception -> 0x0099 }
        r2 = " parse failed(moveToFirst return false). -> ";	 Catch:{ Exception -> 0x0099 }
        r0.append(r2);	 Catch:{ Exception -> 0x0099 }
        r0.append(r10);	 Catch:{ Exception -> 0x0099 }
        r0 = r0.toString();	 Catch:{ Exception -> 0x0099 }
        android.util.Log.d(r1, r0);	 Catch:{ Exception -> 0x0099 }
        r8.close();
        return r9;
    L_0x0097:
        r7 = move-exception;
        goto L_0x00b8;
    L_0x0099:
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0097 }
        r0.<init>();	 Catch:{ all -> 0x0097 }
        r7 = r7.toString();	 Catch:{ all -> 0x0097 }
        r0.append(r7);	 Catch:{ all -> 0x0097 }
        r7 = " parse failed. -> ";	 Catch:{ all -> 0x0097 }
        r0.append(r7);	 Catch:{ all -> 0x0097 }
        r0.append(r10);	 Catch:{ all -> 0x0097 }
        r7 = r0.toString();	 Catch:{ all -> 0x0097 }
        android.util.Log.d(r1, r7);	 Catch:{ all -> 0x0097 }
        r8.close();
        return r9;
    L_0x00b8:
        r8.close();
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.UriUtils.getFileFromUri(android.net.Uri, java.lang.String, java.lang.String[], java.lang.String):java.io.File");
    }
}
