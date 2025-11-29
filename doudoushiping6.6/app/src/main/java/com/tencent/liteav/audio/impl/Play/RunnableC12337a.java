package com.tencent.liteav.audio.impl.Play;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.liteav.audio.AbstractC12334c;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p359a.C12398a;
import com.tencent.liteav.basic.p365g.C12454a;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/* renamed from: com.tencent.liteav.audio.impl.Play.a */
/* loaded from: classes5.dex */
public class RunnableC12337a implements Runnable {

    /* renamed from: a */
    private static final String f42052a = "AudioCenter:" + RunnableC12337a.class.getSimpleName();

    /* renamed from: d */
    private MediaCodec.BufferInfo f42055d;

    /* renamed from: e */
    private MediaFormat f42056e;

    /* renamed from: h */
    private Vector<C12454a> f42059h;

    /* renamed from: i */
    private List f42060i;

    /* renamed from: b */
    private WeakReference<AbstractC12334c> f42053b = null;

    /* renamed from: c */
    private MediaCodec f42054c = null;

    /* renamed from: f */
    private long f42057f = 0;

    /* renamed from: g */
    private volatile boolean f42058g = false;

    /* renamed from: j */
    private Thread f42061j = null;

    /* renamed from: a */
    public void m30435a(WeakReference<AbstractC12334c> weakReference) {
        if (this.f42058g) {
            m30434b();
        }
        this.f42053b = weakReference;
        this.f42057f = 0L;
        this.f42059h = new Vector<>();
        this.f42060i = new ArrayList();
        this.f42058g = true;
        this.f42061j = new Thread(this);
        this.f42061j.setName(f42052a);
        this.f42061j.start();
    }

    /* renamed from: a */
    public void m30437a(C12454a aVar) {
        if (this.f42058g) {
            synchronized (this.f42059h) {
                if (this.f42059h != null) {
                    this.f42059h.add(aVar);
                }
            }
        }
    }

    /* renamed from: a */
    public long m30438a() {
        float integer;
        MediaFormat mediaFormat = this.f42056e;
        if (mediaFormat != null) {
            if (mediaFormat.getInteger("sample-rate") != 0.0f) {
                return ((this.f42060i.size() * 1024.0f) * 1000.0f) / integer;
            }
        }
        return 0L;
    }

    /* renamed from: b */
    public void m30434b() {
        this.f42058g = false;
        Thread thread = this.f42061j;
        if (thread != null) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            this.f42061j = null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean isEmpty;
        Exception e;
        int i;
        C12454a remove;
        while (true) {
            ByteBuffer[] byteBufferArr = null;
            if (this.f42058g) {
                synchronized (this.f42059h) {
                    isEmpty = this.f42059h.isEmpty();
                }
                if (isEmpty) {
                    try {
                        Thread.sleep(10L);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else {
                    int i2 = -1;
                    MediaCodec mediaCodec = this.f42054c;
                    if (mediaCodec != null) {
                        try {
                            byteBufferArr = mediaCodec.getInputBuffers();
                            i = 1;
                        } catch (Exception e3) {
                            e = e3;
                            i = 0;
                        }
                        try {
                            i2 = this.f42054c.dequeueInputBuffer(10000L);
                            if (i2 < 0) {
                                return;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            String str = f42052a;
                            TXCLog.m29916e(str, "Exception. step: " + i + ", error: " + e);
                            return;
                        }
                    }
                    synchronized (this.f42059h) {
                        remove = this.f42059h.remove(0);
                    }
                    if (remove.packetType == C12398a.f42312k) {
                        m30433b(remove);
                    } else if (remove.packetType == C12398a.f42313l) {
                        this.f42060i.add(new Long(remove.timestamp));
                        m30436a(remove, byteBufferArr, i2);
                    } else {
                        TXCLog.m29916e(f42052a, "not support audio format");
                    }
                }
            } else {
                MediaCodec mediaCodec2 = this.f42054c;
                if (mediaCodec2 != null) {
                    mediaCodec2.stop();
                    this.f42054c.release();
                    this.f42054c = null;
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0184  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m30433b(com.tencent.liteav.basic.p365g.C12454a r12) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.audio.impl.Play.RunnableC12337a.m30433b(com.tencent.liteav.basic.g.a):int");
    }

    /* renamed from: a */
    private int m30436a(C12454a aVar, ByteBuffer[] byteBufferArr, int i) {
        int dequeueOutputBuffer;
        AbstractC12334c cVar;
        if (i >= 0) {
            try {
                if (aVar.audioData != null) {
                    ByteBuffer byteBuffer = byteBufferArr[i];
                    byteBuffer.clear();
                    byteBuffer.put(aVar.audioData);
                }
                if (aVar == null || aVar.audioData.length <= 0) {
                    this.f42054c.queueInputBuffer(i, 0, 0, m30432c(), 4);
                } else {
                    this.f42054c.queueInputBuffer(i, 0, aVar.audioData.length, m30432c(), 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (i == -1) {
            return -1;
        }
        ByteBuffer[] outputBuffers = this.f42054c.getOutputBuffers();
        if (this.f42055d == null) {
            this.f42055d = new MediaCodec.BufferInfo();
        }
        do {
            dequeueOutputBuffer = this.f42054c.dequeueOutputBuffer(this.f42055d, 10000L);
            if (dequeueOutputBuffer == -3) {
                outputBuffers = this.f42054c.getOutputBuffers();
                continue;
            } else if (dequeueOutputBuffer == -2) {
                this.f42056e = this.f42054c.getOutputFormat();
                if (this.f42053b != null) {
                    AbstractC12334c cVar2 = this.f42053b.get();
                    C12454a aVar2 = new C12454a();
                    aVar2.bitsPerChannel = C12398a.f42309h;
                    aVar2.channelsPerSample = this.f42056e.getInteger("channel-count");
                    aVar2.sampleRate = this.f42056e.getInteger("sample-rate");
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
                byteBuffer2.position(this.f42055d.offset);
                byteBuffer2.limit(this.f42055d.offset + this.f42055d.size);
                byte[] bArr = new byte[this.f42055d.size];
                byteBuffer2.get(bArr);
                long longValue = ((Long) this.f42060i.get(0)).longValue();
                this.f42060i.remove(0);
                if (!(this.f42053b == null || (cVar = this.f42053b.get()) == null)) {
                    cVar.onPlayPcmData(bArr, longValue);
                }
                this.f42054c.releaseOutputBuffer(dequeueOutputBuffer, false);
                continue;
            } else {
                continue;
            }
        } while (dequeueOutputBuffer >= 0);
        return TXEAudioDef.TXE_AUDIO_PLAY_ERR_OK;
    }

    /* renamed from: c */
    private long m30432c() {
        long timeTick = TXCTimeUtil.getTimeTick();
        long j = this.f42057f;
        if (timeTick < j) {
            timeTick += j - timeTick;
        }
        this.f42057f = timeTick;
        return timeTick;
    }
}
