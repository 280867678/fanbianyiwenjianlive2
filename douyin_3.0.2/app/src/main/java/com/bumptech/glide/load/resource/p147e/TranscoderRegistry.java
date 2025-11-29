package com.bumptech.glide.load.resource.p147e;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.load.resource.e.f */
/* loaded from: classes.dex */
public class TranscoderRegistry {

    /* renamed from: a */
    private final List<C1955a<?, ?>> f12325a = new ArrayList();

    /* renamed from: a */
    public synchronized <Z, R> void m24529a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull ResourceTranscoder<Z, R> eVar) {
        this.f12325a.add(new C1955a<>(cls, cls2, eVar));
    }

    @NonNull
    /* renamed from: a */
    public synchronized <Z, R> ResourceTranscoder<Z, R> m24530a(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return UnitTranscoder.m24526a();
        }
        for (C1955a<?, ?> aVar : this.f12325a) {
            if (aVar.m24527a(cls, cls2)) {
                return (ResourceTranscoder<Z, R>) aVar.f12326a;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    @NonNull
    /* renamed from: b */
    public synchronized <Z, R> List<Class<R>> m24528b(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (C1955a<?, ?> aVar : this.f12325a) {
            if (aVar.m24527a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    /* compiled from: TranscoderRegistry.java */
    /* renamed from: com.bumptech.glide.load.resource.e.f$a */
    /* loaded from: classes.dex */
    private static final class C1955a<Z, R> {

        /* renamed from: a */
        final ResourceTranscoder<Z, R> f12326a;

        /* renamed from: b */
        private final Class<Z> f12327b;

        /* renamed from: c */
        private final Class<R> f12328c;

        C1955a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull ResourceTranscoder<Z, R> eVar) {
            this.f12327b = cls;
            this.f12328c = cls2;
            this.f12326a = eVar;
        }

        /* renamed from: a */
        public boolean m24527a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f12327b.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f12328c);
        }
    }
}
