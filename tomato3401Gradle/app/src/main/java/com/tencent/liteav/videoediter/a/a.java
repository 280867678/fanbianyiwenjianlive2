package com.tencent.liteav.videoediter.a;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.one.tomato.entity.Ad;
import com.tencent.liteav.basic.log.TXCLog;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: TXCMP4Muxer.java */
@TargetApi(18)
/* loaded from: classes3.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    private MediaMuxer f1496b;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f1495a = false;
    private String c = null;
    private MediaFormat d = null;
    private MediaFormat e = null;
    private int f = 1;
    private int g = 0;
    private int h = 0;
    private int i = 0;
    private boolean j = false;
    private boolean k = false;
    private ConcurrentLinkedQueue<C0093a> l = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<C0093a> m = new ConcurrentLinkedQueue<>();
    private long n = -1;
    private long o = -1;
    private long p = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TXCMP4Muxer.java */
    /* renamed from: com.tencent.liteav.videoediter.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0093a {

        /* renamed from: a  reason: collision with root package name */
        ByteBuffer f1497a;

        /* renamed from: b  reason: collision with root package name */
        MediaCodec.BufferInfo f1498b;

        public C0093a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            this.f1497a = byteBuffer;
            this.f1498b = bufferInfo;
        }

        public ByteBuffer a() {
            return this.f1497a;
        }

        public MediaCodec.BufferInfo b() {
            return this.f1498b;
        }
    }

    public synchronized void a(MediaFormat mediaFormat) {
        TXCLog.d("TXCMP4HWMuxer", "addVideoTrack:" + mediaFormat);
        this.d = mediaFormat;
        this.g = this.g | 1;
        this.l.clear();
    }

    public synchronized void b(MediaFormat mediaFormat) {
        TXCLog.d("TXCMP4HWMuxer", "addAudioTrack:" + mediaFormat);
        this.e = mediaFormat;
        this.g = this.g | 2;
        this.m.clear();
    }

    public synchronized boolean a() {
        boolean z = true;
        if ((this.f & 1) == 0) {
            return true;
        }
        if ((this.g & 1) == 0) {
            z = false;
        }
        return z;
    }

    public synchronized boolean b() {
        boolean z = true;
        if ((this.f & 2) == 0) {
            return true;
        }
        if ((this.g & 2) == 0) {
            z = false;
        }
        return z;
    }

    public synchronized int c() {
        if (this.c != null && !this.c.isEmpty()) {
            if (!a()) {
                TXCLog.e("TXCMP4HWMuxer", "video track not set yet!");
                return -2;
            } else if (!b()) {
                TXCLog.e("TXCMP4HWMuxer", "audio track not set yet!");
                return -3;
            } else if (this.f1496b != null) {
                TXCLog.w("TXCMP4HWMuxer", "start has been called. stop must be called before start");
                return 0;
            } else {
                TXCLog.d("TXCMP4HWMuxer", Ad.TYPE_START);
                try {
                    this.f1496b = new MediaMuxer(this.c, 0);
                    if (this.d != null) {
                        try {
                            try {
                                this.i = this.f1496b.addTrack(this.d);
                            } catch (IllegalArgumentException e) {
                                TXCLog.e("TXCMP4HWMuxer", "addVideoTrack IllegalArgumentException: " + e);
                                return -5;
                            }
                        } catch (IllegalStateException e2) {
                            TXCLog.e("TXCMP4HWMuxer", "addVideoTrack IllegalStateException: " + e2);
                            return -6;
                        }
                    }
                    if (this.e != null) {
                        try {
                            try {
                                this.h = this.f1496b.addTrack(this.e);
                            } catch (IllegalArgumentException e3) {
                                TXCLog.e("TXCMP4HWMuxer", "addAudioTrack IllegalArgumentException: " + e3);
                                return -7;
                            }
                        } catch (IllegalStateException e4) {
                            TXCLog.e("TXCMP4HWMuxer", "addAudioTrack IllegalStateException: " + e4);
                            return -8;
                        }
                    }
                    this.f1496b.start();
                    this.n = -1L;
                    this.j = true;
                    this.k = false;
                    this.o = -1L;
                    this.p = -1L;
                    return 0;
                } catch (IOException e5) {
                    e5.printStackTrace();
                    TXCLog.e("TXCMP4HWMuxer", "create MediaMuxer exception:" + e5);
                    return -4;
                }
            }
        }
        TXCLog.e("TXCMP4HWMuxer", "target path not set yet!");
        return -1;
    }

    public synchronized int d() {
        if (this.f1496b != null) {
            TXCLog.d("TXCMP4HWMuxer", "stop. start flag = " + this.j + ", video key frame set = " + this.k);
            try {
                if (this.j && this.k) {
                    this.f1496b.stop();
                }
                this.f1496b.release();
                this.j = false;
                this.f1496b = null;
                this.g = 0;
                this.k = false;
                this.l.clear();
                this.m.clear();
                this.d = null;
                this.e = null;
                this.o = -1L;
                this.p = -1L;
            } catch (Exception e) {
                TXCLog.e("TXCMP4HWMuxer", "muxer stop/release exception: " + e);
                this.j = false;
                this.f1496b = null;
                this.g = 0;
                this.k = false;
                this.l.clear();
                this.m.clear();
                this.d = null;
                this.e = null;
                this.o = -1L;
                this.p = -1L;
                return -1;
            }
        }
        return 0;
    }

    public synchronized void a(String str) {
        this.c = str;
    }

    public synchronized void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (this.f1496b == null) {
            a(true, byteBuffer, bufferInfo);
            TXCLog.w("TXCMP4HWMuxer", "cache frame before muexer ready. ptsUs: " + bufferInfo.presentationTimeUs);
            return;
        }
        if (this.n < 0) {
            this.n = e();
            f();
        }
        c(byteBuffer, bufferInfo);
    }

    public synchronized void b(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (this.f1496b != null && this.n >= 0) {
            d(byteBuffer, bufferInfo);
            return;
        }
        TXCLog.w("TXCMP4HWMuxer", "cache sample before muexer ready. ptsUs: " + bufferInfo.presentationTimeUs);
        a(false, byteBuffer, bufferInfo);
    }

    private void c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        long j = bufferInfo.presentationTimeUs - this.n;
        if (j < 0) {
            TXCLog.e("TXCMP4HWMuxer", "drop frame. first frame offset timeus = " + this.n + ", current timeus = " + bufferInfo.presentationTimeUs);
        } else if (j < this.o) {
            TXCLog.e("TXCMP4HWMuxer", "drop frame. current frame's pts(" + j + ") must larger than pre frame's pts(" + this.o + ")");
        } else {
            this.o = j;
            bufferInfo.presentationTimeUs = j;
            try {
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                this.f1496b.writeSampleData(this.i, byteBuffer, bufferInfo);
                if ((bufferInfo.flags & 1) != 0) {
                    this.k = true;
                }
            } catch (IllegalStateException e) {
                TXCLog.e("TXCMP4HWMuxer", "write frame IllegalStateException: " + e);
            }
        }
    }

    private void d(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        long j = bufferInfo.presentationTimeUs;
        long j2 = this.n;
        long j3 = j - j2;
        if (j2 < 0 || j3 < 0) {
            TXCLog.w("TXCMP4HWMuxer", "drop sample. first frame offset timeus = " + this.n + ", current sample timeus = " + bufferInfo.presentationTimeUs);
        } else if (j3 < this.p) {
            TXCLog.e("TXCMP4HWMuxer", "drop sample. current sample's pts pts(" + j3 + ") must larger than pre frame's pts(" + this.p + ")");
        } else {
            this.p = j3;
            bufferInfo.presentationTimeUs = j3;
            try {
                this.f1496b.writeSampleData(this.h, byteBuffer, bufferInfo);
            } catch (IllegalStateException e) {
                TXCLog.e("TXCMP4HWMuxer", "write sample IllegalStateException: " + e);
            }
        }
    }

    private void a(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (byteBuffer != null && bufferInfo != null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteBuffer.capacity());
            byteBuffer.rewind();
            if (bufferInfo.size > 0) {
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.size);
            }
            allocateDirect.rewind();
            allocateDirect.put(byteBuffer);
            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
            bufferInfo2.set(bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
            C0093a aVar = new C0093a(allocateDirect, bufferInfo2);
            if (z) {
                if (this.l.size() < 200) {
                    this.l.add(aVar);
                } else {
                    TXCLog.e("TXCMP4HWMuxer", "drop video frame. video cache size is larger than 200");
                }
            } else if (this.m.size() < 300) {
                this.m.add(aVar);
            } else {
                TXCLog.e("TXCMP4HWMuxer", "drop audio frame. audio cache size is larger than 300");
            }
        }
    }

    private long e() {
        C0093a peek;
        long j = this.l.size() > 0 ? this.l.peek().b().presentationTimeUs : 0L;
        if (this.m.size() <= 0 || (peek = this.m.peek()) == null || peek.b() == null) {
            return j;
        }
        long j2 = this.m.peek().b().presentationTimeUs;
        return j > j2 ? j2 : j;
    }

    private void f() {
        while (this.l.size() > 0) {
            C0093a poll = this.l.poll();
            c(poll.a(), poll.b());
        }
        while (this.m.size() > 0) {
            C0093a poll2 = this.m.poll();
            d(poll2.a(), poll2.b());
        }
    }
}
