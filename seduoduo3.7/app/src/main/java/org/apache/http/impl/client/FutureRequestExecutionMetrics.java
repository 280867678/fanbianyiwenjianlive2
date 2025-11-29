package org.apache.http.impl.client;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
public final class FutureRequestExecutionMetrics {

    /* renamed from: a */
    public final AtomicLong f43285a = new AtomicLong();

    /* renamed from: b */
    public final AtomicLong f43286b = new AtomicLong();

    /* renamed from: c */
    public final DurationCounter f43287c = new DurationCounter();

    /* renamed from: d */
    public final DurationCounter f43288d = new DurationCounter();

    /* renamed from: e */
    public final DurationCounter f43289e = new DurationCounter();

    /* renamed from: f */
    public final DurationCounter f43290f = new DurationCounter();

    /* renamed from: a */
    public AtomicLong m1469a() {
        return this.f43285a;
    }

    /* renamed from: b */
    public DurationCounter m1468b() {
        return this.f43288d;
    }

    /* renamed from: c */
    public DurationCounter m1467c() {
        return this.f43289e;
    }

    /* renamed from: d */
    public AtomicLong m1466d() {
        return this.f43286b;
    }

    /* renamed from: e */
    public DurationCounter m1465e() {
        return this.f43287c;
    }

    /* renamed from: f */
    public DurationCounter m1464f() {
        return this.f43290f;
    }

    public String toString() {
        return "[activeConnections=" + this.f43285a + ", scheduledConnections=" + this.f43286b + ", successfulConnections=" + this.f43287c + ", failedConnections=" + this.f43288d + ", requests=" + this.f43289e + ", tasks=" + this.f43290f + "]";
    }

    /* loaded from: classes3.dex */
    static class DurationCounter {

        /* renamed from: a */
        public final AtomicLong f43291a = new AtomicLong(0);

        /* renamed from: b */
        public final AtomicLong f43292b = new AtomicLong(0);

        /* renamed from: a */
        public void m1462a(long j) {
            this.f43291a.incrementAndGet();
            this.f43292b.addAndGet(System.currentTimeMillis() - j);
        }

        /* renamed from: b */
        public long m1461b() {
            return this.f43291a.get();
        }

        public String toString() {
            return "[count=" + m1461b() + ", averageDuration=" + m1463a() + "]";
        }

        /* renamed from: a */
        public long m1463a() {
            long j = this.f43291a.get();
            if (j > 0) {
                return this.f43292b.get() / j;
            }
            return 0L;
        }
    }
}
