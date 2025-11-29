package com.yalantis1.ucrop1.util;

import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore.Audio;
import android.provider.MediaStore.Images.Media;
import android.provider.MediaStore.Video;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.facebook.common.util.UriUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;

public class FileUtils {
    private static final String TAG = "FileUtils";
    private static SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd_HHmmssSS");

    public static boolean copyFile(java.io.FileInputStream r1, java.lang.String r2) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.yalantis1.ucrop1.util.FileUtils.copyFile(java.io.FileInputStream, java.lang.String):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 7 more
*/
        /*
        r0 = 0;
        if (r9 != 0) goto L_0x0004;
        return r0;
        r1 = 0;
        r8 = r9.getChannel();
        r2 = new java.io.FileOutputStream;
        r3 = new java.io.File;
        r3.<init>(r10);
        r2.<init>(r3);
        r10 = r2.getChannel();
        r3 = 0;
        r5 = r8.size();
        r2 = r8;
        r7 = r10;
        r2.transferTo(r3, r5, r7);
        r8.close();
        r0 = 1;
        if (r9 == 0) goto L_0x002b;
        r9.close();
        if (r8 == 0) goto L_0x0030;
        r8.close();
        if (r10 == 0) goto L_0x0035;
        r10.close();
        return r0;
        r0 = move-exception;
        r1 = r10;
        goto L_0x0041;
        r1 = r10;
        goto L_0x0052;
        r0 = move-exception;
        goto L_0x0041;
        goto L_0x0052;
    L_0x003f:
        r0 = move-exception;
        r8 = r1;
        if (r9 == 0) goto L_0x0046;
        r9.close();
        if (r8 == 0) goto L_0x004b;
        r8.close();
        if (r1 == 0) goto L_0x0050;
        r1.close();
        throw r0;
    L_0x0051:
        r8 = r1;
        if (r9 == 0) goto L_0x0057;
        r9.close();
        if (r8 == 0) goto L_0x005c;
        r8.close();
        if (r1 == 0) goto L_0x0061;
        r1.close();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis1.ucrop1.util.FileUtils.copyFile(java.io.FileInputStream, java.lang.String):boolean");
    }

    private FileUtils() {
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean isGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String getDataColumn(android.content.Context r8, android.net.Uri r9, java.lang.String r10, java.lang.String[] r11) {
        /*
        r0 = "_data";
        r3 = new java.lang.String[]{r0};
        r7 = 0;
        r1 = r8.getContentResolver();	 Catch:{ IllegalArgumentException -> 0x0034, all -> 0x0031 }
        r6 = 0;
        r2 = r9;
        r4 = r10;
        r5 = r11;
        r8 = r1.query(r2, r3, r4, r5, r6);	 Catch:{ IllegalArgumentException -> 0x0034, all -> 0x0031 }
        if (r8 == 0) goto L_0x002b;
    L_0x0015:
        r9 = r8.moveToFirst();	 Catch:{ IllegalArgumentException -> 0x0029 }
        if (r9 == 0) goto L_0x002b;
    L_0x001b:
        r9 = r8.getColumnIndexOrThrow(r0);	 Catch:{ IllegalArgumentException -> 0x0029 }
        r9 = r8.getString(r9);	 Catch:{ IllegalArgumentException -> 0x0029 }
        if (r8 == 0) goto L_0x0028;
    L_0x0025:
        r8.close();
    L_0x0028:
        return r9;
    L_0x0029:
        r9 = move-exception;
        goto L_0x0036;
    L_0x002b:
        if (r8 == 0) goto L_0x0052;
    L_0x002d:
        r8.close();
        goto L_0x0052;
    L_0x0031:
        r9 = move-exception;
        r8 = r7;
        goto L_0x0054;
    L_0x0034:
        r9 = move-exception;
        r8 = r7;
    L_0x0036:
        r10 = "FileUtils";
        r11 = java.util.Locale.getDefault();	 Catch:{ all -> 0x0053 }
        r0 = "getDataColumn: _data - [%s]";
        r1 = 1;
        r1 = new java.lang.Object[r1];	 Catch:{ all -> 0x0053 }
        r2 = 0;
        r9 = r9.getMessage();	 Catch:{ all -> 0x0053 }
        r1[r2] = r9;	 Catch:{ all -> 0x0053 }
        r9 = java.lang.String.format(r11, r0, r1);	 Catch:{ all -> 0x0053 }
        android.util.Log.i(r10, r9);	 Catch:{ all -> 0x0053 }
        if (r8 == 0) goto L_0x0052;
    L_0x0051:
        goto L_0x002d;
    L_0x0052:
        return r7;
    L_0x0053:
        r9 = move-exception;
    L_0x0054:
        if (r8 == 0) goto L_0x0059;
    L_0x0056:
        r8.close();
    L_0x0059:
        goto L_0x005b;
    L_0x005a:
        throw r9;
    L_0x005b:
        goto L_0x005a;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis1.ucrop1.util.FileUtils.getDataColumn(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    @SuppressLint({"NewApi"})
    public static String getPath(Context context, Uri uri) {
        Uri uri2 = null;
        if ((VERSION.SDK_INT >= 19 ? 1 : null) == null || !DocumentsContract.isDocumentUri(context, uri)) {
            if (!UriUtil.LOCAL_CONTENT_SCHEME.equalsIgnoreCase(uri.getScheme())) {
                if ("file".equalsIgnoreCase(uri.getScheme()) != null) {
                    return uri.getPath();
                }
            } else if (isGooglePhotosUri(uri)) {
                return uri.getLastPathSegment();
            } else {
                return getDataColumn(context, uri, null, null);
            }
        }
        String str = ":";
        if (isExternalStorageDocument(uri)) {
            context = DocumentsContract.getDocumentId(uri).split(str);
            if ("primary".equalsIgnoreCase(context[0]) != null) {
                uri = new StringBuilder();
                uri.append(Environment.getExternalStorageDirectory());
                uri.append("/");
                uri.append(context[1]);
                return uri.toString();
            }
        } else if (isDownloadsDocument(uri)) {
            uri = DocumentsContract.getDocumentId(uri);
            if (!TextUtils.isEmpty(uri)) {
                try {
                    return getDataColumn(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(uri).longValue()), null, null);
                } catch (Context context2) {
                    Log.i(TAG, context2.getMessage());
                    return null;
                }
            }
        } else if (isMediaDocument(uri)) {
            Object obj = DocumentsContract.getDocumentId(uri).split(str)[0];
            if (MimeType.MIME_TYPE_PREFIX_IMAGE.equals(obj)) {
                uri2 = Media.EXTERNAL_CONTENT_URI;
            } else if ("video".equals(obj)) {
                uri2 = Video.Media.EXTERNAL_CONTENT_URI;
            } else if ("audio".equals(obj)) {
                uri2 = Audio.Media.EXTERNAL_CONTENT_URI;
            }
            return getDataColumn(context2, uri2, "_id=?", new String[]{uri[1]});
        }
        return null;
    }

    public static void copyFile(@NonNull String str, @NonNull String str2) throws IOException {
        if (!str.equalsIgnoreCase(str2)) {
            FileChannel fileChannel = null;
            try {
                str = new FileInputStream(new File(str)).getChannel();
                try {
                    str2 = new FileOutputStream(new File(str2)).getChannel();
                    try {
                        str.transferTo(0, str.size(), str2);
                        str.close();
                        if (str != null) {
                            str.close();
                        }
                        if (str2 != null) {
                            str2.close();
                        }
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        fileChannel = str;
                        str = th2;
                        if (fileChannel != null) {
                            fileChannel.close();
                        }
                        if (str2 != null) {
                            str2.close();
                        }
                        throw str;
                    }
                } catch (String str22) {
                    fileChannel = str;
                    str = str22;
                    str22 = null;
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    if (str22 != null) {
                        str22.close();
                    }
                    throw str;
                }
            } catch (Throwable th3) {
                str = th3;
                str22 = null;
                if (fileChannel != null) {
                    fileChannel.close();
                }
                if (str22 != null) {
                    str22.close();
                }
                throw str;
            }
        }
    }

    public static String getCreateFileName(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(sf.format(Long.valueOf(currentTimeMillis)));
        return stringBuilder.toString();
    }

    public static String getCreateFileName() {
        return sf.format(Long.valueOf(System.currentTimeMillis()));
    }

    public static String rename(String str) {
        String str2 = ".";
        String substring = str.substring(0, str.lastIndexOf(str2));
        str = str.substring(str.lastIndexOf(str2));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(substring);
        stringBuffer.append("_");
        stringBuffer.append(getCreateFileName());
        stringBuffer.append(str);
        return stringBuffer.toString();
    }
}
