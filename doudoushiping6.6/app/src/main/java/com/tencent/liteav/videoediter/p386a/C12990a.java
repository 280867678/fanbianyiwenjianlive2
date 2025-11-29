package com.tencent.liteav.videoediter.p386a;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.log.TXCLog;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;

@TargetApi(18)
/* renamed from: com.tencent.liteav.videoediter.a.a */
/* loaded from: classes5.dex */
public class C12990a {

    /* renamed from: b */
    private MediaMuxer f45433b;

    /* renamed from: a */
    private final boolean f45432a = false;

    /* renamed from: c */
    private String f45434c = null;

    /* renamed from: d */
    private MediaFormat f45435d = null;

    /* renamed from: e */
    private MediaFormat f45436e = null;

    /* renamed from: f */
    private int f45437f = 1;

    /* renamed from: g */
    private int f45438g = 0;

    /* renamed from: h */
    private int f45439h = 0;

    /* renamed from: i */
    private int f45440i = 0;

    /* renamed from: j */
    private boolean f45441j = false;

    /* renamed from: k */
    private boolean f45442k = false;

    /* renamed from: l */
    private ConcurrentLinkedQueue<C12991a> f45443l = new ConcurrentLinkedQueue<>();

    /* renamed from: m */
    private ConcurrentLinkedQueue<C12991a> f45444m = new ConcurrentLinkedQueue<>();

    /* renamed from: n */
    private long f45445n = -1;

    /* renamed from: o */
    private long f45446o = -1;

    /* renamed from: p */
    private long f45447p = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.videoediter.a.a$a */
    /* loaded from: classes5.dex */
    public static class C12991a {

        /* renamed from: a */
        ByteBuffer f45448a;

        /* renamed from: b */
        MediaCodec.BufferInfo f45449b;

        public C12991a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            this.f45448a = byteBuffer;
            this.f45449b = bufferInfo;
        }

        /* renamed from: a */
        public ByteBuffer m27575a() {
            return this.f45448a;
        }

        /* renamed from: b */
        public MediaCodec.BufferInfo m27574b() {
            return this.f45449b;
        }
    }

    /* renamed from: a */
    public synchronized void m27588a(MediaFormat mediaFormat) {
        TXCLog.m29917d("TXCMP4HWMuxer", "addVideoTrack:" + mediaFormat);
        this.f45435d = mediaFormat;
        this.f45438g = this.f45438g | 1;
        this.f45443l.clear();
    }

    /* renamed from: b */
    public synchronized void m27583b(MediaFormat mediaFormat) {
        TXCLog.m29917d("TXCMP4HWMuxer", "addAudioTrack:" + mediaFormat);
        this.f45436e = mediaFormat;
        this.f45438g = this.f45438g | 2;
        this.f45444m.clear();
    }

    /* renamed from: a */
    public synchronized boolean m27589a() {
        boolean z = true;
        if ((this.f45437f & 1) == 0) {
            return true;
        }
        if ((this.f45438g & 1) == 0) {
            z = false;
        }
        return z;
    }

    /* renamed from: b */
    public synchronized boolean m27584b() {
        boolean z = true;
        if ((this.f45437f & 2) == 0) {
            return true;
        }
        if ((this.f45438g & 2) == 0) {
            z = false;
        }
        return z;
    }

    /* renamed from: c */
    public synchronized int m27581c() {
        if (this.f45434c != null && !this.f45434c.isEmpty()) {
            if (!m27589a()) {
                TXCLog.m29916e("TXCMP4HWMuxer", "video track not set yet!");
                return -2;
            } else if (!m27584b()) {
                TXCLog.m29916e("TXCMP4HWMuxer", "audio track not set yet!");
                return -3;
            } else if (this.f45433b != null) {
                TXCLog.m29913w("TXCMP4HWMuxer", "start has been called. stop must be called before start");
                return 0;
            } else {
                TXCLog.m29917d("TXCMP4HWMuxer", C6639b.f21503L);
                try {
                    this.f45433b = new MediaMuxer(this.f45434c, 0);
                    if (this.f45435d != null) {
                        try {
                            this.f45440i = this.f45433b.addTrack(this.f45435d);
                        } catch (IllegalArgumentException e) {
                            TXCLog.m29916e("TXCMP4HWMuxer", "addVideoTrack IllegalArgumentException: " + e);
                            return -5;
                        } catch (IllegalStateException e2) {
                            TXCLog.m29916e("TXCMP4HWMuxer", "addVideoTrack IllegalStateException: " + e2);
                            return -6;
                        }
                    }
                    if (this.f45436e != null) {
                        try {
                            this.f45439h = this.f45433b.addTrack(this.f45436e);
                        } catch (IllegalArgumentException e3) {
                            TXCLog.m29916e("TXCMP4HWMuxer", "addAudioTrack IllegalArgumentException: " + e3);
                            return -7;
                        } catch (IllegalStateException e4) {
                            TXCLog.m29916e("TXCMP4HWMuxer", "addAudioTrack IllegalStateException: " + e4);
                            return -8;
                        }
                    }
                    this.f45433b.start();
                    this.f45445n = -1L;
                    this.f45441j = true;
                    this.f45442k = false;
                    this.f45446o = -1L;
                    this.f45447p = -1L;
                    return 0;
                } catch (IOException e5) {
                    e5.printStackTrace();
                    TXCLog.m29916e("TXCMP4HWMuxer", "create MediaMuxer exception:" + e5);
                    return -4;
                }
            }
        }
        TXCLog.m29916e("TXCMP4HWMuxer", "target path not set yet!");
        return -1;
    }

    /* renamed from: d */
    public synchronized int m27579d() {
        if (this.f45433b != null) {
            TXCLog.m29917d("TXCMP4HWMuxer", "stop. start flag = " + this.f45441j + ", video key frame set = " + this.f45442k);
            try {
                if (this.f45441j && this.f45442k) {
                    this.f45433b.stop();
                }
                this.f45433b.release();
                this.f45441j = false;
                this.f45433b = null;
                this.f45438g = 0;
                this.f45442k = false;
                this.f45443l.clear();
                this.f45444m.clear();
                this.f45435d = null;
                this.f45436e = null;
                this.f45446o = -1L;
                this.f45447p = -1L;
            } catch (Exception e) {
                TXCLog.m29916e("TXCMP4HWMuxer", "muxer stop/release exception: " + e);
                this.f45441j = false;
                this.f45433b = null;
                this.f45438g = 0;
                this.f45442k = false;
                this.f45443l.clear();
                this.f45444m.clear();
                this.f45435d = null;
                this.f45436e = null;
                this.f45446o = -1L;
                this.f45447p = -1L;
                return -1;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public synchronized void m27587a(String str) {
        this.f45434c = str;
    }

    /* renamed from: a */
    public synchronized void m27586a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (this.f45433b == null) {
            m27585a(true, byteBuffer, bufferInfo);
            TXCLog.m29913w("TXCMP4HWMuxer", "cache frame before muexer ready. ptsUs: " + bufferInfo.presentationTimeUs);
            return;
        }
        if (this.f45445n < 0) {
            this.f45445n = m27577e();
            m27576f();
        }
        m27580c(byteBuffer, bufferInfo);
    }

    /* renamed from: b */
    public synchronized void m27582b(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (this.f45433b != null && this.f45445n >= 0) {
            m27578d(byteBuffer, bufferInfo);
            return;
        }
        TXCLog.m29913w("TXCMP4HWMuxer", "cache sample before muexer ready. ptsUs: " + bufferInfo.presentationTimeUs);
        m27585a(false, byteBuffer, bufferInfo);
    }

    /* renamed from: c */
    private void m27580c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        long j = bufferInfo.presentationTimeUs - this.f45445n;
        if (j < 0) {
            TXCLog.m29916e("TXCMP4HWMuxer", "drop frame. first frame offset timeus = " + this.f45445n + ", current timeus = " + bufferInfo.presentationTimeUs);
        } else if (j < this.f45446o) {
            TXCLog.m29916e("TXCMP4HWMuxer", "drop frame. current frame's pts(" + j + ") must larger than pre frame's pts(" + this.f45446o + ")");
        } else {
            this.f45446o = j;
            bufferInfo.presentationTimeUs = j;
            try {
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                this.f45433b.writeSampleData(this.f45440i, byteBuffer, bufferInfo);
                if ((bufferInfo.flags & 1) != 0) {
                    this.f45442k = true;
                }
            } catch (IllegalStateException e) {
                TXCLog.m29916e("TXCMP4HWMuxer", "write frame IllegalStateException: " + e);
            }
        }
    }

    /* renamed from: d */
    private void m27578d(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        long j = bufferInfo.presentationTimeUs;
        long j2 = this.f45445n;
        long j3 = j - j2;
        if (j2 < 0 || j3 < 0) {
            TXCLog.m29913w("TXCMP4HWMuxer", "drop sample. first frame offset timeus = " + this.f45445n + ", current sample timeus = " + bufferInfo.presentationTimeUs);
        } else if (j3 < this.f45447p) {
            TXCLog.m29916e("TXCMP4HWMuxer", "drop sample. current sample's pts pts(" + j3 + ") must larger than pre frame's pts(" + this.f45447p + ")");
        } else {
            this.f45447p = j3;
            bufferInfo.presentationTimeUs = j3;
            try {
                this.f45433b.writeSampleData(this.f45439h, byteBuffer, bufferInfo);
            } catch (IllegalStateException e) {
                TXCLog.m29916e("TXCMP4HWMuxer", "write sample IllegalStateException: " + e);
            }
        }
    }

    /* renamed from: a */
    private void m27585a(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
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
            C12991a aVar = new C12991a(allocateDirect, bufferInfo2);
            if (z) {
                if (this.f45443l.size() < 200) {
                    this.f45443l.add(aVar);
                } else {
                    TXCLog.m29916e("TXCMP4HWMuxer", "drop video frame. video cache size is larger than 200");
                }
            } else if (this.f45444m.size() < 300) {
                this.f45444m.add(aVar);
            } else {
                TXCLog.m29916e("TXCMP4HWMuxer", "drop audio frame. audio cache size is larger than 300");
            }
        }
    }

    /* renamed from: e */
    private long m27577e() {
        C12991a peek;
        long j = this.f45443l.size() > 0 ? this.f45443l.peek().m27574b().presentationTimeUs : 0L;
        if (this.f45444m.size() <= 0 || (peek = this.f45444m.peek()) == null || peek.m27574b() == null) {
            return j;
        }
        long j2 = this.f45444m.peek().m27574b().presentationTimeUs;
        return j > j2 ? j2 : j;
    }

    /* renamed from: f */
    private void m27576f() {
        while (this.f45443l.size() > 0) {
            C12991a poll = this.f45443l.poll();
            m27580c(poll.m27575a(), poll.m27574b());
        }
        while (this.f45444m.size() > 0) {
            C12991a poll2 = this.f45444m.poll();
            m27578d(poll2.m27575a(), poll2.m27574b());
        }
    }
}
