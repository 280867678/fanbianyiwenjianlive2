package com.bumptech.glide.load.p252d.p258f;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.load.d.f.f */
/* loaded from: classes.dex */
public class TranscoderRegistry {

    /* renamed from: a */
    private final List<C2899a<?, ?>> f14335a = new ArrayList();

    /* renamed from: a */
    public synchronized <Z, R> void m10495a(Class<Z> cls, Class<R> cls2, ResourceTranscoder<Z, R> eVar) {
        this.f14335a.add(new C2899a<>(cls, cls2, eVar));
    }

    /* renamed from: a */
    public synchronized <Z, R> ResourceTranscoder<Z, R> m10496a(Class<Z> cls, Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return UnitTranscoder.m10492a();
        }
        for (C2899a<?, ?> aVar : this.f14335a) {
            if (aVar.m10493a(cls, cls2)) {
                return (ResourceTranscoder<Z, R>) aVar.f14336a;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    /* renamed from: b */
    public synchronized <Z, R> List<Class<R>> m10494b(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (C2899a<?, ?> aVar : this.f14335a) {
            if (aVar.m10493a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TranscoderRegistry.java */
    /* renamed from: com.bumptech.glide.load.d.f.f$a */
    /* loaded from: classes.dex */
    public static final class C2899a<Z, R> {

        /* renamed from: a */
        final ResourceTranscoder<Z, R> f14336a;

        /* renamed from: b */
        private final Class<Z> f14337b;

        /* renamed from: c */
        private final Class<R> f14338c;

        C2899a(Class<Z> cls, Class<R> cls2, ResourceTranscoder<Z, R> eVar) {
            this.f14337b = cls;
            this.f14338c = cls2;
            this.f14336a = eVar;
        }

        /* renamed from: a */
        public boolean m10493a(Class<?> cls, Class<?> cls2) {
            return this.f14337b.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f14338c);
        }
    }
}
