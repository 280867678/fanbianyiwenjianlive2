package tencent.p216g6;

import android.os.Handler;
import tencent.p120d5.ExtractorOutput;
import tencent.p216g6.RtpDataChannel;
import tencent.p712w6.Loader;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.g6.k */
/* loaded from: classes.dex */
public final class RtpDataLoadable implements Loader.AbstractC6146e {

    /* renamed from: a */
    public final int f9718a;

    /* renamed from: b */
    public final RtspMediaTrack f9719b;

    /* renamed from: c */
    public final AbstractC2113a f9720c;

    /* renamed from: d */
    public final ExtractorOutput f9721d;

    /* renamed from: f */
    public final RtpDataChannel.AbstractC2112a f9723f;

    /* renamed from: g */
    public RtpExtractor f9724g;

    /* renamed from: h */
    public volatile boolean f9725h;

    /* renamed from: j */
    public volatile long f9727j;

    /* renamed from: e */
    public final Handler f9722e = C6958m0.m617l();

    /* renamed from: i */
    public volatile long f9726i = -9223372036854775807L;

    /* compiled from: RtpDataLoadable.java */
    /* renamed from: tencent.g6.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC2113a {
    }

    public RtpDataLoadable(int i, RtspMediaTrack tVar, AbstractC2113a aVar, ExtractorOutput iVar, RtpDataChannel.AbstractC2112a aVar2) {
        this.f9718a = i;
        this.f9719b = tVar;
        this.f9720c = aVar;
        this.f9721d = iVar;
        this.f9723f = aVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005a, code lost:
        if (r10.f9724g.mo6422h(r1, new tencent.p120d5.PositionHolder()) == (-1)) goto L25;
     */
    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo321a() {
        /*
            r10 = this;
            r0 = 0
            tencent.g6.j$a r1 = r10.f9723f     // Catch: java.lang.Throwable -> L60
            int r2 = r10.f9718a     // Catch: java.lang.Throwable -> L60
            tencent.g6.j r0 = r1.mo8474a(r2)     // Catch: java.lang.Throwable -> L60
            java.lang.String r1 = r0.mo8477d()     // Catch: java.lang.Throwable -> L60
            android.os.Handler r2 = r10.f9722e     // Catch: java.lang.Throwable -> L60
            tencent.g6.b r3 = new tencent.g6.b     // Catch: java.lang.Throwable -> L60
            r3.<init>()     // Catch: java.lang.Throwable -> L60
            r2.post(r3)     // Catch: java.lang.Throwable -> L60
            tencent.d5.d r1 = new tencent.d5.d     // Catch: java.lang.Throwable -> L60
            r5 = 0
            r7 = -1
            r3 = r1
            r4 = r0
            r3.<init>(r4, r5, r7)     // Catch: java.lang.Throwable -> L60
            tencent.g6.l r2 = new tencent.g6.l     // Catch: java.lang.Throwable -> L60
            tencent.g6.t r3 = r10.f9719b     // Catch: java.lang.Throwable -> L60
            tencent.g6.o r3 = r3.f9822a     // Catch: java.lang.Throwable -> L60
            int r4 = r10.f9718a     // Catch: java.lang.Throwable -> L60
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L60
            r10.f9724g = r2     // Catch: java.lang.Throwable -> L60
            tencent.d5.i r3 = r10.f9721d     // Catch: java.lang.Throwable -> L60
            r2.mo6424c(r3)     // Catch: java.lang.Throwable -> L60
        L34:
            boolean r2 = r10.f9725h     // Catch: java.lang.Throwable -> L60
            if (r2 != 0) goto L5c
            long r2 = r10.f9726i     // Catch: java.lang.Throwable -> L60
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L4e
            tencent.g6.l r2 = r10.f9724g     // Catch: java.lang.Throwable -> L60
            long r6 = r10.f9727j     // Catch: java.lang.Throwable -> L60
            long r8 = r10.f9726i     // Catch: java.lang.Throwable -> L60
            r2.mo6425a(r6, r8)     // Catch: java.lang.Throwable -> L60
            r10.f9726i = r4     // Catch: java.lang.Throwable -> L60
        L4e:
            tencent.g6.l r2 = r10.f9724g     // Catch: java.lang.Throwable -> L60
            tencent.d5.q r3 = new tencent.d5.q     // Catch: java.lang.Throwable -> L60
            r3.<init>()     // Catch: java.lang.Throwable -> L60
            int r2 = r2.mo6422h(r1, r3)     // Catch: java.lang.Throwable -> L60
            r3 = -1
            if (r2 != r3) goto L34
        L5c:
            r0.close()     // Catch: java.io.IOException -> L5f
        L5f:
            return
        L60:
            r1 = move-exception
            int r2 = tencent.p774y6.C6958m0.f26345a
            if (r0 == 0) goto L68
            r0.close()     // Catch: java.io.IOException -> L68
        L68:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p216g6.RtpDataLoadable.mo321a():void");
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: b */
    public void mo320b() {
        this.f9725h = true;
    }
}
