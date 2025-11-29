package tencent.p216g6;

import java.util.TreeSet;

/* renamed from: tencent.g6.n */
/* loaded from: classes.dex */
public final class RtpPacketReorderingQueue {

    /* renamed from: a */
    public final TreeSet<C2116a> f9757a = new TreeSet<>(C2103c.f9678a);

    /* renamed from: b */
    public int f9758b;

    /* renamed from: c */
    public int f9759c;

    /* renamed from: d */
    public boolean f9760d;

    /* compiled from: RtpPacketReorderingQueue.java */
    /* renamed from: tencent.g6.n$a */
    /* loaded from: classes.dex */
    public static final class C2116a {

        /* renamed from: a */
        public final RtpPacket f9761a;

        /* renamed from: b */
        public final long f9762b;

        public C2116a(RtpPacket mVar, long j) {
            this.f9761a = mVar;
            this.f9762b = j;
        }
    }

    public RtpPacketReorderingQueue() {
        m8469d();
    }

    /* renamed from: b */
    public static int m8471b(int i, int i2) {
        int min;
        int i3 = i - i2;
        return (Math.abs(i3) <= 1000 || (min = (Math.min(i, i2) - Math.max(i, i2)) + 65535) >= 1000) ? i3 : i < i2 ? min : -min;
    }

    /* renamed from: a */
    public final synchronized void m8472a(C2116a aVar) {
        this.f9758b = aVar.f9761a.f9744c;
        this.f9757a.add(aVar);
    }

    /* renamed from: c */
    public synchronized RtpPacket m8470c(long j) {
        if (this.f9757a.isEmpty()) {
            return null;
        }
        C2116a first = this.f9757a.first();
        int i = first.f9761a.f9744c;
        if (i != (this.f9759c + 1) % 65535 && j < first.f9762b) {
            return null;
        }
        this.f9757a.pollFirst();
        this.f9759c = i;
        return first.f9761a;
    }

    /* renamed from: d */
    public synchronized void m8469d() {
        this.f9757a.clear();
        this.f9760d = false;
        this.f9759c = -1;
        this.f9758b = -1;
    }
}
