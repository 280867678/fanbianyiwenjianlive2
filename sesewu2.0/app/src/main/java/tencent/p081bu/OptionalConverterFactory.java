package tencent.p081bu;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import tencent.p081bu.Converter;
import tencent.p332jt.AbstractC2797k0;

@IgnoreJRERequirement
/* renamed from: tencent.bu.t */
/* loaded from: classes.dex */
public final class OptionalConverterFactory extends Converter.AbstractC1183a {

    /* renamed from: a */
    public static final Converter.AbstractC1183a f6309a = new OptionalConverterFactory();

    /* compiled from: OptionalConverterFactory.java */
    @IgnoreJRERequirement
    /* renamed from: tencent.bu.t$a */
    /* loaded from: classes.dex */
    public static final class C1199a<T> implements Converter<AbstractC2797k0, Optional<T>> {

        /* renamed from: a */
        public final Converter<AbstractC2797k0, T> f6310a;

        public C1199a(Converter<AbstractC2797k0, T> hVar) {
            this.f6310a = hVar;
        }

        @Override // tencent.p081bu.Converter
        /* renamed from: a */
        public Object mo2205a(AbstractC2797k0 k0Var) {
            return Optional.ofNullable(this.f6310a.mo2205a(k0Var));
        }
    }

    @Override // tencent.p081bu.Converter.AbstractC1183a
    @Nullable
    /* renamed from: b */
    public Converter<AbstractC2797k0, ?> mo2206b(Type type, Annotation[] annotationArr, Retrofit b0Var) {
        if (Utils.m9596f(type) != Optional.class) {
            return null;
        }
        return new C1199a(b0Var.m9607e(Utils.m9597e(0, (ParameterizedType) type), annotationArr));
    }
}
