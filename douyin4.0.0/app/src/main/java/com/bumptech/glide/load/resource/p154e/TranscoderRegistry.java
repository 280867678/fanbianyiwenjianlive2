package com.bumptech.glide.load.resource.p154e;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.load.resource.e.f */
/* loaded from: classes.dex */
public class TranscoderRegistry {

    /* renamed from: a */
    private final List<C2240a<?, ?>> f14069a = new ArrayList();

    /* renamed from: a */
    public synchronized <Z, R> void m27662a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull ResourceTranscoder<Z, R> eVar) {
        this.f14069a.add(new C2240a<>(cls, cls2, eVar));
    }

    @NonNull
    /* renamed from: a */
    public synchronized <Z, R> ResourceTranscoder<Z, R> m27663a(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return UnitTranscoder.m27659a();
        }
        for (C2240a<?, ?> aVar : this.f14069a) {
            if (aVar.m27660a(cls, cls2)) {
                return (ResourceTranscoder<Z, R>) aVar.f14070a;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    @NonNull
    /* renamed from: b */
    public synchronized <Z, R> List<Class<R>> m27661b(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (C2240a<?, ?> aVar : this.f14069a) {
            if (aVar.m27660a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    /* compiled from: TranscoderRegistry.java */
    /* renamed from: com.bumptech.glide.load.resource.e.f$a */
    /* loaded from: classes.dex */
    private static final class C2240a<Z, R> {

        /* renamed from: a */
        final ResourceTranscoder<Z, R> f14070a;

        /* renamed from: b */
        private final Class<Z> f14071b;

        /* renamed from: c */
        private final Class<R> f14072c;

        C2240a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull ResourceTranscoder<Z, R> eVar) {
            this.f14071b = cls;
            this.f14072c = cls2;
            this.f14070a = eVar;
        }

        /* renamed from: a */
        public boolean m27660a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f14071b.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f14072c);
        }
    }
}
