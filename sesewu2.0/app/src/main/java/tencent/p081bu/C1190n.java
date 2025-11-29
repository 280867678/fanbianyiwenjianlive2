package tencent.p081bu;

import com.umeng.commonsdk.proguard.UMCommonContent;
import java.lang.reflect.Method;
import kotlinx.coroutines.CancellableContinuation;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.KotlinNullPointerException;
import tencent.p703vs.C5964j;

/* compiled from: KotlinExtensions.kt */
/* renamed from: tencent.bu.n */
/* loaded from: classes.dex */
public final class C1190n implements Callback<T> {

    /* renamed from: a */
    public final /* synthetic */ CancellableContinuation f6292a;

    public C1190n(CancellableContinuation cancellableContinuation) {
        this.f6292a = cancellableContinuation;
    }

    @Override // tencent.p081bu.Callback
    /* renamed from: a */
    public void mo9582a(Call<T> dVar, Response<T> a0Var) {
        C5964j.m2152f(dVar, "call");
        C5964j.m2152f(a0Var, "response");
        if (a0Var.m9613a()) {
            Object obj = a0Var.f6239b;
            if (obj == null) {
                Object cast = Invocation.class.cast(dVar.mo9578W().f12102e.get(Invocation.class));
                if (cast != null) {
                    C5964j.m2156b(cast, "call.request().tag(Invocation::class.java)!!");
                    Method method = ((Invocation) cast).f6290a;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Response from ");
                    C5964j.m2156b(method, "method");
                    Class<?> declaringClass = method.getDeclaringClass();
                    C5964j.m2156b(declaringClass, "method.declaringClass");
                    sb.append(declaringClass.getName());
                    sb.append('.');
                    sb.append(method.getName());
                    sb.append(" was null but response body type was declared as non-null");
                    this.f6292a.mo3703a(RxJavaPlugins.m7688c(new KotlinNullPointerException(sb.toString())));
                    return;
                }
                C5964j.m2148j();
                throw null;
            }
            this.f6292a.mo3703a(obj);
            return;
        }
        this.f6292a.mo3703a(RxJavaPlugins.m7688c(new HttpException(a0Var)));
    }

    @Override // tencent.p081bu.Callback
    /* renamed from: b */
    public void mo9581b(Call<T> dVar, Throwable th) {
        C5964j.m2152f(dVar, "call");
        C5964j.m2152f(th, UMCommonContent.f4355ar);
        this.f6292a.mo3703a(RxJavaPlugins.m7688c(th));
    }
}
