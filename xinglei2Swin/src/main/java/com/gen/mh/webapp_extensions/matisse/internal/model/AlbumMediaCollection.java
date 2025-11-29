package com.gen.mh.webapp_extensions.matisse.internal.model;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.app.LoaderManager.LoaderCallbacks;
import androidx.loader.content.Loader;
import com.gen.mh.webapp_extensions.matisse.internal.entity.Album;
import com.gen.mh.webapp_extensions.matisse.internal.loader.AlbumMediaLoader;
import java.lang.ref.WeakReference;

public class AlbumMediaCollection implements LoaderCallbacks<Cursor> {
    private static final String ARGS_ALBUM = "args_album";
    private static final String ARGS_ENABLE_CAPTURE = "args_enable_capture";
    private static final int LOADER_ID = 2;
    private AlbumMediaCollection$AlbumMediaCallbacks mCallbacks;
    private WeakReference<Context> mContext;
    private LoaderManager mLoaderManager;

    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        Context context = (Context) this.mContext.get();
        if (context == null) {
            return null;
        }
        Album album = (Album) bundle.getParcelable(ARGS_ALBUM);
        if (album == null) {
            return null;
        }
        boolean z = false;
        if (album.isAll() && bundle.getBoolean(ARGS_ENABLE_CAPTURE, false) != null) {
            z = true;
        }
        return AlbumMediaLoader.newInstance(context, album, z);
    }

    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        if (((Context) this.mContext.get()) != null) {
            this.mCallbacks.onAlbumMediaLoad(cursor);
        }
    }

    public void onLoaderReset(Loader<Cursor> loader) {
        if (((Context) this.mContext.get()) != null) {
            this.mCallbacks.onAlbumMediaReset();
        }
    }

    public void onCreate(@NonNull FragmentActivity fragmentActivity, @NonNull AlbumMediaCollection$AlbumMediaCallbacks albumMediaCollection$AlbumMediaCallbacks) {
        this.mContext = new WeakReference(fragmentActivity);
        this.mLoaderManager = fragmentActivity.getSupportLoaderManager();
        this.mCallbacks = albumMediaCollection$AlbumMediaCallbacks;
    }

    public void onDestroy() {
        LoaderManager loaderManager = this.mLoaderManager;
        if (loaderManager != null) {
            loaderManager.destroyLoader(2);
        }
        this.mCallbacks = null;
    }

    public void load(@Nullable Album album) {
        load(album, false);
    }

    public void load(@Nullable Album album, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ARGS_ALBUM, album);
        bundle.putBoolean(ARGS_ENABLE_CAPTURE, z);
        this.mLoaderManager.initLoader(true, bundle, this);
    }
}
