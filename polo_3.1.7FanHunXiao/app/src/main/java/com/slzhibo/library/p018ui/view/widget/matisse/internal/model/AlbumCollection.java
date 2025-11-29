package com.slzhibo.library.p018ui.view.widget.matisse.internal.model;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.support.p001v4.app.FragmentActivity;
import android.support.p001v4.app.LoaderManager;
import android.support.p001v4.content.Loader;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.loader.AlbumLoader;
import java.lang.ref.WeakReference;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumCollection */
/* loaded from: classes2.dex */
public class AlbumCollection implements LoaderManager.LoaderCallbacks<Cursor> {

    /* renamed from: a */
    public WeakReference<Context> f8893a;

    /* renamed from: b */
    public LoaderManager f8894b;

    /* renamed from: c */
    public AbstractC2920a f8895c;

    /* renamed from: d */
    public int f8896d;

    /* renamed from: e */
    public boolean f8897e;

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumCollection$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2920a {
        /* renamed from: b */
        void mo13714b(Cursor cursor);

        /* renamed from: n */
        void mo13712n();
    }

    /* renamed from: a */
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        if (this.f8893a.get() != null && !this.f8897e) {
            this.f8897e = true;
            this.f8895c.mo13714b(cursor);
        }
    }

    /* renamed from: b */
    public void m13777b(Bundle bundle) {
        bundle.putInt("state_current_selection", this.f8896d);
    }

    /* renamed from: c */
    public void m13776c() {
        LoaderManager loaderManager = this.f8894b;
        if (loaderManager != null) {
            loaderManager.destroyLoader(1);
        }
        this.f8895c = null;
    }

    @Override // android.support.p001v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        Context context = this.f8893a.get();
        if (context == null) {
            return null;
        }
        this.f8897e = false;
        return AlbumLoader.m13789a(context);
    }

    @Override // android.support.p001v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        if (this.f8893a.get() != null) {
            this.f8895c.mo13712n();
        }
    }

    /* renamed from: b */
    public void m13778b() {
        this.f8894b.initLoader(1, null, this);
    }

    /* renamed from: a */
    public void m13780a(FragmentActivity fragmentActivity, AbstractC2920a aVar) {
        this.f8893a = new WeakReference<>(fragmentActivity);
        this.f8894b = fragmentActivity.getSupportLoaderManager();
        this.f8895c = aVar;
    }

    /* renamed from: a */
    public void m13781a(Bundle bundle) {
        if (bundle != null) {
            this.f8896d = bundle.getInt("state_current_selection");
        }
    }

    /* renamed from: a */
    public int m13783a() {
        return this.f8896d;
    }

    /* renamed from: a */
    public void m13782a(int i) {
        this.f8896d = i;
    }
}
