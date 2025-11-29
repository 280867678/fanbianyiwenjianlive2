package com.gen.mh.webapp_extensions.matisse.internal.loader;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore.Files;
import androidx.loader.content.CursorLoader;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.gen.mh.webapp_extensions.matisse.internal.entity.Album;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.luck.picture.lib.config.PictureConfig;

public class AlbumLoader extends CursorLoader {
    private static final String BUCKET_ORDER_BY = "datetaken DESC";
    private static final String[] COLUMNS;
    public static final String COLUMN_COUNT = "count";
    private static final String[] PROJECTION;
    private static final Uri QUERY_URI = Files.getContentUri("external");
    private static final String SELECTION = "(media_type=? OR media_type=?) AND _size>0) GROUP BY (bucket_id";
    private static final String[] SELECTION_ARGS = new String[]{String.valueOf(1), String.valueOf(3)};
    private static final String SELECTION_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND _size>0) GROUP BY (bucket_id";

    public void onContentChanged() {
    }

    static {
        String str = "_data";
        String str2 = "bucket_display_name";
        String str3 = PictureConfig.EXTRA_BUCKET_ID;
        String str4 = TransferTable.COLUMN_ID;
        COLUMNS = new String[]{str4, str3, str2, str, "count"};
        PROJECTION = new String[]{str4, str3, str2, str, "COUNT(*) AS count"};
    }

    private static String[] getSelectionArgsForSingleMediaType(int i) {
        return new String[]{String.valueOf(i)};
    }

    private AlbumLoader(Context context, String str, String[] strArr) {
        super(context, QUERY_URI, PROJECTION, str, strArr, BUCKET_ORDER_BY);
    }

    public static CursorLoader newInstance(Context context) {
        String[] selectionArgsForSingleMediaType;
        boolean onlyShowImages = SelectionSpec.getInstance().onlyShowImages();
        String str = SELECTION_FOR_SINGLE_MEDIA_TYPE;
        if (onlyShowImages) {
            selectionArgsForSingleMediaType = getSelectionArgsForSingleMediaType(1);
        } else if (SelectionSpec.getInstance().onlyShowVideos()) {
            selectionArgsForSingleMediaType = getSelectionArgsForSingleMediaType(3);
        } else {
            selectionArgsForSingleMediaType = SELECTION_ARGS;
            str = SELECTION;
        }
        return new AlbumLoader(context, str, selectionArgsForSingleMediaType);
    }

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
        r5 = new String[5];
        String str2 = Album.ALBUM_ID_ALL;
        r5[0] = str2;
        r5[1] = str2;
        r5[2] = "All";
        r5[3] = str;
        r5[4] = String.valueOf(i);
        matrixCursor.addRow(r5);
        return new MergeCursor(new Cursor[]{matrixCursor, loadInBackground});
    }
}
