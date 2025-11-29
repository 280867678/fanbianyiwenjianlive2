package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.google.android.exoplayer2.upstream.AbstractC6751c;
import com.google.android.exoplayer2.util.AbstractC6817c;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6842w;

/* renamed from: com.google.android.exoplayer2.upstream.l */
/* loaded from: classes4.dex */
public final class C6788l implements AbstractC6751c, AbstractC6805x<Object> {

    /* renamed from: a */
    public static final long f22367a = 1000000;

    /* renamed from: b */
    public static final int f22368b = 2000;

    /* renamed from: c */
    private static final int f22369c = 2000;

    /* renamed from: d */
    private static final int f22370d = 524288;
    @AbstractC0209ag

    /* renamed from: e */
    private final Handler f22371e;
    @AbstractC0209ag

    /* renamed from: f */
    private final AbstractC6751c.AbstractC6752a f22372f;

    /* renamed from: g */
    private final C6842w f22373g;

    /* renamed from: h */
    private final AbstractC6817c f22374h;

    /* renamed from: i */
    private int f22375i;

    /* renamed from: j */
    private long f22376j;

    /* renamed from: k */
    private long f22377k;

    /* renamed from: l */
    private long f22378l;

    /* renamed from: m */
    private long f22379m;

    /* renamed from: n */
    private long f22380n;

    /* renamed from: com.google.android.exoplayer2.upstream.l$a */
    /* loaded from: classes4.dex */
    public static final class C6790a {
        @AbstractC0209ag

        /* renamed from: a */
        private Handler f22385a;
        @AbstractC0209ag

        /* renamed from: b */
        private AbstractC6751c.AbstractC6752a f22386b;

        /* renamed from: c */
        private long f22387c = 1000000;

        /* renamed from: d */
        private int f22388d = 2000;

        /* renamed from: e */
        private AbstractC6817c f22389e = AbstractC6817c.f22495a;

        /* renamed from: a */
        public C6790a m47887a(Handler handler, AbstractC6751c.AbstractC6752a aVar) {
            C6808a.m47824a((handler == null || aVar == null) ? false : true);
            this.f22385a = handler;
            this.f22386b = aVar;
            return this;
        }

        /* renamed from: a */
        public C6790a m47889a(int i) {
            this.f22388d = i;
            return this;
        }

        /* renamed from: a */
        public C6790a m47888a(long j) {
            this.f22387c = j;
            return this;
        }

        /* renamed from: a */
        public C6790a m47886a(AbstractC6817c cVar) {
            this.f22389e = cVar;
            return this;
        }

        /* renamed from: a */
        public C6788l m47890a() {
            return new C6788l(this.f22385a, this.f22386b, this.f22387c, this.f22388d, this.f22389e);
        }
    }

    public C6788l() {
        this(null, null, 1000000L, 2000, AbstractC6817c.f22495a);
    }

    @Deprecated
    public C6788l(Handler handler, AbstractC6751c.AbstractC6752a aVar) {
        this(handler, aVar, 1000000L, 2000, AbstractC6817c.f22495a);
    }

    @Deprecated
    public C6788l(Handler handler, AbstractC6751c.AbstractC6752a aVar, int i) {
        this(handler, aVar, 1000000L, i, AbstractC6817c.f22495a);
    }

    private C6788l(@AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6751c.AbstractC6752a aVar, long j, int i, AbstractC6817c cVar) {
        this.f22371e = handler;
        this.f22372f = aVar;
        this.f22373g = new C6842w(i);
        this.f22374h = cVar;
        this.f22380n = j;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6751c
    /* renamed from: a */
    public synchronized long mo47893a() {
        return this.f22380n;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6805x
    /* renamed from: a */
    public synchronized void mo47844a(Object obj, C6785j jVar) {
        if (this.f22375i == 0) {
            this.f22376j = this.f22374h.mo47541a();
        }
        this.f22375i++;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6805x
    /* renamed from: a */
    public synchronized void mo47845a(Object obj, int i) {
        this.f22377k += i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6805x
    /* renamed from: a */
    public synchronized void mo47846a(Object obj) {
        C6808a.m47822b(this.f22375i > 0);
        long a = this.f22374h.mo47541a();
        int i = (int) (a - this.f22376j);
        long j = i;
        this.f22378l += j;
        this.f22379m += this.f22377k;
        if (i > 0) {
            this.f22373g.m47551a((int) Math.sqrt(this.f22377k), (float) ((this.f22377k * 8000) / j));
            if (this.f22378l >= C6676a.f21793f || this.f22379m >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                this.f22380n = this.f22373g.m47552a(0.5f);
            }
        }
        m47892a(i, this.f22377k, this.f22380n);
        int i2 = this.f22375i - 1;
        this.f22375i = i2;
        if (i2 > 0) {
            this.f22376j = a;
        }
        this.f22377k = 0L;
    }

    /* renamed from: a */
    private void m47892a(final int i, final long j, final long j2) {
        Handler handler = this.f22371e;
        if (handler != null && this.f22372f != null) {
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.l.1
                @Override // java.lang.Runnable
                public void run() {
                    C6788l.this.f22372f.mo48053a(i, j, j2);
                }
            });
        }
    }
}
