package e.a.p;

import com.amazonaws.metrics.AwsSdkMetrics;
import java.util.concurrent.TimeUnit;

/* compiled from: ByteThroughputHelper.java */
/* loaded from: classes.dex */
public class a extends b {
    public a(k kVar) {
        super(kVar);
    }

    @Override // e.a.p.b
    public void a(int i2, long j) {
        super.a(i2, j);
    }

    public void e() {
        if (a() > 0) {
            AwsSdkMetrics.getServiceMetricCollector().a(this);
            d();
        }
    }

    public long f() {
        if (TimeUnit.NANOSECONDS.toSeconds(b()) > 10) {
            e();
        }
        return System.nanoTime();
    }
}
