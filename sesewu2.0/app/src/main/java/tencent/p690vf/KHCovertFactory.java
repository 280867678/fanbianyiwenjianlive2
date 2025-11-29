package tencent.p690vf;

import java.io.StringReader;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import tencent.p081bu.Converter;
import tencent.p081bu.Retrofit;
import tencent.p195fg.KHApiDecrypt;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.AbstractC2797k0;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.JsonIOException;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;

/* renamed from: tencent.vf.b */
/* loaded from: classes.dex */
public final class KHCovertFactory extends Converter.AbstractC1183a {

    /* renamed from: a */
    public final C4098j f22602a;

    /* compiled from: KHCovertFactory.java */
    /* renamed from: tencent.vf.b$a */
    /* loaded from: classes.dex */
    public static final class C5873a<T> implements Converter<AbstractC2797k0, T> {

        /* renamed from: a */
        public final C4098j f22603a;

        /* renamed from: b */
        public final AbstractC4102z<T> f22604b;

        public C5873a(C4098j jVar, AbstractC4102z<T> zVar) {
            this.f22603a = jVar;
            this.f22604b = zVar;
        }

        @Override // tencent.p081bu.Converter
        /* renamed from: a */
        public Object mo2205a(AbstractC2797k0 k0Var) {
            AbstractC2797k0 k0Var2 = k0Var;
            JsonReader f = this.f22603a.m5365f(new StringReader(KHApiDecrypt.m8569a(k0Var2.m7634W())));
            try {
                T a = this.f22604b.mo3803a(f);
                if (f.mo2257w0() == JsonToken.END_DOCUMENT) {
                    return a;
                }
                throw new JsonIOException("JSON document was not fully consumed.");
            } finally {
                k0Var2.close();
            }
        }
    }

    public KHCovertFactory(C4098j jVar) {
        this.f22602a = jVar;
    }

    @Override // tencent.p081bu.Converter.AbstractC1183a
    /* renamed from: a */
    public Converter<?, AbstractC2790h0> mo2207a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit b0Var) {
        return new KHRequestBodyCovert(this.f22602a, this.f22602a.m5367d(TypeToken.get(type)));
    }

    @Override // tencent.p081bu.Converter.AbstractC1183a
    /* renamed from: b */
    public Converter<AbstractC2797k0, ?> mo2206b(Type type, Annotation[] annotationArr, Retrofit b0Var) {
        return new C5873a(this.f22602a, this.f22602a.m5367d(TypeToken.get(type)));
    }
}
