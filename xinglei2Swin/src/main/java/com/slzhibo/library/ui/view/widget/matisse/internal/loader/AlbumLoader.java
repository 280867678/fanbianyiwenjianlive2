package com.slzhibo.library.ui.view.widget.matisse.internal.loader;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.os.Build.VERSION;
import android.provider.MediaStore.Files;
import android.provider.MediaStore.Images.Media;
import android.provider.MediaStore.Video;
import androidx.loader.content.CursorLoader;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import com.slzhibo.library.utils.picker.MimeType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class AlbumLoader extends CursorLoader {
    private static final String BUCKET_ORDER_BY = "datetaken DESC";
    private static final String[] COLUMNS = new String[]{TransferTable.COLUMN_ID, "bucket_id", COLUMN_BUCKET_DISPLAY_NAME, "mime_type", COLUMN_URI, "count"};
    private static final String COLUMN_BUCKET_DISPLAY_NAME = "bucket_display_name";
    private static final String COLUMN_BUCKET_ID = "bucket_id";
    public static final String COLUMN_COUNT = "count";
    public static final String COLUMN_URI = "uri";
    private static final String[] PROJECTION;
    private static final String[] PROJECTION_29;
    private static final Uri QUERY_URI = Files.getContentUri("external");
    private static final String SELECTION = "(media_type=? OR media_type=?) AND _size>0) GROUP BY (bucket_id";
    private static final String SELECTION_29 = "(media_type=? OR media_type=?) AND _size>0";
    private static final String[] SELECTION_ARGS = new String[]{String.valueOf(1), String.valueOf(3)};
    private static final String SELECTION_FOR_SINGLE_MEDIA_GIF_TYPE = "media_type=? AND _size>0 AND mime_type=?) GROUP BY (bucket_id";
    private static final String SELECTION_FOR_SINGLE_MEDIA_GIF_TYPE_29 = "media_type=? AND _size>0 AND mime_type=?";
    private static final String SELECTION_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND _size>0) GROUP BY (bucket_id";
    private static final String SELECTION_FOR_SINGLE_MEDIA_TYPE_29 = "media_type=? AND _size>0";

    public void onContentChanged() {
    }

    static {
        String str = "mime_type";
        String str2 = COLUMN_BUCKET_DISPLAY_NAME;
        String str3 = "bucket_id";
        String str4 = TransferTable.COLUMN_ID;
        PROJECTION = new String[]{str4, str3, str2, str, "COUNT(*) AS count"};
        PROJECTION_29 = new String[]{str4, str3, str2, str};
    }

    private static String[] getSelectionArgsForSingleMediaType(int i) {
        return new String[]{String.valueOf(i)};
    }

    private static String[] getSelectionArgsForSingleMediaGifType(int i) {
        return new String[]{String.valueOf(i), "image/gif"};
    }

    private AlbumLoader(Context context, String str, String[] strArr) {
        super(context, QUERY_URI, beforeAndroidTen() ? PROJECTION : PROJECTION_29, str, strArr, BUCKET_ORDER_BY);
    }

    public static CursorLoader newInstance(Context context) {
        String[] selectionArgsForSingleMediaType;
        boolean onlyShowImages = SelectionSpec.getInstance().onlyShowImages();
        String str = SELECTION_FOR_SINGLE_MEDIA_TYPE;
        String str2 = SELECTION_FOR_SINGLE_MEDIA_TYPE_29;
        if (onlyShowImages) {
            if (!beforeAndroidTen()) {
                str = str2;
            }
            selectionArgsForSingleMediaType = getSelectionArgsForSingleMediaType(1);
        } else if (SelectionSpec.getInstance().onlyShowVideos()) {
            if (!beforeAndroidTen()) {
                str = str2;
            }
            selectionArgsForSingleMediaType = getSelectionArgsForSingleMediaType(3);
        } else {
            str = beforeAndroidTen() ? SELECTION : SELECTION_29;
            selectionArgsForSingleMediaType = SELECTION_ARGS;
        }
        return new AlbumLoader(context, str, selectionArgsForSingleMediaType);
    }

    public Cursor loadInBackground() {
        Cursor loadInBackground = super.loadInBackground();
        MatrixCursor matrixCursor = new MatrixCursor(COLUMNS);
        boolean beforeAndroidTen = beforeAndroidTen();
        String str = "mime_type";
        String str2 = COLUMN_BUCKET_DISPLAY_NAME;
        String str3 = TransferTable.COLUMN_ID;
        String str4 = "All";
        String str5 = "bucket_id";
        int i;
        if (beforeAndroidTen) {
            int i2;
            Uri uri;
            String str6;
            MatrixCursor matrixCursor2 = new MatrixCursor(COLUMNS);
            if (loadInBackground != null) {
                i2 = 0;
                while (loadInBackground.moveToNext()) {
                    long j = loadInBackground.getLong(loadInBackground.getColumnIndex(str3));
                    long j2 = loadInBackground.getLong(loadInBackground.getColumnIndex(str5));
                    String string = loadInBackground.getString(loadInBackground.getColumnIndex(str2));
                    String string2 = loadInBackground.getString(loadInBackground.getColumnIndex(str));
                    Uri uri2 = getUri(loadInBackground);
                    matrixCursor2.addRow(new String[]{Long.toString(j), Long.toString(j2), string, string2, uri2.toString(), String.valueOf(loadInBackground.getInt(loadInBackground.getColumnIndex("count")))});
                    i2 += i;
                }
                uri = loadInBackground.moveToFirst() ? getUri(loadInBackground) : null;
            } else {
                uri = null;
                i2 = 0;
            }
            String[] strArr = new String[6];
            str2 = Album.ALBUM_ID_ALL;
            strArr[0] = str2;
            strArr[1] = str2;
            strArr[2] = str4;
            strArr[3] = null;
            if (uri == null) {
                str6 = null;
            } else {
                str6 = uri.toString();
            }
            strArr[4] = str6;
            strArr[5] = String.valueOf(i2);
            matrixCursor.addRow(strArr);
            return new MergeCursor(new Cursor[]{matrixCursor, matrixCursor2});
        }
        Uri uri3;
        Map hashMap = new HashMap();
        if (loadInBackground != null) {
            while (loadInBackground.moveToNext()) {
                Object valueOf;
                long j3 = loadInBackground.getLong(loadInBackground.getColumnIndex(str5));
                Long l = (Long) hashMap.get(Long.valueOf(j3));
                if (l == null) {
                    valueOf = Long.valueOf(1);
                } else {
                    valueOf = Long.valueOf(l.longValue() + 1);
                }
                hashMap.put(Long.valueOf(j3), valueOf);
            }
        }
        MatrixCursor matrixCursor3 = new MatrixCursor(COLUMNS);
        if (loadInBackground == null || !loadInBackground.moveToFirst()) {
            i = 0;
            uri3 = null;
        } else {
            uri3 = getUri(loadInBackground);
            Set hashSet = new HashSet();
            i = 0;
            while (true) {
                j = loadInBackground.getLong(loadInBackground.getColumnIndex(str5));
                if (!hashSet.contains(Long.valueOf(j))) {
                    j2 = loadInBackground.getLong(loadInBackground.getColumnIndex(str3));
                    String string3 = loadInBackground.getString(loadInBackground.getColumnIndex(str2));
                    String string4 = loadInBackground.getString(loadInBackground.getColumnIndex(str));
                    Uri uri4 = getUri(loadInBackground);
                    matrixCursor3.addRow(new String[]{Long.toString(j2), Long.toString(j), string3, string4, uri4.toString(), String.valueOf(((Long) hashMap.get(Long.valueOf(j))).longValue())});
                    hashSet.add(Long.valueOf(j));
                    i = (int) (((long) i) + r23);
                }
                if (!loadInBackground.moveToNext()) {
                    break;
                }
            }
        }
        r0 = new String[6];
        String str7 = Album.ALBUM_ID_ALL;
        r0[0] = str7;
        r0[1] = str7;
        r0[2] = str4;
        str4 = null;
        r0[3] = null;
        if (uri3 != null) {
            str4 = uri3.toString();
        }
        r0[4] = str4;
        r0[5] = String.valueOf(i);
        matrixCursor.addRow(r0);
        return new MergeCursor(new Cursor[]{matrixCursor, matrixCursor3});
    }

    private static Uri getUri(Cursor cursor) {
        long j = cursor.getLong(cursor.getColumnIndex(TransferTable.COLUMN_ID));
        cursor = cursor.getString(cursor.getColumnIndex("mime_type"));
        if (MimeType.isImage(cursor)) {
            cursor = Media.EXTERNAL_CONTENT_URI;
        } else if (MimeType.isVideo(cursor) != null) {
            cursor = Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            cursor = Files.getContentUri("external");
        }
        return ContentUris.withAppendedId(cursor, j);
    }

    private static boolean beforeAndroidTen() {
        return VERSION.SDK_INT < 29;
    }
}
