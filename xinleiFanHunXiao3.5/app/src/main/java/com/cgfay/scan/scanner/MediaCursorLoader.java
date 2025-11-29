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
import com.cgfay.scan.model.AlbumItem;
import com.cgfay.scan.utils.MediaStoreUtils;

/* loaded from: classes7.dex */
public class MediaCursorLoader extends CursorLoader {
    private static final String ORDER_BY = "datetaken DESC";
    private static final String SELECTION_ALBUM = "(media_type=? OR media_type=?) AND  bucket_id=? AND _size>0";
    private static final String SELECTION_ALBUM_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND  bucket_id=? AND _size>0";
    private static final String SELECTION_ALL = "(media_type=? OR media_type=?) AND _size>0";
    private static final String SELECTION_ALL_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND _size>0";
    private final boolean mCaptureEnable;
    private static final Uri QUERY_URI = MediaStore.Files.getContentUri("external");
    private static final String[] PROJECTION = {TransferTable.COLUMN_ID, "_display_name", "mime_type", "_size", "duration"};
    private static final String[] SELECTION_ALL_ARGS = {String.valueOf(1), String.valueOf(3)};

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
        String[] strArr;
        boolean isAll = albumItem.isAll();
        String str = SELECTION_ALL_FOR_SINGLE_MEDIA_TYPE;
        str = SELECTION_ALBUM_FOR_SINGLE_MEDIA_TYPE;
        if (isAll) {
            if (MediaScanParam.getInstance().showImageOnly()) {
                strArr = getSelectionArgsForSingleMediaType(1);
            } else if (MediaScanParam.getInstance().showVideoOnly()) {
                strArr = getSelectionArgsForSingleMediaType(3);
            } else {
                strArr = SELECTION_ALL_ARGS;
                str = SELECTION_ALL;
            }
        } else if (MediaScanParam.getInstance().showImageOnly()) {
            strArr = getSelectionAlbumArgsForSingleMediaType(1, albumItem.getId());
        } else if (MediaScanParam.getInstance().showVideoOnly()) {
            strArr = getSelectionAlbumArgsForSingleMediaType(3, albumItem.getId());
        } else {
            strArr = getSelectionAlbumArgs(albumItem.getId());
            str = SELECTION_ALBUM;
        }
        return new MediaCursorLoader(context, str, strArr, z);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.loader.content.CursorLoader, androidx.loader.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        Cursor loadInBackground = super.loadInBackground();
        if (!this.mCaptureEnable || !MediaStoreUtils.hasCameraFeature(getContext())) {
            return loadInBackground;
        }
        MatrixCursor matrixCursor = new MatrixCursor(PROJECTION);
        matrixCursor.addRow(new Object[]{-1L, "Camera", "", 0, 0});
        return new MergeCursor(new Cursor[]{matrixCursor, loadInBackground});
    }
}
