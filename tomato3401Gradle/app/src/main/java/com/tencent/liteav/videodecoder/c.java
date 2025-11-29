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
import com.iceteck.silicompressorr.videocompression.MediaController;
import com.tencent.liteav.basic.d.a;
import com.tencent.liteav.basic.g.b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: TXCVideoMediaCodecDecoder.java */
/* loaded from: classes3.dex */
public class c implements a {

    /* renamed from: a  reason: collision with root package name */
    private MediaCodec.BufferInfo f1493a = new MediaCodec.BufferInfo();

    /* renamed from: b  reason: collision with root package name */
    private MediaCodec f1494b = null;
    private String c = MediaController.MIME_TYPE;
    private int d = 540;
    private int e = 960;
    private long f = 0;
    private long g = 0;
    private boolean h = true;
    private boolean i = false;
    private boolean j = false;
    private Surface k = null;
    private int l = 0;
    private ArrayList<b> m = new ArrayList<>();
    private d n;
    private WeakReference<a> o;

    @Override // com.tencent.liteav.videodecoder.a
    public void setListener(d dVar) {
        this.n = dVar;
    }

    @Override // com.tencent.liteav.videodecoder.a
    public void setNotifyListener(WeakReference<a> weakReference) {
        this.o = weakReference;
    }

    @Override // com.tencent.liteav.videodecoder.a
    public int config(Surface surface) {
        if (surface == null) {
            return -1;
        }
        this.k = surface;
        return 0;
    }

    @Override // com.tencent.liteav.videodecoder.a
    public void decode(b bVar) {
        boolean z = true;
        if (bVar.codecId != 1) {
            z = false;
        }
        a(z);
        this.m.add(bVar);
        while (!this.m.isEmpty()) {
            int size = this.m.size();
            b();
            if (size == this.m.size()) {
                return;
            }
        }
    }

    @Override // com.tencent.liteav.videodecoder.a
    public int start(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z, boolean z2) {
        return a(byteBuffer, byteBuffer2, z2);
    }

    @Override // com.tencent.liteav.videodecoder.a
    public void stop() {
        a();
    }

    @Override // com.tencent.liteav.videodecoder.a
    public boolean isHevc() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.media.MediaCodec, android.media.MediaCrypto] */
    private int a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z) {
        Exception e;
        MediaCodec mediaCodec = 0;
        int i = 0;
        int i2 = -1;
        try {
            if (this.f1494b == null && this.k != null) {
                this.j = z;
                if (this.j) {
                    this.c = "video/hevc";
                } else {
                    this.c = MediaController.MIME_TYPE;
                }
                MediaFormat createVideoFormat = MediaFormat.createVideoFormat(this.c, this.d, this.e);
                if (byteBuffer != null) {
                    createVideoFormat.setByteBuffer("csd-0", byteBuffer);
                }
                if (byteBuffer2 != null) {
                    createVideoFormat.setByteBuffer("csd-1", byteBuffer2);
                }
                mediaCodec = MediaCodec.createDecoderByType(this.c);
                try {
                    this.f1494b.configure(createVideoFormat, this.k, (MediaCrypto) mediaCodec, 0);
                    try {
                        this.f1494b.setVideoScalingMode(1);
                        try {
                            this.f1494b.start();
                            try {
                                TXCLog.w("MediaCodecDecoder", "decode: start decoder success, is hevc: " + this.j);
                            } catch (Exception e2) {
                                e = e2;
                                i = 4;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            i = 3;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        i = 2;
                    }
                    try {
                        this.l = 0;
                        return 0;
                    } catch (Exception e5) {
                        e = e5;
                        i = 4;
                        i2 = 0;
                        MediaCodec mediaCodec2 = this.f1494b;
                        if (mediaCodec2 != null) {
                            try {
                                try {
                                    mediaCodec2.release();
                                    TXCLog.w("MediaCodecDecoder", "decode: , decoder release success");
                                } catch (Exception e6) {
                                    TXCLog.e("MediaCodecDecoder", "decode: , decoder release exception: " + e.toString());
                                    e6.printStackTrace();
                                    TXCLog.e("MediaCodecDecoder", "decode: init decoder " + i + " step exception: " + e.toString());
                                    e.printStackTrace();
                                    f();
                                    return i2;
                                }
                            } finally {
                                this.f1494b = mediaCodec;
                            }
                        }
                        TXCLog.e("MediaCodecDecoder", "decode: init decoder " + i + " step exception: " + e.toString());
                        e.printStackTrace();
                        f();
                        return i2;
                    }
                } catch (Exception e7) {
                    e = e7;
                    i = 1;
                }
            }
            TXCLog.e("MediaCodecDecoder", "decode: init decoder error, can not init for decoder=" + this.f1494b + ",surface=" + this.k);
            return -1;
        } catch (Exception e8) {
            e = e8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    private void a() {
        String str = "decode: release decoder exception: ";
        String e = "decode: release decoder sucess";
        MediaCodec mediaCodec = this.f1494b;
        if (mediaCodec != null) {
            try {
                try {
                    try {
                        mediaCodec.stop();
                        TXCLog.w("MediaCodecDecoder", "decode: stop decoder sucess");
                        try {
                            this.f1494b.release();
                            TXCLog.w("MediaCodecDecoder", e);
                            e = e;
                        } catch (Exception e2) {
                            str = str + e2.toString();
                            TXCLog.e("MediaCodecDecoder", str);
                            e2.printStackTrace();
                            e = e2;
                        }
                    } finally {
                    }
                } catch (Exception e3) {
                    TXCLog.e("MediaCodecDecoder", "decode: stop decoder Exception: " + e3.toString());
                    e3.printStackTrace();
                    try {
                        try {
                            this.f1494b.release();
                            TXCLog.w("MediaCodecDecoder", e);
                        } catch (Exception e4) {
                            e = e4;
                            str = str + e.toString();
                            TXCLog.e("MediaCodecDecoder", str);
                            e.printStackTrace();
                        }
                    } finally {
                    }
                }
                this.m.clear();
                this.f = 0L;
                this.h = true;
            } catch (Throwable th) {
                try {
                    try {
                        this.f1494b.release();
                        TXCLog.w("MediaCodecDecoder", e);
                    } finally {
                    }
                } catch (Exception e5) {
                    TXCLog.e("MediaCodecDecoder", str + e5.toString());
                    e5.printStackTrace();
                }
                throw th;
            }
        }
    }

    @TargetApi(16)
    private void b() {
        int i;
        int i2;
        if (this.f1494b == null) {
            TXCLog.e("MediaCodecDecoder", "null decoder");
            return;
        }
        b bVar = this.m.get(0);
        if (bVar == null || bVar.nalData.length == 0) {
            TXCLog.e("MediaCodecDecoder", "decode: empty buffer");
            this.m.remove(0);
            return;
        }
        ByteBuffer[] inputBuffers = this.f1494b.getInputBuffers();
        if (inputBuffers == null || inputBuffers.length == 0) {
            TXCLog.e("MediaCodecDecoder", "decode: getInputBuffers failed");
            return;
        }
        try {
            i = this.f1494b.dequeueInputBuffer(10000L);
        } catch (Exception e) {
            TXCLog.e("MediaCodecDecoder", "decode: dequeueInputBuffer Exception!! " + e);
            i = -10000;
        }
        if (i >= 0) {
            inputBuffers[i].put(bVar.nalData);
            this.f1494b.queueInputBuffer(i, 0, bVar.nalData.length, bVar.pts, 0);
            this.m.remove(0);
            if (this.f == 0) {
                TXCLog.w("MediaCodecDecoder", "decode: input buffer available, dequeueInputBuffer index: " + i);
            }
        } else {
            TXCLog.w("MediaCodecDecoder", "decode: input buffer not available, dequeueInputBuffer failed");
        }
        try {
            i2 = this.f1494b.dequeueOutputBuffer(this.f1493a, 10000L);
        } catch (Exception e2) {
            g();
            TXCLog.e("MediaCodecDecoder", "decode: dequeueOutputBuffer exception!!" + e2);
            i2 = -10000;
        }
        if (i2 >= 0) {
            long j = this.f1493a.presentationTimeUs;
            a(i2, j, j);
            this.l = 0;
        } else if (i2 == -1) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e3) {
                e3.printStackTrace();
            }
            TXCLog.d("MediaCodecDecoder", "decode: no output from decoder available when timeout");
            g();
        } else if (i2 == -3) {
            TXCLog.d("MediaCodecDecoder", "decode: output buffers changed");
        } else if (i2 == -2) {
            c();
        } else {
            TXCLog.e("MediaCodecDecoder", "decode: unexpected result from decoder.dequeueOutputBuffer: " + i2);
        }
    }

    private void a(int i, long j, long j2) {
        this.f1494b.releaseOutputBuffer(i, true);
        if ((this.f1493a.flags & 4) != 0) {
            TXCLog.d("MediaCodecDecoder", "output EOS");
        }
        try {
            if (this.n != null) {
                this.n.a((SurfaceTexture) null, this.d, this.e, j, j2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        d();
    }

    private void c() {
        int i;
        MediaFormat outputFormat = this.f1494b.getOutputFormat();
        TXCLog.d("MediaCodecDecoder", "decode output format changed: " + outputFormat);
        int integer = outputFormat.getInteger("width");
        int integer2 = outputFormat.getInteger("height");
        int min = Math.min(Math.abs(outputFormat.getInteger("crop-right") - outputFormat.getInteger("crop-left")) + 1, integer);
        int min2 = Math.min(Math.abs(outputFormat.getInteger("crop-bottom") - outputFormat.getInteger("crop-top")) + 1, integer2);
        int i2 = this.d;
        if (min != i2 || min2 != (i = this.e)) {
            this.d = min;
            this.e = min2;
            try {
                if (this.n != null) {
                    this.n.a(this.d, this.e);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            TXCLog.d("MediaCodecDecoder", "decode: video size change to w:" + min + ",h:" + min2);
        } else if (this.h) {
            this.h = false;
            d dVar = this.n;
            if (dVar != null) {
                dVar.a(i2, i);
            }
        }
    }

    private void d() {
        if (this.f == 0) {
            TXCLog.w("MediaCodecDecoder", "decode first frame sucess");
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.f;
        if (j > 0 && currentTimeMillis > j + 1000) {
            long j2 = this.g;
            if (currentTimeMillis > 2000 + j2 && j2 != 0) {
                TXCLog.e("MediaCodecDecoder", "frame interval[" + (currentTimeMillis - this.f) + "] > 1000");
                this.g = currentTimeMillis;
            }
        }
        if (this.g == 0) {
            this.g = currentTimeMillis;
        }
        this.f = currentTimeMillis;
    }

    private boolean e() {
        MediaCodecInfo codecInfoAt;
        MediaCodecInfo[] codecInfos;
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                for (String str : mediaCodecInfo.getSupportedTypes()) {
                    if (str.contains("video/hevc")) {
                        TXCLog.e("MediaCodecDecoder", "decode: video/hevc MediaCodecInfo: " + mediaCodecInfo.getName() + ",encoder:" + mediaCodecInfo.isEncoder());
                        return true;
                    }
                }
            }
            return false;
        }
        if (i >= 16) {
            int codecCount = MediaCodecList.getCodecCount();
            for (int i2 = 0; i2 < codecCount; i2++) {
                for (String str2 : MediaCodecList.getCodecInfoAt(i2).getSupportedTypes()) {
                    if (str2.contains("video/hevc")) {
                        TXCLog.e("MediaCodecDecoder", "video/hevc MediaCodecInfo: " + codecInfoAt.getName() + ",encoder:" + codecInfoAt.isEncoder());
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void f() {
        if (!this.i) {
            TXCLog.w("MediaCodecDecoder", "decode hw decode error, hevc: " + this.j);
            if (this.j) {
                com.tencent.liteav.basic.util.b.a(this.o, (int) TXLiveConstants.PLAY_ERR_HEVC_DECODE_FAIL, "h265解码失败");
            } else {
                com.tencent.liteav.basic.util.b.a(this.o, (int) TXLiveConstants.PLAY_WARNING_HW_ACCELERATION_FAIL, "硬解启动失败，采用软解");
            }
            this.i = true;
        }
    }

    private void g() {
        int i = this.l;
        if (i >= 40) {
            f();
            this.l = 0;
            return;
        }
        this.l = i + 1;
    }

    private void a(boolean z) {
        if (this.j != z) {
            this.j = z;
            if (!this.i) {
                if (!this.j || e()) {
                    a();
                    a((ByteBuffer) null, (ByteBuffer) null, this.j);
                    return;
                }
                a();
                f();
            }
        }
    }
}
