package com.tencent.liteav.audio.impl.Record;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.google.android.exoplayer2.util.C6828n;
import com.tencent.liteav.audio.AbstractC12335d;
import com.tencent.liteav.audio.C12333b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.ugc.TXRecordCommon;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Vector;

/* renamed from: com.tencent.liteav.audio.impl.Record.e */
/* loaded from: classes5.dex */
public class C12347e extends Thread {

    /* renamed from: a */
    private MediaCodec.BufferInfo f42098a;

    /* renamed from: b */
    private MediaCodecInfo f42099b;

    /* renamed from: c */
    private MediaFormat f42100c;

    /* renamed from: d */
    private MediaCodec f42101d;

    /* renamed from: e */
    private Vector<byte[]> f42102e;

    /* renamed from: f */
    private WeakReference<AbstractC12335d> f42103f;

    /* renamed from: g */
    private volatile boolean f42104g = false;

    /* renamed from: h */
    private volatile boolean f42105h = false;

    /* renamed from: i */
    private final Object f42106i = new Object();

    /* renamed from: j */
    private long f42107j = 0;

    /* renamed from: k */
    private int f42108k = C12333b.f42030a;

    /* renamed from: l */
    private int f42109l = C12333b.f42031b;

    /* renamed from: m */
    private int f42110m = C12333b.f42032c;

    /* renamed from: n */
    private byte[] f42111n;

    static {
        C12462b.m29875e();
    }

    @TargetApi(16)
    public C12347e() {
        super("TXAudioRecordThread");
    }

    /* renamed from: a */
    public void m30394a(int i, int i2, int i3, int i4, WeakReference<AbstractC12335d> weakReference) {
        this.f42103f = weakReference;
        this.f42098a = new MediaCodec.BufferInfo();
        this.f42102e = new Vector<>();
        this.f42108k = i2;
        this.f42109l = i3;
        this.f42110m = i4;
        m30390b();
    }

    /* renamed from: a */
    public void m30391a(byte[] bArr, long j) {
        Vector<byte[]> vector = this.f42102e;
        if (!(vector == null || bArr == null)) {
            synchronized (vector) {
                if (this.f42102e != null) {
                    this.f42102e.add(bArr);
                } else {
                    return;
                }
            }
        }
        synchronized (this.f42106i) {
            this.f42106i.notify();
        }
    }

    /* renamed from: a */
    public void m30395a() {
        m30388c();
    }

    /* renamed from: b */
    private void m30390b() {
        this.f42099b = m30393a(C6828n.f22589r);
        if (this.f42099b == null) {
            TXCLog.m29916e("AudioCenter:TXCAudioHWEncoder", "Unable to find an appropriate codec for audio/mp4a-latm");
            return;
        }
        TXCLog.m29915i("AudioCenter:TXCAudioHWEncoder", "selected codec: " + this.f42099b.getName());
        int i = this.f42108k;
        int i2 = TXRecordCommon.AUDIO_SAMPLERATE_32000;
        if (i >= 32000) {
            i2 = C17720u.f56317ao;
        }
        this.f42100c = MediaFormat.createAudioFormat(C6828n.f22589r, this.f42108k, this.f42109l);
        this.f42100c.setInteger("bitrate", i2);
        this.f42100c.setInteger("channel-count", this.f42109l);
        this.f42100c.setInteger("sample-rate", this.f42108k);
        this.f42100c.setInteger("aac-profile", 2);
        TXCLog.m29915i("AudioCenter:TXCAudioHWEncoder", "format: " + this.f42100c);
        try {
            m30387d();
        } catch (Exception e) {
            e.printStackTrace();
        }
        start();
    }

    /* renamed from: c */
    private void m30388c() {
        this.f42105h = true;
    }

    @TargetApi(16)
    /* renamed from: d */
    private void m30387d() throws IOException {
        if (this.f42101d == null) {
            this.f42101d = MediaCodec.createEncoderByType(C6828n.f22589r);
            this.f42101d.configure(this.f42100c, (Surface) null, (MediaCrypto) null, 1);
            this.f42101d.start();
            TXCLog.m29915i("AudioCenter:TXCAudioHWEncoder", "prepare finishing");
            this.f42104g = true;
        }
    }

    /* renamed from: e */
    private void m30386e() {
        MediaCodec mediaCodec = this.f42101d;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.f42101d.release();
            this.f42101d = null;
        }
        this.f42104g = false;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        boolean isEmpty;
        byte[] remove;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(1024);
        while (!this.f42105h) {
            if (this.f42104g) {
                synchronized (this.f42102e) {
                    isEmpty = this.f42102e.isEmpty();
                }
                if (isEmpty) {
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } else {
                    synchronized (this.f42102e) {
                        remove = this.f42102e.remove(0);
                    }
                    if (remove != null) {
                        try {
                            allocateDirect.clear();
                            if (remove.length > allocateDirect.capacity()) {
                                allocateDirect = ByteBuffer.allocateDirect(remove.length);
                            }
                            allocateDirect.clear();
                            allocateDirect.put(remove);
                            allocateDirect.flip();
                            m30392a(allocateDirect, remove.length, m30385f());
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            } else {
                synchronized (this.f42106i) {
                    try {
                        this.f42106i.wait();
                    } catch (InterruptedException e3) {
                        e3.printStackTrace();
                    }
                }
            }
        }
        m30386e();
    }

    /* renamed from: a */
    private void m30392a(ByteBuffer byteBuffer, int i, long j) {
        int dequeueOutputBuffer;
        if (!this.f42105h) {
            ByteBuffer[] inputBuffers = this.f42101d.getInputBuffers();
            int dequeueInputBuffer = this.f42101d.dequeueInputBuffer(10000L);
            if (dequeueInputBuffer >= 0) {
                ByteBuffer byteBuffer2 = inputBuffers[dequeueInputBuffer];
                byteBuffer2.clear();
                if (byteBuffer != null) {
                    byteBuffer2.put(byteBuffer);
                }
                if (i <= 0) {
                    TXCLog.m29915i("AudioCenter:TXCAudioHWEncoder", "send BUFFER_FLAG_END_OF_STREAM");
                    this.f42101d.queueInputBuffer(dequeueInputBuffer, 0, 0, j, 4);
                } else {
                    this.f42101d.queueInputBuffer(dequeueInputBuffer, 0, i, j, 0);
                }
            }
            ByteBuffer[] outputBuffers = this.f42101d.getOutputBuffers();
            do {
                dequeueOutputBuffer = this.f42101d.dequeueOutputBuffer(this.f42098a, 10000L);
                if (dequeueOutputBuffer != -1) {
                    if (dequeueOutputBuffer == -3) {
                        outputBuffers = this.f42101d.getOutputBuffers();
                        continue;
                    } else if (dequeueOutputBuffer == -2) {
                        this.f42101d.getOutputFormat();
                        continue;
                    } else if (dequeueOutputBuffer < 0) {
                        continue;
                    } else {
                        ByteBuffer byteBuffer3 = outputBuffers[dequeueOutputBuffer];
                        if ((this.f42098a.flags & 2) != 0) {
                            TXCLog.m29917d("AudioCenter:TXCAudioHWEncoder", "drain:BUFFER_FLAG_CODEC_CONFIG");
                            this.f42098a.size = 0;
                        }
                        if (this.f42098a.size != 0) {
                            this.f42098a.presentationTimeUs = m30385f();
                            this.f42111n = new byte[byteBuffer3.limit()];
                            byteBuffer3.get(this.f42111n);
                            m30389b(this.f42111n, this.f42098a.presentationTimeUs);
                            this.f42107j = this.f42098a.presentationTimeUs;
                        }
                        this.f42101d.releaseOutputBuffer(dequeueOutputBuffer, false);
                        continue;
                    }
                }
            } while (dequeueOutputBuffer >= 0);
        }
    }

    /* renamed from: f */
    private long m30385f() {
        long timeTick = TXCTimeUtil.getTimeTick();
        long j = this.f42107j;
        return timeTick < j ? timeTick + (j - timeTick) : timeTick;
    }

    /* renamed from: a */
    private static final MediaCodecInfo m30393a(String str) {
        TXCLog.m29914v("AudioCenter:TXCAudioHWEncoder", "selectAudioCodec:");
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                for (int i2 = 0; i2 < supportedTypes.length; i2++) {
                    TXCLog.m29915i("AudioCenter:TXCAudioHWEncoder", "supportedType:" + codecInfoAt.getName() + ",MIME=" + supportedTypes[i2]);
                    if (supportedTypes[i2].equalsIgnoreCase(str)) {
                        return codecInfoAt;
                    }
                }
                continue;
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m30389b(byte[] bArr, long j) {
        AbstractC12335d dVar;
        WeakReference<AbstractC12335d> weakReference = this.f42103f;
        if (weakReference != null && (dVar = weakReference.get()) != null) {
            dVar.onRecordEncData(bArr, j, this.f42108k, this.f42109l, this.f42110m);
        }
    }
}
