package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2733m;
import java.util.Iterator;

/* renamed from: com.google.android.gms.common.data.b */
/* loaded from: classes.dex */
public interface AbstractC2757b<T> extends AbstractC2733m, Iterable<T> {
    /* renamed from: a */
    int mo19213a();

    /* renamed from: a */
    T mo19212a(int i);

    @KeepForSdk
    /* renamed from: b */
    Bundle mo19248b();

    @Deprecated
    /* renamed from: c */
    void mo19247c();

    @Deprecated
    /* renamed from: d */
    boolean mo19246d();

    /* renamed from: e */
    Iterator<T> mo19245e();

    @Override // com.google.android.gms.common.api.AbstractC2733m
    /* renamed from: f */
    void mo19244f();

    Iterator<T> iterator();
}
