package tencent.p679v4;

import tencent.p681v6.C5817h0;
import tencent.p712w6.DefaultAllocator;

/* renamed from: tencent.v4.o0 */
/* loaded from: classes.dex */
public class DefaultLoadControl implements LoadControl {

    /* renamed from: a */
    public final DefaultAllocator f21965a;

    /* renamed from: b */
    public final long f21966b;

    /* renamed from: c */
    public final long f21967c;

    /* renamed from: i */
    public boolean f21973i;

    /* renamed from: d */
    public final long f21968d = C.m2788b(2500);

    /* renamed from: e */
    public final long f21969e = C.m2788b(5000);

    /* renamed from: f */
    public final int f21970f = -1;

    /* renamed from: h */
    public int f21972h = 13107200;

    /* renamed from: g */
    public final long f21971g = C.m2788b(0);

    public DefaultLoadControl() {
        DefaultAllocator nVar = new DefaultAllocator(true, 65536);
        m2768a(2500, 0, "bufferForPlaybackMs", "0");
        m2768a(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m2768a(50000, 2500, "minBufferMs", "bufferForPlaybackMs");
        m2768a(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m2768a(50000, 50000, "maxBufferMs", "minBufferMs");
        m2768a(0, 0, "backBufferDurationMs", "0");
        this.f21965a = nVar;
        long j = 50000;
        this.f21966b = C.m2788b(j);
        this.f21967c = C.m2788b(j);
    }

    /* renamed from: a */
    public static void m2768a(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        StringBuilder sb = new StringBuilder(str2.length() + str.length() + 21);
        sb.append(str);
        sb.append(" cannot be less than ");
        sb.append(str2);
        C5817h0.m2457g(z, sb.toString());
    }

    /* renamed from: b */
    public final void m2767b(boolean z) {
        int i = this.f21970f;
        if (i == -1) {
            i = 13107200;
        }
        this.f21972h = i;
        this.f21973i = false;
        if (z) {
            DefaultAllocator nVar = this.f21965a;
            synchronized (nVar) {
                if (nVar.f23494a) {
                    nVar.m1877b(0);
                }
            }
        }
    }
}
