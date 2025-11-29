package tencent.p538qi;

import java.io.StringReader;
import tencent.p081bu.Converter;
import tencent.p332jt.AbstractC2797k0;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.JsonIOException;
import tencent.p562rb.OkHttpUtils;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;

/* renamed from: tencent.qi.g */
/* loaded from: classes.dex */
public final class MMResponseBodyCovert<T> implements Converter<AbstractC2797k0, T> {

    /* renamed from: a */
    public final C4098j f18199a;

    /* renamed from: b */
    public final AbstractC4102z<T> f18200b;

    public MMResponseBodyCovert(C4098j jVar, AbstractC4102z<T> zVar) {
        this.f18199a = jVar;
        this.f18200b = zVar;
    }

    @Override // tencent.p081bu.Converter
    /* renamed from: a */
    public Object mo2205a(AbstractC2797k0 k0Var) {
        AbstractC2797k0 k0Var2 = k0Var;
        JsonReader f = this.f18199a.m5365f(new StringReader(OkHttpUtils.m3782m(k0Var2.m7634W())));
        try {
            T a = this.f18200b.mo3803a(f);
            if (f.mo2257w0() == JsonToken.END_DOCUMENT) {
                return a;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            k0Var2.close();
        }
    }
}
