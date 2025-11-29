package p063c.p118i.p119a.p120a.p122c2;

import android.os.Handler;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1705s;
import p063c.p118i.p119a.p120a.p124e2.C1746d;
import p063c.p118i.p119a.p120a.p124e2.C1750g;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.c2.s */
/* loaded from: classes.dex */
public interface AbstractC1705s {

    /* renamed from: c.i.a.a.c2.s$a */
    /* loaded from: classes.dex */
    public static final class C1706a {

        /* renamed from: a */
        private final Handler f7523a;

        /* renamed from: b */
        private final AbstractC1705s f7524b;

        public C1706a(Handler handler, AbstractC1705s abstractC1705s) {
            this.f7523a = abstractC1705s != null ? (Handler) C2427f.m11766e(handler) : null;
            this.f7524b = abstractC1705s;
        }

        /* renamed from: g */
        public /* synthetic */ void mo7245h(Exception exc) {
            ((AbstractC1705s) C2458p0.m11962i(this.f7524b)).onAudioSinkError(exc);
        }

        /* renamed from: i */
        public /* synthetic */ void mo7246j(String str, long j, long j2) {
            ((AbstractC1705s) C2458p0.m11962i(this.f7524b)).onAudioDecoderInitialized(str, j, j2);
        }

        /* renamed from: k */
        public /* synthetic */ void mo7247l(String str) {
            ((AbstractC1705s) C2458p0.m11962i(this.f7524b)).onAudioDecoderReleased(str);
        }

        /* renamed from: m */
        public /* synthetic */ void mo7248n(C1746d c1746d) {
            c1746d.mo7394c();
            ((AbstractC1705s) C2458p0.m11962i(this.f7524b)).onAudioDisabled(c1746d);
        }

        /* renamed from: o */
        public /* synthetic */ void mo7249p(C1746d c1746d) {
            ((AbstractC1705s) C2458p0.m11962i(this.f7524b)).onAudioEnabled(c1746d);
        }

        /* renamed from: q */
        public /* synthetic */ void mo7250r(C2503v0 c2503v0, C1750g c1750g) {
            ((AbstractC1705s) C2458p0.m11962i(this.f7524b)).onAudioInputFormatChanged(c2503v0, c1750g);
        }

        /* renamed from: s */
        public /* synthetic */ void mo7251t(long j) {
            ((AbstractC1705s) C2458p0.m11962i(this.f7524b)).onAudioPositionAdvancing(j);
        }

        /* renamed from: u */
        public /* synthetic */ void mo7252v(boolean z) {
            ((AbstractC1705s) C2458p0.m11962i(this.f7524b)).onSkipSilenceEnabledChanged(z);
        }

        /* renamed from: w */
        public /* synthetic */ void mo7253x(int i, long j, long j2) {
            ((AbstractC1705s) C2458p0.m11962i(this.f7524b)).onAudioUnderrun(i, j, j2);
        }

        /* renamed from: A */
        public void mo7238A(final int i, final long j, final long j2) {
            Handler handler = this.f7523a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.h
                    {
                        AbstractC1705s.C1706a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1705s.C1706a.this.mo7253x(i, j, j2);
                    }
                });
            }
        }

        /* renamed from: a */
        public void mo7239a(final Exception exc) {
            Handler handler = this.f7523a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.c
                    {
                        AbstractC1705s.C1706a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1705s.C1706a.this.mo7245h(exc);
                    }
                });
            }
        }

        /* renamed from: b */
        public void mo7240b(final String str, final long j, final long j2) {
            Handler handler = this.f7523a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.e
                    {
                        AbstractC1705s.C1706a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1705s.C1706a.this.mo7246j(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: c */
        public void mo7241c(final String str) {
            Handler handler = this.f7523a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.f
                    {
                        AbstractC1705s.C1706a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1705s.C1706a.this.mo7247l(str);
                    }
                });
            }
        }

        /* renamed from: d */
        public void mo7242d(final C1746d c1746d) {
            c1746d.mo7394c();
            Handler handler = this.f7523a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.b
                    {
                        AbstractC1705s.C1706a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1705s.C1706a.this.mo7248n(c1746d);
                    }
                });
            }
        }

        /* renamed from: e */
        public void mo7243e(final C1746d c1746d) {
            Handler handler = this.f7523a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.i
                    {
                        AbstractC1705s.C1706a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1705s.C1706a.this.mo7249p(c1746d);
                    }
                });
            }
        }

        /* renamed from: f */
        public void mo7244f(final C2503v0 c2503v0, final C1750g c1750g) {
            Handler handler = this.f7523a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.d
                    {
                        AbstractC1705s.C1706a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1705s.C1706a.this.mo7250r(c2503v0, c1750g);
                    }
                });
            }
        }

        /* renamed from: y */
        public void mo7254y(final long j) {
            Handler handler = this.f7523a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.g
                    {
                        AbstractC1705s.C1706a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1705s.C1706a.this.mo7251t(j);
                    }
                });
            }
        }

        /* renamed from: z */
        public void mo7255z(final boolean z) {
            Handler handler = this.f7523a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.i.a.a.c2.a
                    {
                        AbstractC1705s.C1706a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1705s.C1706a.this.mo7252v(z);
                    }
                });
            }
        }
    }

    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioDecoderReleased(String str);

    void onAudioDisabled(C1746d c1746d);

    void onAudioEnabled(C1746d c1746d);

    @Deprecated
    void onAudioInputFormatChanged(C2503v0 c2503v0);

    void onAudioInputFormatChanged(C2503v0 c2503v0, C1750g c1750g);

    void onAudioPositionAdvancing(long j);

    void onAudioSinkError(Exception exc);

    void onAudioUnderrun(int i, long j, long j2);

    void onSkipSilenceEnabledChanged(boolean z);
}
