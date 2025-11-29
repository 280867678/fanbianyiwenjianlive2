package tencent.p081bu;

import javax.annotation.Nullable;
import tencent.p176et.C1795b;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.AbstractC2797k0;
import tencent.p517ps.Continuation;

/* renamed from: tencent.bu.k */
/* loaded from: classes.dex */
public abstract class HttpServiceMethod<ResponseT, ReturnT> extends ServiceMethod<ReturnT> {

    /* renamed from: a */
    public final RequestFactory f6284a;

    /* renamed from: b */
    public final AbstractC2791i.AbstractC2792a f6285b;

    /* renamed from: c */
    public final Converter<AbstractC2797k0, ResponseT> f6286c;

    /* compiled from: HttpServiceMethod.java */
    /* renamed from: tencent.bu.k$a */
    /* loaded from: classes.dex */
    public static final class C1187a<ResponseT, ReturnT> extends HttpServiceMethod<ResponseT, ReturnT> {

        /* renamed from: d */
        public final CallAdapter<ResponseT, ReturnT> f6287d;

        public C1187a(RequestFactory zVar, AbstractC2791i.AbstractC2792a aVar, Converter<AbstractC2797k0, ResponseT> hVar, CallAdapter<ResponseT, ReturnT> eVar) {
            super(zVar, aVar, hVar);
            this.f6287d = eVar;
        }

        @Override // tencent.p081bu.HttpServiceMethod
        /* renamed from: c */
        public ReturnT mo9583c(Call<ResponseT> dVar, Object[] objArr) {
            return this.f6287d.mo9306b(dVar);
        }
    }

    /* compiled from: HttpServiceMethod.java */
    /* renamed from: tencent.bu.k$b */
    /* loaded from: classes.dex */
    public static final class C1188b<ResponseT> extends HttpServiceMethod<ResponseT, Object> {

        /* renamed from: d */
        public final CallAdapter<ResponseT, Call<ResponseT>> f6288d;

        public C1188b(RequestFactory zVar, AbstractC2791i.AbstractC2792a aVar, Converter<AbstractC2797k0, ResponseT> hVar, CallAdapter<ResponseT, Call<ResponseT>> eVar, boolean z) {
            super(zVar, aVar, hVar);
            this.f6288d = eVar;
        }

        @Override // tencent.p081bu.HttpServiceMethod
        /* renamed from: c */
        public Object mo9583c(Call<ResponseT> dVar, Object[] objArr) {
            Call<ResponseT> b = this.f6288d.mo9306b(dVar);
            Continuation aVar = (Continuation) objArr[objArr.length - 1];
            try {
                return C1795b.m8857a(b, aVar);
            } catch (Exception e) {
                return C1795b.m8850h(e, aVar);
            }
        }
    }

    /* compiled from: HttpServiceMethod.java */
    /* renamed from: tencent.bu.k$c */
    /* loaded from: classes.dex */
    public static final class C1189c<ResponseT> extends HttpServiceMethod<ResponseT, Object> {

        /* renamed from: d */
        public final CallAdapter<ResponseT, Call<ResponseT>> f6289d;

        public C1189c(RequestFactory zVar, AbstractC2791i.AbstractC2792a aVar, Converter<AbstractC2797k0, ResponseT> hVar, CallAdapter<ResponseT, Call<ResponseT>> eVar) {
            super(zVar, aVar, hVar);
            this.f6289d = eVar;
        }

        @Override // tencent.p081bu.HttpServiceMethod
        /* renamed from: c */
        public Object mo9583c(Call<ResponseT> dVar, Object[] objArr) {
            Call<ResponseT> b = this.f6289d.mo9306b(dVar);
            Continuation aVar = (Continuation) objArr[objArr.length - 1];
            try {
                return C1795b.m8856b(b, aVar);
            } catch (Exception e) {
                return C1795b.m8850h(e, aVar);
            }
        }
    }

    public HttpServiceMethod(RequestFactory zVar, AbstractC2791i.AbstractC2792a aVar, Converter<AbstractC2797k0, ResponseT> hVar) {
        this.f6284a = zVar;
        this.f6285b = aVar;
        this.f6286c = hVar;
    }

    @Override // tencent.p081bu.ServiceMethod
    @Nullable
    /* renamed from: a */
    public final ReturnT mo9584a(Object[] objArr) {
        return mo9583c(new OkHttpCall(this.f6284a, objArr, this.f6285b, this.f6286c), objArr);
    }

    @Nullable
    /* renamed from: c */
    public abstract ReturnT mo9583c(Call<ResponseT> dVar, Object[] objArr);
}
