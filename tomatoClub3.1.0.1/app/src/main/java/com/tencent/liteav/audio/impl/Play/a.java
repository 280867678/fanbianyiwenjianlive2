package com.tencent.liteav.audio.impl.Play;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.audio.c;
import com.tencent.liteav.audio.impl.b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/* compiled from: TXCAudioHWDecoder.java */
/* loaded from: classes2.dex */
public class a implements Runnable {
    private static final String a = "AudioCenter:" + a.class.getSimpleName();
    private MediaCodec.BufferInfo d;
    private MediaFormat e;
    private Vector<com.tencent.liteav.basic.g.a> h;
    private List i;
    private WeakReference<c> b = null;
    private MediaCodec c = null;
    private long f = 0;
    private volatile boolean g = false;
    private Thread j = null;

    private long c() {
        long timeTick = TXCTimeUtil.getTimeTick();
        long j = this.f;
        if (timeTick < j) {
            timeTick += j - timeTick;
        }
        this.f = timeTick;
        return timeTick;
    }

    public void a(WeakReference<c> weakReference) {
        if (this.g) {
            b();
        }
        this.b = weakReference;
        this.f = 0L;
        this.h = new Vector<>();
        this.i = new ArrayList();
        this.g = true;
        this.j = new Thread(this);
        this.j.setName(a);
        this.j.start();
    }

    public void b() {
        this.g = false;
        Thread thread = this.j;
        if (thread != null) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            this.j = null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean isEmpty;
        Exception e;
        int i;
        com.tencent.liteav.basic.g.a remove;
        while (true) {
            ByteBuffer[] byteBufferArr = null;
            if (this.g) {
                synchronized (this.h) {
                    isEmpty = this.h.isEmpty();
                }
                if (isEmpty) {
                    try {
                        Thread.sleep(10L);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else {
                    int i2 = -1;
                    MediaCodec mediaCodec = this.c;
                    if (mediaCodec != null) {
                        try {
                            byteBufferArr = mediaCodec.getInputBuffers();
                            i = 1;
                        } catch (Exception e3) {
                            e = e3;
                            i = 0;
                        }
                        try {
                            i2 = this.c.dequeueInputBuffer(10000L);
                            if (i2 < 0) {
                                return;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            String str = a;
                            TXCLog.e(str, "Exception. step: " + i + ", error: " + e);
                            return;
                        }
                    }
                    synchronized (this.h) {
                        remove = this.h.remove(0);
                    }
                    int i3 = remove.packetType;
                    if (i3 == com.tencent.liteav.basic.a.a.k) {
                        b(remove);
                    } else if (i3 == com.tencent.liteav.basic.a.a.l) {
                        this.i.add(new Long(remove.timestamp));
                        a(remove, byteBufferArr, i2);
                    } else {
                        TXCLog.e(a, "not support audio format");
                    }
                }
            } else {
                MediaCodec mediaCodec2 = this.c;
                if (mediaCodec2 != null) {
                    mediaCodec2.stop();
                    this.c.release();
                    this.c = null;
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int b(com.tencent.liteav.basic.g.a aVar) {
        int i;
        Exception e;
        MediaCodec mediaCodec;
        int i2;
        IllegalStateException e2;
        int i3;
        MediaCodec.CodecException e3;
        if (aVar.audioData.length != 2) {
            String str = a;
            TXCLog.w(str, "aac seq header len not equal to 2 , with len " + aVar.audioData.length);
        }
        byte[] bArr = aVar.audioData;
        if (bArr == null) {
            return TXEAudioDef.TXE_AUDIO_COMMON_ERR_INVALID_PARAMS;
        }
        byte b = bArr[0];
        int a2 = b.a(((bArr[1] & 128) >> 7) | ((bArr[0] & 7) << 1));
        int i4 = (aVar.audioData[1] & 120) >> 3;
        this.e = MediaFormat.createAudioFormat("audio/mp4a-latm", a2, i4);
        this.e.setInteger("bitrate", 64000);
        this.e.setInteger("is-adts", 0);
        this.e.setInteger("aac-profile", 2);
        String str2 = a;
        TXCLog.i(str2, "audio decoder media format: " + this.e);
        WeakReference<c> weakReference = this.b;
        if (weakReference != null) {
            c cVar = weakReference.get();
            com.tencent.liteav.basic.g.a aVar2 = new com.tencent.liteav.basic.g.a();
            aVar2.bitsPerChannel = com.tencent.liteav.basic.a.a.h;
            aVar2.channelsPerSample = i4;
            aVar2.sampleRate = a2;
            if (cVar != null) {
                cVar.onPlayAudioInfoChanged(aVar2, aVar2);
            }
        }
        MediaCodec mediaCodec2 = this.c;
        if (mediaCodec2 != null) {
            try {
                mediaCodec2.stop();
                try {
                    this.c.release();
                } catch (Exception e4) {
                    e = e4;
                    i = 1;
                    String str3 = a;
                    TXCLog.e(str3, "hw audio decoder release error: " + i + ". error: " + e);
                    this.c = MediaCodec.createDecoderByType("audio/mp4a-latm");
                    if (Build.VERSION.SDK_INT < 21) {
                    }
                    mediaCodec = this.c;
                    if (mediaCodec != null) {
                    }
                    return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
                }
            } catch (Exception e5) {
                e = e5;
                i = 0;
            }
        }
        try {
            this.c = MediaCodec.createDecoderByType("audio/mp4a-latm");
        } catch (IOException e6) {
            e6.printStackTrace();
            String str4 = a;
            TXCLog.e(str4, "createDecoderByType exception: " + e6.getMessage());
        }
        if (Build.VERSION.SDK_INT < 21) {
            int i5 = 0;
            while (true) {
                try {
                    this.c.configure(this.e, (Surface) null, (MediaCrypto) null, 0);
                    try {
                        this.c.start();
                        break;
                    } catch (MediaCodec.CodecException e7) {
                        e3 = e7;
                        i3 = 1;
                        String str5 = a;
                        TXCLog.e(str5, "CodecException: " + e3 + ". step: " + i3 + ", mediaformat: " + this.e);
                        i5++;
                        if (i5 > 1) {
                            TXCLog.e(a, "decoder start error!");
                            this.c.release();
                            this.c = null;
                            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE;
                        } else if (e3.isRecoverable()) {
                            try {
                                this.c.stop();
                            } catch (Exception unused) {
                            }
                        } else if (e3.isTransient()) {
                            try {
                                Thread.sleep(20L);
                            } catch (InterruptedException e8) {
                                e8.printStackTrace();
                            }
                        } else {
                            TXCLog.e(a, "decoder cath unrecoverable error!");
                            this.c.release();
                            this.c = null;
                            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE;
                        }
                    }
                } catch (MediaCodec.CodecException e9) {
                    e3 = e9;
                    i3 = 0;
                }
            }
        } else {
            int i6 = 0;
            while (true) {
                try {
                    this.c.configure(this.e, (Surface) null, (MediaCrypto) null, 0);
                    try {
                        this.c.start();
                        break;
                    } catch (IllegalStateException e10) {
                        e2 = e10;
                        i2 = 1;
                        String str6 = a;
                        TXCLog.e(str6, "CodecException1: " + e2 + ". step: " + i2);
                        i6++;
                        if (i6 > 1) {
                            TXCLog.e(a, "decoder start error!");
                            this.c.release();
                            this.c = null;
                            return TXEAudioDef.TXE_AUDIO_PLAY_ERR_INVALID_STATE;
                        }
                        try {
                            this.c.reset();
                        } catch (Exception unused2) {
                        }
                    }
                } catch (IllegalStateException e11) {
                    e2 = e11;
                    i2 = 0;
                }
            }
        }
        mediaCodec = this.c;
        if (mediaCodec != null) {
            a(aVar, mediaCodec.getInputBuffers(), this.c.dequeueInputBuffer(10000L));
        }
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
    }

    public void a(com.tencent.liteav.basic.g.a aVar) {
        if (this.g) {
            synchronized (this.h) {
                if (this.h != null) {
                    this.h.add(aVar);
                }
            }
        }
    }

    public long a() {
        float integer;
        MediaFormat mediaFormat = this.e;
        if (mediaFormat != null) {
            if (mediaFormat.getInteger("sample-rate") != 0.0f) {
                return ((this.i.size() * 1024.0f) * 1000.0f) / integer;
            }
        }
        return 0L;
    }

    private int a(com.tencent.liteav.basic.g.a aVar, ByteBuffer[] byteBufferArr, int i) {
        int dequeueOutputBuffer;
        c cVar;
        if (i >= 0) {
            try {
                if (aVar.audioData != null) {
                    ByteBuffer byteBuffer = byteBufferArr[i];
                    byteBuffer.clear();
                    byteBuffer.put(aVar.audioData);
                }
                if (aVar == null || aVar.audioData.length <= 0) {
                    this.c.queueInputBuffer(i, 0, 0, c(), 4);
                } else {
                    this.c.queueInputBuffer(i, 0, aVar.audioData.length, c(), 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (i == -1) {
            return -1;
        }
        ByteBuffer[] outputBuffers = this.c.getOutputBuffers();
        if (this.d == null) {
            this.d = new MediaCodec.BufferInfo();
        }
        do {
            dequeueOutputBuffer = this.c.dequeueOutputBuffer(this.d, 10000L);
            if (dequeueOutputBuffer == -3) {
                outputBuffers = this.c.getOutputBuffers();
                continue;
            } else if (dequeueOutputBuffer == -2) {
                this.e = this.c.getOutputFormat();
                if (this.b != null) {
                    c cVar2 = this.b.get();
                    com.tencent.liteav.basic.g.a aVar2 = new com.tencent.liteav.basic.g.a();
                    aVar2.bitsPerChannel = com.tencent.liteav.basic.a.a.h;
                    aVar2.channelsPerSample = this.e.getInteger("channel-count");
                    aVar2.sampleRate = this.e.getInteger("sample-rate");
                    if (cVar2 != null) {
                        cVar2.onPlayAudioInfoChanged(aVar2, aVar2);
                        continue;
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            } else if (dequeueOutputBuffer >= 0) {
                ByteBuffer byteBuffer2 = outputBuffers[dequeueOutputBuffer];
                byteBuffer2.position(this.d.offset);
                byteBuffer2.limit(this.d.offset + this.d.size);
                byte[] bArr = new byte[this.d.size];
                byteBuffer2.get(bArr);
                long longValue = ((Long) this.i.get(0)).longValue();
                this.i.remove(0);
                if (!(this.b == null || (cVar = this.b.get()) == null)) {
                    cVar.onPlayPcmData(bArr, longValue);
                }
                this.c.releaseOutputBuffer(dequeueOutputBuffer, false);
                continue;
            } else {
                continue;
            }
        } while (dequeueOutputBuffer >= 0);
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
    }
}
