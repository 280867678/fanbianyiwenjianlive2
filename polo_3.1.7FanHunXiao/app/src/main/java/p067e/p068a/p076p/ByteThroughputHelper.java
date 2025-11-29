package p067e.p068a.p076p;

import com.amazonaws.metrics.AwsSdkMetrics;
import java.util.concurrent.TimeUnit;

/* renamed from: e.a.p.a */
/* loaded from: classes.dex */
public class ByteThroughputHelper extends ByteThroughputProvider {
    public ByteThroughputHelper(ThroughputMetricType kVar) {
        super(kVar);
    }

    @Override // p067e.p068a.p076p.ByteThroughputProvider
    /* renamed from: a */
    public void mo10779a(int i, long j) {
        super.mo10779a(i, j);
    }

    /* renamed from: e */
    public void m10782e() {
        if (m10780a() > 0) {
            AwsSdkMetrics.getServiceMetricCollector().mo10767a(this);
            m10776d();
        }
    }

    /* renamed from: f */
    public long m10781f() {
        if (TimeUnit.NANOSECONDS.toSeconds(m10778b()) > 10) {
            m10782e();
        }
        return System.nanoTime();
    }
}
