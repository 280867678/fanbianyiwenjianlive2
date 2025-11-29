package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.video.AbstractC4636z;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p124e2.C1764d;
import p063c.p118i.p119a.p120a.p124e2.C1768g;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.video.z */
/* loaded from: classes.dex */
public interface AbstractC4636z {

    /* renamed from: com.google.android.exoplayer2.video.z$a */
    /* loaded from: classes.dex */
    public static final class C4637a {

        /* renamed from: a */
        private final Handler f17827a;

        /* renamed from: b */
        private final AbstractC4636z f17828b;

        public C4637a(Handler handler, AbstractC4636z abstractC4636z) {
            this.f17827a = abstractC4636z != null ? (Handler) C2445f.m17560e(handler) : null;
            this.f17828b = abstractC4636z;
        }

        /* renamed from: g */
        public /* synthetic */ void m10778h(String str, long j, long j2) {
            ((AbstractC4636z) C2476p0.m17387i(this.f17828b)).onVideoDecoderInitialized(str, j, j2);
        }

        /* renamed from: i */
        public /* synthetic */ void m10776j(String str) {
            ((AbstractC4636z) C2476p0.m17387i(this.f17828b)).onVideoDecoderReleased(str);
        }

        /* renamed from: k */
        public /* synthetic */ void m10774l(C1764d c1764d) {
            c1764d.m19833c();
            ((AbstractC4636z) C2476p0.m17387i(this.f17828b)).onVideoDisabled(c1764d);
        }

        /* renamed from: m */
        public /* synthetic */ void m10772n(int i, long j) {
            ((AbstractC4636z) C2476p0.m17387i(this.f17828b)).onDroppedFrames(i, j);
        }

        /* renamed from: o */
        public /* synthetic */ void m10770p(C1764d c1764d) {
            ((AbstractC4636z) C2476p0.m17387i(this.f17828b)).onVideoEnabled(c1764d);
        }

        /* renamed from: q */
        public /* synthetic */ void m10768r(C2521v0 c2521v0, C1768g c1768g) {
            ((AbstractC4636z) C2476p0.m17387i(this.f17828b)).onVideoInputFormatChanged(c2521v0, c1768g);
        }

        /* renamed from: s */
        public /* synthetic */ void m10766t(Surface surface) {
            ((AbstractC4636z) C2476p0.m17387i(this.f17828b)).onRenderedFirstFrame(surface);
        }

        /* renamed from: u */
        public /* synthetic */ void m10764v(long j, int i) {
            ((AbstractC4636z) C2476p0.m17387i(this.f17828b)).onVideoFrameProcessingOffset(j, i);
        }

        /* renamed from: w */
        public /* synthetic */ void m10762x(int i, int i2, int i3, float f) {
            ((AbstractC4636z) C2476p0.m17387i(this.f17828b)).onVideoSizeChanged(i, i2, i3, f);
        }

        /* renamed from: A */
        public void m10786A(final int i, final int i2, final int i3, final float f) {
            Handler handler = this.f17827a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.h
                    {
                        AbstractC4636z.C4637a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4636z.C4637a.this.m10762x(i, i2, i3, f);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m10785a(final String str, final long j, final long j2) {
            Handler handler = this.f17827a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f
                    {
                        AbstractC4636z.C4637a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4636z.C4637a.this.m10778h(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m10784b(final String str) {
            Handler handler = this.f17827a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.b
                    {
                        AbstractC4636z.C4637a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4636z.C4637a.this.m10776j(str);
                    }
                });
            }
        }

        /* renamed from: c */
        public void m10783c(final C1764d c1764d) {
            c1764d.m19833c();
            Handler handler = this.f17827a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.a
                    {
                        AbstractC4636z.C4637a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4636z.C4637a.this.m10774l(c1764d);
                    }
                });
            }
        }

        /* renamed from: d */
        public void m10782d(final int i, final long j) {
            Handler handler = this.f17827a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.e
                    {
                        AbstractC4636z.C4637a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4636z.C4637a.this.m10772n(i, j);
                    }
                });
            }
        }

        /* renamed from: e */
        public void m10781e(final C1764d c1764d) {
            Handler handler = this.f17827a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.c
                    {
                        AbstractC4636z.C4637a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4636z.C4637a.this.m10770p(c1764d);
                    }
                });
            }
        }

        /* renamed from: f */
        public void m10780f(final C2521v0 c2521v0, final C1768g c1768g) {
            Handler handler = this.f17827a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.g
                    {
                        AbstractC4636z.C4637a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4636z.C4637a.this.m10768r(c2521v0, c1768g);
                    }
                });
            }
        }

        /* renamed from: y */
        public void m10761y(final Surface surface) {
            Handler handler = this.f17827a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.d
                    {
                        AbstractC4636z.C4637a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4636z.C4637a.this.m10766t(surface);
                    }
                });
            }
        }

        /* renamed from: z */
        public void m10760z(final long j, final int i) {
            Handler handler = this.f17827a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.i
                    {
                        AbstractC4636z.C4637a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4636z.C4637a.this.m10764v(j, i);
                    }
                });
            }
        }
    }

    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(Surface surface);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDecoderReleased(String str);

    void onVideoDisabled(C1764d c1764d);

    void onVideoEnabled(C1764d c1764d);

    void onVideoFrameProcessingOffset(long j, int i);

    @Deprecated
    void onVideoInputFormatChanged(C2521v0 c2521v0);

    void onVideoInputFormatChanged(C2521v0 c2521v0, C1768g c1768g);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
