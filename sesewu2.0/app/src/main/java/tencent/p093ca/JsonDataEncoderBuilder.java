package tencent.p093ca;

import java.io.Writer;
import tencent.p030aa.DataEncoder;

/* renamed from: tencent.ca.d */
/* loaded from: classes.dex */
public class JsonDataEncoderBuilder implements DataEncoder {
    public final /* synthetic */ C1341e this$0;

    public JsonDataEncoderBuilder(C1341e eVar) {
        this.this$0 = eVar;
    }

    /* renamed from: a */
    public void m9384a(Object obj, Writer writer) {
        C1341e eVar = this.this$0;
        JsonValueObjectEncoderContext fVar = new JsonValueObjectEncoderContext(writer, eVar.f6780a, eVar.f6781b, eVar.f6782c, eVar.f6783d);
        fVar.m9383g(obj, false);
        fVar.m9381i();
        fVar.f6786b.flush();
    }
}
