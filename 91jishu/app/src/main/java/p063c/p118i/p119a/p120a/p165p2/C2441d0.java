package p063c.p118i.p119a.p120a.p165p2;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* renamed from: c.i.a.a.p2.d0 */
/* loaded from: classes.dex */
public final class C2441d0 {

    /* renamed from: a */
    private final Object f10411a = new Object();

    /* renamed from: b */
    private final PriorityQueue<Integer> f10412b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* renamed from: c */
    private int f10413c = Integer.MIN_VALUE;

    /* renamed from: c.i.a.a.p2.d0$a */
    /* loaded from: classes.dex */
    public static class C2442a extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C2442a(int i, int i2) {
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
    public void m17569a(int i) {
        synchronized (this.f10411a) {
            this.f10412b.add(Integer.valueOf(i));
            this.f10413c = Math.max(this.f10413c, i);
        }
    }

    /* renamed from: b */
    public void m17568b(int i) {
        synchronized (this.f10411a) {
            if (this.f10413c != i) {
                throw new C2442a(i, this.f10413c);
            }
        }
    }

    /* renamed from: c */
    public void m17567c(int i) {
        synchronized (this.f10411a) {
            this.f10412b.remove(Integer.valueOf(i));
            this.f10413c = this.f10412b.isEmpty() ? Integer.MIN_VALUE : ((Integer) C2476p0.m17387i(this.f10412b.peek())).intValue();
            this.f10411a.notifyAll();
        }
    }
}
