package tencent.p344ka;

import java.util.Objects;
import java.util.concurrent.TimeUnit;
import tencent.p251ha.C2248k;

/* renamed from: tencent.ka.e */
/* loaded from: classes.dex */
public class RequestLimiter {

    /* renamed from: d */
    public static final long f12767d = TimeUnit.HOURS.toMillis(24);

    /* renamed from: e */
    public static final long f12768e = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a */
    public final C2248k f12769a = C2248k.m8301c();

    /* renamed from: b */
    public long f12770b;

    /* renamed from: c */
    public int f12771c;

    /* renamed from: a */
    public synchronized boolean m7382a() {
        boolean z;
        if (this.f12771c != 0) {
            if (this.f12769a.m8303a() <= this.f12770b) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    /* renamed from: b */
    public synchronized void m7381b(int i) {
        long j;
        boolean z = false;
        if ((i >= 200 && i < 300) || i == 401 || i == 404) {
            synchronized (this) {
                this.f12771c = 0;
            }
            return;
        }
        this.f12771c++;
        synchronized (this) {
            if (i == 429 || (i >= 500 && i < 600)) {
                z = true;
            }
            if (!z) {
                j = f12767d;
            } else {
                double pow = Math.pow(2.0d, this.f12771c);
                Objects.requireNonNull(this.f12769a);
                j = (long) Math.min(pow + ((long) (Math.random() * 1000.0d)), f12768e);
            }
            this.f12770b = this.f12769a.m8303a() + j;
        }
    }
}
