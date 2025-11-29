package com.bumptech.glide.load.resource.transcode;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TranscoderRegistry {

    /* renamed from: a */
    public final List<Entry<?, ?>> f12114a = new ArrayList();

    /* loaded from: classes.dex */
    private static final class Entry<Z, R> {

        /* renamed from: a */
        public final Class<Z> f12115a;

        /* renamed from: b */
        public final Class<R> f12116b;

        /* renamed from: c */
        public final ResourceTranscoder<Z, R> f12117c;

        public Entry(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull ResourceTranscoder<Z, R> resourceTranscoder) {
            this.f12115a = cls;
            this.f12116b = cls2;
            this.f12117c = resourceTranscoder;
        }

        /* renamed from: a */
        public boolean m32366a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f12115a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f12116b);
        }
    }

    /* renamed from: a */
    public synchronized <Z, R> void m32368a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull ResourceTranscoder<Z, R> resourceTranscoder) {
        this.f12114a.add(new Entry<>(cls, cls2, resourceTranscoder));
    }

    @NonNull
    /* renamed from: b */
    public synchronized <Z, R> List<Class<R>> m32367b(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (Entry<?, ?> entry : this.f12114a) {
            if (entry.m32366a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: a */
    public synchronized <Z, R> ResourceTranscoder<Z, R> m32369a(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return UnitTranscoder.m32365a();
        }
        for (Entry<?, ?> entry : this.f12114a) {
            if (entry.m32366a(cls, cls2)) {
                return (ResourceTranscoder<Z, R>) entry.f12117c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }
}
