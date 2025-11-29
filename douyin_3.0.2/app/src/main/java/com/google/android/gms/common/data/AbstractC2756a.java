package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Iterator;

/* renamed from: com.google.android.gms.common.data.a */
/* loaded from: classes.dex */
public abstract class AbstractC2756a<T> implements AbstractC2757b<T> {

    /* renamed from: a */
    protected final DataHolder f19303a;

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public AbstractC2756a(DataHolder dataHolder) {
        this.f19303a = dataHolder;
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b
    /* renamed from: a */
    public abstract T mo19212a(int i);

    @Override // com.google.android.gms.common.data.AbstractC2757b
    /* renamed from: a */
    public int mo19213a() {
        DataHolder dataHolder = this.f19303a;
        if (dataHolder == null) {
            return 0;
        }
        return dataHolder.m19259d();
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b
    @Deprecated
    /* renamed from: c */
    public final void mo19247c() {
        mo19244f();
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b
    @Deprecated
    /* renamed from: d */
    public boolean mo19246d() {
        DataHolder dataHolder = this.f19303a;
        return dataHolder == null || dataHolder.m19257e();
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b
    /* renamed from: b */
    public Bundle mo19248b() {
        return this.f19303a.m19261c();
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b, java.lang.Iterable
    public Iterator<T> iterator() {
        return new C2758c(this);
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b
    /* renamed from: e */
    public Iterator<T> mo19245e() {
        return new C2768l(this);
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b, com.google.android.gms.common.api.AbstractC2733m
    /* renamed from: f */
    public void mo19244f() {
        DataHolder dataHolder = this.f19303a;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
