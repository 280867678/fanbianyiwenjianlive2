package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.video.AbstractC4614z;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p124e2.C1746d;
import p063c.p118i.p119a.p120a.p124e2.C1750g;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.video.z */
/* loaded from: classes.dex */
public interface AbstractC4614z {

    /* renamed from: com.google.android.exoplayer2.video.z$a */
    /* loaded from: classes.dex */
    public static final class C4615a {

        /* renamed from: a */
        private final Handler f17814a;

        /* renamed from: b */
        private final AbstractC4614z f17815b;

        public C4615a(Handler handler, AbstractC4614z abstractC4614z) {
            this.f17814a = abstractC4614z != null ? (Handler) C2427f.m11766e(handler) : null;
            this.f17815b = abstractC4614z;
        }

        /* renamed from: g */
        public /* synthetic */ void mo15978h(String str, long j, long j2) {
            ((AbstractC4614z) C2458p0.m11962i(this.f17815b)).onVideoDecoderInitialized(str, j, j2);
        }

        /* renamed from: i */
        public /* synthetic */ void mo15979j(String str) {
            ((AbstractC4614z) C2458p0.m11962i(this.f17815b)).onVideoDecoderReleased(str);
        }

        /* renamed from: k */
        public /* synthetic */ void mo15980l(C1746d c1746d) {
            c1746d.mo7394c();
            ((AbstractC4614z) C2458p0.m11962i(this.f17815b)).onVideoDisabled(c1746d);
        }

        /* renamed from: m */
        public /* synthetic */ void mo15981n(int i, long j) {
            ((AbstractC4614z) C2458p0.m11962i(this.f17815b)).onDroppedFrames(i, j);
        }

        /* renamed from: o */
        public /* synthetic */ void mo15982p(C1746d c1746d) {
            ((AbstractC4614z) C2458p0.m11962i(this.f17815b)).onVideoEnabled(c1746d);
        }

        /* renamed from: q */
        public /* synthetic */ void mo15983r(C2503v0 c2503v0, C1750g c1750g) {
            ((AbstractC4614z) C2458p0.m11962i(this.f17815b)).onVideoInputFormatChanged(c2503v0, c1750g);
        }

        /* renamed from: s */
        public /* synthetic */ void mo15984t(Surface surface) {
            ((AbstractC4614z) C2458p0.m11962i(this.f17815b)).onRenderedFirstFrame(surface);
        }

        /* renamed from: u */
        public /* synthetic */ void mo15985v(long j, int i) {
            ((AbstractC4614z) C2458p0.m11962i(this.f17815b)).onVideoFrameProcessingOffset(j, i);
        }

        /* renamed from: w */
        public /* synthetic */ void mo15986x(int i, int i2, int i3, float f) {
            ((AbstractC4614z) C2458p0.m11962i(this.f17815b)).onVideoSizeChanged(i, i2, i3, f);
        }

        /* renamed from: A */
        public void mo15971A(final int i, final int i2, final int i3, final float f) {
            Handler handler = this.f17814a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.h
                    {
                        AbstractC4614z.C4615a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4614z.C4615a.this.mo15986x(i, i2, i3, f);
                    }
                });
            }
        }

        /* renamed from: a */
        public void mo15972a(final String str, final long j, final long j2) {
            Handler handler = this.f17814a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.f
                    {
                        AbstractC4614z.C4615a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4614z.C4615a.this.mo15978h(str, j, j2);
                    }
                });
            }
        }

        /* renamed from: b */
        public void mo15973b(final String str) {
            Handler handler = this.f17814a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.b
                    {
                        AbstractC4614z.C4615a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4614z.C4615a.this.mo15979j(str);
                    }
                });
            }
        }

        /* renamed from: c */
        public void mo15974c(final C1746d c1746d) {
            c1746d.mo7394c();
            Handler handler = this.f17814a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.a
                    {
                        AbstractC4614z.C4615a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4614z.C4615a.this.mo15980l(c1746d);
                    }
                });
            }
        }

        /* renamed from: d */
        public void mo15975d(final int i, final long j) {
            Handler handler = this.f17814a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.e
                    {
                        AbstractC4614z.C4615a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4614z.C4615a.this.mo15981n(i, j);
                    }
                });
            }
        }

        /* renamed from: e */
        public void mo15976e(final C1746d c1746d) {
            Handler handler = this.f17814a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.c
                    {
                        AbstractC4614z.C4615a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4614z.C4615a.this.mo15982p(c1746d);
                    }
                });
            }
        }

        /* renamed from: f */
        public void mo15977f(final C2503v0 c2503v0, final C1750g c1750g) {
            Handler handler = this.f17814a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.g
                    {
                        AbstractC4614z.C4615a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4614z.C4615a.this.mo15983r(c2503v0, c1750g);
                    }
                });
            }
        }

        /* renamed from: y */
        public void mo15987y(final Surface surface) {
            Handler handler = this.f17814a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.d
                    {
                        AbstractC4614z.C4615a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4614z.C4615a.this.mo15984t(surface);
                    }
                });
            }
        }

        /* renamed from: z */
        public void mo15988z(final long j, final int i) {
            Handler handler = this.f17814a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.google.android.exoplayer2.video.i
                    {
                        AbstractC4614z.C4615a.this = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4614z.C4615a.this.mo15985v(j, i);
                    }
                });
            }
        }
    }

    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(Surface surface);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDecoderReleased(String str);

    void onVideoDisabled(C1746d c1746d);

    void onVideoEnabled(C1746d c1746d);

    void onVideoFrameProcessingOffset(long j, int i);

    @Deprecated
    void onVideoInputFormatChanged(C2503v0 c2503v0);

    void onVideoInputFormatChanged(C2503v0 c2503v0, C1750g c1750g);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
