package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.mediacodec.AsynchronousMediaCodecCallback;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.IntArrayQueue;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class AsynchronousMediaCodecCallback extends MediaCodec.Callback {

    /* renamed from: b */
    public final HandlerThread f16067b;

    /* renamed from: c */
    public Handler f16068c;
    @Nullable

    /* renamed from: h */
    public MediaFormat f16073h;
    @Nullable

    /* renamed from: i */
    public MediaFormat f16074i;
    @Nullable

    /* renamed from: j */
    public MediaCodec.CodecException f16075j;

    /* renamed from: k */
    public long f16076k;

    /* renamed from: l */
    public boolean f16077l;
    @Nullable

    /* renamed from: m */
    public IllegalStateException f16078m;

    /* renamed from: a */
    public final Object f16066a = new Object();

    /* renamed from: d */
    public final IntArrayQueue f16069d = new IntArrayQueue();

    /* renamed from: e */
    public final IntArrayQueue f16070e = new IntArrayQueue();

    /* renamed from: f */
    public final ArrayDeque<MediaCodec.BufferInfo> f16071f = new ArrayDeque<>();

    /* renamed from: g */
    public final ArrayDeque<MediaFormat> f16072g = new ArrayDeque<>();

    public AsynchronousMediaCodecCallback(HandlerThread handlerThread) {
        this.f16067b = handlerThread;
    }

    /* renamed from: a */
    public void m28684a(MediaCodec mediaCodec) {
        Assertions.m25710b(this.f16068c == null);
        this.f16067b.start();
        Handler handler = new Handler(this.f16067b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f16068c = handler;
    }

    /* renamed from: c */
    public MediaFormat m28678c() {
        MediaFormat mediaFormat;
        synchronized (this.f16066a) {
            if (this.f16073h != null) {
                mediaFormat = this.f16073h;
            } else {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    /* renamed from: d */
    public final void m28675d(Runnable runnable) {
        if (!this.f16077l) {
            this.f16076k--;
            long j = this.f16076k;
            if (j <= 0) {
                if (j < 0) {
                    m28682a(new IllegalStateException());
                    return;
                }
                m28680b();
                try {
                    runnable.run();
                } catch (IllegalStateException e) {
                    m28682a(e);
                } catch (Exception e2) {
                    m28682a(new IllegalStateException(e2));
                }
            }
        }
    }

    /* renamed from: e */
    public final void m28674e() {
        m28673f();
        m28672g();
    }

    /* renamed from: f */
    public final void m28673f() {
        IllegalStateException illegalStateException = this.f16078m;
        if (illegalStateException != null) {
            this.f16078m = null;
            throw illegalStateException;
        }
    }

    /* renamed from: g */
    public final void m28672g() {
        MediaCodec.CodecException codecException = this.f16075j;
        if (codecException != null) {
            this.f16075j = null;
            throw codecException;
        }
    }

    /* renamed from: h */
    public void m28671h() {
        synchronized (this.f16066a) {
            this.f16077l = true;
            this.f16067b.quit();
            m28680b();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(@NonNull MediaCodec mediaCodec, @NonNull MediaCodec.CodecException codecException) {
        synchronized (this.f16066a) {
            this.f16075j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(@NonNull MediaCodec mediaCodec, int i) {
        synchronized (this.f16066a) {
            this.f16069d.m25619a(i);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(@NonNull MediaCodec mediaCodec, int i, @NonNull MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f16066a) {
            if (this.f16074i != null) {
                m28683a(this.f16074i);
                this.f16074i = null;
            }
            this.f16070e.m25619a(i);
            this.f16071f.add(bufferInfo);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(@NonNull MediaCodec mediaCodec, @NonNull MediaFormat mediaFormat) {
        synchronized (this.f16066a) {
            m28683a(mediaFormat);
            this.f16074i = null;
        }
    }

    /* renamed from: b */
    public final void m28680b() {
        if (!this.f16072g.isEmpty()) {
            this.f16074i = this.f16072g.getLast();
        }
        this.f16069d.m25620a();
        this.f16070e.m25620a();
        this.f16071f.clear();
        this.f16072g.clear();
        this.f16075j = null;
    }

    /* renamed from: a */
    public int m28686a() {
        synchronized (this.f16066a) {
            int i = -1;
            if (m28676d()) {
                return -1;
            }
            m28674e();
            if (!this.f16069d.m25617c()) {
                i = this.f16069d.m25616d();
            }
            return i;
        }
    }

    /* renamed from: c */
    public final void m28679b(Runnable runnable) {
        synchronized (this.f16066a) {
            m28675d(runnable);
        }
    }

    /* renamed from: d */
    public final boolean m28676d() {
        return this.f16076k > 0 || this.f16077l;
    }

    /* renamed from: a */
    public int m28685a(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f16066a) {
            if (m28676d()) {
                return -1;
            }
            m28674e();
            if (this.f16070e.m25617c()) {
                return -1;
            }
            int d = this.f16070e.m25616d();
            if (d >= 0) {
                Assertions.m25712b(this.f16073h);
                MediaCodec.BufferInfo remove = this.f16071f.remove();
                bufferInfo.set(remove.offset, remove.size, remove.presentationTimeUs, remove.flags);
            } else if (d == -2) {
                this.f16073h = this.f16072g.remove();
            }
            return d;
        }
    }

    /* renamed from: a */
    public void m28681a(final Runnable runnable) {
        synchronized (this.f16066a) {
            this.f16076k++;
            Handler handler = this.f16068c;
            Util.m25335a(handler);
            handler.post(new Runnable() { // from class: c.b.a.a.f.d
                @Override // java.lang.Runnable
                public final void run() {
                    AsynchronousMediaCodecCallback.this.m28679b(runnable);
                }
            });
        }
    }

    /* renamed from: a */
    public final void m28683a(MediaFormat mediaFormat) {
        this.f16070e.m25619a(-2);
        this.f16072g.add(mediaFormat);
    }

    /* renamed from: a */
    public final void m28682a(IllegalStateException illegalStateException) {
        synchronized (this.f16066a) {
            this.f16078m = illegalStateException;
        }
    }
}
