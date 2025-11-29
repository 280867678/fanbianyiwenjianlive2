package com.slzhibo.library.ui.view.widget.matisse.internal.utils;

import android.annotation.TargetApi;
import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore.Audio;
import android.provider.MediaStore.Images.Media;
import android.provider.MediaStore.Video;
import com.facebook.common.util.UriUtil;
import com.yalantis1.ucrop1.util.MimeType;

public class PathUtils {
    @TargetApi(19)
    public static String getPath(Context context, Uri uri) {
        Uri uri2 = null;
        if (Platform.hasKitKat() && DocumentsContract.isDocumentUri(context, uri)) {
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
                return getDataColumn(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
            } else if (isMediaDocument(uri)) {
                Object obj = DocumentsContract.getDocumentId(uri).split(str)[0];
                if (MimeType.MIME_TYPE_PREFIX_IMAGE.equals(obj)) {
                    uri2 = Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(obj)) {
                    uri2 = Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(obj)) {
                    uri2 = Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return getDataColumn(context, uri2, "_id=?", new String[]{uri[1]});
            }
        }
        if (UriUtil.LOCAL_CONTENT_SCHEME.equalsIgnoreCase(uri.getScheme())) {
            return getDataColumn(context, uri, null, null);
        }
        if ("file".equalsIgnoreCase(uri.getScheme()) != null) {
            return uri.getPath();
        }
        return null;
    }

    public static String getDataColumn(Context context, Uri uri, String str, String[] strArr) {
        String str2 = "_data";
        try {
            context = context.getContentResolver().query(uri, new String[]{str2}, str, strArr, null);
            if (context != null) {
                try {
                    if (context.moveToFirst() != null) {
                        uri = context.getString(context.getColumnIndexOrThrow(str2));
                        if (context != null) {
                            context.close();
                        }
                        return uri;
                    }
                } catch (Throwable th) {
                    uri = th;
                    if (context != null) {
                        context.close();
                    }
                    throw uri;
                }
            }
            if (context != null) {
                context.close();
            }
            return null;
        } catch (Throwable th2) {
            uri = th2;
            context = null;
            if (context != null) {
                context.close();
            }
            throw uri;
        }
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
}
