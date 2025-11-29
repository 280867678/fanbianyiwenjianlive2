package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.C4490f0;
import com.google.android.exoplayer2.upstream.C4558r;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.upstream.h0 */
/* loaded from: classes.dex */
public final class C4507h0<T> implements C4490f0.AbstractC4495e {

    /* renamed from: a */
    public final long f17376a;

    /* renamed from: b */
    public final C4558r f17377b;

    /* renamed from: c */
    public final int f17378c;

    /* renamed from: d */
    private final C4513j0 f17379d;

    /* renamed from: e */
    private final AbstractC4508a<? extends T> f17380e;

    /* renamed from: f */
    private volatile T f17381f;

    /* renamed from: com.google.android.exoplayer2.upstream.h0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4508a<T> {
        /* renamed from: a */
        T mo8204a(Uri uri, InputStream inputStream);
    }

    public C4507h0(AbstractC4554o abstractC4554o, Uri uri, int i, AbstractC4508a<? extends T> abstractC4508a) {
        this(abstractC4554o, new C4558r.C4560b().mo15874i(uri).mo15867b(1).mo15866a(), i, abstractC4508a);
    }

    public C4507h0(AbstractC4554o abstractC4554o, C4558r c4558r, int i, AbstractC4508a<? extends T> abstractC4508a) {
        this.f17379d = new C4513j0(abstractC4554o);
        this.f17377b = c4558r;
        this.f17378c = i;
        this.f17380e = abstractC4508a;
        this.f17376a = C2279w.m10957a();
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
    /* renamed from: a */
    public final void mo8367a() {
        this.f17379d.mo15760s();
        C4557q c4557q = new C4557q(this.f17379d, this.f17377b);
        try {
            c4557q.mo15856d();
            this.f17381f = this.f17380e.mo8204a((Uri) C2427f.m11766e(this.f17379d.mo7590n()), c4557q);
        } finally {
            C2458p0.m11972n(c4557q);
        }
    }

    /* renamed from: b */
    public long mo15749b() {
        return this.f17379d.mo15757p();
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
    /* renamed from: c */
    public final void mo8369c() {
    }

    /* renamed from: d */
    public Map<String, List<String>> mo15750d() {
        return this.f17379d.mo15759r();
    }

    /* renamed from: e */
    public final T mo15751e() {
        return this.f17381f;
    }

    /* renamed from: f */
    public Uri mo15752f() {
        return this.f17379d.mo15758q();
    }
}
