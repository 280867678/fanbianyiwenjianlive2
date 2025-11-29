package com.cgfay.scan.scanner;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.loader.content.CursorLoader;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.cgfay.scan.engine.MediaScanParam;
import com.luck.picture.lib.config.PictureConfig;

/* loaded from: classes7.dex */
public class AlbumCursorLoader extends CursorLoader {
    private static final String BUCKET_ORDER_BY = "datetaken DESC";
    public static final String COLUMN_COUNT = "count";
    private static final String SELECTION_ALL = "(media_type=? OR media_type=?) AND _size>0) GROUP BY (bucket_id";
    private static final String SELECTION_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND _size>0) GROUP BY (bucket_id";
    private static final Uri QUERY_URI = MediaStore.Files.getContentUri("external");
    private static final String[] COLUMNS = {TransferTable.COLUMN_ID, PictureConfig.EXTRA_BUCKET_ID, "bucket_display_name", "_data", "count"};
    private static final String[] PROJECTION = {TransferTable.COLUMN_ID, PictureConfig.EXTRA_BUCKET_ID, "bucket_display_name", "_data", "COUNT(*) AS count"};
    private static final String[] SELECTION_ALL_ARGS = {String.valueOf(1), String.valueOf(3)};

    private static String[] getSelectionArgsForSingleMediaType(int i) {
        return new String[]{String.valueOf(i)};
    }

    private AlbumCursorLoader(Context context, String str, String[] strArr) {
        super(context, QUERY_URI, PROJECTION, str, strArr, BUCKET_ORDER_BY);
    }

    public static CursorLoader newInstance(Context context) {
        String[] strArr;
        boolean showImageOnly = MediaScanParam.getInstance().showImageOnly();
        String str = SELECTION_FOR_SINGLE_MEDIA_TYPE;
        if (showImageOnly) {
            strArr = getSelectionArgsForSingleMediaType(1);
        } else if (MediaScanParam.getInstance().showVideoOnly()) {
            strArr = getSelectionArgsForSingleMediaType(3);
        } else {
            strArr = SELECTION_ALL_ARGS;
            str = SELECTION_ALL;
        }
        return new AlbumCursorLoader(context, str, strArr);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.loader.content.CursorLoader, androidx.loader.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        Cursor loadInBackground = super.loadInBackground();
        MatrixCursor matrixCursor = new MatrixCursor(COLUMNS);
        String str = "";
        int i = 0;
        if (loadInBackground != null) {
            while (loadInBackground.moveToNext()) {
                i += loadInBackground.getInt(loadInBackground.getColumnIndex("count"));
            }
            if (loadInBackground.moveToFirst()) {
                str = loadInBackground.getString(loadInBackground.getColumnIndex("_data"));
            }
        }
        matrixCursor.addRow(new String[]{"-1", "-1", "All", str, String.valueOf(i)});
        return new MergeCursor(new Cursor[]{matrixCursor, loadInBackground});
    }
}
