package com.zhihu.matisse.internal.model;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.app.LoaderManager;
import android.support.p019v4.content.Loader;
import com.zhihu.matisse.internal.loader.AlbumLoader;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public class AlbumCollection implements LoaderManager.LoaderCallbacks<Cursor> {

    /* renamed from: a */
    private static final int f55297a = 1;

    /* renamed from: b */
    private static final String f55298b = "state_current_selection";

    /* renamed from: c */
    private WeakReference<Context> f55299c;

    /* renamed from: d */
    private LoaderManager f55300d;

    /* renamed from: e */
    private AbstractC17405a f55301e;

    /* renamed from: f */
    private int f55302f;

    /* renamed from: com.zhihu.matisse.internal.model.AlbumCollection$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17405a {
        /* renamed from: a */
        void mo18296a();

        /* renamed from: a */
        void mo18295a(Cursor cursor);
    }

    @Override // android.support.p019v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        Context context = this.f55299c.get();
        if (context == null) {
            return null;
        }
        return AlbumLoader.m18411a(context);
    }

    /* renamed from: a */
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        if (this.f55299c.get() != null) {
            this.f55301e.mo18295a(cursor);
        }
    }

    @Override // android.support.p019v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        if (this.f55299c.get() != null) {
            this.f55301e.mo18296a();
        }
    }

    /* renamed from: a */
    public void m18403a(FragmentActivity fragmentActivity, AbstractC17405a aVar) {
        this.f55299c = new WeakReference<>(fragmentActivity);
        this.f55300d = fragmentActivity.getSupportLoaderManager();
        this.f55301e = aVar;
    }

    /* renamed from: a */
    public void m18404a(Bundle bundle) {
        if (bundle != null) {
            this.f55302f = bundle.getInt(f55298b);
        }
    }

    /* renamed from: b */
    public void m18400b(Bundle bundle) {
        bundle.putInt(f55298b, this.f55302f);
    }

    /* renamed from: a */
    public void m18406a() {
        this.f55300d.destroyLoader(1);
        this.f55301e = null;
    }

    /* renamed from: b */
    public void m18401b() {
        this.f55300d.initLoader(1, null, this);
    }

    /* renamed from: c */
    public int m18399c() {
        return this.f55302f;
    }

    /* renamed from: a */
    public void m18405a(int i) {
        this.f55302f = i;
    }
}
