package com.slzhibo.library.p018ui.view.widget.matisse.internal.model;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p001v4.app.FragmentActivity;
import android.support.p001v4.app.LoaderManager;
import android.support.p001v4.content.Loader;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.loader.AlbumMediaLoader;
import java.lang.ref.WeakReference;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumMediaCollection */
/* loaded from: classes2.dex */
public class AlbumMediaCollection implements LoaderManager.LoaderCallbacks<Cursor> {

    /* renamed from: a */
    public WeakReference<Context> f8898a;

    /* renamed from: b */
    public LoaderManager f8899b;

    /* renamed from: c */
    public AbstractC2921a f8900c;

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumMediaCollection$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2921a {
        /* renamed from: S */
        void mo13760S();

        /* renamed from: a */
        void mo13759a(Cursor cursor);
    }

    /* renamed from: a */
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        if (this.f8898a.get() != null) {
            this.f8900c.mo13759a(cursor);
        }
    }

    @Override // android.support.p001v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        Album album;
        Context context = this.f8898a.get();
        if (context == null || (album = (Album) bundle.getParcelable("args_album")) == null) {
            return null;
        }
        boolean z = false;
        if (album.m13799r() && bundle.getBoolean("args_enable_capture", false)) {
            z = true;
        }
        return AlbumMediaLoader.m13785a(context, album, z);
    }

    @Override // android.support.p001v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        if (this.f8898a.get() != null) {
            this.f8900c.mo13760S();
        }
    }

    /* renamed from: a */
    public void m13774a(@NonNull FragmentActivity fragmentActivity, @NonNull AbstractC2921a aVar) {
        this.f8898a = new WeakReference<>(fragmentActivity);
        this.f8899b = fragmentActivity.getSupportLoaderManager();
        this.f8900c = aVar;
    }

    /* renamed from: a */
    public void m13775a() {
        LoaderManager loaderManager = this.f8899b;
        if (loaderManager != null) {
            loaderManager.destroyLoader(2);
        }
        this.f8900c = null;
    }

    /* renamed from: a */
    public void m13772a(@Nullable Album album) {
        m13771a(album, false);
    }

    /* renamed from: a */
    public void m13771a(@Nullable Album album, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("args_album", album);
        bundle.putBoolean("args_enable_capture", z);
        this.f8899b.initLoader(2, bundle, this);
    }
}
