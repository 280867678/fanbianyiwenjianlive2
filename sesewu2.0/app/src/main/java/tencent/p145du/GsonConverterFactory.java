package tencent.p145du;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import tencent.p081bu.Converter;
import tencent.p081bu.Retrofit;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.AbstractC2797k0;
import tencent.p468oa.C4098j;
import tencent.p654ua.TypeToken;

/* renamed from: tencent.du.a */
/* loaded from: classes.dex */
public final class GsonConverterFactory extends Converter.AbstractC1183a {

    /* renamed from: a */
    public final C4098j f8097a;

    public GsonConverterFactory(C4098j jVar) {
        this.f8097a = jVar;
    }

    /* renamed from: c */
    public static GsonConverterFactory m9020c() {
        return new GsonConverterFactory(new C4098j());
    }

    @Override // tencent.p081bu.Converter.AbstractC1183a
    /* renamed from: a */
    public Converter<?, AbstractC2790h0> mo2207a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit b0Var) {
        return new GsonRequestBodyConverter(this.f8097a, this.f8097a.m5367d(TypeToken.get(type)));
    }

    @Override // tencent.p081bu.Converter.AbstractC1183a
    /* renamed from: b */
    public Converter<AbstractC2797k0, ?> mo2206b(Type type, Annotation[] annotationArr, Retrofit b0Var) {
        return new GsonResponseBodyConverter(this.f8097a, this.f8097a.m5367d(TypeToken.get(type)));
    }
}
