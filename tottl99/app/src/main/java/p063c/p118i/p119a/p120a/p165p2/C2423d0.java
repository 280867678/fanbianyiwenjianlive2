package p063c.p118i.p119a.p120a.p165p2;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* renamed from: c.i.a.a.p2.d0 */
/* loaded from: classes.dex */
public final class C2423d0 {

    /* renamed from: a */
    private final Object f10405a = new Object();

    /* renamed from: b */
    private final PriorityQueue<Integer> f10406b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* renamed from: c */
    private int f10407c = Integer.MIN_VALUE;

    /* renamed from: c.i.a.a.p2.d0$a */
    /* loaded from: classes.dex */
    public static class C2424a extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C2424a(int i, int i2) {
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
    public void mo8904a(int i) {
        synchronized (this.f10405a) {
            this.f10406b.add(Integer.valueOf(i));
            this.f10407c = Math.max(this.f10407c, i);
        }
    }

    /* renamed from: b */
    public void mo8905b(int i) {
        synchronized (this.f10405a) {
            if (this.f10407c != i) {
                throw new C2424a(i, this.f10407c);
            }
        }
    }

    /* renamed from: c */
    public void mo8906c(int i) {
        synchronized (this.f10405a) {
            this.f10406b.remove(Integer.valueOf(i));
            this.f10407c = this.f10406b.isEmpty() ? Integer.MIN_VALUE : ((Integer) C2458p0.m11962i(this.f10406b.peek())).intValue();
            this.f10405a.notifyAll();
        }
    }
}
