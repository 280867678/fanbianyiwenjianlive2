package e.a.t;

import com.amazonaws.AmazonClientException;

/* compiled from: RetryPolicy.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0069b f7748a;

    /* renamed from: b  reason: collision with root package name */
    public final a f7749b;

    /* renamed from: c  reason: collision with root package name */
    public final int f7750c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f7751d;

    /* compiled from: RetryPolicy.java */
    /* loaded from: classes.dex */
    public interface a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f7752a = new C0068a();

        /* compiled from: RetryPolicy.java */
        /* renamed from: e.a.t.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0068a implements a {
            @Override // e.a.t.b.a
            public long a(e.a.b bVar, AmazonClientException amazonClientException, int i2) {
                return 0L;
            }
        }

        long a(e.a.b bVar, AmazonClientException amazonClientException, int i2);
    }

    /* compiled from: RetryPolicy.java */
    /* renamed from: e.a.t.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0069b {

        /* renamed from: a  reason: collision with root package name */
        public static final AbstractC0069b f7753a = new a();

        /* compiled from: RetryPolicy.java */
        /* renamed from: e.a.t.b$b$a */
        /* loaded from: classes.dex */
        public static class a implements AbstractC0069b {
            @Override // e.a.t.b.AbstractC0069b
            public boolean a(e.a.b bVar, AmazonClientException amazonClientException, int i2) {
                return false;
            }
        }

        boolean a(e.a.b bVar, AmazonClientException amazonClientException, int i2);
    }

    public b(AbstractC0069b bVar, a aVar, int i2, boolean z) {
        bVar = bVar == null ? e.a.t.a.f7743c : bVar;
        aVar = aVar == null ? e.a.t.a.f7744d : aVar;
        if (i2 >= 0) {
            this.f7748a = bVar;
            this.f7749b = aVar;
            this.f7750c = i2;
            this.f7751d = z;
            return;
        }
        throw new IllegalArgumentException("Please provide a non-negative value for maxErrorRetry.");
    }

    public a a() {
        return this.f7749b;
    }

    public int b() {
        return this.f7750c;
    }

    public AbstractC0069b c() {
        return this.f7748a;
    }

    public boolean d() {
        return this.f7751d;
    }
}
