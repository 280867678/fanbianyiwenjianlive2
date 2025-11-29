package p067e.slzhibo.library.base;

import android.content.Context;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleProvider;
import java.lang.ref.WeakReference;
import p067e.slzhibo.library.http.HttpRxObservable;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.disposables.CompositeDisposable;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.e.a */
/* loaded from: classes2.dex */
public class BasePresenter<V> {

    /* renamed from: a */
    public ApiService f17605a = ApiRetrofit.getInstance().getApiService();

    /* renamed from: b */
    public WeakReference<Context> f17606b;

    /* renamed from: c */
    public WeakReference<V> f17607c;

    /* renamed from: d */
    public CompositeDisposable f17608d;

    public BasePresenter(Context context, V v) {
        if (this.f17608d == null) {
            this.f17608d = new CompositeDisposable();
        }
        m4436a(context, (Context) v);
    }

    /* renamed from: a */
    public void m4436a(Context context, V v) {
        this.f17606b = new WeakReference<>(context);
        this.f17607c = new WeakReference<>(v);
    }

    /* renamed from: b */
    public void m4433b() {
        m4437a();
        WeakReference<Context> weakReference = this.f17606b;
        if (weakReference != null) {
            weakReference.clear();
            this.f17606b = null;
        }
        WeakReference<V> weakReference2 = this.f17607c;
        if (weakReference2 != null) {
            weakReference2.clear();
            this.f17607c = null;
        }
    }

    /* renamed from: c */
    public Context m4432c() {
        WeakReference<Context> weakReference = this.f17606b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: d */
    public LifecycleProvider m4431d() {
        V e = m4430e();
        if (e == null || !(e instanceof LifecycleProvider)) {
            return null;
        }
        return (LifecycleProvider) e;
    }

    /* renamed from: e */
    public V m4430e() {
        WeakReference<V> weakReference = this.f17607c;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: f */
    public boolean m4429f() {
        return this.f17605a != null;
    }

    /* renamed from: g */
    public boolean m4428g() {
        WeakReference<V> weakReference = this.f17607c;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* renamed from: h */
    public boolean m4427h() {
        return m4430e() == null;
    }

    /* renamed from: a */
    public void m4435a(Observable mVar, Observer rVar) {
        if (m4428g()) {
            HttpRxObservable.m4322a(mVar, m4431d()).mo118a(rVar);
        }
    }

    /* renamed from: a */
    public void m4437a() {
        if (this.f17608d == null) {
            this.f17608d = new CompositeDisposable();
        }
        this.f17608d.m449a();
    }

    /* renamed from: a */
    public void m4434a(Disposable bVar) {
        if (this.f17608d == null) {
            this.f17608d = new CompositeDisposable();
        }
        if (bVar != null) {
            this.f17608d.mo446b(bVar);
        }
    }
}
