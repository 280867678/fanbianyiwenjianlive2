package com.zhihu.matisse.internal.model;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.app.LoaderManager;
import android.support.p019v4.content.Loader;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.loader.AlbumMediaLoader;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public class AlbumMediaCollection implements LoaderManager.LoaderCallbacks<Cursor> {

    /* renamed from: a */
    private static final int f55303a = 2;

    /* renamed from: b */
    private static final String f55304b = "args_album";

    /* renamed from: c */
    private static final String f55305c = "args_enable_capture";

    /* renamed from: d */
    private WeakReference<Context> f55306d;

    /* renamed from: e */
    private LoaderManager f55307e;

    /* renamed from: f */
    private AbstractC17406a f55308f;

    /* renamed from: com.zhihu.matisse.internal.model.AlbumMediaCollection$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17406a {
        /* renamed from: a */
        void mo18366a();

        /* renamed from: a */
        void mo18365a(Cursor cursor);
    }

    @Override // android.support.p019v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        Album album;
        Context context = this.f55306d.get();
        if (context == null || (album = (Album) bundle.getParcelable(f55304b)) == null) {
            return null;
        }
        boolean z = false;
        if (album.m18433e() && bundle.getBoolean(f55305c, false)) {
            z = true;
        }
        return AlbumMediaLoader.m18408a(context, album, z);
    }

    /* renamed from: a */
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        if (this.f55306d.get() != null) {
            this.f55308f.mo18365a(cursor);
        }
    }

    @Override // android.support.p019v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        if (this.f55306d.get() != null) {
            this.f55308f.mo18366a();
        }
    }

    /* renamed from: a */
    public void m18397a(@AbstractC0208af FragmentActivity fragmentActivity, @AbstractC0208af AbstractC17406a aVar) {
        this.f55306d = new WeakReference<>(fragmentActivity);
        this.f55307e = fragmentActivity.getSupportLoaderManager();
        this.f55308f = aVar;
    }

    /* renamed from: a */
    public void m18398a() {
        this.f55307e.destroyLoader(2);
        this.f55308f = null;
    }

    /* renamed from: a */
    public void m18395a(@AbstractC0209ag Album album) {
        m18394a(album, false);
    }

    /* renamed from: a */
    public void m18394a(@AbstractC0209ag Album album, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(f55304b, album);
        bundle.putBoolean(f55305c, z);
        this.f55307e.initLoader(2, bundle, this);
    }
}
