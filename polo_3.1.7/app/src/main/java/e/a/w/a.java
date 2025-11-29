package e.a.w;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.AWSRequestMetrics;
import e.a.o.c;
import e.a.p.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: AWSRequestMetricsFullSupport.java */
@Deprecated
/* loaded from: classes.dex */
public class a extends AWSRequestMetrics {

    /* renamed from: d  reason: collision with root package name */
    public static final c f7834d = LogFactory.a("com.amazonaws.latency");

    /* renamed from: e  reason: collision with root package name */
    public static final Object f7835e = "=";

    /* renamed from: f  reason: collision with root package name */
    public static final Object f7836f = ", ";

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, List<Object>> f7837b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, n> f7838c = new HashMap();

    public a() {
        super(n.j());
    }

    public void a(String str) {
        n nVar = this.f7838c.get(str);
        if (nVar == null) {
            c a2 = LogFactory.a(a.class);
            a2.c("Trying to end an event which was never started: " + str);
            return;
        }
        nVar.a();
        this.f147a.a(str, n.a(nVar.d(), Long.valueOf(nVar.c())));
    }

    public void b(String str) {
        this.f147a.a(str);
    }

    public void c(String str) {
        this.f7838c.put(str, n.a(System.nanoTime()));
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    public void b(e eVar) {
        b(eVar.name());
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    public void c(e eVar) {
        c(eVar.name());
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    public void b() {
        if (f7834d.c()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, List<Object>> entry : this.f7837b.entrySet()) {
                a(entry.getKey(), entry.getValue(), sb);
            }
            for (Map.Entry<String, Number> entry2 : this.f147a.b().entrySet()) {
                a(entry2.getKey(), entry2.getValue(), sb);
            }
            for (Map.Entry<String, List<n>> entry3 : this.f147a.e().entrySet()) {
                a(entry3.getKey(), entry3.getValue(), sb);
            }
            f7834d.b(sb.toString());
        }
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    public void a(e eVar) {
        a(eVar.name());
    }

    public void a(String str, long j) {
        this.f147a.a(str, j);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    public void a(e eVar, long j) {
        a(eVar.name(), j);
    }

    public void a(String str, Object obj) {
        List<Object> list = this.f7837b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f7837b.put(str, list);
        }
        list.add(obj);
    }

    @Override // com.amazonaws.util.AWSRequestMetrics
    public void a(e eVar, Object obj) {
        a(eVar.name(), obj);
    }

    public final void a(Object obj, Object obj2, StringBuilder sb) {
        sb.append(obj);
        sb.append(f7835e);
        sb.append(obj2);
        sb.append(f7836f);
    }
}
