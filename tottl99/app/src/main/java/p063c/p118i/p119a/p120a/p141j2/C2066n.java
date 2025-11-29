package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2462s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.j2.n */
/* loaded from: classes.dex */
public final class C2066n extends MediaCodec.Callback {

    /* renamed from: b */
    private final HandlerThread f9075b;

    /* renamed from: c */
    private Handler f9076c;

    /* renamed from: h */
    private MediaFormat f9081h;

    /* renamed from: i */
    private MediaFormat f9082i;

    /* renamed from: j */
    private MediaCodec.CodecException f9083j;

    /* renamed from: k */
    private long f9084k;

    /* renamed from: l */
    private boolean f9085l;

    /* renamed from: m */
    private IllegalStateException f9086m;

    /* renamed from: a */
    private final Object f9074a = new Object();

    /* renamed from: d */
    private final C2462s f9077d = new C2462s();

    /* renamed from: e */
    private final C2462s f9078e = new C2462s();

    /* renamed from: f */
    private final ArrayDeque<MediaCodec.BufferInfo> f9079f = new ArrayDeque<>();

    /* renamed from: g */
    private final ArrayDeque<MediaFormat> f9080g = new ArrayDeque<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2066n(HandlerThread handlerThread) {
        this.f9075b = handlerThread;
    }

    /* renamed from: a */
    private void m9931a(MediaFormat mediaFormat) {
        this.f9078e.mo8970a(-2);
        this.f9080g.add(mediaFormat);
    }

    /* renamed from: e */
    private void m9932e() {
        if (!this.f9080g.isEmpty()) {
            this.f9082i = this.f9080g.getLast();
        }
        this.f9077d.mo8971b();
        this.f9078e.mo8971b();
        this.f9079f.clear();
        this.f9080g.clear();
        this.f9083j = null;
    }

    /* renamed from: h */
    private boolean m9933h() {
        return this.f9084k > 0 || this.f9085l;
    }

    /* renamed from: k */
    private void m9935k() {
        m9936l();
        m9937m();
    }

    /* renamed from: l */
    private void m9936l() {
        IllegalStateException illegalStateException = this.f9086m;
        if (illegalStateException == null) {
            return;
        }
        this.f9086m = null;
        throw illegalStateException;
    }

    /* renamed from: m */
    private void m9937m() {
        MediaCodec.CodecException codecException = this.f9083j;
        if (codecException == null) {
            return;
        }
        this.f9083j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void mo7904j(Runnable runnable) {
        synchronized (this.f9074a) {
            m9939o(runnable);
        }
    }

    /* renamed from: o */
    private void m9939o(Runnable runnable) {
        if (this.f9085l) {
            return;
        }
        long j = this.f9084k - 1;
        this.f9084k = j;
        if (j > 0) {
            return;
        }
        if (j < 0) {
            m9940p(new IllegalStateException());
            return;
        }
        m9932e();
        try {
            runnable.run();
        } catch (IllegalStateException e) {
            m9940p(e);
        } catch (Exception e2) {
            m9940p(new IllegalStateException(e2));
        }
    }

    /* renamed from: p */
    private void m9940p(IllegalStateException illegalStateException) {
        synchronized (this.f9074a) {
            this.f9086m = illegalStateException;
        }
    }

    /* renamed from: b */
    public int mo7899b() {
        synchronized (this.f9074a) {
            int i = -1;
            if (m9933h()) {
                return -1;
            }
            m9935k();
            if (!this.f9077d.mo8972d()) {
                i = this.f9077d.mo8973e();
            }
            return i;
        }
    }

    /* renamed from: c */
    public int mo7900c(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f9074a) {
            if (m9933h()) {
                return -1;
            }
            m9935k();
            if (this.f9078e.mo8972d()) {
                return -1;
            }
            int mo8973e = this.f9078e.mo8973e();
            if (mo8973e >= 0) {
                C2427f.m11769h(this.f9081h);
                MediaCodec.BufferInfo remove = this.f9079f.remove();
                bufferInfo.set(remove.offset, remove.size, remove.presentationTimeUs, remove.flags);
            } else if (mo8973e == -2) {
                this.f9081h = this.f9080g.remove();
            }
            return mo8973e;
        }
    }

    /* renamed from: d */
    public void mo7901d(final Runnable runnable) {
        synchronized (this.f9074a) {
            this.f9084k++;
            ((Handler) C2458p0.m11962i(this.f9076c)).post(new Runnable() { // from class: c.i.a.a.j2.d
                @Override // java.lang.Runnable
                public final void run() {
                    C2066n.this.mo7904j(runnable);
                }
            });
        }
    }

    /* renamed from: f */
    public MediaFormat mo7902f() {
        MediaFormat mediaFormat;
        synchronized (this.f9074a) {
            mediaFormat = this.f9081h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    /* renamed from: g */
    public void mo7903g(MediaCodec mediaCodec) {
        C2427f.m11767f(this.f9076c == null);
        this.f9075b.start();
        Handler handler = new Handler(this.f9075b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f9076c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f9074a) {
            this.f9083j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.f9074a) {
            this.f9077d.mo8970a(i);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f9074a) {
            MediaFormat mediaFormat = this.f9082i;
            if (mediaFormat != null) {
                m9931a(mediaFormat);
                this.f9082i = null;
            }
            this.f9078e.mo8970a(i);
            this.f9079f.add(bufferInfo);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f9074a) {
            m9931a(mediaFormat);
            this.f9082i = null;
        }
    }

    /* renamed from: q */
    public void mo7909q() {
        synchronized (this.f9074a) {
            this.f9085l = true;
            this.f9075b.quit();
            m9932e();
        }
    }
}
