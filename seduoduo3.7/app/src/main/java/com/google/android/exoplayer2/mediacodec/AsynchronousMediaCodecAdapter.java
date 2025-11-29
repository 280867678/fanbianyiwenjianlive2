package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.mediacodec.AsynchronousMediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.common.base.Supplier;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AsynchronousMediaCodecAdapter implements MediaCodecAdapter {

    /* renamed from: a */
    public final MediaCodec f16041a;

    /* renamed from: b */
    public final AsynchronousMediaCodecCallback f16042b;

    /* renamed from: c */
    public final AsynchronousMediaCodecBufferEnqueuer f16043c;

    /* renamed from: d */
    public final boolean f16044d;

    /* renamed from: e */
    public boolean f16045e;

    /* renamed from: f */
    public int f16046f;

    /* loaded from: classes.dex */
    public static final class Factory implements MediaCodecAdapter.Factory {

        /* renamed from: a */
        public final Supplier<HandlerThread> f16047a;

        /* renamed from: b */
        public final Supplier<HandlerThread> f16048b;

        /* renamed from: c */
        public final boolean f16049c;

        /* renamed from: d */
        public final boolean f16050d;

        public Factory(final int i, boolean z, boolean z2) {
            this(new Supplier() { // from class: c.b.a.a.f.a
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return AsynchronousMediaCodecAdapter.Factory.m28709a(i);
                }
            }, new Supplier() { // from class: c.b.a.a.f.b
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return AsynchronousMediaCodecAdapter.Factory.m28708b(i);
                }
            }, z, z2);
        }

        /* renamed from: b */
        public static /* synthetic */ HandlerThread m28708b(int i) {
            return new HandlerThread(AsynchronousMediaCodecAdapter.m28710g(i));
        }

        @VisibleForTesting
        public Factory(Supplier<HandlerThread> supplier, Supplier<HandlerThread> supplier2, boolean z, boolean z2) {
            this.f16047a = supplier;
            this.f16048b = supplier2;
            this.f16049c = z;
            this.f16050d = z2;
        }

        /* renamed from: a */
        public static /* synthetic */ HandlerThread m28709a(int i) {
            return new HandlerThread(AsynchronousMediaCodecAdapter.m28711f(i));
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.Factory
        /* renamed from: a */
        public AsynchronousMediaCodecAdapter mo28505a(MediaCodecAdapter.Configuration configuration) throws IOException {
            Exception e;
            MediaCodec mediaCodec;
            AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter;
            String str = configuration.f16085a.f16094a;
            AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter2 = null;
            try {
                String valueOf = String.valueOf(str);
                TraceUtil.m25372a(valueOf.length() != 0 ? "createCodec:".concat(valueOf) : new String("createCodec:"));
                mediaCodec = MediaCodec.createByCodecName(str);
                try {
                    asynchronousMediaCodecAdapter = new AsynchronousMediaCodecAdapter(mediaCodec, this.f16047a.get(), this.f16048b.get(), this.f16049c, this.f16050d);
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                mediaCodec = null;
            }
            try {
                TraceUtil.m25373a();
                TraceUtil.m25372a("configureCodec");
                asynchronousMediaCodecAdapter.m28719a(configuration.f16086b, configuration.f16088d, configuration.f16089e, configuration.f16090f);
                TraceUtil.m25373a();
                TraceUtil.m25372a("startCodec");
                asynchronousMediaCodecAdapter.m28714d();
                TraceUtil.m25373a();
                return asynchronousMediaCodecAdapter;
            } catch (Exception e4) {
                e = e4;
                asynchronousMediaCodecAdapter2 = asynchronousMediaCodecAdapter;
                if (asynchronousMediaCodecAdapter2 != null) {
                    asynchronousMediaCodecAdapter2.release();
                } else if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            }
        }
    }

    /* renamed from: f */
    public static String m28711f(int i) {
        return m28720a(i, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* renamed from: g */
    public static String m28710g(int i) {
        return m28720a(i, "ExoPlayer:MediaCodecQueueingThread:");
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: b */
    public int mo28508b() {
        return this.f16042b.m28686a();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    @Nullable
    /* renamed from: c */
    public ByteBuffer mo28506c(int i) {
        return this.f16041a.getOutputBuffer(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void flush() {
        this.f16043c.m28696b();
        this.f16041a.flush();
        AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = this.f16042b;
        final MediaCodec mediaCodec = this.f16041a;
        Objects.requireNonNull(mediaCodec);
        asynchronousMediaCodecCallback.m28681a(new Runnable() { // from class: c.b.a.a.f.k
            @Override // java.lang.Runnable
            public final void run() {
                mediaCodec.start();
            }
        });
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void release() {
        try {
            if (this.f16046f == 2) {
                this.f16043c.m28690g();
            }
            if (this.f16046f == 1 || this.f16046f == 2) {
                this.f16042b.m28671h();
            }
            this.f16046f = 3;
        } finally {
            if (!this.f16045e) {
                this.f16041a.release();
                this.f16045e = true;
            }
        }
    }

    public AsynchronousMediaCodecAdapter(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z, boolean z2) {
        this.f16041a = mediaCodec;
        this.f16042b = new AsynchronousMediaCodecCallback(handlerThread);
        this.f16043c = new AsynchronousMediaCodecBufferEnqueuer(mediaCodec, handlerThread2, z);
        this.f16044d = z2;
        this.f16046f = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    @Nullable
    /* renamed from: b */
    public ByteBuffer mo28507b(int i) {
        return this.f16041a.getInputBuffer(i);
    }

    /* renamed from: c */
    public final void m28715c() {
        if (this.f16044d) {
            try {
                this.f16043c.m28688i();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    /* renamed from: d */
    public final void m28714d() {
        this.f16043c.m28689h();
        this.f16041a.start();
        this.f16046f = 2;
    }

    /* renamed from: a */
    public final void m28719a(@Nullable MediaFormat mediaFormat, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto, int i) {
        this.f16042b.m28684a(this.f16041a);
        this.f16041a.configure(mediaFormat, surface, mediaCrypto, i);
        this.f16046f = 1;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28517a(int i, int i2, int i3, long j, int i4) {
        this.f16043c.m28695b(i, i2, i3, j, i4);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28516a(int i, int i2, CryptoInfo cryptoInfo, long j, int i3) {
        this.f16043c.m28704a(i, i2, cryptoInfo, j, i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28514a(int i, boolean z) {
        this.f16041a.releaseOutputBuffer(i, z);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28515a(int i, long j) {
        this.f16041a.releaseOutputBuffer(i, j);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public int mo28513a(MediaCodec.BufferInfo bufferInfo) {
        return this.f16042b.m28685a(bufferInfo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public MediaFormat mo28519a() {
        return this.f16042b.m28678c();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28509a(final MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        m28715c();
        this.f16041a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: c.b.a.a.f.c
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                AsynchronousMediaCodecAdapter.this.m28716a(onFrameRenderedListener, mediaCodec, j, j2);
            }
        }, handler);
    }

    /* renamed from: a */
    public /* synthetic */ void m28716a(MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, MediaCodec mediaCodec, long j, long j2) {
        onFrameRenderedListener.mo25125a(this, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28511a(Surface surface) {
        m28715c();
        this.f16041a.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28512a(Bundle bundle) {
        m28715c();
        this.f16041a.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28518a(int i) {
        m28715c();
        this.f16041a.setVideoScalingMode(i);
    }

    /* renamed from: a */
    public static String m28720a(int i, String str) {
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
}
