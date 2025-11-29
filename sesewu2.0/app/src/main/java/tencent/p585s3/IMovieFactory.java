package tencent.p585s3;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import tencent.p081bu.Converter;
import tencent.p081bu.Retrofit;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.AbstractC2797k0;
import tencent.p468oa.C4098j;
import tencent.p492p3.JsoupSource;
import tencent.p492p3.JsoupType;
import tencent.p492p3.MethodType;
import tencent.p492p3.RetrofitType;
import tencent.p647u3.BaiduResponseConverter;
import tencent.p647u3.GsonRequestConverter;
import tencent.p647u3.GsonResponseConverter;
import tencent.p647u3.JsoupVideoResponseCoverter;
import tencent.p654ua.TypeToken;

/* renamed from: tencent.s3.a */
/* loaded from: classes.dex */
public class IMovieFactory extends Converter.AbstractC1183a {
    @Override // tencent.p081bu.Converter.AbstractC1183a
    /* renamed from: a */
    public Converter<?, AbstractC2790h0> mo2207a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit b0Var) {
        RetrofitType fVar = null;
        for (Annotation annotation : annotationArr2) {
            if (annotation instanceof RetrofitType) {
                fVar = (RetrofitType) annotation;
            }
        }
        if (!fVar.isJsonRequest()) {
            return null;
        }
        C4098j jVar = new C4098j();
        return new GsonRequestConverter(jVar, jVar.m5367d(TypeToken.get(type)));
    }

    @Override // tencent.p081bu.Converter.AbstractC1183a
    /* renamed from: b */
    public Converter<AbstractC2797k0, ?> mo2206b(Type type, Annotation[] annotationArr, Retrofit b0Var) {
        Converter<AbstractC2797k0, ?> hVar = null;
        RetrofitType fVar = null;
        MethodType dVar = null;
        JsoupType bVar = null;
        for (Annotation annotation : annotationArr) {
            if (annotation instanceof RetrofitType) {
                fVar = (RetrofitType) annotation;
            } else if (annotation instanceof MethodType) {
                dVar = (MethodType) annotation;
            } else if (annotation instanceof JsoupType) {
                bVar = (JsoupType) annotation;
            }
        }
        Objects.requireNonNull(fVar, "RetrofitType == null");
        JsoupSource isJsoupResponse = fVar.isJsoupResponse();
        if (fVar.isJsonResponse()) {
            C4098j jVar = new C4098j();
            hVar = new GsonResponseConverter(jVar, jVar.m5367d(TypeToken.get(type)));
        } else if (fVar.isBaiduResponse()) {
            C4098j jVar2 = new C4098j();
            hVar = new BaiduResponseConverter(jVar2, jVar2.m5367d(TypeToken.get(type)));
        } else if (!(dVar == null || bVar == null || isJsoupResponse != JsoupSource.TYPE_VIDEO)) {
            hVar = new JsoupVideoResponseCoverter(b0Var, dVar.value(), bVar.value());
        }
        Objects.requireNonNull(hVar, "RetrofitType  is inexistence");
        return hVar;
    }
}
