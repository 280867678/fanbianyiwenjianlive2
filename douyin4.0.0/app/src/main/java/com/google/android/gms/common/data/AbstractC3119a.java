package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Iterator;

/* renamed from: com.google.android.gms.common.data.a */
/* loaded from: classes.dex */
public abstract class AbstractC3119a<T> implements AbstractC3120b<T> {

    /* renamed from: a */
    protected final DataHolder f21329a;

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public AbstractC3119a(DataHolder dataHolder) {
        this.f21329a = dataHolder;
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b
    /* renamed from: a */
    public abstract T mo21797a(int i);

    @Override // com.google.android.gms.common.data.AbstractC3120b
    /* renamed from: a */
    public int mo21798a() {
        DataHolder dataHolder = this.f21329a;
        if (dataHolder == null) {
            return 0;
        }
        return dataHolder.m21844d();
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b
    @Deprecated
    /* renamed from: c */
    public final void mo21832c() {
        mo21829f();
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b
    @Deprecated
    /* renamed from: d */
    public boolean mo21831d() {
        DataHolder dataHolder = this.f21329a;
        return dataHolder == null || dataHolder.m21842e();
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b
    /* renamed from: b */
    public Bundle mo21833b() {
        return this.f21329a.m21846c();
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b, java.lang.Iterable
    public Iterator<T> iterator() {
        return new C3121c(this);
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b
    /* renamed from: e */
    public Iterator<T> mo21830e() {
        return new C3131l(this);
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b, com.google.android.gms.common.api.AbstractC3096m
    /* renamed from: f */
    public void mo21829f() {
        DataHolder dataHolder = this.f21329a;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
