package com.umeng.socialize.shareboard.widgets;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.umeng.socialize.shareboard.widgets.c */
/* loaded from: classes5.dex */
public abstract class AbstractC16473c {

    /* renamed from: a */
    public static final int f51686a = -1;

    /* renamed from: b */
    public static final int f51687b = -2;

    /* renamed from: c */
    private final DataSetObservable f51688c = new DataSetObservable();

    /* renamed from: d */
    private DataSetObserver f51689d;

    /* renamed from: a */
    public abstract int mo22677a();

    /* renamed from: a */
    public int m22666a(Object obj) {
        return -1;
    }

    /* renamed from: a */
    public CharSequence m22676a(int i) {
        return null;
    }

    /* renamed from: a */
    public void m22674a(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Deprecated
    /* renamed from: a */
    public void m22673a(View view) {
    }

    /* renamed from: a */
    public abstract boolean mo22670a(View view, Object obj);

    /* renamed from: b */
    public float m22664b(int i) {
        return 1.0f;
    }

    /* renamed from: b */
    public Parcelable m22665b() {
        return null;
    }

    @Deprecated
    /* renamed from: b */
    public void m22662b(View view) {
    }

    @Deprecated
    /* renamed from: b */
    public void m22661b(View view, int i, Object obj) {
    }

    /* renamed from: a */
    public void m22669a(ViewGroup viewGroup) {
        m22673a((View) viewGroup);
    }

    /* renamed from: a */
    public Object mo22668a(ViewGroup viewGroup, int i) {
        return m22672a((View) viewGroup, i);
    }

    /* renamed from: a */
    public void mo22667a(ViewGroup viewGroup, int i, Object obj) {
        m22671a((View) viewGroup, i, obj);
    }

    /* renamed from: b */
    public void m22659b(ViewGroup viewGroup, int i, Object obj) {
        m22661b((View) viewGroup, i, obj);
    }

    /* renamed from: b */
    public void m22660b(ViewGroup viewGroup) {
        m22662b((View) viewGroup);
    }

    @Deprecated
    /* renamed from: a */
    public Object m22672a(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    /* renamed from: a */
    public void m22671a(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* renamed from: c */
    public void m22658c() {
        synchronized (this) {
            if (this.f51689d != null) {
                this.f51689d.onChanged();
            }
        }
        this.f51688c.notifyChanged();
    }

    /* renamed from: a */
    public void m22675a(DataSetObserver dataSetObserver) {
        this.f51688c.registerObserver(dataSetObserver);
    }

    /* renamed from: b */
    public void m22663b(DataSetObserver dataSetObserver) {
        this.f51688c.unregisterObserver(dataSetObserver);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m22657c(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f51689d = dataSetObserver;
        }
    }
}
