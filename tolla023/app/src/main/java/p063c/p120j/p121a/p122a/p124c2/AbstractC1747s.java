package p063c.p120j.p121a.p122a.p124c2;

import android.os.Handler;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1747s;
import p063c.p120j.p121a.p122a.p126e2.C1788d;
import p063c.p120j.p121a.p122a.p126e2.C1792g;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.c2.s */
/* loaded from: classes.dex */
public interface AbstractC1747s {

    /* renamed from: c.j.a.a.c2.s$a */
    /* loaded from: classes.dex */
    public static final class C1748a {

        /* renamed from: a */
        private final Handler f7557a;

        /* renamed from: b */
        private final AbstractC1747s f7558b;

        public C1748a(Handler handler, AbstractC1747s abstractC1747s) {
            this.f7557a = abstractC1747s != null ? (Handler) C2469f.m18567e(handler) : null;
            this.f7558b = abstractC1747s;
        }

        /* renamed from: g */
        public /* synthetic */ void m21072h(Exception exc) {
            ((AbstractC1747s) C2500p0.m18394i(this.f7558b)).onAudioSinkError(exc);
        }

        /* renamed from: i */
        public /* synthetic */ void m21070j(String str, long j, long j2) {
            ((AbstractC1747s) C2500p0.m18394i(this.f7558b)).onAudioDecoderInitialized(str, j, j2);
        }

        /* renamed from: k */
        public /* synthetic */ void m21068l(String str) {
            ((AbstractC1747s) C2500p0.m18394i(this.f7558b)).onAudioDecoderReleased(str);
        }

        /* renamed from: m */
        public /* synthetic */ void m21066n(C1788d c1788d) {
            c1788d.m20840c();
            ((AbstractC1747s) C2500p0.m18394i(this.f7558b)).onAudioDisabled(c1788d);
        }

        /* renamed from: o */
        public /* synthetic */ void m21064p(C1788d c1788d) {
            ((AbstractC1747s) C2500p0.m18394i(this.f7558b)).onAudioEnabled(c1788d);
        }

        /* renamed from: q */
        public /* synthetic */ void m21062r(C2545v0 c2545v0, C1792g c1792g) {
            ((AbstractC1747s) C2500p0.m18394i(this.f7558b)).onAudioInputFormatChanged(c2545v0, c1792g);
        }

        /* renamed from: s */
        public /* synthetic */ void m21060t(long j) {
            ((AbstractC1747s) C2500p0.m18394i(this.f7558b)).onAudioPositionAdvancing(j);
        }

        /* renamed from: u */
        public /* synthetic */ void m21058v(boolean z) {
            ((AbstractC1747s) C2500p0.m18394i(this.f7558b)).onSkipSilenceEnabledChanged(z);
        }

        /* renamed from: w */
        public /* synthetic */ void m21056x(int i, long j, long j2) {
            ((AbstractC1747s) C2500p0.m18394i(this.f7558b)).onAudioUnderrun(i, j, j2);
        }

        /* renamed from: A */
        public void m21080A(final int i, final long j, final long j2) {
            Handler handler = this.f7557a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.j.a.a.c2.h
                    {
                        AbstractC1747s.C1748a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1747s.C1748a.this.m21056x(i, j, j2);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m21079a(final Exception exc) {
            Handler handler = this.f7557a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.j.a.a.c2.c
                    {
                        AbstractC1747s.C1748a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1747s.C1748a.this.m21072h(exc);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m21078b(final String str, final long j, final long j2) {
            Handler handler = this.f7557a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.j.a.a.c2.e
                    {
                        AbstractC1747s.C1748a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1747s.C1748a.this.m21070j(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m21077c(final String str) {
            Handler handler = this.f7557a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.j.a.a.c2.f
                    {
                        AbstractC1747s.C1748a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1747s.C1748a.this.m21068l(str);
                    }
                });
            }
        }

        /* renamed from: d */
        public void m21076d(final C1788d c1788d) {
            c1788d.m20840c();
            Handler handler = this.f7557a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.j.a.a.c2.b
                    {
                        AbstractC1747s.C1748a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1747s.C1748a.this.m21066n(c1788d);
                    }
                });
            }
        }

        /* renamed from: e */
        public void m21075e(final C1788d c1788d) {
            Handler handler = this.f7557a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.j.a.a.c2.i
                    {
                        AbstractC1747s.C1748a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1747s.C1748a.this.m21064p(c1788d);
                    }
                });
            }
        }

        /* renamed from: f */
        public void m21074f(final C2545v0 c2545v0, final C1792g c1792g) {
            Handler handler = this.f7557a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.j.a.a.c2.d
                    {
                        AbstractC1747s.C1748a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1747s.C1748a.this.m21062r(c2545v0, c1792g);
                    }
                });
            }
        }

        /* renamed from: y */
        public void m21055y(final long j) {
            Handler handler = this.f7557a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.j.a.a.c2.g
                    {
                        AbstractC1747s.C1748a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1747s.C1748a.this.m21060t(j);
                    }
                });
            }
        }

        /* renamed from: z */
        public void m21054z(final boolean z) {
            Handler handler = this.f7557a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: c.j.a.a.c2.a
                    {
                        AbstractC1747s.C1748a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1747s.C1748a.this.m21058v(z);
                    }
                });
            }
        }
    }

    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioDecoderReleased(String str);

    void onAudioDisabled(C1788d c1788d);

    void onAudioEnabled(C1788d c1788d);

    @Deprecated
    void onAudioInputFormatChanged(C2545v0 c2545v0);

    void onAudioInputFormatChanged(C2545v0 c2545v0, C1792g c1792g);

    void onAudioPositionAdvancing(long j);

    void onAudioSinkError(Exception exc);

    void onAudioUnderrun(int i, long j, long j2);

    void onSkipSilenceEnabledChanged(boolean z);
}
