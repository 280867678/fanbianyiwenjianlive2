package p063c.p120j.p121a.p122a.p167p2;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* renamed from: c.j.a.a.p2.d0 */
/* loaded from: classes.dex */
public final class C2465d0 {

    /* renamed from: a */
    private final Object f10439a = new Object();

    /* renamed from: b */
    private final PriorityQueue<Integer> f10440b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* renamed from: c */
    private int f10441c = Integer.MIN_VALUE;

    /* renamed from: c.j.a.a.p2.d0$a */
    /* loaded from: classes.dex */
    public static class C2466a extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C2466a(int i, int i2) {
            super(r0.toString());
            StringBuilder sb = new StringBuilder(60);
            sb.append("Priority too low [priority=");
            sb.append(i);
            sb.append(", highest=");
            sb.append(i2);
            sb.append("]");
        }
    }

    /* renamed from: a */
    public void m18576a(int i) {
        synchronized (this.f10439a) {
            this.f10440b.add(Integer.valueOf(i));
            this.f10441c = Math.max(this.f10441c, i);
        }
    }

    /* renamed from: b */
    public void m18575b(int i) {
        synchronized (this.f10439a) {
            if (this.f10441c != i) {
                throw new C2466a(i, this.f10441c);
            }
        }
    }

    /* renamed from: c */
    public void m18574c(int i) {
        synchronized (this.f10439a) {
            this.f10440b.remove(Integer.valueOf(i));
            this.f10441c = this.f10440b.isEmpty() ? Integer.MIN_VALUE : ((Integer) C2500p0.m18394i(this.f10440b.peek())).intValue();
            this.f10439a.notifyAll();
        }
    }
}
