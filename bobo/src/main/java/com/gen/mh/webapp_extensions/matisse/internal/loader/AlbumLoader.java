package com.gen.mh.webapp_extensions.matisse.internal.loader;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.v4.content.CursorLoader;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.gen.mh.webapp_extensions.matisse.internal.entity.Album;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;

public class AlbumLoader extends CursorLoader {
    private static final String BUCKET_ORDER_BY = "datetaken DESC";
    private static final String[] COLUMNS = {TransferTable.COLUMN_ID, "bucket_id", "bucket_display_name", "_data", "count"};
    public static final String COLUMN_COUNT = "count";
    private static final String[] PROJECTION = {TransferTable.COLUMN_ID, "bucket_id", "bucket_display_name", "_data", "COUNT(*) AS count"};
    private static final Uri QUERY_URI = MediaStore.Files.getContentUri("external");
    private static final String SELECTION = "(media_type=? OR media_type=?) AND _size>0) GROUP BY (bucket_id";
    private static final String[] SELECTION_ARGS = {String.valueOf(1), String.valueOf(3)};
    private static final String SELECTION_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND _size>0) GROUP BY (bucket_id";

    @Override // android.support.v4.content.Loader
    public void onContentChanged() {
    }

    private static String[] getSelectionArgsForSingleMediaType(int i) {
        return new String[]{String.valueOf(i)};
    }

    private AlbumLoader(Context context, String str, String[] strArr) {
        super(context, QUERY_URI, PROJECTION, str, strArr, BUCKET_ORDER_BY);
    }

    public static CursorLoader newInstance(Context context) {
        String[] strArr;
        boolean onlyShowImages = SelectionSpec.getInstance().onlyShowImages();
        String str = SELECTION_FOR_SINGLE_MEDIA_TYPE;
        if (onlyShowImages) {
            strArr = getSelectionArgsForSingleMediaType(1);
        } else if (SelectionSpec.getInstance().onlyShowVideos()) {
            strArr = getSelectionArgsForSingleMediaType(3);
        } else {
            strArr = SELECTION_ARGS;
            str = SELECTION;
        }
        return new AlbumLoader(context, str, strArr);
    }

    @Override // android.support.v4.content.AsyncTaskLoader, android.support.v4.content.CursorLoader, android.support.v4.content.CursorLoader
    public Cursor loadInBackground() {
        int i;
        Cursor loadInBackground = super.loadInBackground();
        MatrixCursor matrixCursor = new MatrixCursor(COLUMNS);
        String str = "";
        if (loadInBackground != null) {
            i = 0;
            while (loadInBackground.moveToNext()) {
                i += loadInBackground.getInt(loadInBackground.getColumnIndex("count"));
            }
            if (loadInBackground.moveToFirst()) {
                str = loadInBackground.getString(loadInBackground.getColumnIndex("_data"));
            }
        } else {
            i = 0;
        }
        matrixCursor.addRow(new String[]{Album.ALBUM_ID_ALL, Album.ALBUM_ID_ALL, "All", str, String.valueOf(i)});
        return new MergeCursor(new Cursor[]{matrixCursor, loadInBackground});
    }
}
