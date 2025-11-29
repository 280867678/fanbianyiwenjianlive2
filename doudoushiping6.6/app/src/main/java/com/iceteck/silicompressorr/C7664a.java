package com.iceteck.silicompressorr;

import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.support.p019v4.content.FileProvider;
import android.webkit.MimeTypeMap;
import cd.AbstractC23039;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.p418c.C16310c;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.io.FileFilter;
import java.text.DecimalFormat;
import java.util.Comparator;

/* renamed from: com.iceteck.silicompressorr.a */
/* loaded from: classes4.dex */
public class C7664a {

    /* renamed from: a */
    static final String f25496a = "FileUtils";

    /* renamed from: b */
    public static final String f25497b = "audio/*";

    /* renamed from: c */
    public static final String f25498c = "text/*";

    /* renamed from: d */
    public static final String f25499d = "image/*";

    /* renamed from: e */
    public static final String f25500e = "video/*";

    /* renamed from: f */
    public static final String f25501f = "application/*";

    /* renamed from: g */
    public static final String f25502g = ".";

    /* renamed from: h */
    public static Comparator<File> f25503h = new Comparator<File>() { // from class: com.iceteck.silicompressorr.a.1
        /* renamed from: a */
        public int compare(File file, File file2) {
            return file.getName().toLowerCase().compareTo(file2.getName().toLowerCase());
        }
    };

    /* renamed from: i */
    public static FileFilter f25504i = new FileFilter() { // from class: com.iceteck.silicompressorr.a.2
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.isFile() && !file.getName().startsWith(".");
        }
    };

    /* renamed from: j */
    public static FileFilter f25505j = new FileFilter() { // from class: com.iceteck.silicompressorr.a.3
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.isDirectory() && !file.getName().startsWith(".");
        }
    };

    /* renamed from: k */
    private static final boolean f25506k = false;

    private C7664a() {
    }

    /* renamed from: a */
    public static String m44213a(String str) {
        if (str == null) {
            return null;
        }
        int lastIndexOf = str.lastIndexOf(".");
        return lastIndexOf >= 0 ? str.substring(lastIndexOf) : "";
    }

    /* renamed from: b */
    public static boolean m44208b(String str) {
        return str != null && !str.startsWith("http://") && !str.startsWith("https://");
    }

    /* renamed from: a */
    public static boolean m44215a(Uri uri) {
        return C16310c.f50904r.equalsIgnoreCase(uri.getAuthority());
    }

    /* renamed from: a */
    public static Uri m44216a(Context context, File file) {
        if (file != null) {
            return FileProvider.getUriForFile(context, C7668b.m44192b(context), file);
        }
        return null;
    }

    /* renamed from: a */
    public static File m44214a(File file) {
        if (file == null) {
            return null;
        }
        if (file.isDirectory()) {
            return file;
        }
        String name = file.getName();
        String absolutePath = file.getAbsolutePath();
        String substring = absolutePath.substring(0, absolutePath.length() - name.length());
        if (substring.endsWith("/")) {
            substring = substring.substring(0, substring.length() - 1);
        }
        return new File(substring);
    }

    /* renamed from: b */
    public static String m44209b(File file) {
        String a = m44213a(file.getName());
        return a.length() > 0 ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(a.substring(1)) : "application/octet-stream";
    }

    /* renamed from: a */
    public static String m44219a(Context context, Uri uri) {
        return m44209b(new File(m44212b(context, uri)));
    }

    /* renamed from: b */
    public static boolean m44210b(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /* renamed from: c */
    public static boolean m44206c(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /* renamed from: d */
    public static boolean m44204d(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /* renamed from: e */
    public static boolean m44203e(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    /* renamed from: a */
    public static String m44217a(Context context, Uri uri, String str, String[] strArr) {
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

    /* renamed from: b */
    public static String m44212b(Context context, Uri uri) {
        int i = Build.VERSION.SDK_INT;
        Uri uri2 = null;
        if (Build.VERSION.SDK_INT < 19 || !DocumentsContract.isDocumentUri(context, uri)) {
            if (C16398a.f51310e.equalsIgnoreCase(uri.getScheme())) {
                if (m44203e(uri)) {
                    return uri.getLastPathSegment();
                }
                return m44217a(context, uri, null, null);
            } else if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        } else if (m44210b(uri)) {
            String[] split = DocumentsContract.getDocumentId(uri).split(C16737c.f52579I);
            if ("primary".equalsIgnoreCase(split[0])) {
                return Environment.getExternalStorageDirectory() + "/" + split[1];
            }
        } else if (m44206c(uri)) {
            return m44217a(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
        } else {
            if (m44204d(uri)) {
                String[] split2 = DocumentsContract.getDocumentId(uri).split(C16737c.f52579I);
                String str = split2[0];
                if ("image".equals(str)) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str)) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(str)) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return m44217a(context, uri2, "_id=?", new String[]{split2[1]});
            }
        }
        return null;
    }

    /* renamed from: c */
    public static File m44207c(Context context, Uri uri) {
        String b;
        if (uri == null || (b = m44212b(context, uri)) == null || !m44208b(b)) {
            return null;
        }
        return new File(b);
    }

    /* renamed from: a */
    public static String m44220a(int i) {
        float f;
        DecimalFormat decimalFormat = new DecimalFormat("###.#");
        String str = " KB";
        if (i > 1024) {
            f = i / 1024;
            if (f > 1024.0f) {
                f /= 1024.0f;
                if (f > 1024.0f) {
                    f /= 1024.0f;
                    str = " GB";
                } else {
                    str = " MB";
                }
            }
        } else {
            f = 0.0f;
        }
        return String.valueOf(decimalFormat.format(f) + str);
    }

    /* renamed from: b */
    public static Bitmap m44211b(Context context, File file) {
        return m44218a(context, m44216a(context, file), m44209b(file));
    }

    /* renamed from: d */
    public static Bitmap m44205d(Context context, Uri uri) {
        return m44218a(context, uri, m44219a(context, uri));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
        if (r10 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
        if (r10 == null) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap m44218a(android.content.Context r9, android.net.Uri r10, java.lang.String r11) {
        /*
            boolean r0 = m44215a(r10)
            java.lang.String r1 = "FileUtils"
            r2 = 0
            if (r0 != 0) goto Lf
            java.lang.String r9 = "You can only retrieve thumbnails for images and videos."
            android.util.Log.e(r1, r9)
            return r2
        Lf:
            if (r10 == 0) goto L76
            android.content.ContentResolver r9 = r9.getContentResolver()
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r3 = r9
            r4 = r10
            android.database.Cursor r10 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            boolean r0 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            if (r0 == 0) goto L46
            r0 = 0
            int r0 = r10.getInt(r0)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            java.lang.String r3 = "video"
            boolean r3 = r11.contains(r3)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            r4 = 1
            if (r3 == 0) goto L39
            long r5 = (long) r0     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            android.graphics.Bitmap r2 = android.provider.MediaStore.Video.Thumbnails.getThumbnail(r9, r5, r4, r2)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            goto L46
        L39:
            java.lang.String r3 = "image/*"
            boolean r11 = r11.contains(r3)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            if (r11 == 0) goto L46
            long r5 = (long) r0     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            android.graphics.Bitmap r2 = android.provider.MediaStore.Images.Thumbnails.getThumbnail(r9, r5, r4, r2)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
        L46:
            if (r10 == 0) goto L76
        L48:
            r10.close()
            goto L76
        L4c:
            r9 = move-exception
            goto L70
        L4e:
            r9 = move-exception
            goto L55
        L50:
            r9 = move-exception
            r10 = r2
            goto L70
        L53:
            r9 = move-exception
            r10 = r2
        L55:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c
            r11.<init>()     // Catch: java.lang.Throwable -> L4c
            java.lang.String r0 = "getThumbnail"
            r11.append(r0)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r9 = r9.getMessage()     // Catch: java.lang.Throwable -> L4c
            r11.append(r9)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r9 = r11.toString()     // Catch: java.lang.Throwable -> L4c
            com.gen.p172mh.webapps.utils.Logger.m51442e(r1, r9)     // Catch: java.lang.Throwable -> L4c
            if (r10 == 0) goto L76
            goto L48
        L70:
            if (r10 == 0) goto L75
            r10.close()
        L75:
            throw r9
        L76:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.iceteck.silicompressorr.C7664a.m44218a(android.content.Context, android.net.Uri, java.lang.String):android.graphics.Bitmap");
    }

    /* renamed from: a */
    public static Intent m44221a() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType(AbstractC23039.f69749);
        intent.addCategory("android.intent.category.OPENABLE");
        return intent;
    }
}
