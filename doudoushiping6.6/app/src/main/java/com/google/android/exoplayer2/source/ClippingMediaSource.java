package com.google.android.exoplayer2.source;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class ClippingMediaSource extends AbstractC6461e<Void> {

    /* renamed from: a */
    private final AbstractC6541s f19875a;

    /* renamed from: b */
    private final long f19876b;

    /* renamed from: c */
    private final long f19877c;

    /* renamed from: d */
    private final boolean f19878d;

    /* renamed from: e */
    private final boolean f19879e;

    /* renamed from: f */
    private final boolean f19880f;

    /* renamed from: g */
    private final ArrayList<C6403d> f19881g;

    /* renamed from: h */
    private final AbstractC5959af.C5962b f19882h;
    @AbstractC0209ag

    /* renamed from: i */
    private Object f19883i;

    /* renamed from: j */
    private C6351a f19884j;

    /* renamed from: k */
    private IllegalClippingException f19885k;

    /* renamed from: l */
    private long f19886l;

    /* renamed from: m */
    private long f19887m;

    /* loaded from: classes4.dex */
    public static final class IllegalClippingException extends IOException {
        public static final int REASON_INVALID_PERIOD_COUNT = 0;
        public static final int REASON_NOT_SEEKABLE_TO_START = 1;
        public static final int REASON_START_EXCEEDS_END = 2;
        public final int reason;

        @Retention(RetentionPolicy.SOURCE)
        /* renamed from: com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException$a */
        /* loaded from: classes3.dex */
        public @interface AbstractC6350a {
        }

        /* renamed from: a */
        private static String m49642a(int i) {
            return i != 0 ? i != 1 ? i != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }

        public IllegalClippingException(int i) {
            super("Illegal clipping: " + m49642a(i));
            this.reason = i;
        }
    }

    public ClippingMediaSource(AbstractC6541s sVar, long j, long j2) {
        this(sVar, j, j2, true, false, false);
    }

    @Deprecated
    public ClippingMediaSource(AbstractC6541s sVar, long j, long j2, boolean z) {
        this(sVar, j, j2, z, false, false);
    }

    public ClippingMediaSource(AbstractC6541s sVar, long j) {
        this(sVar, 0L, j, true, false, true);
    }

    public ClippingMediaSource(AbstractC6541s sVar, long j, long j2, boolean z, boolean z2, boolean z3) {
        C6808a.m47824a(j >= 0);
        this.f19875a = (AbstractC6541s) C6808a.m47828a(sVar);
        this.f19876b = j;
        this.f19877c = j2;
        this.f19878d = z;
        this.f19879e = z2;
        this.f19880f = z3;
        this.f19881g = new ArrayList<>();
        this.f19882h = new AbstractC5959af.C5962b();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6461e, com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48930a(AbstractC6242i iVar, boolean z) {
        super.mo48930a(iVar, z);
        m49273a((ClippingMediaSource) null, this.f19875a);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6461e, com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: b */
    public void mo48923b() throws IOException {
        IllegalClippingException illegalClippingException = this.f19885k;
        if (illegalClippingException == null) {
            super.mo48923b();
            return;
        }
        throw illegalClippingException;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public AbstractC6539r mo48928a(AbstractC6541s.C6542a aVar, AbstractC6750b bVar) {
        C6403d dVar = new C6403d(this.f19875a.mo48928a(aVar, bVar), this.f19878d, this.f19886l, this.f19887m);
        this.f19881g.add(dVar);
        return dVar;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public void mo48929a(AbstractC6539r rVar) {
        C6808a.m47822b(this.f19881g.remove(rVar));
        this.f19875a.mo48929a(((C6403d) rVar).f20094a);
        if (this.f19881g.isEmpty() && !this.f19879e) {
            m49645a(this.f19884j.f20804b);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6461e, com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48931a() {
        super.mo48931a();
        this.f19885k = null;
        this.f19884j = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48989a(Void r1, AbstractC6541s sVar, AbstractC5959af afVar, @AbstractC0209ag Object obj) {
        if (this.f19885k == null) {
            this.f19883i = obj;
            m49645a(afVar);
        }
    }

    /* renamed from: a */
    private void m49645a(AbstractC5959af afVar) {
        long j;
        afVar.m51028a(0, this.f19882h);
        long f = this.f19882h.m51000f();
        long j2 = Long.MIN_VALUE;
        if (this.f19884j == null || this.f19881g.isEmpty() || this.f19879e) {
            long j3 = this.f19876b;
            long j4 = this.f19877c;
            if (this.f19880f) {
                long b = this.f19882h.m51004b();
                j3 += b;
                j4 += b;
            }
            this.f19886l = f + j3;
            if (this.f19877c != Long.MIN_VALUE) {
                j2 = f + j4;
            }
            this.f19887m = j2;
            int size = this.f19881g.size();
            for (int i = 0; i < size; i++) {
                this.f19881g.get(i).m49513a(this.f19886l, this.f19887m);
            }
            j = j3;
            j2 = j4;
        } else {
            j = this.f19886l - f;
            if (this.f19877c != Long.MIN_VALUE) {
                j2 = this.f19887m - f;
            }
        }
        try {
            this.f19884j = new C6351a(afVar, j, j2);
            m49516a(this.f19884j, this.f19883i);
        } catch (IllegalClippingException e) {
            this.f19885k = e;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public long mo49274a(Void r7, long j) {
        if (j == C6011c.f17743b) {
            return C6011c.f17743b;
        }
        long a = C6011c.m50783a(this.f19876b);
        long max = Math.max(0L, j - a);
        long j2 = this.f19877c;
        return j2 != Long.MIN_VALUE ? Math.min(C6011c.m50783a(j2) - a, max) : max;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.ClippingMediaSource$a */
    /* loaded from: classes4.dex */
    public static final class C6351a extends AbstractC6535p {

        /* renamed from: c */
        private final long f19888c;

        /* renamed from: d */
        private final long f19889d;

        /* renamed from: e */
        private final long f19890e;

        /* renamed from: f */
        private final boolean f19891f;

        public C6351a(AbstractC5959af afVar, long j, long j2) throws IllegalClippingException {
            super(afVar);
            boolean z = true;
            if (afVar.mo48981c() == 1) {
                AbstractC5959af.C5962b a = afVar.m51027a(0, new AbstractC5959af.C5962b(), false);
                long max = Math.max(0L, j);
                long max2 = j2 == Long.MIN_VALUE ? a.f17310i : Math.max(0L, j2);
                if (a.f17310i != C6011c.f17743b) {
                    max2 = max2 > a.f17310i ? a.f17310i : max2;
                    if (max != 0 && !a.f17305d) {
                        throw new IllegalClippingException(1);
                    } else if (max > max2) {
                        throw new IllegalClippingException(2);
                    }
                }
                this.f19888c = max;
                this.f19889d = max2;
                this.f19890e = max2 == C6011c.f17743b ? -9223372036854775807L : max2 - max;
                if (!a.f17306e || (max2 != C6011c.f17743b && (a.f17310i == C6011c.f17743b || max2 != a.f17310i))) {
                    z = false;
                }
                this.f19891f = z;
                return;
            }
            throw new IllegalClippingException(0);
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6535p, com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public AbstractC5959af.C5962b mo48993a(int i, AbstractC5959af.C5962b bVar, boolean z, long j) {
            this.f20804b.mo48993a(0, bVar, z, 0L);
            bVar.f17311j += this.f19888c;
            bVar.f17310i = this.f19890e;
            bVar.f17306e = this.f19891f;
            if (bVar.f17309h != C6011c.f17743b) {
                bVar.f17309h = Math.max(bVar.f17309h, this.f19888c);
                bVar.f17309h = this.f19889d == C6011c.f17743b ? bVar.f17309h : Math.min(bVar.f17309h, this.f19889d);
                bVar.f17309h -= this.f19888c;
            }
            long a = C6011c.m50783a(this.f19888c);
            if (bVar.f17303b != C6011c.f17743b) {
                bVar.f17303b += a;
            }
            if (bVar.f17304c != C6011c.f17743b) {
                bVar.f17304c += a;
            }
            return bVar;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6535p, com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public AbstractC5959af.C5961a mo48994a(int i, AbstractC5959af.C5961a aVar, boolean z) {
            this.f20804b.mo48994a(0, aVar, z);
            long d = aVar.m51010d() - this.f19888c;
            long j = this.f19890e;
            return aVar.m51019a(aVar.f17296a, aVar.f17297b, 0, j == C6011c.f17743b ? -9223372036854775807L : j - d, d);
        }
    }
}
