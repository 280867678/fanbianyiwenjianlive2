package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6256m;
import com.google.android.exoplayer2.source.AbstractC6402c;
import com.google.android.exoplayer2.source.AbstractC6466g;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.C6373aa;
import com.google.android.exoplayer2.source.C6517i;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.hls.playlist.AbstractC6512d;
import com.google.android.exoplayer2.source.hls.playlist.C6505a;
import com.google.android.exoplayer2.source.hls.playlist.C6509c;
import com.google.android.exoplayer2.source.hls.playlist.C6513e;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6800t;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.k */
/* loaded from: classes4.dex */
public final class C6492k extends AbstractC6402c implements HlsPlaylistTracker.AbstractC6504b {

    /* renamed from: a */
    public static final int f20506a = 3;

    /* renamed from: b */
    private final AbstractC6488g f20507b;

    /* renamed from: c */
    private final Uri f20508c;

    /* renamed from: d */
    private final AbstractC6487f f20509d;

    /* renamed from: e */
    private final AbstractC6466g f20510e;

    /* renamed from: f */
    private final int f20511f;

    /* renamed from: g */
    private final boolean f20512g;

    /* renamed from: h */
    private final HlsPlaylistTracker f20513h;
    @AbstractC0209ag

    /* renamed from: i */
    private final Object f20514i;

    static {
        C6256m.m50023a("goog.exo.hls");
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.k$a */
    /* loaded from: classes4.dex */
    public static final class C6494a implements AdsMediaSource.AbstractC6394d {

        /* renamed from: a */
        private final AbstractC6487f f20515a;

        /* renamed from: b */
        private AbstractC6488g f20516b;
        @AbstractC0209ag

        /* renamed from: c */
        private C6800t.AbstractC6801a<AbstractC6512d> f20517c;
        @AbstractC0209ag

        /* renamed from: d */
        private HlsPlaylistTracker f20518d;

        /* renamed from: e */
        private AbstractC6466g f20519e;

        /* renamed from: f */
        private int f20520f;

        /* renamed from: g */
        private boolean f20521g;

        /* renamed from: h */
        private boolean f20522h;
        @AbstractC0209ag

        /* renamed from: i */
        private Object f20523i;

        public C6494a(AbstractC6782h.AbstractC6783a aVar) {
            this(new C6481c(aVar));
        }

        public C6494a(AbstractC6487f fVar) {
            this.f20515a = (AbstractC6487f) C6808a.m47828a(fVar);
            this.f20516b = AbstractC6488g.f20462j;
            this.f20520f = 3;
            this.f20519e = new C6517i();
        }

        /* renamed from: a */
        public C6494a m49180a(Object obj) {
            C6808a.m47822b(!this.f20522h);
            this.f20523i = obj;
            return this;
        }

        /* renamed from: a */
        public C6494a m49183a(AbstractC6488g gVar) {
            C6808a.m47822b(!this.f20522h);
            this.f20516b = (AbstractC6488g) C6808a.m47828a(gVar);
            return this;
        }

        /* renamed from: a */
        public C6494a m49187a(int i) {
            C6808a.m47822b(!this.f20522h);
            this.f20520f = i;
            return this;
        }

        /* renamed from: a */
        public C6494a m49181a(C6800t.AbstractC6801a<AbstractC6512d> aVar) {
            boolean z = true;
            C6808a.m47822b(!this.f20522h);
            if (this.f20518d != null) {
                z = false;
            }
            C6808a.m47821b(z, "A playlist tracker has already been set.");
            this.f20517c = (C6800t.AbstractC6801a) C6808a.m47828a(aVar);
            return this;
        }

        /* renamed from: a */
        public C6494a m49182a(HlsPlaylistTracker hlsPlaylistTracker) {
            boolean z = true;
            C6808a.m47822b(!this.f20522h);
            if (this.f20517c != null) {
                z = false;
            }
            C6808a.m47821b(z, "A playlist parser has already been set.");
            this.f20518d = (HlsPlaylistTracker) C6808a.m47828a(hlsPlaylistTracker);
            return this;
        }

        /* renamed from: a */
        public C6494a m49184a(AbstractC6466g gVar) {
            C6808a.m47822b(!this.f20522h);
            this.f20519e = (AbstractC6466g) C6808a.m47828a(gVar);
            return this;
        }

        /* renamed from: a */
        public C6494a m49179a(boolean z) {
            C6808a.m47822b(!this.f20522h);
            this.f20521g = z;
            return this;
        }

        /* renamed from: a */
        public C6492k mo48909b(Uri uri) {
            this.f20522h = true;
            if (this.f20518d == null) {
                AbstractC6487f fVar = this.f20515a;
                int i = this.f20520f;
                C6800t.AbstractC6801a aVar = this.f20517c;
                if (aVar == null) {
                    aVar = new C6513e();
                }
                this.f20518d = new C6505a(fVar, i, aVar);
            }
            return new C6492k(uri, this.f20515a, this.f20516b, this.f20519e, this.f20520f, this.f20518d, this.f20521g, this.f20523i);
        }

        @Deprecated
        /* renamed from: a */
        public C6492k m49185a(Uri uri, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6568t tVar) {
            C6492k a = mo48909b(uri);
            if (!(handler == null || tVar == null)) {
                a.mo48976a(handler, tVar);
            }
            return a;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.AbstractC6394d
        /* renamed from: a */
        public int[] mo48919a() {
            return new int[]{2};
        }
    }

    @Deprecated
    public C6492k(Uri uri, AbstractC6782h.AbstractC6783a aVar, Handler handler, AbstractC6568t tVar) {
        this(uri, aVar, 3, handler, tVar);
    }

    @Deprecated
    public C6492k(Uri uri, AbstractC6782h.AbstractC6783a aVar, int i, Handler handler, AbstractC6568t tVar) {
        this(uri, new C6481c(aVar), AbstractC6488g.f20462j, i, handler, tVar, new C6513e());
    }

    @Deprecated
    public C6492k(Uri uri, AbstractC6487f fVar, AbstractC6488g gVar, int i, Handler handler, AbstractC6568t tVar, C6800t.AbstractC6801a<AbstractC6512d> aVar) {
        this(uri, fVar, gVar, new C6517i(), i, new C6505a(fVar, i, new C6513e()), false, null);
        if (handler != null && tVar != null) {
            mo48976a(handler, tVar);
        }
    }

    private C6492k(Uri uri, AbstractC6487f fVar, AbstractC6488g gVar, AbstractC6466g gVar2, int i, HlsPlaylistTracker hlsPlaylistTracker, boolean z, @AbstractC0209ag Object obj) {
        this.f20508c = uri;
        this.f20509d = fVar;
        this.f20507b = gVar;
        this.f20510e = gVar2;
        this.f20511f = i;
        this.f20513h = hlsPlaylistTracker;
        this.f20512g = z;
        this.f20514i = obj;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48930a(AbstractC6242i iVar, boolean z) {
        this.f20513h.mo49123a(this.f20508c, m49515a((AbstractC6541s.C6542a) null), this);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: b */
    public void mo48923b() throws IOException {
        this.f20513h.mo49100d();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public AbstractC6539r mo48928a(AbstractC6541s.C6542a aVar, AbstractC6750b bVar) {
        C6808a.m47824a(aVar.f20812a == 0);
        return new C6491j(this.f20507b, this.f20513h, this.f20509d, this.f20511f, m49515a(aVar), bVar, this.f20510e, this.f20512g);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public void mo48929a(AbstractC6539r rVar) {
        ((C6491j) rVar).m49188f();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48931a() {
        HlsPlaylistTracker hlsPlaylistTracker = this.f20513h;
        if (hlsPlaylistTracker != null) {
            hlsPlaylistTracker.mo49124a();
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC6504b
    /* renamed from: a */
    public void mo49125a(C6509c cVar) {
        C6373aa aaVar;
        long j;
        long a = cVar.f20632n ? C6011c.m50783a(cVar.f20624f) : -9223372036854775807L;
        long j2 = (cVar.f20622d == 2 || cVar.f20622d == 1) ? a : -9223372036854775807L;
        long j3 = cVar.f20623e;
        if (this.f20513h.mo49096e()) {
            long c = cVar.f20624f - this.f20513h.mo49104c();
            long j4 = cVar.f20631m ? c + cVar.f20635q : -9223372036854775807L;
            List<C6509c.C6511b> list = cVar.f20634p;
            if (j3 == C6011c.f17743b) {
                j = list.isEmpty() ? 0L : list.get(Math.max(0, list.size() - 3)).f20640e;
            } else {
                j = j3;
            }
            aaVar = new C6373aa(j2, a, j4, cVar.f20635q, c, j, true, !cVar.f20631m, this.f20514i);
        } else {
            aaVar = new C6373aa(j2, a, cVar.f20635q, cVar.f20635q, 0L, j3 == C6011c.f17743b ? 0L : j3, true, false, this.f20514i);
        }
        m49516a(aaVar, new C6489h(this.f20513h.mo49109b(), cVar));
    }
}
