package tencent.p538qi;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import tencent.p081bu.Converter;
import tencent.p081bu.Retrofit;
import tencent.p332jt.AbstractC2797k0;
import tencent.p468oa.C4098j;
import tencent.p654ua.TypeToken;

/* renamed from: tencent.qi.f */
/* loaded from: classes.dex */
public final class MMCovertFactory extends Converter.AbstractC1183a {

    /* renamed from: a */
    public final C4098j f18198a;

    public MMCovertFactory(C4098j jVar) {
        this.f18198a = jVar;
    }

    @Override // tencent.p081bu.Converter.AbstractC1183a
    /* renamed from: b */
    public Converter<AbstractC2797k0, ?> mo2206b(Type type, Annotation[] annotationArr, Retrofit b0Var) {
        return new MMResponseBodyCovert(this.f18198a, this.f18198a.m5367d(TypeToken.get(type)));
    }
}
