package com.tencent.liteav.videodecoder;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.google.android.exoplayer2.util.C6828n;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: com.tencent.liteav.videodecoder.c */
/* loaded from: classes5.dex */
public class C12988c implements AbstractC12985a {

    /* renamed from: a */
    private MediaCodec.BufferInfo f45417a = new MediaCodec.BufferInfo();

    /* renamed from: b */
    private MediaCodec f45418b = null;

    /* renamed from: c */
    private String f45419c = "video/avc";

    /* renamed from: d */
    private int f45420d = 540;

    /* renamed from: e */
    private int f45421e = 960;

    /* renamed from: f */
    private long f45422f = 0;

    /* renamed from: g */
    private long f45423g = 0;

    /* renamed from: h */
    private boolean f45424h = true;

    /* renamed from: i */
    private boolean f45425i = false;

    /* renamed from: j */
    private boolean f45426j = false;

    /* renamed from: k */
    private Surface f45427k = null;

    /* renamed from: l */
    private int f45428l = 0;

    /* renamed from: m */
    private ArrayList<C12455b> f45429m = new ArrayList<>();

    /* renamed from: n */
    private AbstractC12989d f45430n;

    /* renamed from: o */
    private WeakReference<AbstractC12414a> f45431o;

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public void setListener(AbstractC12989d dVar) {
        this.f45430n = dVar;
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public void setNotifyListener(WeakReference<AbstractC12414a> weakReference) {
        this.f45431o = weakReference;
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public int config(Surface surface) {
        if (surface == null) {
            return -1;
        }
        this.f45427k = surface;
        return 0;
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public void decode(C12455b bVar) {
        boolean z = true;
        if (bVar.codecId != 1) {
            z = false;
        }
        m27599a(z);
        this.f45429m.add(bVar);
        while (!this.f45429m.isEmpty()) {
            int size = this.f45429m.size();
            m27598b();
            if (size == this.f45429m.size()) {
                return;
            }
        }
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public int start(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z, boolean z2) {
        return m27600a(byteBuffer, byteBuffer2, z2);
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public void stop() {
        m27602a();
    }

    @Override // com.tencent.liteav.videodecoder.AbstractC12985a
    public boolean isHevc() {
        return this.f45426j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.media.MediaCodec, android.media.MediaCrypto] */
    /* renamed from: a */
    private int m27600a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z) {
        Exception e;
        MediaCodec mediaCodec = 0;
        int i = 0;
        int i2 = -1;
        try {
            if (this.f45418b == null && this.f45427k != null) {
                this.f45426j = z;
                if (this.f45426j) {
                    this.f45419c = C6828n.f22580i;
                } else {
                    this.f45419c = "video/avc";
                }
                MediaFormat createVideoFormat = MediaFormat.createVideoFormat(this.f45419c, this.f45420d, this.f45421e);
                if (byteBuffer != null) {
                    createVideoFormat.setByteBuffer("csd-0", byteBuffer);
                }
                if (byteBuffer2 != null) {
                    createVideoFormat.setByteBuffer("csd-1", byteBuffer2);
                }
                mediaCodec = MediaCodec.createDecoderByType(this.f45419c);
                try {
                    this.f45418b.configure(createVideoFormat, this.f45427k, (MediaCrypto) mediaCodec, 0);
                    try {
                        this.f45418b.setVideoScalingMode(1);
                        try {
                            this.f45418b.start();
                            try {
                                TXCLog.m29913w("MediaCodecDecoder", "decode: start decoder success, is hevc: " + this.f45426j);
                                try {
                                    this.f45428l = 0;
                                    return 0;
                                } catch (Exception e2) {
                                    e = e2;
                                    i = 4;
                                    i2 = 0;
                                    MediaCodec mediaCodec2 = this.f45418b;
                                    if (mediaCodec2 != null) {
                                        try {
                                            try {
                                                mediaCodec2.release();
                                                TXCLog.m29913w("MediaCodecDecoder", "decode: , decoder release success");
                                            } catch (Exception e3) {
                                                TXCLog.m29916e("MediaCodecDecoder", "decode: , decoder release exception: " + e.toString());
                                                e3.printStackTrace();
                                                TXCLog.m29916e("MediaCodecDecoder", "decode: init decoder " + i + " step exception: " + e.toString());
                                                e.printStackTrace();
                                                m27594f();
                                                return i2;
                                            }
                                        } finally {
                                            this.f45418b = mediaCodec;
                                        }
                                    }
                                    TXCLog.m29916e("MediaCodecDecoder", "decode: init decoder " + i + " step exception: " + e.toString());
                                    e.printStackTrace();
                                    m27594f();
                                    return i2;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                i = 4;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            i = 3;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        i = 2;
                    }
                } catch (Exception e7) {
                    e = e7;
                    i = 1;
                }
            }
            TXCLog.m29916e("MediaCodecDecoder", "decode: init decoder error, can not init for decoder=" + this.f45418b + ",surface=" + this.f45427k);
            return -1;
        } catch (Exception e8) {
            e = e8;
        }
    }

    /* renamed from: a */
    private void m27602a() {
        MediaCodec mediaCodec = this.f45418b;
        if (mediaCodec != null) {
            try {
                try {
                    mediaCodec.stop();
                    TXCLog.m29913w("MediaCodecDecoder", "decode: stop decoder sucess");
                } catch (Exception e) {
                    try {
                        TXCLog.m29916e("MediaCodecDecoder", "decode: stop decoder Exception: " + e.toString());
                        e.printStackTrace();
                        try {
                            this.f45418b.release();
                            TXCLog.m29913w("MediaCodecDecoder", "decode: release decoder sucess");
                        } catch (Exception e2) {
                            TXCLog.m29916e("MediaCodecDecoder", "decode: release decoder exception: " + e2.toString());
                            e2.printStackTrace();
                        }
                    } finally {
                    }
                }
                try {
                    try {
                        this.f45418b.release();
                        TXCLog.m29913w("MediaCodecDecoder", "decode: release decoder sucess");
                    } catch (Exception e3) {
                        TXCLog.m29916e("MediaCodecDecoder", "decode: release decoder exception: " + e3.toString());
                        e3.printStackTrace();
                    }
                    this.f45429m.clear();
                    this.f45422f = 0L;
                    this.f45424h = true;
                } finally {
                }
            } catch (Throwable th) {
                try {
                    try {
                        this.f45418b.release();
                        TXCLog.m29913w("MediaCodecDecoder", "decode: release decoder sucess");
                    } catch (Exception e4) {
                        TXCLog.m29916e("MediaCodecDecoder", "decode: release decoder exception: " + e4.toString());
                        e4.printStackTrace();
                        throw th;
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    private void m27598b() {
        int i;
        int i2;
        if (this.f45418b == null) {
            TXCLog.m29916e("MediaCodecDecoder", "null decoder");
            return;
        }
        C12455b bVar = this.f45429m.get(0);
        if (bVar == null || bVar.nalData.length == 0) {
            TXCLog.m29916e("MediaCodecDecoder", "decode: empty buffer");
            this.f45429m.remove(0);
            return;
        }
        ByteBuffer[] inputBuffers = this.f45418b.getInputBuffers();
        if (inputBuffers == null || inputBuffers.length == 0) {
            TXCLog.m29916e("MediaCodecDecoder", "decode: getInputBuffers failed");
            return;
        }
        try {
            i = this.f45418b.dequeueInputBuffer(10000L);
        } catch (Exception e) {
            TXCLog.m29916e("MediaCodecDecoder", "decode: dequeueInputBuffer Exception!! " + e);
            i = ShareConstants.ERROR_LOAD_GET_INTENT_FAIL;
        }
        if (i >= 0) {
            inputBuffers[i].put(bVar.nalData);
            this.f45418b.queueInputBuffer(i, 0, bVar.nalData.length, bVar.pts, 0);
            this.f45429m.remove(0);
            if (this.f45422f == 0) {
                TXCLog.m29913w("MediaCodecDecoder", "decode: input buffer available, dequeueInputBuffer index: " + i);
            }
        } else {
            TXCLog.m29913w("MediaCodecDecoder", "decode: input buffer not available, dequeueInputBuffer failed");
        }
        try {
            i2 = this.f45418b.dequeueOutputBuffer(this.f45417a, 10000L);
        } catch (Exception e2) {
            m27593g();
            TXCLog.m29916e("MediaCodecDecoder", "decode: dequeueOutputBuffer exception!!" + e2);
            i2 = ShareConstants.ERROR_LOAD_GET_INTENT_FAIL;
        }
        if (i2 >= 0) {
            m27601a(i2, this.f45417a.presentationTimeUs, this.f45417a.presentationTimeUs);
            this.f45428l = 0;
        } else if (i2 == -1) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e3) {
                e3.printStackTrace();
            }
            TXCLog.m29917d("MediaCodecDecoder", "decode: no output from decoder available when timeout");
            m27593g();
        } else if (i2 == -3) {
            TXCLog.m29917d("MediaCodecDecoder", "decode: output buffers changed");
        } else if (i2 == -2) {
            m27597c();
        } else {
            TXCLog.m29916e("MediaCodecDecoder", "decode: unexpected result from decoder.dequeueOutputBuffer: " + i2);
        }
    }

    /* renamed from: a */
    private void m27601a(int i, long j, long j2) {
        this.f45418b.releaseOutputBuffer(i, true);
        if ((this.f45417a.flags & 4) != 0) {
            TXCLog.m29917d("MediaCodecDecoder", "output EOS");
        }
        try {
            if (this.f45430n != null) {
                this.f45430n.mo27590a((SurfaceTexture) null, this.f45420d, this.f45421e, j, j2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        m27596d();
    }

    /* renamed from: c */
    private void m27597c() {
        int i;
        MediaFormat outputFormat = this.f45418b.getOutputFormat();
        TXCLog.m29917d("MediaCodecDecoder", "decode output format changed: " + outputFormat);
        int integer = outputFormat.getInteger("width");
        int integer2 = outputFormat.getInteger("height");
        int min = Math.min(Math.abs(outputFormat.getInteger("crop-right") - outputFormat.getInteger("crop-left")) + 1, integer);
        int min2 = Math.min(Math.abs(outputFormat.getInteger("crop-bottom") - outputFormat.getInteger("crop-top")) + 1, integer2);
        int i2 = this.f45420d;
        if (min != i2 || min2 != (i = this.f45421e)) {
            this.f45420d = min;
            this.f45421e = min2;
            try {
                if (this.f45430n != null) {
                    this.f45430n.mo27592a(this.f45420d, this.f45421e);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            TXCLog.m29917d("MediaCodecDecoder", "decode: video size change to w:" + min + ",h:" + min2);
        } else if (this.f45424h) {
            this.f45424h = false;
            AbstractC12989d dVar = this.f45430n;
            if (dVar != null) {
                dVar.mo27592a(i2, i);
            }
        }
    }

    /* renamed from: d */
    private void m27596d() {
        if (this.f45422f == 0) {
            TXCLog.m29913w("MediaCodecDecoder", "decode first frame sucess");
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.f45422f;
        if (j > 0 && currentTimeMillis > j + 1000) {
            long j2 = this.f45423g;
            if (currentTimeMillis > C6676a.f21793f + j2 && j2 != 0) {
                TXCLog.m29916e("MediaCodecDecoder", "frame interval[" + (currentTimeMillis - this.f45422f) + "] > 1000");
                this.f45423g = currentTimeMillis;
            }
        }
        if (this.f45423g == 0) {
            this.f45423g = currentTimeMillis;
        }
        this.f45422f = currentTimeMillis;
    }

    /* renamed from: e */
    private boolean m27595e() {
        MediaCodecInfo codecInfoAt;
        MediaCodecInfo[] codecInfos;
        if (Build.VERSION.SDK_INT >= 21) {
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                for (String str : mediaCodecInfo.getSupportedTypes()) {
                    if (str.contains(C6828n.f22580i)) {
                        TXCLog.m29916e("MediaCodecDecoder", "decode: video/hevc MediaCodecInfo: " + mediaCodecInfo.getName() + ",encoder:" + mediaCodecInfo.isEncoder());
                        return true;
                    }
                }
            }
            return false;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            int codecCount = MediaCodecList.getCodecCount();
            for (int i = 0; i < codecCount; i++) {
                for (String str2 : MediaCodecList.getCodecInfoAt(i).getSupportedTypes()) {
                    if (str2.contains(C6828n.f22580i)) {
                        TXCLog.m29916e("MediaCodecDecoder", "video/hevc MediaCodecInfo: " + codecInfoAt.getName() + ",encoder:" + codecInfoAt.isEncoder());
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    private void m27594f() {
        if (!this.f45425i) {
            TXCLog.m29913w("MediaCodecDecoder", "decode hw decode error, hevc: " + this.f45426j);
            if (this.f45426j) {
                C12462b.m29887a(this.f45431o, (int) TXLiveConstants.PLAY_ERR_HEVC_DECODE_FAIL, "h265解码失败");
            } else {
                C12462b.m29887a(this.f45431o, (int) TXLiveConstants.PLAY_WARNING_HW_ACCELERATION_FAIL, "硬解启动失败，采用软解");
            }
            this.f45425i = true;
        }
    }

    /* renamed from: g */
    private void m27593g() {
        int i = this.f45428l;
        if (i >= 40) {
            m27594f();
            this.f45428l = 0;
            return;
        }
        this.f45428l = i + 1;
    }

    /* renamed from: a */
    private void m27599a(boolean z) {
        if (this.f45426j != z) {
            this.f45426j = z;
            if (!this.f45425i) {
                if (!this.f45426j || m27595e()) {
                    m27602a();
                    m27600a((ByteBuffer) null, (ByteBuffer) null, this.f45426j);
                    return;
                }
                m27602a();
                m27594f();
            }
        }
    }
}
