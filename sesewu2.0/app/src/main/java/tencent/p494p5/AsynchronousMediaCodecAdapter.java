package tencent.p494p5;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Objects;
import tencent.p060b9.Supplier;
import tencent.p494p5.C4282n;
import tencent.p494p5.MediaCodecAdapter;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.IntArrayQueue;
import tencent.p803z4.CryptoInfo;
import tencent.p805z6.MediaCodecVideoRenderer;

/* renamed from: tencent.p5.l */
/* loaded from: classes.dex */
public final class AsynchronousMediaCodecAdapter implements MediaCodecAdapter {

    /* renamed from: a */
    public final MediaCodec f16962a;

    /* renamed from: b */
    public final AsynchronousMediaCodecCallback f16963b;

    /* renamed from: c */
    public final C4282n f16964c;

    /* renamed from: d */
    public final boolean f16965d;

    /* renamed from: e */
    public boolean f16966e;

    /* renamed from: f */
    public int f16967f = 0;

    /* compiled from: AsynchronousMediaCodecAdapter.java */
    /* renamed from: tencent.p5.l$b */
    /* loaded from: classes.dex */
    public static final class C4281b implements MediaCodecAdapter.AbstractC4285b {

        /* renamed from: b */
        public final Supplier<HandlerThread> f16968b;

        /* renamed from: c */
        public final Supplier<HandlerThread> f16969c;

        /* renamed from: d */
        public final boolean f16970d;

        /* renamed from: e */
        public final boolean f16971e;

        public C4281b(final int i, boolean z, boolean z2) {
            Supplier<HandlerThread> aVar = new Supplier() { // from class: tencent.p5.a
                @Override // tencent.p060b9.Supplier
                public final Object get() {
                    return new HandlerThread(AsynchronousMediaCodecAdapter.m5030o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
                }
            };
            Supplier<HandlerThread> bVar = new Supplier() { // from class: tencent.p5.b
                @Override // tencent.p060b9.Supplier
                public final Object get() {
                    return new HandlerThread(AsynchronousMediaCodecAdapter.m5030o(i, "ExoPlayer:MediaCodecQueueingThread:"));
                }
            };
            this.f16968b = aVar;
            this.f16969c = bVar;
            this.f16970d = z;
            this.f16971e = z2;
        }

        /* renamed from: b */
        public AsynchronousMediaCodecAdapter mo4952a(MediaCodecAdapter.C4284a aVar) {
            Exception e;
            MediaCodec mediaCodec;
            AsynchronousMediaCodecAdapter lVar;
            String str = aVar.f17006a.f17011a;
            AsynchronousMediaCodecAdapter lVar2 = null;
            try {
                String valueOf = String.valueOf(str);
                C5817h0.m2466d(valueOf.length() != 0 ? "createCodec:".concat(valueOf) : new String("createCodec:"));
                mediaCodec = MediaCodec.createByCodecName(str);
                try {
                    lVar = new AsynchronousMediaCodecAdapter(mediaCodec, this.f16968b.get(), this.f16969c.get(), this.f16970d, this.f16971e, null);
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                mediaCodec = null;
            }
            try {
                C5817h0.m2519E();
                C5817h0.m2466d("configureCodec");
                AsynchronousMediaCodecAdapter.m5031n(lVar, aVar.f17007b, aVar.f17008c, aVar.f17009d, 0);
                C5817h0.m2519E();
                C5817h0.m2466d("startCodec");
                C4282n nVar = lVar.f16964c;
                if (!nVar.f16980g) {
                    nVar.f16975b.start();
                    nVar.f16976c = new AsynchronousMediaCodecBufferEnqueuer(nVar, nVar.f16975b.getLooper());
                    nVar.f16980g = true;
                }
                lVar.f16962a.start();
                lVar.f16967f = 2;
                C5817h0.m2519E();
                return lVar;
            } catch (Exception e4) {
                e = e4;
                lVar2 = lVar;
                if (lVar2 != null) {
                    lVar2.release();
                } else if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            }
        }
    }

    public AsynchronousMediaCodecAdapter(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z, boolean z2, C4280a aVar) {
        this.f16962a = mediaCodec;
        this.f16963b = new AsynchronousMediaCodecCallback(handlerThread);
        this.f16964c = new C4282n(mediaCodec, handlerThread2, z);
        this.f16965d = z2;
    }

    /* renamed from: n */
    public static void m5031n(AsynchronousMediaCodecAdapter lVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        AsynchronousMediaCodecCallback oVar = lVar.f16963b;
        MediaCodec mediaCodec = lVar.f16962a;
        C5817h0.m2426r(oVar.f16989c == null);
        oVar.f16988b.start();
        Handler handler = new Handler(oVar.f16988b.getLooper());
        mediaCodec.setCallback(oVar, handler);
        oVar.f16989c = handler;
        lVar.f16962a.configure(mediaFormat, surface, mediaCrypto, i);
        lVar.f16967f = 1;
    }

    /* renamed from: o */
    public static String m5030o(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: a */
    public int mo4965a(MediaCodec.BufferInfo bufferInfo) {
        int i;
        AsynchronousMediaCodecCallback oVar = this.f16963b;
        synchronized (oVar.f16987a) {
            i = -1;
            if (!oVar.m5020b()) {
                IllegalStateException illegalStateException = oVar.f16999m;
                if (illegalStateException == null) {
                    MediaCodec.CodecException codecException = oVar.f16996j;
                    if (codecException == null) {
                        IntArrayQueue sVar = oVar.f16991e;
                        if (!(sVar.f26377c == 0)) {
                            i = sVar.m592b();
                            if (i >= 0) {
                                C5817h0.m2418v(oVar.f16994h);
                                MediaCodec.BufferInfo remove = oVar.f16992f.remove();
                                bufferInfo.set(remove.offset, remove.size, remove.presentationTimeUs, remove.flags);
                            } else if (i == -2) {
                                oVar.f16994h = oVar.f16993g.remove();
                            }
                        }
                    } else {
                        oVar.f16996j = null;
                        throw codecException;
                    }
                } else {
                    oVar.f16999m = null;
                    throw illegalStateException;
                }
            }
        }
        return i;
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: b */
    public void mo4964b(final MediaCodecAdapter.AbstractC4286c cVar, Handler handler) {
        m5029p();
        this.f16962a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: tencent.p5.c
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                AsynchronousMediaCodecAdapter lVar = AsynchronousMediaCodecAdapter.this;
                MediaCodecAdapter.AbstractC4286c cVar2 = cVar;
                Objects.requireNonNull(lVar);
                ((MediaCodecVideoRenderer.C7186b) cVar2).m128b(lVar, j, j2);
            }
        }, handler);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: c */
    public void mo4963c(int i, boolean z) {
        this.f16962a.releaseOutputBuffer(i, z);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: d */
    public void mo4962d(int i, int i2, CryptoInfo bVar, long j, int i3) {
        C4282n nVar = this.f16964c;
        nVar.m5022f();
        C4282n.C4283a e = C4282n.m5023e();
        e.f16981a = i;
        e.f16982b = i2;
        e.f16983c = 0;
        e.f16985e = j;
        e.f16986f = i3;
        MediaCodec.CryptoInfo cryptoInfo = e.f16984d;
        cryptoInfo.numSubSamples = bVar.f26936f;
        cryptoInfo.numBytesOfClearData = C4282n.m5025c(bVar.f26934d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = C4282n.m5025c(bVar.f26935e, cryptoInfo.numBytesOfEncryptedData);
        byte[] b = C4282n.m5026b(bVar.f26932b, cryptoInfo.key);
        Objects.requireNonNull(b);
        cryptoInfo.key = b;
        byte[] b2 = C4282n.m5026b(bVar.f26931a, cryptoInfo.iv);
        Objects.requireNonNull(b2);
        cryptoInfo.iv = b2;
        cryptoInfo.mode = bVar.f26933c;
        if (C6958m0.f26345a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(bVar.f26937g, bVar.f26938h));
        }
        nVar.f16976c.obtainMessage(1, e).sendToTarget();
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: e */
    public void mo4961e(int i) {
        m5029p();
        this.f16962a.setVideoScalingMode(i);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: f */
    public MediaFormat mo4960f() {
        MediaFormat mediaFormat;
        AsynchronousMediaCodecCallback oVar = this.f16963b;
        synchronized (oVar.f16987a) {
            mediaFormat = oVar.f16994h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    public void flush() {
        this.f16964c.m5024d();
        this.f16962a.flush();
        final AsynchronousMediaCodecCallback oVar = this.f16963b;
        final MediaCodec mediaCodec = this.f16962a;
        Objects.requireNonNull(mediaCodec);
        final Runnable jVar = new Runnable() { // from class: tencent.p5.j
            @Override // java.lang.Runnable
            public final void run() {
                mediaCodec.start();
            }
        };
        synchronized (oVar.f16987a) {
            oVar.f16997k++;
            Handler handler = oVar.f16989c;
            int i = C6958m0.f26345a;
            handler.post(new Runnable() { // from class: tencent.p5.d
                @Override // java.lang.Runnable
                public final void run() {
                    AsynchronousMediaCodecCallback oVar2 = AsynchronousMediaCodecCallback.this;
                    Runnable runnable = jVar;
                    synchronized (oVar2.f16987a) {
                        if (!oVar2.f16998l) {
                            long j = oVar2.f16997k - 1;
                            oVar2.f16997k = j;
                            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                            if (i2 <= 0) {
                                if (i2 < 0) {
                                    oVar2.m5019c(new IllegalStateException());
                                } else {
                                    oVar2.m5021a();
                                    try {
                                        runnable.run();
                                    } catch (IllegalStateException e) {
                                        oVar2.m5019c(e);
                                    } catch (Exception e2) {
                                        oVar2.m5019c(new IllegalStateException(e2));
                                    }
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: g */
    public ByteBuffer mo4959g(int i) {
        return this.f16962a.getInputBuffer(i);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: h */
    public void mo4958h(Surface surface) {
        m5029p();
        this.f16962a.setOutputSurface(surface);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: i */
    public void mo4957i(int i, int i2, int i3, long j, int i4) {
        C4282n nVar = this.f16964c;
        nVar.m5022f();
        C4282n.C4283a e = C4282n.m5023e();
        e.f16981a = i;
        e.f16982b = i2;
        e.f16983c = i3;
        e.f16985e = j;
        e.f16986f = i4;
        Handler handler = nVar.f16976c;
        int i5 = C6958m0.f26345a;
        handler.obtainMessage(0, e).sendToTarget();
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: j */
    public void mo4956j(Bundle bundle) {
        m5029p();
        this.f16962a.setParameters(bundle);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: k */
    public ByteBuffer mo4955k(int i) {
        return this.f16962a.getOutputBuffer(i);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: l */
    public void mo4954l(int i, long j) {
        this.f16962a.releaseOutputBuffer(i, j);
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    /* renamed from: m */
    public int mo4953m() {
        int i;
        AsynchronousMediaCodecCallback oVar = this.f16963b;
        synchronized (oVar.f16987a) {
            i = -1;
            if (!oVar.m5020b()) {
                IllegalStateException illegalStateException = oVar.f16999m;
                if (illegalStateException == null) {
                    MediaCodec.CodecException codecException = oVar.f16996j;
                    if (codecException == null) {
                        IntArrayQueue sVar = oVar.f16990d;
                        if (!(sVar.f26377c == 0)) {
                            i = sVar.m592b();
                        }
                    } else {
                        oVar.f16996j = null;
                        throw codecException;
                    }
                } else {
                    oVar.f16999m = null;
                    throw illegalStateException;
                }
            }
        }
        return i;
    }

    /* renamed from: p */
    public final void m5029p() {
        if (this.f16965d) {
            try {
                this.f16964c.m5027a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // tencent.p494p5.MediaCodecAdapter
    public void release() {
        try {
            if (this.f16967f == 2) {
                C4282n nVar = this.f16964c;
                if (nVar.f16980g) {
                    nVar.m5024d();
                    nVar.f16975b.quit();
                }
                nVar.f16980g = false;
            }
            int i = this.f16967f;
            if (i == 1 || i == 2) {
                AsynchronousMediaCodecCallback oVar = this.f16963b;
                synchronized (oVar.f16987a) {
                    oVar.f16998l = true;
                    oVar.f16988b.quit();
                    oVar.m5021a();
                }
            }
            this.f16967f = 3;
        } finally {
            if (!this.f16966e) {
                this.f16962a.release();
                this.f16966e = true;
            }
        }
    }
}
