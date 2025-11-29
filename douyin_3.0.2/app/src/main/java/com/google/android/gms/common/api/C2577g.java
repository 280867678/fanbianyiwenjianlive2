package com.google.android.gms.common.api;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.data.AbstractC2756a;
import com.google.android.gms.common.data.AbstractC2757b;
import java.util.Iterator;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.g */
/* loaded from: classes.dex */
public class C2577g<T, R extends AbstractC2756a<T> & AbstractC2736p> extends C2735o<R> implements AbstractC2757b<T> {
    @KeepForSdk
    public C2577g() {
    }

    /* JADX WARN: Incorrect types in method signature: (TR;)V */
    /* JADX WARN: Multi-variable type inference failed */
    @KeepForSdk
    public C2577g(@NonNull AbstractC2756a aVar) {
        super(aVar);
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b
    /* renamed from: a */
    public int mo19213a() {
        return ((AbstractC2756a) m19323g()).mo19213a();
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b
    /* renamed from: a */
    public T mo19212a(int i) {
        return (T) ((AbstractC2756a) m19323g()).mo19212a(i);
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b
    /* renamed from: b */
    public Bundle mo19248b() {
        return ((AbstractC2756a) m19323g()).mo19248b();
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b
    /* renamed from: c */
    public void mo19247c() {
        ((AbstractC2756a) m19323g()).mo19247c();
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b
    /* renamed from: d */
    public boolean mo19246d() {
        return ((AbstractC2756a) m19323g()).mo19246d();
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b, java.lang.Iterable
    public Iterator<T> iterator() {
        return ((AbstractC2756a) m19323g()).iterator();
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b
    /* renamed from: e */
    public Iterator<T> mo19245e() {
        return ((AbstractC2756a) m19323g()).mo19245e();
    }

    @Override // com.google.android.gms.common.data.AbstractC2757b, com.google.android.gms.common.api.AbstractC2733m
    /* renamed from: f */
    public void mo19244f() {
        ((AbstractC2756a) m19323g()).mo19244f();
    }
}
