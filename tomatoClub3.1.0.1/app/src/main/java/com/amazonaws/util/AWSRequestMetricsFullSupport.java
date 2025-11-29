package com.amazonaws.util;

import cn.jiguang.net.HttpUtils;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.MetricType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Deprecated
/* loaded from: classes.dex */
public class AWSRequestMetricsFullSupport extends AWSRequestMetrics {
    private static final Log d = LogFactory.a("com.amazonaws.latency");
    private static final Object e = HttpUtils.EQUAL_SIGN;
    private static final Object f = ", ";
    private final Map<String, List<Object>> b = new HashMap();
    private final Map<String, TimingInfo> c = new HashMap();

    public AWSRequestMetricsFullSupport() {
        super(TimingInfo.j());
    }

    public void a(String str) {
        TimingInfo timingInfo = this.c.get(str);
        if (timingInfo == null) {
            Log a = LogFactory.a(AWSRequestMetricsFullSupport.class);
            a.c("Trying to end an event which was never started: " + str);
            return;
        }
        timingInfo.a();
        this.a.a(str, TimingInfo.a(timingInfo.d(), Long.valueOf(timingInfo.c())));
    }

    public void b(String str) {
        this.a.a(str);
    }

    public void c(String str) {
        this.c.put(str, TimingInfo.a(System.nanoTime()));
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    public void b(MetricType metricType) {
        b(metricType.name());
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    public void c(MetricType metricType) {
        c(metricType.name());
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    public void b() {
        if (d.isInfoEnabled()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, List<Object>> entry : this.b.entrySet()) {
                a(entry.getKey(), entry.getValue(), sb);
            }
            for (Map.Entry<String, Number> entry2 : this.a.b().entrySet()) {
                a(entry2.getKey(), entry2.getValue(), sb);
            }
            for (Map.Entry<String, List<TimingInfo>> entry3 : this.a.e().entrySet()) {
                a(entry3.getKey(), entry3.getValue(), sb);
            }
            d.b(sb.toString());
        }
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    public void a(MetricType metricType) {
        a(metricType.name());
    }

    public void a(String str, long j) {
        this.a.a(str, j);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    public void a(MetricType metricType, long j) {
        a(metricType.name(), j);
    }

    public void a(String str, Object obj) {
        List<Object> list = this.b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.b.put(str, list);
        }
        list.add(obj);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    public void a(MetricType metricType, Object obj) {
        a(metricType.name(), obj);
    }

    private void a(Object obj, Object obj2, StringBuilder sb) {
        sb.append(obj);
        sb.append(e);
        sb.append(obj2);
        sb.append(f);
    }
}
