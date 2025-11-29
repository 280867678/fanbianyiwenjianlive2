package com.gen.p060mh.webapp_extensions.matisse.internal.loader;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.p002v4.content.CursorLoader;
import com.gen.p060mh.webapp_extensions.matisse.internal.entity.Album;
import com.gen.p060mh.webapp_extensions.matisse.internal.entity.Item;
import com.gen.p060mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p060mh.webapp_extensions.matisse.internal.utils.MediaStoreCompat;
import com.j256.ormlite.field.FieldType;

/* renamed from: com.gen.mh.webapp_extensions.matisse.internal.loader.AlbumMediaLoader */
public class AlbumMediaLoader extends CursorLoader {
    private static final String ORDER_BY = "datetaken DESC";
    private static final String[] PROJECTION = {FieldType.FOREIGN_ID_FIELD_SUFFIX, "_display_name", "mime_type", "_size", "duration"};
    private static final Uri QUERY_URI = MediaStore.Files.getContentUri("external");
    private static final String SELECTION_ALBUM = "(media_type=? OR media_type=?) AND  bucket_id=? AND _size>0";
    private static final String SELECTION_ALBUM_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND  bucket_id=? AND _size>0";
    private static final String SELECTION_ALL = "(media_type=? OR media_type=?) AND _size>0";
    private static final String[] SELECTION_ALL_ARGS = {String.valueOf(1), String.valueOf(3)};
    private static final String SELECTION_ALL_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND _size>0";
    private final boolean mEnableCapture;

    @Override // android.support.p002v4.content.Loader
    public void onContentChanged() {
    }

    private static String[] getSelectionArgsForSingleMediaType(int i) {
        return new String[]{String.valueOf(i)};
    }

    private static String[] getSelectionAlbumArgs(String str) {
        return new String[]{String.valueOf(1), String.valueOf(3), str};
    }

    private static String[] getSelectionAlbumArgsForSingleMediaType(int i, String str) {
        return new String[]{String.valueOf(i), str};
    }

    private AlbumMediaLoader(Context context, String str, String[] strArr, boolean z) {
        super(context, QUERY_URI, PROJECTION, str, strArr, ORDER_BY);
        this.mEnableCapture = z;
    }

    public static CursorLoader newInstance(Context context, Album album, boolean z) {
        String[] strArr;
        String str;
        if (album.isAll()) {
            boolean onlyShowImages = SelectionSpec.getInstance().onlyShowImages();
            str = SELECTION_ALL_FOR_SINGLE_MEDIA_TYPE;
            if (onlyShowImages) {
                strArr = getSelectionArgsForSingleMediaType(1);
            } else if (SelectionSpec.getInstance().onlyShowVideos()) {
                strArr = getSelectionArgsForSingleMediaType(3);
            } else {
                strArr = SELECTION_ALL_ARGS;
                str = SELECTION_ALL;
            }
        } else {
            boolean onlyShowImages2 = SelectionSpec.getInstance().onlyShowImages();
            str = SELECTION_ALBUM_FOR_SINGLE_MEDIA_TYPE;
            if (onlyShowImages2) {
                strArr = getSelectionAlbumArgsForSingleMediaType(1, album.getId());
            } else if (SelectionSpec.getInstance().onlyShowVideos()) {
                strArr = getSelectionAlbumArgsForSingleMediaType(3, album.getId());
            } else {
                strArr = getSelectionAlbumArgs(album.getId());
                str = SELECTION_ALBUM;
            }
            z = false;
        }
        return new AlbumMediaLoader(context, str, strArr, z);
    }

    @Override // android.support.p002v4.content.AsyncTaskLoader, android.support.p002v4.content.CursorLoader, android.support.p002v4.content.CursorLoader
    public Cursor loadInBackground() {
        Cursor loadInBackground = super.loadInBackground();
        if (!this.mEnableCapture || !MediaStoreCompat.hasCameraFeature(getContext())) {
            return loadInBackground;
        }
        MatrixCursor matrixCursor = new MatrixCursor(PROJECTION);
        matrixCursor.addRow(new Object[]{-1L, Item.ITEM_DISPLAY_NAME_CAPTURE, "", 0, 0});
        return new MergeCursor(new Cursor[]{matrixCursor, loadInBackground});
    }
}
