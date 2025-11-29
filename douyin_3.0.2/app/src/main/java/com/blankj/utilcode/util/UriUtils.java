package com.blankj.utilcode.util;

import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;

/* renamed from: com.blankj.utilcode.util.az */
/* loaded from: classes.dex */
public final class UriUtils {
    private UriUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static Uri m26557a(@NonNull File file) {
        if (file == null) {
            throw new NullPointerException("Argument 'file' of type File (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (Build.VERSION.SDK_INT < 24) {
            return Uri.fromFile(file);
        } else {
            return FileProvider.m35956a(Utils.m27424a(), Utils.m27424a().getPackageName() + ".utilcode.provider", file);
        }
    }

    /* renamed from: a */
    public static File m26560a(@NonNull Uri uri) {
        Uri uri2;
        if (uri != null) {
            Log.d("UriUtils", uri.toString());
            String authority = uri.getAuthority();
            String scheme = uri.getScheme();
            if ("file".equals(scheme)) {
                String path = uri.getPath();
                if (path != null) {
                    return new File(path);
                }
                Log.d("UriUtils", uri.toString() + " parse failed. -> 0");
                return null;
            } else if (Build.VERSION.SDK_INT < 19 || !DocumentsContract.isDocumentUri(Utils.m27424a(), uri)) {
                if (FirebaseAnalytics.C4012b.f22900N.equals(scheme)) {
                    return m26559a(uri, 7);
                }
                Log.d("UriUtils", uri.toString() + " parse failed. -> 8");
                return null;
            } else if ("com.android.externalstorage.documents".equals(authority)) {
                String[] split = DocumentsContract.getDocumentId(uri).split(":");
                if ("primary".equalsIgnoreCase(split[0])) {
                    return new File(Environment.getExternalStorageDirectory() + "/" + split[1]);
                }
                Log.d("UriUtils", uri.toString() + " parse failed. -> 1");
                return null;
            } else if ("com.android.providers.downloads.documents".equals(authority)) {
                return m26559a(ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), 2);
            } else {
                if ("com.android.providers.media.documents".equals(authority)) {
                    String[] split2 = DocumentsContract.getDocumentId(uri).split(":");
                    String str = split2[0];
                    if ("image".equals(str)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if ("audio".equals(str)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    } else {
                        Log.d("UriUtils", uri.toString() + " parse failed. -> 3");
                        return null;
                    }
                    return m26558a(uri2, "_id=?", new String[]{split2[1]}, 4);
                } else if (FirebaseAnalytics.C4012b.f22900N.equals(scheme)) {
                    return m26559a(uri, 5);
                } else {
                    Log.d("UriUtils", uri.toString() + " parse failed. -> 6");
                    return null;
                }
            }
        } else {
            throw new NullPointerException("Argument 'uri' of type Uri (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    private static File m26559a(Uri uri, int i) {
        return m26558a(uri, null, null, i);
    }

    /* renamed from: a */
    private static File m26558a(Uri uri, String str, String[] strArr, int i) {
        Cursor query = Utils.m27424a().getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
        try {
            if (query == null) {
                Log.d("UriUtils", uri.toString() + " parse failed(cursor is null). -> " + i);
                return null;
            } else if (query.moveToFirst()) {
                int columnIndex = query.getColumnIndex("_data");
                if (columnIndex > -1) {
                    return new File(query.getString(columnIndex));
                }
                Log.d("UriUtils", uri.toString() + " parse failed(columnIndex: " + columnIndex + " is wrong). -> " + i);
                return null;
            } else {
                Log.d("UriUtils", uri.toString() + " parse failed(moveToFirst return false). -> " + i);
                return null;
            }
        } catch (Exception unused) {
            Log.d("UriUtils", uri.toString() + " parse failed. -> " + i);
            return null;
        } finally {
            query.close();
        }
    }
}
