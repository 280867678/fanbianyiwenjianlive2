package tencent.p468oa;

import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p685va.JsonWriter;

/* compiled from: Gson.java */
/* renamed from: tencent.oa.g */
/* loaded from: classes.dex */
public class C4095g extends AbstractC4102z<Number> {
    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: a */
    public Number mo3803a(JsonReader aVar) {
        if (aVar.mo2257w0() != JsonToken.NULL) {
            return Long.valueOf(aVar.mo2266p0());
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
        } else {
            cVar.mo2238r0(number2.toString());
        }
    }
}
