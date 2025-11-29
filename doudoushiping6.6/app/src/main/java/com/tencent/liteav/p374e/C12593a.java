package com.tencent.liteav.p374e;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import com.google.android.exoplayer2.util.C6828n;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.C12463c;
import com.tencent.liteav.p372c.C12567c;
import com.tencent.liteav.p372c.C12571g;
import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.videoediter.audio.C12999b;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.TreeSet;
import java.util.concurrent.LinkedBlockingDeque;

/* renamed from: com.tencent.liteav.e.a */
/* loaded from: classes5.dex */
public class C12593a {

    /* renamed from: b */
    private AbstractC12654r f43467b;

    /* renamed from: c */
    private AbstractC12642g f43468c;

    /* renamed from: d */
    private boolean f43469d;

    /* renamed from: e */
    private int f43470e;

    /* renamed from: f */
    private int f43471f;

    /* renamed from: h */
    private TreeSet<Long> f43473h;

    /* renamed from: i */
    private MediaCodec f43474i;

    /* renamed from: j */
    private Long f43475j;

    /* renamed from: l */
    private int f43477l;

    /* renamed from: m */
    private C12653q f43478m;

    /* renamed from: n */
    private ArrayList<C12586e> f43479n;

    /* renamed from: p */
    private MediaFormat f43481p;

    /* renamed from: k */
    private final Object f43476k = new Object();

    /* renamed from: o */
    private long f43480o = -1;

    /* renamed from: q */
    private Runnable f43482q = new Runnable() { // from class: com.tencent.liteav.e.a.3
        @Override // java.lang.Runnable
        public void run() {
            if (C12593a.this.f43469d) {
                C12593a.this.m29269h();
            }
        }
    };

    /* renamed from: a */
    private C12463c f43466a = new C12463c("HWAudioEncoder");

    /* renamed from: g */
    private LinkedBlockingDeque<C12586e> f43472g = new LinkedBlockingDeque<>();

    /* renamed from: a */
    public void m29286a(AbstractC12654r rVar) {
        this.f43467b = rVar;
    }

    /* renamed from: a */
    public void m29287a(final C12653q qVar) {
        this.f43480o = -1L;
        ArrayList<C12586e> arrayList = this.f43479n;
        if (arrayList == null) {
            this.f43479n = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        this.f43481p = m29275c(qVar);
        synchronized (this) {
            this.f43466a.m29868a(new Runnable() { // from class: com.tencent.liteav.e.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!C12593a.this.f43469d) {
                        C12593a.this.m29279b(qVar);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m29294a() {
        synchronized (this) {
            this.f43466a.m29868a(new Runnable() { // from class: com.tencent.liteav.e.a.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C12593a.this.f43469d) {
                        C12593a.this.m29272e();
                        C12593a.this.f43466a.m29870a().removeCallbacksAndMessages(null);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m29279b(C12653q qVar) {
        MediaCodecInfo a;
        TXCLog.m29915i("AudioMediaCodecEncoder", "startAudioInner");
        if (Build.VERSION.SDK_INT >= 16 && (a = m29285a(C6828n.f22589r)) != null && this.f43481p != null) {
            try {
                this.f43474i = MediaCodec.createByCodecName(a.getName());
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f43474i.configure(this.f43481p, (Surface) null, (MediaCrypto) null, 1);
            this.f43474i.start();
            this.f43472g.clear();
            this.f43469d = true;
            this.f43466a.m29867a(this.f43482q, 1L);
            this.f43473h = new TreeSet<>();
            this.f43475j = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m29272e() {
        TXCLog.m29915i("AudioMediaCodecEncoder", "stopInner");
        if (Build.VERSION.SDK_INT >= 16) {
            MediaCodec mediaCodec = this.f43474i;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.f43474i.release();
            }
            this.f43469d = false;
        }
    }

    /* renamed from: b */
    public void m29282b() {
        this.f43466a = null;
    }

    /* renamed from: a */
    public void m29292a(C12586e eVar) {
        int i = this.f43478m.channelCount * 2048;
        if (eVar.m29327g() <= i) {
            m29281b(eVar);
            return;
        }
        synchronized (this.f43479n) {
            this.f43479n.add(eVar);
        }
        while (true) {
            short[] a = m29293a(i / 2);
            if (a != null) {
                C12586e a2 = m29284a(a);
                if (a2 != null) {
                    m29281b(a2);
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    public C12586e m29278c() {
        C12586e remove;
        synchronized (this.f43479n) {
            remove = this.f43479n.size() > 0 ? this.f43479n.remove(0) : null;
        }
        return remove;
    }

    /* renamed from: a */
    private short[] m29293a(int i) {
        short[] c;
        C12586e c2 = m29278c();
        if (c2 == null || (c = m29277c(c2)) == null) {
            return null;
        }
        short[] copyOf = Arrays.copyOf(c, i);
        int length = c.length;
        if (length < i) {
            while (length < i) {
                C12586e c3 = m29278c();
                if (c3 == null) {
                    synchronized (this.f43479n) {
                        this.f43479n.add(c2);
                    }
                    return null;
                }
                short[] c4 = m29277c(c3);
                if (c4.length + length > i) {
                    short[] a = m29283a(copyOf, length, c4);
                    if (a != null) {
                        length += c4.length - a.length;
                        C12586e a2 = m29284a(a);
                        synchronized (this.f43479n) {
                            this.f43479n.add(a2);
                        }
                    } else {
                        continue;
                    }
                } else {
                    m29283a(copyOf, length, c4);
                    length += c4.length;
                }
            }
            return copyOf;
        } else if (length <= i) {
            return length == i ? m29277c(c2) : copyOf;
        } else {
            C12586e a3 = m29284a(Arrays.copyOfRange(c, i, c.length));
            synchronized (this.f43479n) {
                this.f43479n.add(a3);
            }
            return copyOf;
        }
    }

    /* renamed from: c */
    private short[] m29277c(C12586e eVar) {
        return C12999b.m27553a(eVar.m29340b(), eVar.m29327g());
    }

    /* renamed from: a */
    private C12586e m29284a(short[] sArr) {
        if (sArr == null || sArr.length == 0) {
            return null;
        }
        C12586e eVar = new C12586e();
        eVar.m29343a(C12999b.m27551a(sArr));
        eVar.m29333d(sArr.length * 2);
        return eVar;
    }

    /* renamed from: a */
    private short[] m29283a(short[] sArr, int i, short[] sArr2) {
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

    /* renamed from: f */
    private Long m29271f() {
        long j;
        int i = this.f43477l;
        if (i == 0) {
            j = this.f43480o;
        } else {
            j = this.f43480o + ((i * 1024000000) / this.f43478m.sampleRate);
        }
        this.f43477l++;
        return Long.valueOf(j);
    }

    /* renamed from: b */
    public void m29281b(C12586e eVar) {
        this.f43470e++;
        try {
            this.f43472g.put(eVar);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        synchronized (this.f43476k) {
            if (this.f43473h != null) {
                if (this.f43480o == -1) {
                    this.f43480o = eVar.m29331e();
                }
                long longValue = m29271f().longValue();
                boolean m = C12573i.m29459a().m29434m();
                boolean b = C12571g.m29480a().m29478b();
                if (m && !b) {
                    longValue += C12567c.m29503a().m29496f();
                }
                this.f43473h.add(Long.valueOf(longValue));
            }
        }
        while (this.f43472g.size() > 0 && this.f43469d) {
            C12586e g = m29270g();
            if (g == null) {
                AbstractC12642g gVar = this.f43468c;
                if (gVar != null) {
                    gVar.mo28533a(this.f43472g.size());
                }
            } else {
                C12586e eVar2 = null;
                try {
                    eVar2 = this.f43472g.take();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                if (eVar2 != null) {
                    m29291a(g, eVar2);
                }
            }
        }
    }

    /* renamed from: g */
    private C12586e m29270g() {
        int dequeueInputBuffer;
        ByteBuffer byteBuffer;
        if (Build.VERSION.SDK_INT < 16 || (dequeueInputBuffer = this.f43474i.dequeueInputBuffer(10000L)) < 0) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            byteBuffer = this.f43474i.getInputBuffer(dequeueInputBuffer);
        } else {
            byteBuffer = this.f43474i.getInputBuffers()[dequeueInputBuffer];
        }
        ByteBuffer byteBuffer2 = byteBuffer;
        byteBuffer2.clear();
        return new C12586e(byteBuffer2, 0, 0L, dequeueInputBuffer, 0, 0);
    }

    /* renamed from: a */
    private void m29291a(C12586e eVar, C12586e eVar2) {
        if (Build.VERSION.SDK_INT >= 16) {
            int d = eVar.m29334d();
            ByteBuffer b = eVar.m29340b();
            if (eVar2.m29311p()) {
                this.f43474i.queueInputBuffer(d, 0, 0, eVar2.m29331e(), 4);
                return;
            }
            ByteBuffer duplicate = eVar2.m29340b().duplicate();
            duplicate.rewind();
            duplicate.limit(eVar2.m29327g());
            b.rewind();
            if (eVar2.m29327g() <= b.remaining()) {
                b.put(duplicate);
                this.f43474i.queueInputBuffer(d, 0, eVar2.m29327g(), eVar2.m29331e(), 0);
                return;
            }
            TXCLog.m29916e("AudioMediaCodecEncoder", "input size is larger than buffer capacity. should increate buffer capacity by setting MediaFormat.KEY_MAX_INPUT_SIZE while configure. mime = ");
            throw new IllegalArgumentException("input size is larger than buffer capacity. should increate buffer capacity by setting MediaFormat.KEY_MAX_INPUT_SIZE while configure. mime = ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m29269h() {
        ByteBuffer byteBuffer;
        if (Build.VERSION.SDK_INT >= 16) {
            if (this.f43474i == null) {
                TXCLog.m29916e("AudioMediaCodecEncoder", "onDecodeOutput, mMediaCodec is null");
                C12463c cVar = this.f43466a;
                if (cVar != null) {
                    cVar.m29867a(this.f43482q, 10L);
                    return;
                }
                return;
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            ByteBuffer[] outputBuffers = this.f43474i.getOutputBuffers();
            int dequeueOutputBuffer = this.f43474i.dequeueOutputBuffer(bufferInfo, 10000L);
            if (dequeueOutputBuffer == -1) {
                C12463c cVar2 = this.f43466a;
                if (cVar2 != null) {
                    cVar2.m29866b(this.f43482q);
                    return;
                }
                return;
            }
            if (dequeueOutputBuffer == -3) {
                this.f43474i.getOutputBuffers();
            } else if (dequeueOutputBuffer == -2) {
                MediaFormat outputFormat = this.f43474i.getOutputFormat();
                AbstractC12654r rVar = this.f43467b;
                if (rVar != null) {
                    rVar.mo28531a(outputFormat);
                }
            } else if (dequeueOutputBuffer >= 0) {
                if (Build.VERSION.SDK_INT >= 21) {
                    byteBuffer = this.f43474i.getOutputBuffer(dequeueOutputBuffer);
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
                    if (!(this.f43467b == null || bufferInfo.size == 0)) {
                        this.f43471f++;
                        bufferInfo.presentationTimeUs = m29274d();
                        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                        ByteBuffer wrap = ByteBuffer.wrap(bArr);
                        bufferInfo2.set(bufferInfo.offset, bArr.length, bufferInfo.presentationTimeUs, bufferInfo.flags);
                        this.f43467b.mo28530a(wrap, bufferInfo);
                    }
                    this.f43474i.releaseOutputBuffer(dequeueOutputBuffer, false);
                    if ((bufferInfo.flags & 4) != 0) {
                        AbstractC12654r rVar2 = this.f43467b;
                        if (rVar2 != null) {
                            rVar2.mo28532a();
                            return;
                        }
                        return;
                    }
                } else {
                    throw new RuntimeException("encoderOutputBuffer " + dequeueOutputBuffer + " was null.mime:");
                }
            }
            C12463c cVar3 = this.f43466a;
            if (cVar3 != null) {
                cVar3.m29866b(this.f43482q);
            }
        }
    }

    /* renamed from: d */
    protected long m29274d() {
        synchronized (this.f43476k) {
            if (!this.f43473h.isEmpty()) {
                this.f43475j = this.f43473h.pollFirst();
                return this.f43475j.longValue();
            }
            this.f43475j = Long.valueOf(this.f43475j.longValue() + 100);
            return this.f43475j.longValue();
        }
    }

    /* renamed from: c */
    private MediaFormat m29275c(C12653q qVar) {
        this.f43478m = qVar;
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat(C6828n.f22589r, qVar.sampleRate, qVar.channelCount);
        createAudioFormat.setInteger("bitrate", qVar.audioBitrate);
        createAudioFormat.setInteger("aac-profile", 2);
        int i = qVar.channelCount * 1024 * 2;
        if (i <= 102400) {
            i = ShareConstants.MD5_FILE_BUF_LENGTH;
        }
        createAudioFormat.setInteger("max-input-size", i);
        return createAudioFormat;
    }

    /* renamed from: a */
    private static MediaCodecInfo m29285a(String str) {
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

    /* renamed from: a */
    public void m29288a(AbstractC12642g gVar) {
        TXCLog.m29915i("AudioMediaCodecEncoder", "setPCMQueueCallback listener:" + gVar);
        this.f43468c = gVar;
    }
}
