package com.cgfay.scan.scanner;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.cgfay.scan.model.AlbumItem;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class MediaScanner implements LoaderManager.LoaderCallbacks<Cursor> {
    private static final String ALBUM_ARGS = "album_args";
    private static final String CAPTURE_ENABLE_ARGS = "capture_enable_args";
    private static final int LOADER_ID = 2;
    private MediaScanCallbacks mCallbacks;
    private LoaderManager mLoaderManager;
    private WeakReference<Context> mWeakContext;

    /* loaded from: classes7.dex */
    public interface MediaScanCallbacks {
        void onMediaScanFinish(Cursor cursor);

        void onMediaScanReset();
    }

    public MediaScanner(FragmentActivity fragmentActivity, MediaScanCallbacks mediaScanCallbacks) {
        this.mWeakContext = new WeakReference<>(fragmentActivity);
        this.mLoaderManager = fragmentActivity.getSupportLoaderManager();
        this.mCallbacks = mediaScanCallbacks;
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    @NonNull
    public Loader<Cursor> onCreateLoader(int i, @Nullable Bundle bundle) {
        AlbumItem albumItem;
        Context context = this.mWeakContext.get();
        if (context == null || (albumItem = (AlbumItem) bundle.getParcelable(ALBUM_ARGS)) == null) {
            return null;
        }
        return MediaCursorLoader.newInstance(context, albumItem, bundle.getBoolean(CAPTURE_ENABLE_ARGS, false));
    }

    public void onLoadFinished(@NonNull Loader<Cursor> loader, Cursor cursor) {
        MediaScanCallbacks mediaScanCallbacks;
        if (this.mWeakContext.get() != null && (mediaScanCallbacks = this.mCallbacks) != null) {
            mediaScanCallbacks.onMediaScanFinish(cursor);
        }
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(@NonNull Loader<Cursor> loader) {
        MediaScanCallbacks mediaScanCallbacks = this.mCallbacks;
        if (mediaScanCallbacks != null) {
            mediaScanCallbacks.onMediaScanReset();
        }
    }

    public void destroy() {
        LoaderManager loaderManager = this.mLoaderManager;
        if (loaderManager != null) {
            loaderManager.destroyLoader(2);
        }
        this.mCallbacks = null;
    }

    public void scanAlbum(@Nullable AlbumItem albumItem) {
        scanAlbum(albumItem, false);
    }

    public void scanAlbum(@Nullable AlbumItem albumItem, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ALBUM_ARGS, albumItem);
        bundle.putBoolean(CAPTURE_ENABLE_ARGS, z);
        this.mLoaderManager.initLoader(2, bundle, this);
    }

    public void reScanAlbum(@Nullable AlbumItem albumItem, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ALBUM_ARGS, albumItem);
        bundle.putBoolean(CAPTURE_ENABLE_ARGS, z);
        this.mLoaderManager.restartLoader(2, bundle, this);
    }
}
