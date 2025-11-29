package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC3096m;
import java.util.Iterator;

/* renamed from: com.google.android.gms.common.data.b */
/* loaded from: classes.dex */
public interface AbstractC3120b<T> extends AbstractC3096m, Iterable<T> {
    /* renamed from: a */
    int mo21798a();

    /* renamed from: a */
    T mo21797a(int i);

    @KeepForSdk
    /* renamed from: b */
    Bundle mo21833b();

    @Deprecated
    /* renamed from: c */
    void mo21832c();

    @Deprecated
    /* renamed from: d */
    boolean mo21831d();

    /* renamed from: e */
    Iterator<T> mo21830e();

    @Override // com.google.android.gms.common.api.AbstractC3096m
    /* renamed from: f */
    void mo21829f();

    Iterator<T> iterator();
}
