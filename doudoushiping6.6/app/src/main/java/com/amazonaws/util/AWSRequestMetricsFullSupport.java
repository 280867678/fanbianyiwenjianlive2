package com.amazonaws.util;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.MetricType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Deprecated
/* loaded from: classes2.dex */
public class AWSRequestMetricsFullSupport extends AWSRequestMetrics {

    /* renamed from: d */
    private static final Log f9104d = LogFactory.m65836a("com.amazonaws.latency");

    /* renamed from: e */
    private static final Object f9105e = "=";

    /* renamed from: f */
    private static final Object f9106f = ", ";

    /* renamed from: b */
    private final Map<String, List<Object>> f9107b = new HashMap();

    /* renamed from: c */
    private final Map<String, TimingInfo> f9108c = new HashMap();

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: b */
    public final boolean mo62008b() {
        return true;
    }

    public AWSRequestMetricsFullSupport() {
        super(TimingInfo.m61880b());
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: a */
    public void mo62011a(String str) {
        this.f9108c.put(str, TimingInfo.m61885a(System.nanoTime()));
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: a */
    public void mo62015a(MetricType metricType) {
        mo62011a(metricType.name());
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: b */
    public void mo62006b(String str) {
        TimingInfo timingInfo = this.f9108c.get(str);
        if (timingInfo == null) {
            Log a = LogFactory.m65837a(getClass());
            a.mo65844d("Trying to end an event which was never started: " + str);
            return;
        }
        timingInfo.mo61852q();
        this.f9102a.mo61861a(str, TimingInfo.m61881a(timingInfo.m61875f(), Long.valueOf(timingInfo.m61871j())));
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: b */
    public void mo62007b(MetricType metricType) {
        mo62006b(metricType.name());
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: c */
    public void mo62003c(String str) {
        this.f9102a.mo61857e(str);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: c */
    public void mo62004c(MetricType metricType) {
        mo62003c(metricType.name());
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: a */
    public void mo62010a(String str, long j) {
        this.f9102a.mo61862a(str, j);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: a */
    public void mo62014a(MetricType metricType, long j) {
        mo62010a(metricType.name(), j);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: a */
    public void mo62009a(String str, Object obj) {
        List<Object> list = this.f9107b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f9107b.put(str, list);
        }
        list.add(obj);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: a */
    public void mo62013a(MetricType metricType, Object obj) {
        mo62009a(metricType.name(), obj);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: c */
    public void mo62005c() {
        if (f9104d.mo65848c()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, List<Object>> entry : this.f9107b.entrySet()) {
                m62012a(entry.getKey(), entry.getValue(), sb);
            }
            for (Map.Entry<String, Number> entry2 : this.f9102a.mo61855s().entrySet()) {
                m62012a(entry2.getKey(), entry2.getValue(), sb);
            }
            for (Map.Entry<String, List<TimingInfo>> entry3 : this.f9102a.mo61856r().entrySet()) {
                m62012a(entry3.getKey(), entry3.getValue(), sb);
            }
            f9104d.mo65847c(sb.toString());
        }
    }

    /* renamed from: a */
    private void m62012a(Object obj, Object obj2, StringBuilder sb) {
        sb.append(obj);
        sb.append(f9105e);
        sb.append(obj2);
        sb.append(f9106f);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: d */
    public List<Object> mo62001d(String str) {
        return this.f9107b.get(str);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: d */
    public List<Object> mo62002d(MetricType metricType) {
        return mo62001d(metricType.name());
    }
}
