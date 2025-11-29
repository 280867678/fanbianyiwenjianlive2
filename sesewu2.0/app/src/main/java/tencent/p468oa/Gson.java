package tencent.p468oa;

import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.oa.e */
/* loaded from: classes.dex */
public class Gson extends AbstractC4102z<Number> {
    public Gson(C4098j jVar) {
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: a */
    public Number mo3803a(JsonReader aVar) {
        if (aVar.mo2257w0() != JsonToken.NULL) {
            return Double.valueOf(aVar.mo2268n0());
        }
        aVar.mo2261s0();
        return null;
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: b */
    public void mo3802b(JsonWriter cVar, Number number) {
        Number number2 = number;
        if (number2 == null) {
            cVar.mo2247d0();
            return;
        }
        C4098j.m5370a(number2.doubleValue());
        cVar.mo2239q0(number2);
    }
}
