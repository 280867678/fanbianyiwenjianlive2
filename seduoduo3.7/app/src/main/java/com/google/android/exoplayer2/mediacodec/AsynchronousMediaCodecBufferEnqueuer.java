package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class AsynchronousMediaCodecBufferEnqueuer {

    /* renamed from: a */
    public static final ArrayDeque<MessageParams> f16051a = new ArrayDeque<>();

    /* renamed from: b */
    public static final Object f16052b = new Object();

    /* renamed from: c */
    public final MediaCodec f16053c;

    /* renamed from: d */
    public final HandlerThread f16054d;

    /* renamed from: e */
    public Handler f16055e;

    /* renamed from: f */
    public final AtomicReference<RuntimeException> f16056f;

    /* renamed from: g */
    public final ConditionVariable f16057g;

    /* renamed from: h */
    public final boolean f16058h;

    /* renamed from: i */
    public boolean f16059i;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class MessageParams {

        /* renamed from: a */
        public int f16060a;

        /* renamed from: b */
        public int f16061b;

        /* renamed from: c */
        public int f16062c;

        /* renamed from: d */
        public final MediaCodec.CryptoInfo f16063d = new MediaCodec.CryptoInfo();

        /* renamed from: e */
        public long f16064e;

        /* renamed from: f */
        public int f16065f;

        /* renamed from: a */
        public void m28687a(int i, int i2, int i3, long j, int i4) {
            this.f16060a = i;
            this.f16061b = i2;
            this.f16062c = i3;
            this.f16064e = j;
            this.f16065f = i4;
        }
    }

    public AsynchronousMediaCodecBufferEnqueuer(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z) {
        this(mediaCodec, handlerThread, z, new ConditionVariable());
    }

    /* renamed from: d */
    public static MessageParams m28693d() {
        synchronized (f16051a) {
            if (f16051a.isEmpty()) {
                return new MessageParams();
            }
            return f16051a.removeFirst();
        }
    }

    /* renamed from: f */
    public static boolean m28691f() {
        String a = Ascii.m19140a(Util.f19579c);
        return a.contains("samsung") || a.contains("motorola");
    }

    /* renamed from: b */
    public void m28695b(int i, int i2, int i3, long j, int i4) {
        m28692e();
        MessageParams d = m28693d();
        d.m28687a(i, i2, i3, j, i4);
        Handler handler = this.f16055e;
        Util.m25335a(handler);
        handler.obtainMessage(0, d).sendToTarget();
    }

    /* renamed from: c */
    public final void m28694c() throws InterruptedException {
        Handler handler = this.f16055e;
        Util.m25335a(handler);
        handler.removeCallbacksAndMessages(null);
        m28707a();
        m28692e();
    }

    /* renamed from: e */
    public final void m28692e() {
        RuntimeException andSet = this.f16056f.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    /* renamed from: g */
    public void m28690g() {
        if (this.f16059i) {
            m28696b();
            this.f16054d.quit();
        }
        this.f16059i = false;
    }

    /* renamed from: h */
    public void m28689h() {
        if (!this.f16059i) {
            this.f16054d.start();
            this.f16055e = new Handler(this.f16054d.getLooper()) { // from class: com.google.android.exoplayer2.mediacodec.AsynchronousMediaCodecBufferEnqueuer.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    AsynchronousMediaCodecBufferEnqueuer.this.m28703a(message);
                }
            };
            this.f16059i = true;
        }
    }

    /* renamed from: i */
    public void m28688i() throws InterruptedException {
        m28707a();
    }

    @VisibleForTesting
    public AsynchronousMediaCodecBufferEnqueuer(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z, ConditionVariable conditionVariable) {
        this.f16053c = mediaCodec;
        this.f16054d = handlerThread;
        this.f16057g = conditionVariable;
        this.f16056f = new AtomicReference<>();
        this.f16058h = z || m28691f();
    }

    /* renamed from: a */
    public void m28704a(int i, int i2, CryptoInfo cryptoInfo, long j, int i3) {
        m28692e();
        MessageParams d = m28693d();
        d.m28687a(i, i2, 0, j, i3);
        m28702a(cryptoInfo, d.f16063d);
        Handler handler = this.f16055e;
        Util.m25335a(handler);
        handler.obtainMessage(1, d).sendToTarget();
    }

    /* renamed from: b */
    public void m28696b() {
        if (this.f16059i) {
            try {
                m28694c();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    /* renamed from: a */
    public final void m28707a() throws InterruptedException {
        this.f16057g.m25687c();
        Handler handler = this.f16055e;
        Util.m25335a(handler);
        handler.obtainMessage(2).sendToTarget();
        this.f16057g.m25690a();
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m28699a(RuntimeException runtimeException) {
        this.f16056f.set(runtimeException);
    }

    /* renamed from: a */
    public final void m28703a(Message message) {
        MessageParams messageParams;
        int i = message.what;
        if (i == 0) {
            messageParams = (MessageParams) message.obj;
            m28706a(messageParams.f16060a, messageParams.f16061b, messageParams.f16062c, messageParams.f16064e, messageParams.f16065f);
        } else if (i != 1) {
            if (i != 2) {
                m28699a(new IllegalStateException(String.valueOf(i)));
            } else {
                this.f16057g.m25685e();
            }
            messageParams = null;
        } else {
            messageParams = (MessageParams) message.obj;
            m28705a(messageParams.f16060a, messageParams.f16061b, messageParams.f16063d, messageParams.f16064e, messageParams.f16065f);
        }
        if (messageParams != null) {
            m28701a(messageParams);
        }
    }

    /* renamed from: a */
    public final void m28706a(int i, int i2, int i3, long j, int i4) {
        try {
            this.f16053c.queueInputBuffer(i, i2, i3, j, i4);
        } catch (RuntimeException e) {
            m28699a(e);
        }
    }

    /* renamed from: a */
    public final void m28705a(int i, int i2, MediaCodec.CryptoInfo cryptoInfo, long j, int i3) {
        try {
            if (this.f16058h) {
                synchronized (f16052b) {
                    this.f16053c.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
                }
            } else {
                this.f16053c.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
            }
        } catch (RuntimeException e) {
            m28699a(e);
        }
    }

    /* renamed from: a */
    public static void m28701a(MessageParams messageParams) {
        synchronized (f16051a) {
            f16051a.add(messageParams);
        }
    }

    /* renamed from: a */
    public static void m28702a(CryptoInfo cryptoInfo, MediaCodec.CryptoInfo cryptoInfo2) {
        cryptoInfo2.numSubSamples = cryptoInfo.f14832f;
        cryptoInfo2.numBytesOfClearData = m28697a(cryptoInfo.f14830d, cryptoInfo2.numBytesOfClearData);
        cryptoInfo2.numBytesOfEncryptedData = m28697a(cryptoInfo.f14831e, cryptoInfo2.numBytesOfEncryptedData);
        byte[] a = m28698a(cryptoInfo.f14828b, cryptoInfo2.key);
        Assertions.m25717a(a);
        cryptoInfo2.key = a;
        byte[] a2 = m28698a(cryptoInfo.f14827a, cryptoInfo2.iv);
        Assertions.m25717a(a2);
        cryptoInfo2.iv = a2;
        cryptoInfo2.mode = cryptoInfo.f14829c;
        if (Util.f19577a >= 24) {
            cryptoInfo2.setPattern(new MediaCodec.CryptoInfo.Pattern(cryptoInfo.f14833g, cryptoInfo.f14834h));
        }
    }

    @Nullable
    /* renamed from: a */
    public static int[] m28697a(@Nullable int[] iArr, @Nullable int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    @Nullable
    /* renamed from: a */
    public static byte[] m28698a(@Nullable byte[] bArr, @Nullable byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }
}
