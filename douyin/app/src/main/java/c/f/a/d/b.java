package c.f.a.d;

import c.f.a.e.c;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.cache.a.d;
import com.lzy.okgo.cache.a.e;
import com.lzy.okgo.cache.a.f;
import com.lzy.okgo.cache.a.g;
import com.lzy.okgo.request.base.Request;

/* compiled from: CacheCall.java */
/* loaded from: classes2.dex */
public class b<T> implements c<T> {

    /* renamed from: a  reason: collision with root package name */
    private com.lzy.okgo.cache.a.b<T> f2791a;

    /* renamed from: b  reason: collision with root package name */
    private Request<T, ? extends Request> f2792b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CacheCall.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2793a = new int[CacheMode.values().length];

        static {
            try {
                f2793a[CacheMode.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2793a[CacheMode.NO_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2793a[CacheMode.IF_NONE_CACHE_REQUEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2793a[CacheMode.FIRST_CACHE_THEN_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2793a[CacheMode.REQUEST_FAILED_READ_CACHE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public b(Request<T, ? extends Request> request) {
        this.f2791a = null;
        this.f2792b = request;
        this.f2791a = a();
    }

    @Override // c.f.a.d.c
    public void a(c<T> cVar) {
        c.f.a.i.b.a(cVar, "callback == null");
        this.f2791a.a(this.f2791a.b(), cVar);
    }

    @Override // c.f.a.d.c
    public com.lzy.okgo.model.b<T> b() {
        return this.f2791a.a(this.f2791a.b());
    }

    @Override // c.f.a.d.c
    public Request c() {
        return this.f2792b;
    }

    @Override // c.f.a.d.c
    public void cancel() {
        this.f2791a.cancel();
    }

    @Override // c.f.a.d.c
    public boolean v() {
        return this.f2791a.v();
    }

    @Override // c.f.a.d.c
    public boolean w() {
        return this.f2791a.w();
    }

    @Override // c.f.a.d.c
    public c<T> clone() {
        return new b(this.f2792b);
    }

    private com.lzy.okgo.cache.a.b<T> a() {
        int i = a.f2793a[this.f2792b.getCacheMode().ordinal()];
        if (i == 1) {
            this.f2791a = new com.lzy.okgo.cache.a.c(this.f2792b);
        } else if (i == 2) {
            this.f2791a = new e(this.f2792b);
        } else if (i == 3) {
            this.f2791a = new f(this.f2792b);
        } else if (i == 4) {
            this.f2791a = new d(this.f2792b);
        } else if (i == 5) {
            this.f2791a = new g(this.f2792b);
        }
        if (this.f2792b.getCachePolicy() != null) {
            this.f2791a = this.f2792b.getCachePolicy();
        }
        c.f.a.i.b.a(this.f2791a, "policy == null");
        return this.f2791a;
    }
}
