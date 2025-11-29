package com.tencent.liteav.muxer;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.muxer.jni.TXSWMuxerJNI;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;

@TargetApi(18)
/* renamed from: com.tencent.liteav.muxer.d */
/* loaded from: classes4.dex */
public class C12834d implements AbstractC12830a {

    /* renamed from: a */
    public static float f44695a = 0.5f;

    /* renamed from: b */
    public static float f44696b = 0.8f;

    /* renamed from: c */
    public static float f44697c = 1.25f;

    /* renamed from: d */
    public static float f44698d = 2.0f;

    /* renamed from: f */
    private TXSWMuxerJNI f44700f;

    /* renamed from: e */
    private int f44699e = 2;

    /* renamed from: g */
    private String f44701g = null;

    /* renamed from: h */
    private MediaFormat f44702h = null;

    /* renamed from: i */
    private MediaFormat f44703i = null;

    /* renamed from: j */
    private int f44704j = 0;

    /* renamed from: k */
    private int f44705k = 0;

    /* renamed from: l */
    private boolean f44706l = false;

    /* renamed from: m */
    private boolean f44707m = false;

    /* renamed from: n */
    private ConcurrentLinkedQueue<C12835a> f44708n = new ConcurrentLinkedQueue<>();

    /* renamed from: o */
    private ConcurrentLinkedQueue<C12835a> f44709o = new ConcurrentLinkedQueue<>();

    /* renamed from: p */
    private long f44710p = -1;

    /* renamed from: q */
    private long f44711q = -1;

    /* renamed from: r */
    private long f44712r = -1;

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public void mo28236a(int i) {
        this.f44699e = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.muxer.d$a */
    /* loaded from: classes4.dex */
    public static class C12835a {

        /* renamed from: a */
        ByteBuffer f44713a;

        /* renamed from: b */
        MediaCodec.BufferInfo f44714b;

        public C12835a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            this.f44713a = byteBuffer;
            this.f44714b = bufferInfo;
        }

        /* renamed from: a */
        public ByteBuffer m28215a() {
            return this.f44713a;
        }

        /* renamed from: b */
        public MediaCodec.BufferInfo m28214b() {
            return this.f44714b;
        }
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public synchronized void mo28234a(MediaFormat mediaFormat) {
        TXCLog.m29917d("TXCMP4SWMuxer", "addVideoTrack:" + mediaFormat);
        this.f44702h = mediaFormat;
        this.f44708n.clear();
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: b */
    public synchronized void mo28228b(MediaFormat mediaFormat) {
        TXCLog.m29917d("TXCMP4SWMuxer", "addAudioTrack:" + mediaFormat);
        this.f44703i = mediaFormat;
        this.f44709o.clear();
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: c */
    public synchronized boolean mo28225c() {
        return this.f44702h != null;
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: d */
    public synchronized boolean mo28223d() {
        return this.f44703i != null;
    }

    /* renamed from: e */
    private ByteBuffer m28221e() {
        ByteBuffer byteBuffer = this.f44703i.getByteBuffer("csd-0");
        byteBuffer.position(0);
        return byteBuffer;
    }

    /* renamed from: f */
    private ByteBuffer m28220f() {
        return this.f44702h.getByteBuffer("csd-0");
    }

    /* renamed from: g */
    private ByteBuffer m28219g() {
        return this.f44702h.getByteBuffer("csd-1");
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public synchronized int mo28237a() {
        if (this.f44701g != null && !this.f44701g.isEmpty()) {
            if (!mo28225c()) {
                TXCLog.m29916e("TXCMP4SWMuxer", "video track not set yet!");
                return -2;
            } else if (this.f44700f != null) {
                TXCLog.m29913w("TXCMP4SWMuxer", "start has been called. stop must be called before start");
                return 0;
            } else {
                TXCLog.m29917d("TXCMP4SWMuxer", C6639b.f21503L);
                this.f44700f = new TXSWMuxerJNI();
                TXSWMuxerJNI.AVOptions aVOptions = new TXSWMuxerJNI.AVOptions();
                if (this.f44702h != null) {
                    int integer = this.f44702h.getInteger("width");
                    aVOptions.videoHeight = this.f44702h.getInteger("height");
                    aVOptions.videoWidth = integer;
                    aVOptions.videoGOP = this.f44702h.containsKey("i-frame-interval") ? this.f44702h.getInteger("i-frame-interval") : 3;
                }
                if (this.f44703i != null) {
                    int integer2 = this.f44703i.getInteger("channel-count");
                    int integer3 = this.f44703i.getInteger("sample-rate");
                    aVOptions.audioChannels = integer2;
                    aVOptions.audioSampleRate = integer3;
                }
                ByteBuffer f = m28220f();
                ByteBuffer g = m28219g();
                ByteBuffer byteBuffer = null;
                if (this.f44703i != null) {
                    byteBuffer = m28221e();
                }
                if (!(f == null || g == null)) {
                    if (this.f44703i == null || byteBuffer != null) {
                        this.f44700f.m28208a(f, f.capacity(), g, g.capacity());
                        if (this.f44703i != null) {
                            this.f44700f.m28210a(byteBuffer, byteBuffer.capacity());
                        }
                        this.f44700f.m28212a(aVOptions);
                        this.f44700f.m28211a(this.f44701g);
                        this.f44700f.m28213a();
                        this.f44710p = -1L;
                        this.f44706l = true;
                        this.f44707m = false;
                        this.f44711q = -1L;
                        this.f44712r = -1L;
                        return 0;
                    }
                    TXCLog.m29916e("TXCMP4SWMuxer", "audio format contains error csd!");
                    return -3;
                }
                TXCLog.m29916e("TXCMP4SWMuxer", "video format contains error csd!");
                return -3;
            }
        }
        TXCLog.m29916e("TXCMP4SWMuxer", "target path not set yet!");
        return -1;
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: b */
    public synchronized int mo28229b() {
        if (this.f44700f != null) {
            m28217i();
            TXCLog.m29917d("TXCMP4SWMuxer", "stop. start flag = " + this.f44706l + ", video key frame set = " + this.f44707m);
            try {
                if (this.f44706l && this.f44707m) {
                    this.f44700f.m28207b();
                }
                this.f44700f.m28205c();
                this.f44700f = null;
                this.f44706l = false;
                this.f44700f = null;
                this.f44707m = false;
                this.f44708n.clear();
                this.f44709o.clear();
                this.f44702h = null;
                this.f44703i = null;
                this.f44711q = -1L;
                this.f44712r = -1L;
            } catch (Exception e) {
                TXCLog.m29916e("TXCMP4SWMuxer", "muxer stop/release exception: " + e);
                this.f44706l = false;
                this.f44700f = null;
                this.f44707m = false;
                this.f44708n.clear();
                this.f44709o.clear();
                this.f44702h = null;
                this.f44703i = null;
                this.f44711q = -1L;
                this.f44712r = -1L;
                return -1;
            }
        }
        return 0;
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public synchronized void mo28233a(String str) {
        this.f44701g = str;
        if (!TextUtils.isEmpty(this.f44701g)) {
            File file = new File(this.f44701g);
            if (file.exists()) {
                file.delete();
            }
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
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
        m28227b(allocateDirect, bufferInfo);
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
    public synchronized void m28227b(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (this.f44700f == null) {
            m28231a(true, byteBuffer, bufferInfo);
            TXCLog.m29913w("TXCMP4SWMuxer", "cache frame before muexer ready. ptsUs: " + bufferInfo.presentationTimeUs);
            return;
        }
        if (this.f44710p < 0) {
            m28231a(true, byteBuffer, bufferInfo);
            this.f44710p = m28218h();
            TXCLog.m29917d("TXCMP4SWMuxer", "first frame offset = " + this.f44710p);
            m28216j();
        } else {
            m28235a(bufferInfo.presentationTimeUs);
            m28224c(byteBuffer, bufferInfo);
        }
    }

    @Override // com.tencent.liteav.muxer.AbstractC12830a
    /* renamed from: a */
    public synchronized void mo28232a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        m28231a(false, byteBuffer, bufferInfo);
    }

    /* renamed from: c */
    private void m28224c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        float f;
        float f2;
        long j = bufferInfo.presentationTimeUs - this.f44710p;
        if (j < 0) {
            TXCLog.m29916e("TXCMP4SWMuxer", "pts error! first frame offset timeus = " + this.f44710p + ", current timeus = " + bufferInfo.presentationTimeUs);
            j = this.f44711q;
            if (j <= 0) {
                j = 0;
            }
        }
        if (j < this.f44711q) {
            TXCLog.m29913w("TXCMP4SWMuxer", "video is not in chronological order. current frame's pts(" + j + ") smaller than pre frame's pts(" + this.f44711q + ")");
        } else {
            this.f44711q = j;
        }
        int i = this.f44699e;
        if (i != 2) {
            if (i == 3) {
                f = (float) j;
                f2 = f44696b;
            } else if (i == 4) {
                f = (float) j;
                f2 = f44695a;
            } else if (i == 1) {
                f = (float) j;
                f2 = f44697c;
            } else if (i == 0) {
                f = (float) j;
                f2 = f44698d;
            }
            j = f * f2;
        }
        bufferInfo.presentationTimeUs = j;
        try {
            byteBuffer.position(bufferInfo.offset);
            byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            this.f44700f.m28209a(byteBuffer, 1, bufferInfo.offset, bufferInfo.size, bufferInfo.flags == 1 ? 1 : 0, bufferInfo.presentationTimeUs);
            if ((bufferInfo.flags & 1) != 0) {
                this.f44707m = true;
            }
        } catch (IllegalArgumentException e) {
            TXCLog.m29916e("TXCMP4SWMuxer", "write frame IllegalArgumentException: " + e);
        } catch (IllegalStateException e2) {
            TXCLog.m29916e("TXCMP4SWMuxer", "write frame IllegalStateException: " + e2);
        }
    }

    /* renamed from: d */
    private void m28222d(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        float f;
        float f2;
        long j = bufferInfo.presentationTimeUs;
        long j2 = this.f44710p;
        long j3 = j - j2;
        if (j2 < 0 || j3 < 0) {
            TXCLog.m29913w("TXCMP4SWMuxer", "drop sample. first frame offset timeus = " + this.f44710p + ", current sample timeus = " + bufferInfo.presentationTimeUs);
            return;
        }
        if (j3 < this.f44712r) {
            TXCLog.m29916e("TXCMP4SWMuxer", "audio is not in chronological order. current audio's pts pts(" + j3 + ") must larger than pre audio's pts(" + this.f44712r + ")");
            j3 = this.f44712r + 1;
        } else {
            this.f44712r = j3;
        }
        int i = this.f44699e;
        if (i != 2) {
            if (i == 3) {
                f = (float) j3;
                f2 = f44696b;
            } else if (i == 4) {
                f = (float) j3;
                f2 = f44695a;
            } else if (i == 1) {
                f = (float) j3;
                f2 = f44697c;
            } else if (i == 0) {
                f = (float) j3;
                f2 = f44698d;
            }
            j3 = f * f2;
        }
        bufferInfo.presentationTimeUs = j3;
        try {
            byteBuffer.position(bufferInfo.offset);
            byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            this.f44700f.m28209a(byteBuffer, 0, bufferInfo.offset, bufferInfo.size, bufferInfo.flags, bufferInfo.presentationTimeUs);
        } catch (IllegalArgumentException e) {
            TXCLog.m29916e("TXCMP4SWMuxer", "write sample IllegalArgumentException: " + e);
        } catch (IllegalStateException e2) {
            TXCLog.m29916e("TXCMP4SWMuxer", "write sample IllegalStateException: " + e2);
        }
    }

    /* renamed from: a */
    private void m28231a(boolean z, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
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
            C12835a aVar = new C12835a(allocateDirect, bufferInfo2);
            if (!z) {
                this.f44709o.add(aVar);
            } else if (this.f44708n.size() < 200) {
                this.f44708n.add(aVar);
            } else {
                TXCLog.m29916e("TXCMP4SWMuxer", "drop video frame. video cache size is larger than 200");
            }
        }
    }

    /* renamed from: h */
    private long m28218h() {
        C12835a peek;
        long j = this.f44708n.size() > 0 ? this.f44708n.peek().m28214b().presentationTimeUs : 0L;
        if (this.f44709o.size() <= 0 || (peek = this.f44709o.peek()) == null || peek.m28214b() == null) {
            return j;
        }
        long j2 = this.f44709o.peek().m28214b().presentationTimeUs;
        return j > j2 ? j2 : j;
    }

    /* renamed from: i */
    private void m28217i() {
        while (this.f44708n.size() > 0) {
            C12835a poll = this.f44708n.poll();
            m28224c(poll.m28215a(), poll.m28214b());
        }
        while (this.f44709o.size() > 0) {
            C12835a poll2 = this.f44709o.poll();
            m28222d(poll2.m28215a(), poll2.m28214b());
        }
    }

    /* renamed from: j */
    private void m28216j() {
        while (this.f44708n.size() > 0) {
            C12835a poll = this.f44708n.poll();
            m28235a(poll.m28214b().presentationTimeUs);
            m28224c(poll.m28215a(), poll.m28214b());
        }
    }

    /* renamed from: a */
    private void m28235a(long j) {
        while (this.f44709o.size() > 0) {
            if (this.f44709o.peek().m28214b() == null) {
                TXCLog.m29916e("TXCMP4SWMuxer", "flushAudioCache, bufferInfo is null");
                this.f44709o.remove();
            } else if (this.f44709o.peek().m28214b().presentationTimeUs < j) {
                C12835a poll = this.f44709o.poll();
                m28222d(poll.m28215a(), poll.m28214b());
            } else {
                return;
            }
        }
    }
}
