package com.bumptech.glide.p290q;

import com.bumptech.glide.load.p274o.C3625i;
import com.bumptech.glide.load.p274o.C3655t;
import com.bumptech.glide.load.p280q.p286i.C3851g;
import com.bumptech.glide.p295t.C3955i;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p006b.p020d.C0926a;

/* renamed from: com.bumptech.glide.q.c */
/* loaded from: classes.dex */
public class C3900c {

    /* renamed from: a */
    private static final C3655t<?, ?, ?> f14835a = new C3655t<>(Object.class, Object.class, Object.class, Collections.singletonList(new C3625i(Object.class, Object.class, Object.class, Collections.emptyList(), new C3851g(), null)), null);

    /* renamed from: b */
    private final C0926a<C3955i, C3655t<?, ?, ?>> f14836b = new C0926a<>();

    /* renamed from: c */
    private final AtomicReference<C3955i> f14837c = new AtomicReference<>();

    /* renamed from: b */
    private C3955i m13143b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        C3955i andSet = this.f14837c.getAndSet(null);
        if (andSet == null) {
            andSet = new C3955i();
        }
        andSet.m12965a(cls, cls2, cls3);
        return andSet;
    }

    /* renamed from: a */
    public <Data, TResource, Transcode> C3655t<Data, TResource, Transcode> m13144a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C3655t<Data, TResource, Transcode> c3655t;
        C3955i m13143b = m13143b(cls, cls2, cls3);
        synchronized (this.f14836b) {
            c3655t = (C3655t<Data, TResource, Transcode>) this.f14836b.get(m13143b);
        }
        this.f14837c.set(m13143b);
        return c3655t;
    }

    /* renamed from: c */
    public boolean m13142c(C3655t<?, ?, ?> c3655t) {
        return f14835a.equals(c3655t);
    }

    /* renamed from: d */
    public void m13141d(Class<?> cls, Class<?> cls2, Class<?> cls3, C3655t<?, ?, ?> c3655t) {
        synchronized (this.f14836b) {
            C0926a<C3955i, C3655t<?, ?, ?>> c0926a = this.f14836b;
            C3955i c3955i = new C3955i(cls, cls2, cls3);
            if (c3655t == null) {
                c3655t = f14835a;
            }
            c0926a.put(c3955i, c3655t);
        }
    }
}
