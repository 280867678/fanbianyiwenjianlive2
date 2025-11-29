package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.cache.LocalCache;

@GwtIncompatible
/* loaded from: classes.dex */
public interface ReferenceEntry<K, V> {
    /* renamed from: a */
    void mo18782a(long j);

    /* renamed from: a */
    void mo18781a(LocalCache.ValueReference<K, V> valueReference);

    /* renamed from: a */
    void mo18780a(ReferenceEntry<K, V> referenceEntry);

    /* renamed from: b */
    void mo18779b(long j);

    /* renamed from: b */
    void mo18778b(ReferenceEntry<K, V> referenceEntry);

    /* renamed from: c */
    int mo18777c();

    /* renamed from: c */
    void mo18776c(ReferenceEntry<K, V> referenceEntry);

    /* renamed from: d */
    ReferenceEntry<K, V> mo18775d();

    /* renamed from: d */
    void mo18774d(ReferenceEntry<K, V> referenceEntry);

    /* renamed from: e */
    LocalCache.ValueReference<K, V> mo18773e();

    /* renamed from: f */
    ReferenceEntry<K, V> mo18772f();

    /* renamed from: g */
    ReferenceEntry<K, V> mo18771g();

    K getKey();

    /* renamed from: h */
    ReferenceEntry<K, V> mo18770h();

    /* renamed from: i */
    ReferenceEntry<K, V> mo18769i();

    /* renamed from: j */
    long mo18768j();

    /* renamed from: p */
    long mo18767p();
}
