package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.C4512f0;
import com.google.android.exoplayer2.upstream.C4580r;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.upstream.h0 */
/* loaded from: classes.dex */
public final class C4529h0<T> implements C4512f0.AbstractC4517e {

    /* renamed from: a */
    public final long f17389a;

    /* renamed from: b */
    public final C4580r f17390b;

    /* renamed from: c */
    public final int f17391c;

    /* renamed from: d */
    private final C4535j0 f17392d;

    /* renamed from: e */
    private final AbstractC4530a<? extends T> f17393e;

    /* renamed from: f */
    private volatile T f17394f;

    /* renamed from: com.google.android.exoplayer2.upstream.h0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4530a<T> {
        /* renamed from: a */
        T mo11193a(Uri uri, InputStream inputStream);
    }

    public C4529h0(AbstractC4576o abstractC4576o, Uri uri, int i, AbstractC4530a<? extends T> abstractC4530a) {
        this(abstractC4576o, new C4580r.C4582b().m11010i(uri).m11017b(1).m11018a(), i, abstractC4530a);
    }

    public C4529h0(AbstractC4576o abstractC4576o, C4580r c4580r, int i, AbstractC4530a<? extends T> abstractC4530a) {
        this.f17392d = new C4535j0(abstractC4576o);
        this.f17390b = c4580r;
        this.f17391c = i;
        this.f17393e = abstractC4530a;
        this.f17389a = C2297w.m18195a();
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
    /* renamed from: a */
    public final void mo11199a() {
        this.f17392d.m11185s();
        C4579q c4579q = new C4579q(this.f17392d, this.f17390b);
        try {
            c4579q.m11025d();
            this.f17394f = this.f17393e.mo11193a((Uri) C2445f.m17560e(this.f17392d.mo7223n()), c4579q);
        } finally {
            C2476p0.m17377n(c4579q);
        }
    }

    /* renamed from: b */
    public long m11198b() {
        return this.f17392d.m11188p();
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
    /* renamed from: c */
    public final void mo11197c() {
    }

    /* renamed from: d */
    public Map<String, List<String>> m11196d() {
        return this.f17392d.m11186r();
    }

    /* renamed from: e */
    public final T m11195e() {
        return this.f17394f;
    }

    /* renamed from: f */
    public Uri m11194f() {
        return this.f17392d.m11187q();
    }
}
