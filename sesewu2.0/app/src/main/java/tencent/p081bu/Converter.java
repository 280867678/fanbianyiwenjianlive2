package tencent.p081bu;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.AbstractC2797k0;

/* renamed from: tencent.bu.h */
/* loaded from: classes.dex */
public interface Converter<F, T> {

    /* compiled from: Converter.java */
    /* renamed from: tencent.bu.h$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1183a {
        @Nullable
        /* renamed from: a */
        public Converter<?, AbstractC2790h0> mo2207a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit b0Var) {
            return null;
        }

        @Nullable
        /* renamed from: b */
        public Converter<AbstractC2797k0, ?> mo2206b(Type type, Annotation[] annotationArr, Retrofit b0Var) {
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    T mo2205a(F f);
}
