package com;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: ۖۖۢۖۖۢۢۖۢۢۖۢۢۖۖۖۢۢۖۖۢۢۢۢۖۢۖۢۖۖ */
/* renamed from: com.q */
/* loaded from: classes6.dex */
public abstract class AbstractC11367q {

    /* renamed from: a */
    public final DataSetObservable f38925a = new DataSetObservable();

    /* renamed from: a */
    public Object m33736a(ViewGroup viewGroup, int i) {
        return m33725g();
    }

    @Deprecated
    /* renamed from: a */
    public void m33740a() {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    /* renamed from: a */
    public void m33739a(DataSetObserver dataSetObserver) {
        this.f38925a.registerObserver(dataSetObserver);
    }

    /* renamed from: a */
    public void m33737a(ViewGroup viewGroup) {
        m33734b();
    }

    /* renamed from: a */
    public void m33735a(ViewGroup viewGroup, int i, Object obj) {
        m33740a();
    }

    /* renamed from: a */
    public abstract boolean m33738a(View view, Object obj);

    @Deprecated
    /* renamed from: b */
    public void m33734b() {
    }

    /* renamed from: b */
    public void m33733b(DataSetObserver dataSetObserver) {
        synchronized (this) {
        }
    }

    /* renamed from: b */
    public void m33732b(ViewGroup viewGroup) {
        m33721k();
    }

    /* renamed from: b */
    public void m33731b(ViewGroup viewGroup, int i, Object obj) {
        m33722j();
    }

    /* renamed from: c */
    public abstract int m33730c();

    /* renamed from: c */
    public void m33729c(DataSetObserver dataSetObserver) {
        this.f38925a.unregisterObserver(dataSetObserver);
    }

    /* renamed from: d */
    public int m33728d() {
        return -1;
    }

    /* renamed from: e */
    public CharSequence m33727e() {
        return null;
    }

    /* renamed from: f */
    public float m33726f() {
        return 1.0f;
    }

    @Deprecated
    /* renamed from: g */
    public Object m33725g() {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    /* renamed from: h */
    public void m33724h() {
    }

    /* renamed from: i */
    public Parcelable m33723i() {
        return null;
    }

    @Deprecated
    /* renamed from: j */
    public void m33722j() {
    }

    @Deprecated
    /* renamed from: k */
    public void m33721k() {
    }
}
