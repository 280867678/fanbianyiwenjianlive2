package com.tencent.liteav.muxer;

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
/* renamed from: com.tencent.liteav.muxer.b */
/* loaded from: classes4.dex */
public class C12831b implements AbstractC12830a {

    /* renamed from: a */
    public static float f44673a = 0.5f;

    /* renamed from: b */
    public static float f44674b = 0.8f;

    /* renamed from: c */
    public static float f44675c = 1.25f;

    /* renamed from: d */
    public static float f44676d = 2.0f;

    /* renamed from: f */
    private MediaMuxer f44678f;

    /* renamed from: e */
    private int f44677e = 2;

    /* renamed from: g */
    private String f44679g = null;

    /* renamed from: h */
    private MediaFormat f44680h = null;

    /* renamed from: i */
    private MediaFormat f44681i = null;

    /* renamed from: j */
    private int f44682j = 0;

    /* renamed from: k */
    private int f44683k = 0;

    /* renamed from: l */
    private boolean f44684l = false;

    /* renamed from: m */
    private boolean f44685m = false;

    /* renamed from: n */
    private ConcurrentLinkedQueue<C12832a> f44686n = new ConcurrentLinkedQueue<>();

    /* renamed from: o */
    private ConcurrentLinkedQueue<C12832a> f44687o = new ConcurrentLinkedQueue<>();

    /* renamed from: p */
    private long f44688p = -1;

    /* renamed from: q */
    private long f44689q = -1;

    /* renamed from: r */
    private long f44690r = -1;

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public void mo28236a(int i) {
        this.f44677e = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.muxer.b$a */
    /* loaded from: classes4.dex */
    public static class C12832a {

        /* renamed from: a */
        ByteBuffer f44691a;

        /* renamed from: b */
        MediaCodec.BufferInfo f44692b;

        public C12832a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            this.f44691a = byteBuffer;
            this.f44692b = bufferInfo;
        }

        /* renamed from: a */
        public ByteBuffer m28240a() {
            return this.f44691a;
        }

        /* renamed from: b */
        public MediaCodec.BufferInfo m28239b() {
            return this.f44692b;
        }
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public synchronized void mo28234a(MediaFormat mediaFormat) {
        TXCLog.m29917d("TXCMP4HWMuxer", "addVideoTrack:" + mediaFormat);
        this.f44680h = mediaFormat;
        this.f44686n.clear();
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: b */
    public synchronized void mo28228b(MediaFormat mediaFormat) {
        TXCLog.m29917d("TXCMP4HWMuxer", "addAudioTrack:" + mediaFormat);
        this.f44681i = mediaFormat;
        this.f44687o.clear();
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: c */
    public synchronized boolean mo28225c() {
        return this.f44680h != null;
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: d */
    public synchronized boolean mo28223d() {
        return this.f44681i != null;
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public synchronized int mo28237a() {
        if (this.f44679g != null && !this.f44679g.isEmpty()) {
            if (!mo28225c()) {
                TXCLog.m29916e("TXCMP4HWMuxer", "video track not set yet!");
                return -2;
            } else if (this.f44678f != null) {
                TXCLog.m29913w("TXCMP4HWMuxer", "start has been called. stop must be called before start");
                return 0;
            } else {
                TXCLog.m29917d("TXCMP4HWMuxer", C6639b.f21503L);
                try {
                    this.f44678f = new MediaMuxer(this.f44679g, 0);
                    if (this.f44680h != null) {
                        try {
                            this.f44683k = this.f44678f.addTrack(this.f44680h);
                        } catch (IllegalArgumentException e) {
                            TXCLog.m29916e("TXCMP4HWMuxer", "addVideoTrack IllegalArgumentException: " + e);
                            return -5;
                        } catch (IllegalStateException e2) {
                            TXCLog.m29916e("TXCMP4HWMuxer", "addVideoTrack IllegalStateException: " + e2);
                            return -6;
                        }
                    }
                    if (this.f44681i != null) {
                        try {
                            this.f44682j = this.f44678f.addTrack(this.f44681i);
                        } catch (IllegalArgumentException e3) {
                            TXCLog.m29916e("TXCMP4HWMuxer", "addAudioTrack IllegalArgumentException: " + e3);
                            return -7;
                        } catch (IllegalStateException e4) {
                            TXCLog.m29916e("TXCMP4HWMuxer", "addAudioTrack IllegalStateException: " + e4);
                            return -8;
                        }
                    }
                    this.f44678f.start();
                    this.f44688p = -1L;
                    this.f44684l = true;
                    this.f44685m = false;
                    this.f44689q = -1L;
                    this.f44690r = -1L;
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

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: b */
    public synchronized int mo28229b() {
        if (this.f44678f != null) {
            TXCLog.m29917d("TXCMP4HWMuxer", "stop. start flag = " + this.f44684l + ", video key frame set = " + this.f44685m);
            try {
                if (this.f44684l && this.f44685m) {
                    this.f44678f.stop();
                }
                this.f44678f.release();
                this.f44684l = false;
                this.f44678f = null;
                this.f44685m = false;
                this.f44686n.clear();
                this.f44687o.clear();
                this.f44680h = null;
                this.f44681i = null;
                this.f44689q = -1L;
                this.f44690r = -1L;
            } catch (Exception e) {
                TXCLog.m29916e("TXCMP4HWMuxer", "muxer stop/release exception: " + e);
                this.f44684l = false;
                this.f44678f = null;
                this.f44685m = false;
                this.f44686n.clear();
                this.f44687o.clear();
                this.f44680h = null;
                this.f44681i = null;
                this.f44689q = -1L;
                this.f44690r = -1L;
                return -1;
            }
        }
        return 0;
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public synchronized void mo28233a(String str) {
        this.f44679g = str;
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: b */
    public synchronized void mo28226b(byte[] bArr, int i, int i2, long j, int i3) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i2);
        allocateDirect.put(bArr, i, i2);
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.presentationTimeUs = j;
        bufferInfo.offset = 0;
        bufferInfo.size = i2;
        bufferInfo.flags = i3;
        m28245b(allocateDirect, bufferInfo);
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public synchronized void mo28230a(byte[] bArr, int i, int i2, long j, int i3) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i2);
        allocateDirect.put(bArr, i, i2);
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.presentationTimeUs = j;
        bufferInfo.offset = 0;
        bufferInfo.size = i2;
        bufferInfo.flags = i3;
        mo28232a(allocateDirect, bufferInfo);
    }

    /* renamed from: b */
    public synchronized void m28245b(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (this.f44678f == null) {
            m28246a(true, byteBuffer, bufferInfo);
            TXCLog.m29913w("TXCMP4HWMuxer", "cache frame before muexer ready. ptsUs: " + bufferInfo.presentationTimeUs);
            return;
        }
        if (this.f44688p < 0) {
            m28246a(true, byteBuffer, bufferInfo);
            this.f44688p = m28242e();
            TXCLog.m29917d("TXCMP4HWMuxer", "first frame offset = " + this.f44688p);
            m28241f();
        } else {
            m28244c(byteBuffer, bufferInfo);
        }
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public synchronized void mo28232a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (this.f44678f != null && this.f44688p >= 0) {
            m28243d(byteBuffer, bufferInfo);
            return;
        }
        TXCLog.m29913w("TXCMP4HWMuxer", "cache sample before muexer ready. ptsUs: " + bufferInfo.presentationTimeUs);
        m28246a(false, byteBuffer, bufferInfo);
    }

    /* renamed from: c */
    private void m28244c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        float f;
        float f2;
        long j = bufferInfo.presentationTimeUs - this.f44688p;
        if (j < 0) {
            TXCLog.m29916e("TXCMP4HWMuxer", "pts error! first frame offset timeus = " + this.f44688p + ", current timeus = " + bufferInfo.presentationTimeUs);
            j = this.f44689q;
            if (j <= 0) {
                j = 0;
            }
        }
        if (j < this.f44689q) {
            TXCLog.m29913w("TXCMP4HWMuxer", "video is not in chronological order. current frame's pts(" + j + ") smaller than pre frame's pts(" + this.f44689q + ")");
        } else {
            this.f44689q = j;
        }
        int i = this.f44677e;
        if (i != 2) {
            if (i == 3) {
                f = (float) j;
                f2 = f44674b;
            } else if (i == 4) {
                f = (float) j;
                f2 = f44673a;
            } else if (i == 1) {
                f = (float) j;
                f2 = f44675c;
            } else if (i == 0) {
                f = (float) j;
                f2 = f44676d;
            }
            j = f * f2;
        }
        bufferInfo.presentationTimeUs = j;
        try {
            byteBuffer.position(bufferInfo.offset);
            byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            this.f44678f.writeSampleData(this.f44683k, byteBuffer, bufferInfo);
            if ((bufferInfo.flags & 1) != 0) {
                this.f44685m = true;
            }
        } catch (IllegalArgumentException e) {
            TXCLog.m29916e("TXCMP4HWMuxer", "write frame IllegalArgumentException: " + e);
        } catch (IllegalStateException e2) {
            TXCLog.m29916e("TXCMP4HWMuxer", "write frame IllegalStateException: " + e2);
        }
    }

    /* renamed from: d */
    private void m28243d(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        float f;
        float f2;
        long j = bufferInfo.presentationTimeUs;
        long j2 = this.f44688p;
        long j3 = j - j2;
        if (j2 < 0 || j3 < 0) {
            TXCLog.m29913w("TXCMP4HWMuxer", "drop sample. first frame offset timeus = " + this.f44688p + ", current sample timeus = " + bufferInfo.presentationTimeUs);
            return;
        }
        if (j3 < this.f44690r) {
            TXCLog.m29916e("TXCMP4HWMuxer", "audio is not in chronological order. current audio's pts pts(" + j3 + ") must larger than pre audio's pts(" + this.f44690r + ")");
            j3 = this.f44690r + 1;
        } else {
            this.f44690r = j3;
        }
        int i = this.f44677e;
        if (i != 2) {
            if (i == 3) {
                f = (float) j3;
                f2 = f44674b;
            } else if (i == 4) {
                f = (float) j3;
                f2 = f44673a;
            } else if (i == 1) {
                f = (float) j3;
                f2 = f44675c;
            } else if (i == 0) {
                f = (float) j3;
                f2 = f44676d;
            }
            j3 = f * f2;
        }
        bufferInfo.presentationTimeUs = j3;
        try {
            this.f44678f.writeSampleData(this.f44682j, byteBuffer, bufferInfo);
        } catch (IllegalArgumentException e) {
            TXCLog.m29916e("TXCMP4HWMuxer", "write sample IllegalArgumentException: " + e);
        } catch (IllegalStateException e2) {
            TXCLog.m29916e("TXCMP4HWMuxer", "write sample IllegalStateException: " + e2);
        }
    }

    /* renamed from: a */
    private void m28246a(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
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
            C12832a aVar = new C12832a(allocateDirect, bufferInfo2);
            if (z) {
                if (this.f44686n.size() < 200) {
                    this.f44686n.add(aVar);
                } else {
                    TXCLog.m29916e("TXCMP4HWMuxer", "drop video frame. video cache size is larger than 200");
                }
            } else if (this.f44687o.size() < 600) {
                this.f44687o.add(aVar);
            } else {
                TXCLog.m29916e("TXCMP4HWMuxer", "drop audio frame. audio cache size is larger than 600");
            }
        }
    }

    /* renamed from: e */
    private long m28242e() {
        C12832a peek;
        long j = this.f44686n.size() > 0 ? this.f44686n.peek().m28239b().presentationTimeUs : 0L;
        if (this.f44687o.size() <= 0 || (peek = this.f44687o.peek()) == null || peek.m28239b() == null) {
            return j;
        }
        long j2 = this.f44687o.peek().m28239b().presentationTimeUs;
        return j > j2 ? j2 : j;
    }

    /* renamed from: f */
    private void m28241f() {
        while (this.f44686n.size() > 0) {
            C12832a poll = this.f44686n.poll();
            m28244c(poll.m28240a(), poll.m28239b());
        }
        while (this.f44687o.size() > 0) {
            C12832a poll2 = this.f44687o.poll();
            m28243d(poll2.m28240a(), poll2.m28239b());
        }
    }
}
