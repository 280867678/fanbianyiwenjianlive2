package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.video.AbstractC4709z;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p126e2.C1788d;
import p063c.p120j.p121a.p122a.p126e2.C1792g;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.video.z */
/* loaded from: classes.dex */
public interface AbstractC4709z {

    /* renamed from: com.google.android.exoplayer2.video.z$a */
    /* loaded from: classes.dex */
    public static final class C4710a {

        /* renamed from: a */
        private final Handler f18000a;

        /* renamed from: b */
        private final AbstractC4709z f18001b;

        public C4710a(Handler handler, AbstractC4709z abstractC4709z) {
            this.f18000a = abstractC4709z != null ? (Handler) C2469f.m18567e(handler) : null;
            this.f18001b = abstractC4709z;
        }

        /* renamed from: g */
        public /* synthetic */ void m11688h(String str, long j, long j2) {
            ((AbstractC4709z) C2500p0.m18394i(this.f18001b)).onVideoDecoderInitialized(str, j, j2);
        }

        /* renamed from: i */
        public /* synthetic */ void m11686j(String str) {
            ((AbstractC4709z) C2500p0.m18394i(this.f18001b)).onVideoDecoderReleased(str);
        }

        /* renamed from: k */
        public /* synthetic */ void m11684l(C1788d c1788d) {
            c1788d.m20840c();
            ((AbstractC4709z) C2500p0.m18394i(this.f18001b)).onVideoDisabled(c1788d);
        }

        /* renamed from: m */
        public /* synthetic */ void m11682n(int i, long j) {
            ((AbstractC4709z) C2500p0.m18394i(this.f18001b)).onDroppedFrames(i, j);
        }

        /* renamed from: o */
        public /* synthetic */ void m11680p(C1788d c1788d) {
            ((AbstractC4709z) C2500p0.m18394i(this.f18001b)).onVideoEnabled(c1788d);
        }

        /* renamed from: q */
        public /* synthetic */ void m11678r(C2545v0 c2545v0, C1792g c1792g) {
            ((AbstractC4709z) C2500p0.m18394i(this.f18001b)).onVideoInputFormatChanged(c2545v0, c1792g);
        }

        /* renamed from: s */
        public /* synthetic */ void m11676t(Surface surface) {
            ((AbstractC4709z) C2500p0.m18394i(this.f18001b)).onRenderedFirstFrame(surface);
        }

        /* renamed from: u */
        public /* synthetic */ void m11674v(long j, int i) {
            ((AbstractC4709z) C2500p0.m18394i(this.f18001b)).onVideoFrameProcessingOffset(j, i);
        }

        /* renamed from: w */
        public /* synthetic */ void m11672x(int i, int i2, int i3, float f) {
            ((AbstractC4709z) C2500p0.m18394i(this.f18001b)).onVideoSizeChanged(i, i2, i3, f);
        }

        /* renamed from: A */
        public void m11696A(final int i, final int i2, final int i3, final float f) {
            Handler handler = this.f18000a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.h
                    {
                        AbstractC4709z.C4710a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4709z.C4710a.this.m11672x(i, i2, i3, f);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m11695a(final String str, final long j, final long j2) {
            Handler handler = this.f18000a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f
                    {
                        AbstractC4709z.C4710a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4709z.C4710a.this.m11688h(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m11694b(final String str) {
            Handler handler = this.f18000a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.b
                    {
                        AbstractC4709z.C4710a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4709z.C4710a.this.m11686j(str);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m11693c(final C1788d c1788d) {
            c1788d.m20840c();
            Handler handler = this.f18000a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.a
                    {
                        AbstractC4709z.C4710a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4709z.C4710a.this.m11684l(c1788d);
                    }
                });
            }
        }

        /* renamed from: d */
        public void m11692d(final int i, final long j) {
            Handler handler = this.f18000a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.e
                    {
                        AbstractC4709z.C4710a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4709z.C4710a.this.m11682n(i, j);
                    }
                });
            }
        }

        /* renamed from: e */
        public void m11691e(final C1788d c1788d) {
            Handler handler = this.f18000a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.c
                    {
                        AbstractC4709z.C4710a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4709z.C4710a.this.m11680p(c1788d);
                    }
                });
            }
        }

        /* renamed from: f */
        public void m11690f(final C2545v0 c2545v0, final C1792g c1792g) {
            Handler handler = this.f18000a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.g
                    {
                        AbstractC4709z.C4710a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4709z.C4710a.this.m11678r(c2545v0, c1792g);
                    }
                });
            }
        }

        /* renamed from: y */
        public void m11671y(final Surface surface) {
            Handler handler = this.f18000a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.d
                    {
                        AbstractC4709z.C4710a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4709z.C4710a.this.m11676t(surface);
                    }
                });
            }
        }

        /* renamed from: z */
        public void m11670z(final long j, final int i) {
            Handler handler = this.f18000a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.i
                    {
                        AbstractC4709z.C4710a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4709z.C4710a.this.m11674v(j, i);
                    }
                });
            }
        }
    }

    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(Surface surface);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDecoderReleased(String str);

    void onVideoDisabled(C1788d c1788d);

    void onVideoEnabled(C1788d c1788d);

    void onVideoFrameProcessingOffset(long j, int i);

    @Deprecated
    void onVideoInputFormatChanged(C2545v0 c2545v0);

    void onVideoInputFormatChanged(C2545v0 c2545v0, C1792g c1792g);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
