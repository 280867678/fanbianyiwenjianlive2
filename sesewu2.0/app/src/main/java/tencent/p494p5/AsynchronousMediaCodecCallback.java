package tencent.p494p5;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import tencent.p774y6.IntArrayQueue;

/* renamed from: tencent.p5.o */
/* loaded from: classes.dex */
public final class AsynchronousMediaCodecCallback extends MediaCodec.Callback {

    /* renamed from: b */
    public final HandlerThread f16988b;

    /* renamed from: c */
    public Handler f16989c;

    /* renamed from: h */
    public MediaFormat f16994h;

    /* renamed from: i */
    public MediaFormat f16995i;

    /* renamed from: j */
    public MediaCodec.CodecException f16996j;

    /* renamed from: k */
    public long f16997k;

    /* renamed from: l */
    public boolean f16998l;

    /* renamed from: m */
    public IllegalStateException f16999m;

    /* renamed from: a */
    public final Object f16987a = new Object();

    /* renamed from: d */
    public final IntArrayQueue f16990d = new IntArrayQueue();

    /* renamed from: e */
    public final IntArrayQueue f16991e = new IntArrayQueue();

    /* renamed from: f */
    public final ArrayDeque<MediaCodec.BufferInfo> f16992f = new ArrayDeque<>();

    /* renamed from: g */
    public final ArrayDeque<MediaFormat> f16993g = new ArrayDeque<>();

    public AsynchronousMediaCodecCallback(HandlerThread handlerThread) {
        this.f16988b = handlerThread;
    }

    /* renamed from: a */
    public final void m5021a() {
        if (!this.f16993g.isEmpty()) {
            this.f16995i = this.f16993g.getLast();
        }
        IntArrayQueue sVar = this.f16990d;
        sVar.f26375a = 0;
        sVar.f26376b = -1;
        sVar.f26377c = 0;
        IntArrayQueue sVar2 = this.f16991e;
        sVar2.f26375a = 0;
        sVar2.f26376b = -1;
        sVar2.f26377c = 0;
        this.f16992f.clear();
        this.f16993g.clear();
        this.f16996j = null;
    }

    /* renamed from: b */
    public final boolean m5020b() {
        return this.f16997k > 0 || this.f16998l;
    }

    /* renamed from: c */
    public final void m5019c(IllegalStateException illegalStateException) {
        synchronized (this.f16987a) {
            this.f16999m = illegalStateException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f16987a) {
            this.f16996j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.f16987a) {
            this.f16990d.m593a(i);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f16987a) {
            MediaFormat mediaFormat = this.f16995i;
            if (mediaFormat != null) {
                this.f16991e.m593a(-2);
                this.f16993g.add(mediaFormat);
                this.f16995i = null;
            }
            this.f16991e.m593a(i);
            this.f16992f.add(bufferInfo);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f16987a) {
            this.f16991e.m593a(-2);
            this.f16993g.add(mediaFormat);
            this.f16995i = null;
        }
    }
}
