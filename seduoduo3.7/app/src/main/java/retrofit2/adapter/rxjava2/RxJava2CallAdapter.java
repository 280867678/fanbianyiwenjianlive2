package retrofit2.adapter.rxjava2;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Type;
import retrofit2.Call;
import retrofit2.CallAdapter;

/* loaded from: classes3.dex */
public final class RxJava2CallAdapter<R> implements CallAdapter<R, Object> {

    /* renamed from: a */
    public final Type f44637a;

    /* renamed from: b */
    public final Scheduler f44638b;

    /* renamed from: c */
    public final boolean f44639c;

    /* renamed from: d */
    public final boolean f44640d;

    /* renamed from: e */
    public final boolean f44641e;

    /* renamed from: f */
    public final boolean f44642f;

    /* renamed from: g */
    public final boolean f44643g;

    /* renamed from: h */
    public final boolean f44644h;

    /* renamed from: i */
    public final boolean f44645i;

    public RxJava2CallAdapter(Type type, Scheduler scheduler, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f44637a = type;
        this.f44638b = scheduler;
        this.f44639c = z;
        this.f44640d = z2;
        this.f44641e = z3;
        this.f44642f = z4;
        this.f44643g = z5;
        this.f44644h = z6;
        this.f44645i = z7;
    }

    @Override // retrofit2.CallAdapter
    /* renamed from: a */
    public Type mo114a() {
        return this.f44637a;
    }

    @Override // retrofit2.CallAdapter
    /* renamed from: a */
    public Object mo113a(Call<R> call) {
        Observable observable;
        Observable observable2;
        if (this.f44639c) {
            observable = new CallEnqueueObservable(call);
        } else {
            observable = new CallExecuteObservable(call);
        }
        if (this.f44640d) {
            observable2 = new ResultObservable(observable);
        } else {
            observable2 = this.f44641e ? new BodyObservable(observable) : observable;
        }
        Scheduler scheduler = this.f44638b;
        if (scheduler != null) {
            observable2 = observable2.m5688b(scheduler);
        }
        if (this.f44642f) {
            return observable2.m5708a(BackpressureStrategy.LATEST);
        }
        if (this.f44643g) {
            return observable2.m5676i();
        }
        if (this.f44644h) {
            return observable2.m5677h();
        }
        if (this.f44645i) {
            return observable2.m5680e();
        }
        return RxJavaPlugins.m4598a(observable2);
    }
}
