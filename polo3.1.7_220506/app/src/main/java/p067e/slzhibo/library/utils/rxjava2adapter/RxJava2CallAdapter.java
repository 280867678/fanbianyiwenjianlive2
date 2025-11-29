package p067e.slzhibo.library.utils.rxjava2adapter;

import io.reactivex.BackpressureStrategy;
import java.lang.reflect.Type;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.Observable;
import io1.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.CallAdapter;

/* renamed from: e.t.a.i.o0.f */
/* loaded from: classes2.dex */
public final class RxJava2CallAdapter<R> implements CallAdapter<R, Object> {

    /* renamed from: a */
    public final Type f20305a;

    /* renamed from: b */
    public final AbstractC6211s f20306b;

    /* renamed from: c */
    public final boolean f20307c;

    /* renamed from: d */
    public final boolean f20308d;

    /* renamed from: e */
    public final boolean f20309e;

    /* renamed from: f */
    public final boolean f20310f;

    /* renamed from: g */
    public final boolean f20311g;

    /* renamed from: h */
    public final boolean f20312h;

    /* renamed from: i */
    public final boolean f20313i;

    public RxJava2CallAdapter(Type type, AbstractC6211s sVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f20305a = type;
        this.f20306b = sVar;
        this.f20307c = z;
        this.f20308d = z2;
        this.f20309e = z3;
        this.f20310f = z4;
        this.f20311g = z5;
        this.f20312h = z6;
        this.f20313i = z7;
    }

    @Override // retrofit2.CallAdapter
    public Object adapt(Call<R> call) {
        Observable mVar;
        Observable bVar = this.f20307c ? new CallEnqueueObservable(call) : new CallExecuteObservable(call);
        if (this.f20308d) {
            mVar = new ResultObservable(bVar);
        } else {
            mVar = this.f20309e ? new BodyObservable(bVar) : bVar;
        }
        AbstractC6211s sVar = this.f20306b;
        if (sVar != null) {
            mVar = mVar.m489b(sVar);
        }
        if (this.f20310f) {
            return mVar.m505a(BackpressureStrategy.LATEST);
        }
        if (this.f20311g) {
            return mVar.m470i();
        }
        if (this.f20312h) {
            return mVar.m471h();
        }
        if (this.f20313i) {
            return mVar.m478e();
        }
        return RxJavaPlugins.m595a(mVar);
    }

    @Override // retrofit2.CallAdapter
    public Type responseType() {
        return this.f20305a;
    }
}
