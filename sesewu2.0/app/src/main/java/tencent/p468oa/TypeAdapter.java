package tencent.p468oa;

import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.oa.y */
/* loaded from: classes.dex */
public class TypeAdapter extends AbstractC4102z<T> {
    public final /* synthetic */ AbstractC4102z this$0;

    public TypeAdapter(AbstractC4102z zVar) {
        this.this$0 = zVar;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object] */
    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: a */
    public T mo3803a(JsonReader aVar) {
        if (aVar.mo2257w0() != JsonToken.NULL) {
            return this.this$0.mo3803a(aVar);
        }
        aVar.mo2261s0();
        return null;
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: b */
    public void mo3802b(JsonWriter cVar, T t) {
        if (t == 0) {
            cVar.mo2247d0();
        } else {
            this.this$0.mo3802b(cVar, t);
        }
    }
}
