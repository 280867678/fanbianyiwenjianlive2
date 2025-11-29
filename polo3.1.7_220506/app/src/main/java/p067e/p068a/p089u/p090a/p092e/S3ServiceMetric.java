package p067e.p068a.p089u.p090a.p092e;

import p067e.p068a.p076p.ServiceMetricType;
import p067e.p068a.p076p.SimpleMetricType;
import p067e.p068a.p076p.ThroughputMetricType;

/* renamed from: e.a.u.a.e.a */
/* loaded from: classes.dex */
public class S3ServiceMetric extends SimpleMetricType implements ServiceMetricType {

    /* renamed from: c */
    public static final AbstractC3944c f12044c = new C3942a(m10574a("DownloadThroughput"));

    /* renamed from: d */
    public static final S3ServiceMetric f12045d = new S3ServiceMetric(m10574a("DownloadByteCount"));

    /* renamed from: e */
    public static final AbstractC3944c f12046e = new C3943b(m10574a("UploadThroughput"));

    /* renamed from: f */
    public static final S3ServiceMetric f12047f = new S3ServiceMetric(m10574a("UploadByteCount"));

    /* renamed from: g */
    public static final S3ServiceMetric[] f12048g = {f12044c, f12045d, f12046e, f12047f};

    /* renamed from: b */
    public final String f12049b;

    /* compiled from: S3ServiceMetric.java */
    /* renamed from: e.a.u.a.e.a$a */
    /* loaded from: classes.dex */
    public static class C3942a extends AbstractC3944c {
        public C3942a(String str) {
            super(str, null);
        }
    }

    /* compiled from: S3ServiceMetric.java */
    /* renamed from: e.a.u.a.e.a$b */
    /* loaded from: classes.dex */
    public static class C3943b extends AbstractC3944c {
        public C3943b(String str) {
            super(str, null);
        }
    }

    /* compiled from: S3ServiceMetric.java */
    /* renamed from: e.a.u.a.e.a$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3944c extends S3ServiceMetric implements ThroughputMetricType {
        public /* synthetic */ AbstractC3944c(String str, C3942a aVar) {
            this(str);
        }

        public AbstractC3944c(String str) {
            super(str, null);
        }
    }

    public /* synthetic */ S3ServiceMetric(String str, C3942a aVar) {
        this(str);
    }

    /* renamed from: a */
    public static final String m10574a(String str) {
        return "S3" + str;
    }

    @Override // p067e.p068a.p076p.SimpleMetricType, p067e.p068a.p076p.MetricType
    public String name() {
        return this.f12049b;
    }

    public S3ServiceMetric(String str) {
        this.f12049b = str;
    }

    /* renamed from: a */
    public static S3ServiceMetric[] m10575a() {
        return (S3ServiceMetric[]) f12048g.clone();
    }
}
