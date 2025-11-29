package com.cgfay.scan.scanner;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore.Files;
import androidx.loader.content.CursorLoader;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.cgfay.scan.engine.MediaScanParam;
import com.cgfay.scan.model.AlbumItem;
import com.cgfay.scan.utils.MediaStoreUtils;

public class MediaCursorLoader extends CursorLoader {
    private static final String ORDER_BY = "datetaken DESC";
    private static final String[] PROJECTION = new String[]{TransferTable.COLUMN_ID, "_display_name", "mime_type", "_size", "duration"};
    private static final Uri QUERY_URI = Files.getContentUri("external");
    private static final String SELECTION_ALBUM = "(media_type=? OR media_type=?) AND  bucket_id=? AND _size>0";
    private static final String SELECTION_ALBUM_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND  bucket_id=? AND _size>0";
    private static final String SELECTION_ALL = "(media_type=? OR media_type=?) AND _size>0";
    private static final String[] SELECTION_ALL_ARGS = new String[]{String.valueOf(1), String.valueOf(3)};
    private static final String SELECTION_ALL_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND _size>0";
    private final boolean mCaptureEnable;

    private static String[] getSelectionArgsForSingleMediaType(int i) {
        return new String[]{String.valueOf(i)};
    }

    private static String[] getSelectionAlbumArgs(String str) {
        return new String[]{String.valueOf(1), String.valueOf(3), str};
    }

    private static String[] getSelectionAlbumArgsForSingleMediaType(int i, String str) {
        return new String[]{String.valueOf(i), str};
    }

    private MediaCursorLoader(Context context, String str, String[] strArr, boolean z) {
        super(context, QUERY_URI, PROJECTION, str, strArr, ORDER_BY);
        this.mCaptureEnable = z;
    }

    public static CursorLoader newInstance(Context context, AlbumItem albumItem, boolean z) {
        boolean isAll = albumItem.isAll();
        String str = SELECTION_ALL_FOR_SINGLE_MEDIA_TYPE;
        String str2 = SELECTION_ALBUM_FOR_SINGLE_MEDIA_TYPE;
        if (!isAll) {
            if (MediaScanParam.getInstance().showImageOnly()) {
                albumItem = getSelectionAlbumArgsForSingleMediaType(1, albumItem.getId());
            } else if (MediaScanParam.getInstance().showVideoOnly()) {
                albumItem = getSelectionAlbumArgsForSingleMediaType(3, albumItem.getId());
            } else {
                albumItem = getSelectionAlbumArgs(albumItem.getId());
                str = SELECTION_ALBUM;
            }
            str = str2;
        } else if (MediaScanParam.getInstance().showImageOnly() != null) {
            albumItem = getSelectionArgsForSingleMediaType(1);
        } else if (MediaScanParam.getInstance().showVideoOnly() != null) {
            albumItem = getSelectionArgsForSingleMediaType(3);
        } else {
            albumItem = SELECTION_ALL_ARGS;
            str = SELECTION_ALL;
        }
        return new MediaCursorLoader(context, str, albumItem, z);
    }

    public Cursor loadInBackground() {
        Cursor loadInBackground = super.loadInBackground();
        if (this.mCaptureEnable) {
            if (MediaStoreUtils.hasCameraFeature(getContext())) {
                new MatrixCursor(PROJECTION).addRow(new Object[]{Long.valueOf(-1), "Camera", "", Integer.valueOf(0), Integer.valueOf(0)});
                return new MergeCursor(new Cursor[]{r1, loadInBackground});
            }
        }
        return loadInBackground;
    }
}
