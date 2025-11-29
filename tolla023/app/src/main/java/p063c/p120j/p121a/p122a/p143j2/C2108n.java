package p063c.p120j.p121a.p122a.p143j2;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2504s;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.j2.n */
/* loaded from: classes.dex */
public final class C2108n extends MediaCodec.Callback {

    /* renamed from: b */
    private final HandlerThread f9109b;

    /* renamed from: c */
    private Handler f9110c;

    /* renamed from: h */
    private MediaFormat f9115h;

    /* renamed from: i */
    private MediaFormat f9116i;

    /* renamed from: j */
    private MediaCodec.CodecException f9117j;

    /* renamed from: k */
    private long f9118k;

    /* renamed from: l */
    private boolean f9119l;

    /* renamed from: m */
    private IllegalStateException f9120m;

    /* renamed from: a */
    private final Object f9108a = new Object();

    /* renamed from: d */
    private final C2504s f9111d = new C2504s();

    /* renamed from: e */
    private final C2504s f9112e = new C2504s();

    /* renamed from: f */
    private final ArrayDeque<MediaCodec.BufferInfo> f9113f = new ArrayDeque<>();

    /* renamed from: g */
    private final ArrayDeque<MediaFormat> f9114g = new ArrayDeque<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2108n(HandlerThread handlerThread) {
        this.f9109b = handlerThread;
    }

    /* renamed from: a */
    private void m19853a(MediaFormat mediaFormat) {
        this.f9112e.m18330a(-2);
        this.f9114g.add(mediaFormat);
    }

    /* renamed from: e */
    private void m19849e() {
        if (!this.f9114g.isEmpty()) {
            this.f9116i = this.f9114g.getLast();
        }
        this.f9111d.m18329b();
        this.f9112e.m18329b();
        this.f9113f.clear();
        this.f9114g.clear();
        this.f9117j = null;
    }

    /* renamed from: h */
    private boolean m19846h() {
        return this.f9118k > 0 || this.f9119l;
    }

    /* renamed from: k */
    private void m19843k() {
        m19842l();
        m19841m();
    }

    /* renamed from: l */
    private void m19842l() {
        IllegalStateException illegalStateException = this.f9120m;
        if (illegalStateException == null) {
            return;
        }
        this.f9120m = null;
        throw illegalStateException;
    }

    /* renamed from: m */
    private void m19841m() {
        MediaCodec.CodecException codecException = this.f9117j;
        if (codecException == null) {
            return;
        }
        this.f9117j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m19844j(Runnable runnable) {
        synchronized (this.f9108a) {
            m19839o(runnable);
        }
    }

    /* renamed from: o */
    private void m19839o(Runnable runnable) {
        if (this.f9119l) {
            return;
        }
        long j = this.f9118k - 1;
        this.f9118k = j;
        if (j > 0) {
            return;
        }
        if (j < 0) {
            m19838p(new IllegalStateException());
            return;
        }
        m19849e();
        try {
            runnable.run();
        } catch (IllegalStateException e) {
            m19838p(e);
        } catch (Exception e2) {
            m19838p(new IllegalStateException(e2));
        }
    }

    /* renamed from: p */
    private void m19838p(IllegalStateException illegalStateException) {
        synchronized (this.f9108a) {
            this.f9120m = illegalStateException;
        }
    }

    /* renamed from: b */
    public int m19852b() {
        synchronized (this.f9108a) {
            int i = -1;
            if (m19846h()) {
                return -1;
            }
            m19843k();
            if (!this.f9111d.m18327d()) {
                i = this.f9111d.m18326e();
            }
            return i;
        }
    }

    /* renamed from: c */
    public int m19851c(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f9108a) {
            if (m19846h()) {
                return -1;
            }
            m19843k();
            if (this.f9112e.m18327d()) {
                return -1;
            }
            int m18326e = this.f9112e.m18326e();
            if (m18326e >= 0) {
                C2469f.m18564h(this.f9115h);
                MediaCodec.BufferInfo remove = this.f9113f.remove();
                bufferInfo.set(remove.offset, remove.size, remove.presentationTimeUs, remove.flags);
            } else if (m18326e == -2) {
                this.f9115h = this.f9114g.remove();
            }
            return m18326e;
        }
    }

    /* renamed from: d */
    public void m19850d(final Runnable runnable) {
        synchronized (this.f9108a) {
            this.f9118k++;
            ((Handler) C2500p0.m18394i(this.f9110c)).post(new Runnable() { // from class: c.j.a.a.j2.d
                @Override // java.lang.Runnable
                public final void run() {
                    C2108n.this.m19844j(runnable);
                }
            });
        }
    }

    /* renamed from: f */
    public MediaFormat m19848f() {
        MediaFormat mediaFormat;
        synchronized (this.f9108a) {
            mediaFormat = this.f9115h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    /* renamed from: g */
    public void m19847g(MediaCodec mediaCodec) {
        C2469f.m18566f(this.f9110c == null);
        this.f9109b.start();
        Handler handler = new Handler(this.f9109b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f9110c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f9108a) {
            this.f9117j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.f9108a) {
            this.f9111d.m18330a(i);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f9108a) {
            MediaFormat mediaFormat = this.f9116i;
            if (mediaFormat != null) {
                m19853a(mediaFormat);
                this.f9116i = null;
            }
            this.f9112e.m18330a(i);
            this.f9113f.add(bufferInfo);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f9108a) {
            m19853a(mediaFormat);
            this.f9116i = null;
        }
    }

    /* renamed from: q */
    public void m19837q() {
        synchronized (this.f9108a) {
            this.f9119l = true;
            this.f9109b.quit();
            m19849e();
        }
    }
}
