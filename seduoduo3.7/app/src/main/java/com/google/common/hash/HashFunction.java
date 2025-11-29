package com.google.common.hash;

import com.google.common.annotations.Beta;

@Beta
/* loaded from: classes2.dex */
public interface HashFunction {
    /* renamed from: a */
    <T> HashCode mo17356a(T t, Funnel<? super T> funnel);

    /* renamed from: b */
    int mo17309b();

    /* renamed from: c */
    Hasher mo17308c();
}
