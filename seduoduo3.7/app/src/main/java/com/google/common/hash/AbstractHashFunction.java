package com.google.common.hash;

/* loaded from: classes2.dex */
public abstract class AbstractHashFunction implements HashFunction {
    @Override // com.google.common.hash.HashFunction
    /* renamed from: a */
    public <T> HashCode mo17356a(T t, Funnel<? super T> funnel) {
        return mo17308c().mo17355a((Hasher) t, (Funnel<? super Hasher>) funnel).mo17319a();
    }
}
