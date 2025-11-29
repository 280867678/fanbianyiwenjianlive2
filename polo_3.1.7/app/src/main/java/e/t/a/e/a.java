package e.t.a.e;

import android.content.Context;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleProvider;
import e.t.a.g.i;
import f.a.m;
import f.a.r;
import f.a.y.b;
import java.lang.ref.WeakReference;

/* compiled from: BasePresenter.java */
/* loaded from: classes2.dex */
public class a<V> {

    /* renamed from: a  reason: collision with root package name */
    public ApiService f11813a = ApiRetrofit.getInstance().getApiService();

    /* renamed from: b  reason: collision with root package name */
    public WeakReference<Context> f11814b;

    /* renamed from: c  reason: collision with root package name */
    public WeakReference<V> f11815c;

    /* renamed from: d  reason: collision with root package name */
    public f.a.y.a f11816d;

    public a(Context context, V v) {
        if (this.f11816d == null) {
            this.f11816d = new f.a.y.a();
        }
        a(context, (Context) v);
    }

    public void a(Context context, V v) {
        this.f11814b = new WeakReference<>(context);
        this.f11815c = new WeakReference<>(v);
    }

    public void b() {
        a();
        WeakReference<Context> weakReference = this.f11814b;
        if (weakReference != null) {
            weakReference.clear();
            this.f11814b = null;
        }
        WeakReference<V> weakReference2 = this.f11815c;
        if (weakReference2 != null) {
            weakReference2.clear();
            this.f11815c = null;
        }
    }

    public Context c() {
        WeakReference<Context> weakReference = this.f11814b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public LifecycleProvider d() {
        V e2 = e();
        if (e2 == null || !(e2 instanceof LifecycleProvider)) {
            return null;
        }
        return (LifecycleProvider) e2;
    }

    public V e() {
        WeakReference<V> weakReference = this.f11815c;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public boolean f() {
        return this.f11813a != null;
    }

    public boolean g() {
        WeakReference<V> weakReference = this.f11815c;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    public boolean h() {
        return e() == null;
    }

    public void a(m mVar, r rVar) {
        if (g()) {
            i.a(mVar, d()).a(rVar);
        }
    }

    public void a() {
        if (this.f11816d == null) {
            this.f11816d = new f.a.y.a();
        }
        this.f11816d.a();
    }

    public void a(b bVar) {
        if (this.f11816d == null) {
            this.f11816d = new f.a.y.a();
        }
        if (bVar != null) {
            this.f11816d.b(bVar);
        }
    }
}
