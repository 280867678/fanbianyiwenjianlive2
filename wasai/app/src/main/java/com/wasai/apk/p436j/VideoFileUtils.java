package com.wasai.apk.p436j;

import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.wasai.apk.bean.VideoRetrieverBean;

/* renamed from: com.wasai.apk.j.w */
/* loaded from: classes2.dex */
public class VideoFileUtils {
    /* renamed from: a */
    public static String m3811a(Context context, Uri uri) {
        if (Build.VERSION.SDK_INT >= 19) {
            return m3803c(context, uri);
        }
        return m3806b(context, uri);
    }

    /* renamed from: b */
    private static String m3806b(Context context, Uri uri) {
        return m3810a(context, uri, (String) null, (String[]) null);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: c */
    private static String m3803c(Context context, Uri uri) {
        if (DocumentsContract.isDocumentUri(context, uri)) {
            String documentId = DocumentsContract.getDocumentId(uri);
            if (m3809a(uri)) {
                return m3810a(context, MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{documentId.split(":")[1]});
            }
            if (m3805b(uri)) {
                return m3810a(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue()), (String) null, (String[]) null);
            }
            return null;
        } else if ("content".equalsIgnoreCase(uri.getScheme())) {
            return m3810a(context, uri, (String) null, (String[]) null);
        } else {
            if ("file".equals(uri.getScheme())) {
                return uri.getPath();
            }
            return null;
        }
    }

    /* renamed from: a */
    private static String m3810a(Context context, Uri uri, String str, String[] strArr) {
        String[] strArr2 = {"_data"};
        Cursor cursor = null;
        try {
            Cursor query = context.getContentResolver().query(uri, strArr2, str, strArr, null);
            if (query == null) {
                return null;
            }
            try {
                if (query.moveToFirst()) {
                    return query.getString(query.getColumnIndexOrThrow(strArr2[0]));
                }
                return null;
            } catch (Exception unused) {
                if (0 == 0) {
                    return null;
                }
                cursor.close();
                return null;
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: a */
    private static boolean m3809a(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /* renamed from: b */
    private static boolean m3805b(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /* renamed from: a */
    public static Bitmap m3807a(String str, int i, int i2, int i3) {
        Bitmap createVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str, i3);
        return createVideoThumbnail != null ? ThumbnailUtils.extractThumbnail(createVideoThumbnail, i, i2, 2) : createVideoThumbnail;
    }

    /* renamed from: a */
    public static Bitmap m3808a(String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        return mediaMetadataRetriever.getFrameAtTime();
    }

    /* renamed from: b */
    public static VideoRetrieverBean m3804b(String str) {
        VideoRetrieverBean videoRetrieverBean = new VideoRetrieverBean();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(str);
                videoRetrieverBean.bitmap = mediaMetadataRetriever.getFrameAtTime();
                videoRetrieverBean.videoDuration = TimeUtil.m3825b(Long.parseLong(mediaMetadataRetriever.extractMetadata(9)));
            } catch (Exception e) {
                e.printStackTrace();
            }
            return videoRetrieverBean;
        } finally {
            mediaMetadataRetriever.release();
        }
    }
}
