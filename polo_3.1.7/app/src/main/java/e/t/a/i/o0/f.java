package e.t.a.i.o0;

import f.a.e0.a;
import f.a.m;
import f.a.s;
import io.reactivex.BackpressureStrategy;
import java.lang.reflect.Type;
import retrofit2.Call;
import retrofit2.CallAdapter;

/* compiled from: RxJava2CallAdapter.java */
/* loaded from: classes2.dex */
public final class f<R> implements CallAdapter<R, Object> {

    /* renamed from: a  reason: collision with root package name */
    public final Type f14054a;

    /* renamed from: b  reason: collision with root package name */
    public final s f14055b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f14056c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f14057d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f14058e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f14059f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f14060g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f14061h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f14062i;

    public f(Type type, s sVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f14054a = type;
        this.f14055b = sVar;
        this.f14056c = z;
        this.f14057d = z2;
        this.f14058e = z3;
        this.f14059f = z4;
        this.f14060g = z5;
        this.f14061h = z6;
        this.f14062i = z7;
    }

    @Override // retrofit2.CallAdapter
    public Object adapt(Call<R> call) {
        m mVar;
        m bVar = this.f14056c ? new b(call) : new c(call);
        if (this.f14057d) {
            mVar = new e(bVar);
        } else {
            mVar = this.f14058e ? new a(bVar) : bVar;
        }
        s sVar = this.f14055b;
        if (sVar != null) {
            mVar = mVar.b(sVar);
        }
        if (this.f14059f) {
            return mVar.a(BackpressureStrategy.LATEST);
        }
        if (this.f14060g) {
            return mVar.i();
        }
        if (this.f14061h) {
            return mVar.h();
        }
        if (this.f14062i) {
            return mVar.e();
        }
        return a.a(mVar);
    }

    @Override // retrofit2.CallAdapter
    public Type responseType() {
        return this.f14054a;
    }
}
