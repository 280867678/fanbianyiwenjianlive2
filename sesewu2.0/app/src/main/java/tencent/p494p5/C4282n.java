package tencent.p494p5;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ConditionVariable;

/* compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
/* renamed from: tencent.p5.n */
/* loaded from: classes.dex */
public class C4282n {

    /* renamed from: h */
    public static final ArrayDeque<C4283a> f16972h = new ArrayDeque<>();

    /* renamed from: i */
    public static final Object f16973i = new Object();

    /* renamed from: a */
    public final MediaCodec f16974a;

    /* renamed from: b */
    public final HandlerThread f16975b;

    /* renamed from: c */
    public Handler f16976c;

    /* renamed from: d */
    public final AtomicReference<RuntimeException> f16977d = new AtomicReference<>();

    /* renamed from: e */
    public final ConditionVariable f16978e;

    /* renamed from: f */
    public final boolean f16979f;

    /* renamed from: g */
    public boolean f16980g;

    /* compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
    /* renamed from: tencent.p5.n$a */
    /* loaded from: classes.dex */
    public static class C4283a {

        /* renamed from: a */
        public int f16981a;

        /* renamed from: b */
        public int f16982b;

        /* renamed from: c */
        public int f16983c;

        /* renamed from: d */
        public final MediaCodec.CryptoInfo f16984d = new MediaCodec.CryptoInfo();

        /* renamed from: e */
        public long f16985e;

        /* renamed from: f */
        public int f16986f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
        if ((r4.contains("samsung") || r4.contains("motorola")) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C4282n(android.media.MediaCodec r2, android.os.HandlerThread r3, boolean r4) {
        /*
            r1 = this;
            tencent.y6.k r0 = new tencent.y6.k
            r0.<init>()
            r1.<init>()
            r1.f16974a = r2
            r1.f16975b = r3
            r1.f16978e = r0
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            r2.<init>()
            r1.f16977d = r2
            r2 = 0
            r3 = 1
            if (r4 != 0) goto L35
            java.lang.String r4 = tencent.p774y6.C6958m0.f26347c
            java.lang.String r4 = tencent.p682v7.AnimatorSetCompat.m2309w0(r4)
            java.lang.String r0 = "samsung"
            boolean r0 = r4.contains(r0)
            if (r0 != 0) goto L32
            java.lang.String r0 = "motorola"
            boolean r4 = r4.contains(r0)
            if (r4 == 0) goto L30
            goto L32
        L30:
            r4 = r2
            goto L33
        L32:
            r4 = r3
        L33:
            if (r4 == 0) goto L36
        L35:
            r2 = r3
        L36:
            r1.f16979f = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p494p5.C4282n.<init>(android.media.MediaCodec, android.os.HandlerThread, boolean):void");
    }

    /* renamed from: b */
    public static byte[] m5026b(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* renamed from: c */
    public static int[] m5025c(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* renamed from: e */
    public static C4283a m5023e() {
        ArrayDeque<C4283a> arrayDeque = f16972h;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new C4283a();
            }
            return arrayDeque.removeFirst();
        }
    }

    /* renamed from: a */
    public final void m5027a() {
        this.f16978e.m666a();
        Handler handler = this.f16976c;
        int i = C6958m0.f26345a;
        handler.obtainMessage(2).sendToTarget();
        ConditionVariable kVar = this.f16978e;
        synchronized (kVar) {
            while (!kVar.f26332b) {
                kVar.wait();
            }
        }
    }

    /* renamed from: d */
    public void m5024d() {
        if (this.f16980g) {
            try {
                Handler handler = this.f16976c;
                int i = C6958m0.f26345a;
                handler.removeCallbacksAndMessages(null);
                m5027a();
                m5022f();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    /* renamed from: f */
    public final void m5022f() {
        RuntimeException andSet = this.f16977d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }
}
