package com.bumptech.glide.m;

import androidx.annotation.Nullable;
import b.b.a;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.l.h.g;
import com.bumptech.glide.util.j;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: LoadPathCache.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: c  reason: collision with root package name */
    private static final s<?, ?, ?> f4146c = new s<>(Object.class, Object.class, Object.class, Collections.singletonList(new i(Object.class, Object.class, Object.class, Collections.emptyList(), new g(), null)), null);

    /* renamed from: a  reason: collision with root package name */
    private final a<j, s<?, ?, ?>> f4147a = new a<>();

    /* renamed from: b  reason: collision with root package name */
    private final AtomicReference<j> f4148b = new AtomicReference<>();

    private j b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        j andSet = this.f4148b.getAndSet(null);
        if (andSet == null) {
            andSet = new j();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public boolean a(@Nullable s<?, ?, ?> sVar) {
        return f4146c.equals(sVar);
    }

    @Nullable
    public <Data, TResource, Transcode> s<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        s<Data, TResource, Transcode> sVar;
        j b2 = b(cls, cls2, cls3);
        synchronized (this.f4147a) {
            sVar = (s<Data, TResource, Transcode>) this.f4147a.get(b2);
        }
        this.f4148b.set(b2);
        return sVar;
    }

    public void a(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable s<?, ?, ?> sVar) {
        synchronized (this.f4147a) {
            a<j, s<?, ?, ?>> aVar = this.f4147a;
            j jVar = new j(cls, cls2, cls3);
            if (sVar == null) {
                sVar = f4146c;
            }
            aVar.put(jVar, sVar);
        }
    }
}
