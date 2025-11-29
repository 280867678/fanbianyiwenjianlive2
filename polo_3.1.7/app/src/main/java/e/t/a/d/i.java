package e.t.a.d;

import okhttp3.internal.ws.RealWebSocket;

/* compiled from: SAConfigOptions.java */
/* loaded from: classes2.dex */
public final class i extends a {
    public i a(int i2) {
        this.f11730a = i2;
        return this;
    }

    public i b(int i2) {
        this.f11733d = i2;
        return this;
    }

    public i c(int i2) {
        this.f11732c = i2;
        return this;
    }

    public i a() {
        this.f11731b = true;
        return this;
    }

    public i a(long j) {
        this.f11734e = Math.max((long) RealWebSocket.MAX_QUEUE_SIZE, j);
        return this;
    }
}
