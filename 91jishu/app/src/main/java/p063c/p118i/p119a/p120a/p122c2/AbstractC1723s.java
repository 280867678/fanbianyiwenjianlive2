package p063c.p118i.p119a.p120a.p122c2;

import android.os.Handler;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1723s;
import p063c.p118i.p119a.p120a.p124e2.C1764d;
import p063c.p118i.p119a.p120a.p124e2.C1768g;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.c2.s */
/* loaded from: classes.dex */
public interface AbstractC1723s {

    /* renamed from: c.i.a.a.c2.s$a */
    /* loaded from: classes.dex */
    public static final class C1724a {

        /* renamed from: a */
        private final Handler f7529a;

        /* renamed from: b */
        private final AbstractC1723s f7530b;

        public C1724a(Handler handler, AbstractC1723s abstractC1723s) {
            this.f7529a = abstractC1723s != null ? (Handler) C2445f.m17560e(handler) : null;
            this.f7530b = abstractC1723s;
        }

        /* renamed from: g */
        public /* synthetic */ void m20065h(Exception exc) {
            ((AbstractC1723s) C2476p0.m17387i(this.f7530b)).onAudioSinkError(exc);
        }

        /* renamed from: i */
        public /* synthetic */ void m20063j(String str, long j, long j2) {
            ((AbstractC1723s) C2476p0.m17387i(this.f7530b)).onAudioDecoderInitialized(str, j, j2);
        }

        /* renamed from: k */
        public /* synthetic */ void m20061l(String str) {
            ((AbstractC1723s) C2476p0.m17387i(this.f7530b)).onAudioDecoderReleased(str);
        }

        /* renamed from: m */
        public /* synthetic */ void m20059n(C1764d c1764d) {
            c1764d.m19833c();
            ((AbstractC1723s) C2476p0.m17387i(this.f7530b)).onAudioDisabled(c1764d);
        }

        /* renamed from: o */
        public /* synthetic */ void m20057p(C1764d c1764d) {
            ((AbstractC1723s) C2476p0.m17387i(this.f7530b)).onAudioEnabled(c1764d);
        }

        /* renamed from: q */
        public /* synthetic */ void m20055r(C2521v0 c2521v0, C1768g c1768g) {
            ((AbstractC1723s) C2476p0.m17387i(this.f7530b)).onAudioInputFormatChanged(c2521v0, c1768g);
        }

        /* renamed from: s */
        public /* synthetic */ void m20053t(long j) {
            ((AbstractC1723s) C2476p0.m17387i(this.f7530b)).onAudioPositionAdvancing(j);
        }

        /* renamed from: u */
        public /* synthetic */ void m20051v(boolean z) {
            ((AbstractC1723s) C2476p0.m17387i(this.f7530b)).onSkipSilenceEnabledChanged(z);
        }

        /* renamed from: w */
        public /* synthetic */ void m20049x(int i, long j, long j2) {
            ((AbstractC1723s) C2476p0.m17387i(this.f7530b)).onAudioUnderrun(i, j, j2);
        }

        /* renamed from: A */
        public void m20073A(final int i, final long j, final long j2) {
            Handler handler = this.f7529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.h
                    {
                        AbstractC1723s.C1724a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1723s.C1724a.this.m20049x(i, j, j2);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m20072a(final Exception exc) {
            Handler handler = this.f7529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.c
                    {
                        AbstractC1723s.C1724a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1723s.C1724a.this.m20065h(exc);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m20071b(final String str, final long j, final long j2) {
            Handler handler = this.f7529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.e
                    {
                        AbstractC1723s.C1724a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1723s.C1724a.this.m20063j(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m20070c(final String str) {
            Handler handler = this.f7529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.f
                    {
                        AbstractC1723s.C1724a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1723s.C1724a.this.m20061l(str);
                    }
                });
            }
        }

        /* renamed from: d */
        public void m20069d(final C1764d c1764d) {
            c1764d.m19833c();
            Handler handler = this.f7529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.b
                    {
                        AbstractC1723s.C1724a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1723s.C1724a.this.m20059n(c1764d);
                    }
                });
            }
        }

        /* renamed from: e */
        public void m20068e(final C1764d c1764d) {
            Handler handler = this.f7529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.i
                    {
                        AbstractC1723s.C1724a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1723s.C1724a.this.m20057p(c1764d);
                    }
                });
            }
        }

        /* renamed from: f */
        public void m20067f(final C2521v0 c2521v0, final C1768g c1768g) {
            Handler handler = this.f7529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.d
                    {
                        AbstractC1723s.C1724a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1723s.C1724a.this.m20055r(c2521v0, c1768g);
                    }
                });
            }
        }

        /* renamed from: y */
        public void m20048y(final long j) {
            Handler handler = this.f7529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.g
                    {
                        AbstractC1723s.C1724a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1723s.C1724a.this.m20053t(j);
                    }
                });
            }
        }

        /* renamed from: z */
        public void m20047z(final boolean z) {
            Handler handler = this.f7529a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.a
                    {
                        AbstractC1723s.C1724a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1723s.C1724a.this.m20051v(z);
                    }
                });
            }
        }
    }

    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioDecoderReleased(String str);

    void onAudioDisabled(C1764d c1764d);

    void onAudioEnabled(C1764d c1764d);

    @Deprecated
    void onAudioInputFormatChanged(C2521v0 c2521v0);

    void onAudioInputFormatChanged(C2521v0 c2521v0, C1768g c1768g);

    void onAudioPositionAdvancing(long j);

    void onAudioSinkError(Exception exc);

    void onAudioUnderrun(int i, long j, long j2);

    void onSkipSilenceEnabledChanged(boolean z);
}
