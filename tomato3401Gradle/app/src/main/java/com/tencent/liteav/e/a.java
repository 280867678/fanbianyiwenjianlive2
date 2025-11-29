package com.tencent.liteav.e;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.c;
import com.tencent.liteav.c.g;
import com.tencent.liteav.c.i;
import com.tencent.liteav.d.e;
import com.tencent.liteav.videoediter.audio.b;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.TreeSet;
import java.util.concurrent.LinkedBlockingDeque;

/* compiled from: AudioMediaCodecEncoder.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    private r f1009b;
    private g c;
    private boolean d;
    private int e;
    private int f;
    private TreeSet<Long> h;
    private MediaCodec i;
    private Long j;
    private int l;
    private q m;
    private ArrayList<e> n;
    private MediaFormat p;
    private final Object k = new Object();
    private long o = -1;
    private Runnable q = new Runnable() { // from class: com.tencent.liteav.e.a.3
        @Override // java.lang.Runnable
        public void run() {
            if (a.this.d) {
                a.this.h();
            }
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private c f1008a = new c("HWAudioEncoder");
    private LinkedBlockingDeque<e> g = new LinkedBlockingDeque<>();

    public void a(r rVar) {
        this.f1009b = rVar;
    }

    public void a(final q qVar) {
        this.o = -1L;
        ArrayList<e> arrayList = this.n;
        if (arrayList == null) {
            this.n = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        this.p = c(qVar);
        synchronized (this) {
            this.f1008a.a(new Runnable() { // from class: com.tencent.liteav.e.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!a.this.d) {
                        a.this.b(qVar);
                    }
                }
            });
        }
    }

    public void a() {
        synchronized (this) {
            this.f1008a.a(new Runnable() { // from class: com.tencent.liteav.e.a.2
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.d) {
                        a.this.e();
                        a.this.f1008a.a().removeCallbacksAndMessages(null);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(q qVar) {
        MediaCodecInfo a2;
        TXCLog.i("AudioMediaCodecEncoder", "startAudioInner");
        if (Build.VERSION.SDK_INT >= 16 && (a2 = a("audio/mp4a-latm")) != null && this.p != null) {
            try {
                this.i = MediaCodec.createByCodecName(a2.getName());
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.i.configure(this.p, (Surface) null, (MediaCrypto) null, 1);
            this.i.start();
            this.g.clear();
            this.d = true;
            this.f1008a.a(this.q, 1L);
            this.h = new TreeSet<>();
            this.j = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        TXCLog.i("AudioMediaCodecEncoder", "stopInner");
        if (Build.VERSION.SDK_INT >= 16) {
            MediaCodec mediaCodec = this.i;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.i.release();
            }
            this.d = false;
        }
    }

    public void b() {
        this.f1008a = null;
    }

    public void a(e eVar) {
        int i = this.m.channelCount * 2048;
        if (eVar.g() <= i) {
            b(eVar);
            return;
        }
        synchronized (this.n) {
            this.n.add(eVar);
        }
        while (true) {
            short[] a2 = a(i / 2);
            if (a2 != null) {
                e a3 = a(a2);
                if (a3 != null) {
                    b(a3);
                }
            } else {
                return;
            }
        }
    }

    public e c() {
        e remove;
        synchronized (this.n) {
            remove = this.n.size() > 0 ? this.n.remove(0) : null;
        }
        return remove;
    }

    private short[] a(int i) {
        short[] c;
        e c2 = c();
        if (c2 == null || (c = c(c2)) == null) {
            return null;
        }
        short[] copyOf = Arrays.copyOf(c, i);
        int length = c.length;
        if (length < i) {
            while (length < i) {
                e c3 = c();
                if (c3 == null) {
                    synchronized (this.n) {
                        this.n.add(c2);
                    }
                    return null;
                }
                short[] c4 = c(c3);
                if (c4.length + length > i) {
                    short[] a2 = a(copyOf, length, c4);
                    if (a2 != null) {
                        length += c4.length - a2.length;
                        e a3 = a(a2);
                        synchronized (this.n) {
                            this.n.add(a3);
                        }
                    } else {
                        continue;
                    }
                } else {
                    a(copyOf, length, c4);
                    length += c4.length;
                }
            }
            return copyOf;
        } else if (length <= i) {
            return length == i ? c(c2) : copyOf;
        } else {
            e a4 = a(Arrays.copyOfRange(c, i, c.length));
            synchronized (this.n) {
                this.n.add(a4);
            }
            return copyOf;
        }
    }

    private short[] c(e eVar) {
        return b.a(eVar.b(), eVar.g());
    }

    private e a(short[] sArr) {
        if (sArr == null || sArr.length == 0) {
            return null;
        }
        e eVar = new e();
        eVar.a(b.a(sArr));
        eVar.d(sArr.length * 2);
        return eVar;
    }

    private short[] a(short[] sArr, int i, short[] sArr2) {
        int i2 = 0;
        while (i2 < sArr2.length && i < sArr.length) {
            sArr[i] = sArr2[i2];
            i++;
            i2++;
        }
        if ((sArr2.length - i2) + 1 > 0) {
            return Arrays.copyOfRange(sArr2, i2, sArr2.length);
        }
        return null;
    }

    private Long f() {
        long j;
        int i = this.l;
        if (i == 0) {
            j = this.o;
        } else {
            j = this.o + ((i * 1024000000) / this.m.sampleRate);
        }
        this.l++;
        return Long.valueOf(j);
    }

    public void b(e eVar) {
        this.e++;
        try {
            this.g.put(eVar);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        synchronized (this.k) {
            if (this.h != null) {
                if (this.o == -1) {
                    this.o = eVar.e();
                }
                long longValue = f().longValue();
                boolean m = i.a().m();
                boolean b2 = g.a().b();
                if (m && !b2) {
                    longValue += com.tencent.liteav.c.c.a().f();
                }
                this.h.add(Long.valueOf(longValue));
            }
        }
        while (this.g.size() > 0 && this.d) {
            e g = g();
            if (g == null) {
                g gVar = this.c;
                if (gVar != null) {
                    gVar.a(this.g.size());
                }
            } else {
                e eVar2 = null;
                try {
                    eVar2 = this.g.take();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                if (eVar2 != null) {
                    a(g, eVar2);
                }
            }
        }
    }

    private e g() {
        int dequeueInputBuffer;
        ByteBuffer byteBuffer;
        if (Build.VERSION.SDK_INT < 16 || (dequeueInputBuffer = this.i.dequeueInputBuffer(10000L)) < 0) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            byteBuffer = this.i.getInputBuffer(dequeueInputBuffer);
        } else {
            byteBuffer = this.i.getInputBuffers()[dequeueInputBuffer];
        }
        ByteBuffer byteBuffer2 = byteBuffer;
        byteBuffer2.clear();
        return new e(byteBuffer2, 0, 0L, dequeueInputBuffer, 0, 0);
    }

    private void a(e eVar, e eVar2) {
        if (Build.VERSION.SDK_INT >= 16) {
            int d = eVar.d();
            ByteBuffer b2 = eVar.b();
            if (eVar2.p()) {
                this.i.queueInputBuffer(d, 0, 0, eVar2.e(), 4);
                return;
            }
            ByteBuffer duplicate = eVar2.b().duplicate();
            duplicate.rewind();
            duplicate.limit(eVar2.g());
            b2.rewind();
            if (eVar2.g() <= b2.remaining()) {
                b2.put(duplicate);
                this.i.queueInputBuffer(d, 0, eVar2.g(), eVar2.e(), 0);
                return;
            }
            TXCLog.e("AudioMediaCodecEncoder", "input size is larger than buffer capacity. should increate buffer capacity by setting MediaFormat.KEY_MAX_INPUT_SIZE while configure. mime = ");
            throw new IllegalArgumentException("input size is larger than buffer capacity. should increate buffer capacity by setting MediaFormat.KEY_MAX_INPUT_SIZE while configure. mime = ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        ByteBuffer byteBuffer;
        if (Build.VERSION.SDK_INT >= 16) {
            if (this.i == null) {
                TXCLog.e("AudioMediaCodecEncoder", "onDecodeOutput, mMediaCodec is null");
                c cVar = this.f1008a;
                if (cVar != null) {
                    cVar.a(this.q, 10L);
                    return;
                }
                return;
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            ByteBuffer[] outputBuffers = this.i.getOutputBuffers();
            int dequeueOutputBuffer = this.i.dequeueOutputBuffer(bufferInfo, 10000L);
            if (dequeueOutputBuffer == -1) {
                c cVar2 = this.f1008a;
                if (cVar2 != null) {
                    cVar2.b(this.q);
                    return;
                }
                return;
            }
            if (dequeueOutputBuffer == -3) {
                this.i.getOutputBuffers();
            } else if (dequeueOutputBuffer == -2) {
                MediaFormat outputFormat = this.i.getOutputFormat();
                r rVar = this.f1009b;
                if (rVar != null) {
                    rVar.a(outputFormat);
                }
            } else if (dequeueOutputBuffer >= 0) {
                if (Build.VERSION.SDK_INT >= 21) {
                    byteBuffer = this.i.getOutputBuffer(dequeueOutputBuffer);
                } else {
                    byteBuffer = outputBuffers[dequeueOutputBuffer];
                }
                if (byteBuffer != null) {
                    byte[] bArr = new byte[bufferInfo.size];
                    byteBuffer.position(bufferInfo.offset);
                    byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    byteBuffer.get(bArr, 0, bufferInfo.size);
                    if ((bufferInfo.flags & 2) == 2) {
                        bufferInfo.size = 0;
                    }
                    if (!(this.f1009b == null || bufferInfo.size == 0)) {
                        this.f++;
                        bufferInfo.presentationTimeUs = d();
                        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                        ByteBuffer wrap = ByteBuffer.wrap(bArr);
                        bufferInfo2.set(bufferInfo.offset, bArr.length, bufferInfo.presentationTimeUs, bufferInfo.flags);
                        this.f1009b.a(wrap, bufferInfo);
                    }
                    this.i.releaseOutputBuffer(dequeueOutputBuffer, false);
                    if ((bufferInfo.flags & 4) != 0) {
                        r rVar2 = this.f1009b;
                        if (rVar2 != null) {
                            rVar2.a();
                            return;
                        }
                        return;
                    }
                } else {
                    throw new RuntimeException("encoderOutputBuffer " + dequeueOutputBuffer + " was null.mime:");
                }
            }
            c cVar3 = this.f1008a;
            if (cVar3 != null) {
                cVar3.b(this.q);
            }
        }
    }

    protected long d() {
        synchronized (this.k) {
            if (!this.h.isEmpty()) {
                this.j = this.h.pollFirst();
                return this.j.longValue();
            }
            this.j = Long.valueOf(this.j.longValue() + 100);
            return this.j.longValue();
        }
    }

    private MediaFormat c(q qVar) {
        this.m = qVar;
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", qVar.sampleRate, qVar.channelCount);
        createAudioFormat.setInteger("bitrate", qVar.audioBitrate);
        createAudioFormat.setInteger("aac-profile", 2);
        int i = qVar.channelCount * 1024 * 2;
        if (i <= 102400) {
            i = 102400;
        }
        createAudioFormat.setInteger("max-input-size", i);
        return createAudioFormat;
    }

    private static MediaCodecInfo a(String str) {
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str)) {
                        return codecInfoAt;
                    }
                }
                continue;
            }
        }
        return null;
    }

    public void a(g gVar) {
        TXCLog.i("AudioMediaCodecEncoder", "setPCMQueueCallback listener:" + gVar);
        this.c = gVar;
    }
}
