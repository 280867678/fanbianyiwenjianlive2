package p067e.p068a.p088t;

import com.amazonaws.AmazonClientException;
import p067e.p068a.AmazonWebServiceRequest;

/* renamed from: e.a.t.b */
/* loaded from: classes.dex */
public final class RetryPolicy {

    /* renamed from: a */
    public final AbstractC3938b f11990a;

    /* renamed from: b */
    public final AbstractC3936a f11991b;

    /* renamed from: c */
    public final int f11992c;

    /* renamed from: d */
    public final boolean f11993d;

    /* compiled from: RetryPolicy.java */
    /* renamed from: e.a.t.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC3936a {

        /* renamed from: a */
        public static final AbstractC3936a f11994a = new C3937a();

        /* compiled from: RetryPolicy.java */
        /* renamed from: e.a.t.b$a$a */
        /* loaded from: classes.dex */
        public static class C3937a implements AbstractC3936a {
            @Override // p067e.p068a.p088t.RetryPolicy.AbstractC3936a
            /* renamed from: a */
            public long mo10641a(AmazonWebServiceRequest bVar, AmazonClientException amazonClientException, int i) {
                return 0L;
            }
        }

        /* renamed from: a */
        long mo10641a(AmazonWebServiceRequest bVar, AmazonClientException amazonClientException, int i);
    }

    /* compiled from: RetryPolicy.java */
    /* renamed from: e.a.t.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC3938b {

        /* renamed from: a */
        public static final AbstractC3938b f11995a = new C3939a();

        /* compiled from: RetryPolicy.java */
        /* renamed from: e.a.t.b$b$a */
        /* loaded from: classes.dex */
        public static class C3939a implements AbstractC3938b {
            @Override // p067e.p068a.p088t.RetryPolicy.AbstractC3938b
            /* renamed from: a */
            public boolean mo10612a(AmazonWebServiceRequest bVar, AmazonClientException amazonClientException, int i) {
                return false;
            }
        }

        /* renamed from: a */
        boolean mo10612a(AmazonWebServiceRequest bVar, AmazonClientException amazonClientException, int i);
    }

    public RetryPolicy(AbstractC3938b bVar, AbstractC3936a aVar, int i, boolean z) {
        bVar = bVar == null ? PredefinedRetryPolicies.f11985c : bVar;
        aVar = aVar == null ? PredefinedRetryPolicies.f11986d : aVar;
        if (i >= 0) {
            this.f11990a = bVar;
            this.f11991b = aVar;
            this.f11992c = i;
            this.f11993d = z;
            return;
        }
        throw new IllegalArgumentException("Please provide a non-negative value for maxErrorRetry.");
    }

    /* renamed from: a */
    public AbstractC3936a m10645a() {
        return this.f11991b;
    }

    /* renamed from: b */
    public int m10644b() {
        return this.f11992c;
    }

    /* renamed from: c */
    public AbstractC3938b m10643c() {
        return this.f11990a;
    }

    /* renamed from: d */
    public boolean m10642d() {
        return this.f11993d;
    }
}
