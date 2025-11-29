package com.google.android.gms.common.api;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.data.AbstractC3119a;
import com.google.android.gms.common.data.AbstractC3120b;
import java.util.Iterator;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.g */
/* loaded from: classes.dex */
public class C2940g<T, R extends AbstractC3119a<T> & AbstractC3099p> extends C3098o<R> implements AbstractC3120b<T> {
    @KeepForSdk
    public C2940g() {
    }

    /* JADX WARN: Incorrect types in method signature: (TR;)V */
    /* JADX WARN: Multi-variable type inference failed */
    @KeepForSdk
    public C2940g(@NonNull AbstractC3119a aVar) {
        super(aVar);
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b
    /* renamed from: a */
    public int mo21798a() {
        return ((AbstractC3119a) m21908g()).mo21798a();
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b
    /* renamed from: a */
    public T mo21797a(int i) {
        return (T) ((AbstractC3119a) m21908g()).mo21797a(i);
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b
    /* renamed from: b */
    public Bundle mo21833b() {
        return ((AbstractC3119a) m21908g()).mo21833b();
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b
    /* renamed from: c */
    public void mo21832c() {
        ((AbstractC3119a) m21908g()).mo21832c();
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b
    /* renamed from: d */
    public boolean mo21831d() {
        return ((AbstractC3119a) m21908g()).mo21831d();
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b, java.lang.Iterable
    public Iterator<T> iterator() {
        return ((AbstractC3119a) m21908g()).iterator();
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b
    /* renamed from: e */
    public Iterator<T> mo21830e() {
        return ((AbstractC3119a) m21908g()).mo21830e();
    }

    @Override // com.google.android.gms.common.data.AbstractC3120b, com.google.android.gms.common.api.AbstractC3096m
    /* renamed from: f */
    public void mo21829f() {
        ((AbstractC3119a) m21908g()).mo21829f();
    }
}
