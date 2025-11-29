package p067e.p068a.p097w;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.AWSRequestMetrics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p067e.p068a.p075o.Log;
import p067e.p068a.p076p.MetricType;

@Deprecated
/* renamed from: e.a.w.a */
/* loaded from: classes.dex */
public class AWSRequestMetricsFullSupport extends AWSRequestMetrics {

    /* renamed from: d */
    public static final Log f12076d = LogFactory.m21443a("com.amazonaws.latency");

    /* renamed from: e */
    public static final Object f12077e = "=";

    /* renamed from: f */
    public static final Object f12078f = ", ";

    /* renamed from: b */
    public final Map<String, List<Object>> f12079b = new HashMap();

    /* renamed from: c */
    public final Map<String, TimingInfo> f12080c = new HashMap();

    public AWSRequestMetricsFullSupport() {
        super(TimingInfo.m10455j());
    }

    /* renamed from: a */
    public void m10519a(String str) {
        TimingInfo nVar = this.f12080c.get(str);
        if (nVar == null) {
            Log a = LogFactory.m21444a(AWSRequestMetricsFullSupport.class);
            a.mo10786c("Trying to end an event which was never started: " + str);
            return;
        }
        nVar.mo10448a();
        this.f305a.mo10452a(str, TimingInfo.m10462a(nVar.m10460d(), Long.valueOf(nVar.m10461c())));
    }

    /* renamed from: b */
    public void m10514b(String str) {
        this.f305a.mo10454a(str);
    }

    /* renamed from: c */
    public void m10512c(String str) {
        this.f12080c.put(str, TimingInfo.m10464a(System.nanoTime()));
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: b */
    public void mo10515b(MetricType eVar) {
        m10514b(eVar.name());
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: c */
    public void mo10513c(MetricType eVar) {
        m10512c(eVar.name());
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: b */
    public void mo10516b() {
        if (f12076d.mo10787c()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, List<Object>> entry : this.f12079b.entrySet()) {
                m10520a(entry.getKey(), entry.getValue(), sb);
            }
            for (Map.Entry<String, Number> entry2 : this.f305a.mo10451b().entrySet()) {
                m10520a(entry2.getKey(), entry2.getValue(), sb);
            }
            for (Map.Entry<String, List<TimingInfo>> entry3 : this.f305a.mo10449e().entrySet()) {
                m10520a(entry3.getKey(), entry3.getValue(), sb);
            }
            f12076d.mo10789b(sb.toString());
        }
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: a */
    public void mo10523a(MetricType eVar) {
        m10519a(eVar.name());
    }

    /* renamed from: a */
    public void m10518a(String str, long j) {
        this.f305a.mo10453a(str, j);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: a */
    public void mo10522a(MetricType eVar, long j) {
        m10518a(eVar.name(), j);
    }

    /* renamed from: a */
    public void m10517a(String str, Object obj) {
        List<Object> list = this.f12079b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f12079b.put(str, list);
        }
        list.add(obj);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    /* renamed from: a */
    public void mo10521a(MetricType eVar, Object obj) {
        m10517a(eVar.name(), obj);
    }

    /* renamed from: a */
    public final void m10520a(Object obj, Object obj2, StringBuilder sb) {
        sb.append(obj);
        sb.append(f12077e);
        sb.append(obj2);
        sb.append(f12078f);
    }
}
