package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2480s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.j2.n */
/* loaded from: classes.dex */
public final class C2084n extends MediaCodec.Callback {

    /* renamed from: b */
    private final HandlerThread f9081b;

    /* renamed from: c */
    private Handler f9082c;

    /* renamed from: h */
    private MediaFormat f9087h;

    /* renamed from: i */
    private MediaFormat f9088i;

    /* renamed from: j */
    private MediaCodec.CodecException f9089j;

    /* renamed from: k */
    private long f9090k;

    /* renamed from: l */
    private boolean f9091l;

    /* renamed from: m */
    private IllegalStateException f9092m;

    /* renamed from: a */
    private final Object f9080a = new Object();

    /* renamed from: d */
    private final C2480s f9083d = new C2480s();

    /* renamed from: e */
    private final C2480s f9084e = new C2480s();

    /* renamed from: f */
    private final ArrayDeque<MediaCodec.BufferInfo> f9085f = new ArrayDeque<>();

    /* renamed from: g */
    private final ArrayDeque<MediaFormat> f9086g = new ArrayDeque<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2084n(HandlerThread handlerThread) {
        this.f9081b = handlerThread;
    }

    /* renamed from: a */
    private void m18846a(MediaFormat mediaFormat) {
        this.f9084e.m17323a(-2);
        this.f9086g.add(mediaFormat);
    }

    /* renamed from: e */
    private void m18842e() {
        if (!this.f9086g.isEmpty()) {
            this.f9088i = this.f9086g.getLast();
        }
        this.f9083d.m17322b();
        this.f9084e.m17322b();
        this.f9085f.clear();
        this.f9086g.clear();
        this.f9089j = null;
    }

    /* renamed from: h */
    private boolean m18839h() {
        return this.f9090k > 0 || this.f9091l;
    }

    /* renamed from: k */
    private void m18836k() {
        m18835l();
        m18834m();
    }

    /* renamed from: l */
    private void m18835l() {
        IllegalStateException illegalStateException = this.f9092m;
        if (illegalStateException == null) {
            return;
        }
        this.f9092m = null;
        throw illegalStateException;
    }

    /* renamed from: m */
    private void m18834m() {
        MediaCodec.CodecException codecException = this.f9089j;
        if (codecException == null) {
            return;
        }
        this.f9089j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m18837j(Runnable runnable) {
        synchronized (this.f9080a) {
            m18832o(runnable);
        }
    }

    /* renamed from: o */
    private void m18832o(Runnable runnable) {
        if (this.f9091l) {
            return;
        }
        long j = this.f9090k - 1;
        this.f9090k = j;
        if (j > 0) {
            return;
        }
        if (j < 0) {
            m18831p(new IllegalStateException());
            return;
        }
        m18842e();
        try {
            runnable.run();
        } catch (IllegalStateException e) {
            m18831p(e);
        } catch (Exception e2) {
            m18831p(new IllegalStateException(e2));
        }
    }

    /* renamed from: p */
    private void m18831p(IllegalStateException illegalStateException) {
        synchronized (this.f9080a) {
            this.f9092m = illegalStateException;
        }
    }

    /* renamed from: b */
    public int m18845b() {
        synchronized (this.f9080a) {
            int i = -1;
            if (m18839h()) {
                return -1;
            }
            m18836k();
            if (!this.f9083d.m17320d()) {
                i = this.f9083d.m17319e();
            }
            return i;
        }
    }

    /* renamed from: c */
    public int m18844c(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f9080a) {
            if (m18839h()) {
                return -1;
            }
            m18836k();
            if (this.f9084e.m17320d()) {
                return -1;
            }
            int m17319e = this.f9084e.m17319e();
            if (m17319e >= 0) {
                C2445f.m17557h(this.f9087h);
                MediaCodec.BufferInfo remove = this.f9085f.remove();
                bufferInfo.set(remove.offset, remove.size, remove.presentationTimeUs, remove.flags);
            } else if (m17319e == -2) {
                this.f9087h = this.f9086g.remove();
            }
            return m17319e;
        }
    }

    /* renamed from: d */
    public void m18843d(final Runnable runnable) {
        synchronized (this.f9080a) {
            this.f9090k++;
            ((Handler) C2476p0.m17387i(this.f9082c)).post(new Runnable() { // from class: c.i.a.a.j2.d
                @Override // java.lang.Runnable
                public final void run() {
                    C2084n.this.m18837j(runnable);
                }
            });
        }
    }

    /* renamed from: f */
    public MediaFormat m18841f() {
        MediaFormat mediaFormat;
        synchronized (this.f9080a) {
            mediaFormat = this.f9087h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    /* renamed from: g */
    public void m18840g(MediaCodec mediaCodec) {
        C2445f.m17559f(this.f9082c == null);
        this.f9081b.start();
        Handler handler = new Handler(this.f9081b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f9082c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f9080a) {
            this.f9089j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.f9080a) {
            this.f9083d.m17323a(i);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f9080a) {
            MediaFormat mediaFormat = this.f9088i;
            if (mediaFormat != null) {
                m18846a(mediaFormat);
                this.f9088i = null;
            }
            this.f9084e.m17323a(i);
            this.f9085f.add(bufferInfo);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f9080a) {
            m18846a(mediaFormat);
            this.f9088i = null;
        }
    }

    /* renamed from: q */
    public void m18830q() {
        synchronized (this.f9080a) {
            this.f9091l = true;
            this.f9081b.quit();
            m18842e();
        }
    }
}
