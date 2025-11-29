package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.C4585f0;
import com.google.android.exoplayer2.upstream.C4653r;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.upstream.h0 */
/* loaded from: classes.dex */
public final class C4602h0<T> implements C4585f0.AbstractC4590e {

    /* renamed from: a */
    public final long f17562a;

    /* renamed from: b */
    public final C4653r f17563b;

    /* renamed from: c */
    public final int f17564c;

    /* renamed from: d */
    private final C4608j0 f17565d;

    /* renamed from: e */
    private final AbstractC4603a<? extends T> f17566e;

    /* renamed from: f */
    private volatile T f17567f;

    /* renamed from: com.google.android.exoplayer2.upstream.h0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4603a<T> {
        /* renamed from: a */
        T mo12103a(Uri uri, InputStream inputStream);
    }

    public C4602h0(AbstractC4649o abstractC4649o, Uri uri, int i, AbstractC4603a<? extends T> abstractC4603a) {
        this(abstractC4649o, new C4653r.C4655b().m11920i(uri).m11927b(1).m11928a(), i, abstractC4603a);
    }

    public C4602h0(AbstractC4649o abstractC4649o, C4653r c4653r, int i, AbstractC4603a<? extends T> abstractC4603a) {
        this.f17565d = new C4608j0(abstractC4649o);
        this.f17563b = c4653r;
        this.f17564c = i;
        this.f17566e = abstractC4603a;
        this.f17562a = C2321w.m19202a();
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
    /* renamed from: a */
    public final void mo12109a() {
        this.f17565d.m12095s();
        C4652q c4652q = new C4652q(this.f17565d, this.f17563b);
        try {
            c4652q.m11935d();
            this.f17567f = this.f17566e.mo12103a((Uri) C2469f.m18567e(this.f17565d.mo7984n()), c4652q);
        } finally {
            C2500p0.m18384n(c4652q);
        }
    }

    /* renamed from: b */
    public long m12108b() {
        return this.f17565d.m12098p();
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
    /* renamed from: c */
    public final void mo12107c() {
    }

    /* renamed from: d */
    public Map<String, List<String>> m12106d() {
        return this.f17565d.m12096r();
    }

    /* renamed from: e */
    public final T m12105e() {
        return this.f17567f;
    }

    /* renamed from: f */
    public Uri m12104f() {
        return this.f17565d.m12097q();
    }
}
