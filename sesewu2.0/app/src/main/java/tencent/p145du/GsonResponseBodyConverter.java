package tencent.p145du;

import java.io.Reader;
import java.nio.charset.StandardCharsets;
import tencent.p081bu.Converter;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.MediaType;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.JsonIOException;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p704vt.BufferedSource;

/* renamed from: tencent.du.c */
/* loaded from: classes.dex */
public final class GsonResponseBodyConverter<T> implements Converter<AbstractC2797k0, T> {

    /* renamed from: a */
    public final C4098j f8102a;

    /* renamed from: b */
    public final AbstractC4102z<T> f8103b;

    public GsonResponseBodyConverter(C4098j jVar, AbstractC4102z<T> zVar) {
        this.f8102a = jVar;
        this.f8103b = zVar;
    }

    @Override // tencent.p081bu.Converter
    /* renamed from: a */
    public Object mo2205a(AbstractC2797k0 k0Var) {
        AbstractC2797k0 k0Var2 = k0Var;
        C4098j jVar = this.f8102a;
        Reader reader = k0Var2.f12204a;
        if (reader == null) {
            BufferedSource T = k0Var2.mo5350T();
            MediaType Q = k0Var2.mo5351Q();
            reader = new AbstractC2797k0.C2798a(T, Q != null ? Q.m7570a(StandardCharsets.UTF_8) : StandardCharsets.UTF_8);
            k0Var2.f12204a = reader;
        }
        JsonReader f = jVar.m5365f(reader);
        try {
            T a = this.f8103b.mo3803a(f);
            if (f.mo2257w0() == JsonToken.END_DOCUMENT) {
                return a;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            k0Var2.close();
        }
    }
}
