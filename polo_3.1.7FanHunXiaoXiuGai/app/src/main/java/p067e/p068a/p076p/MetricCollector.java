package p067e.p068a.p076p;

/* renamed from: e.a.p.c */
/* loaded from: classes.dex */
public abstract class MetricCollector {

    /* renamed from: a */
    public static final MetricCollector f11870a = new C3921a();

    /* compiled from: MetricCollector.java */
    /* renamed from: e.a.p.c$a */
    /* loaded from: classes.dex */
    public static class C3921a extends MetricCollector {
        @Override // p067e.p068a.p076p.MetricCollector
        /* renamed from: a */
        public RequestMetricCollector mo10775a() {
            return RequestMetricCollector.f11872a;
        }

        @Override // p067e.p068a.p076p.MetricCollector
        /* renamed from: b */
        public ServiceMetricCollector mo10774b() {
            return ServiceMetricCollector.f11873a;
        }

        @Override // p067e.p068a.p076p.MetricCollector
        /* renamed from: c */
        public boolean mo10773c() {
            return false;
        }

        @Override // p067e.p068a.p076p.MetricCollector
        /* renamed from: d */
        public boolean mo10772d() {
            return true;
        }
    }

    /* compiled from: MetricCollector.java */
    /* renamed from: e.a.p.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC3922b {
        /* renamed from: a */
        MetricCollector m10771a();
    }

    /* renamed from: a */
    public abstract RequestMetricCollector mo10775a();

    /* renamed from: b */
    public abstract ServiceMetricCollector mo10774b();

    /* renamed from: c */
    public abstract boolean mo10773c();

    /* renamed from: d */
    public abstract boolean mo10772d();
}
