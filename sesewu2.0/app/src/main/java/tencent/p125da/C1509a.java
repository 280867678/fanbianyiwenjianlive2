package tencent.p125da;

import java.util.Map;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;

/* compiled from: lambda */
/* renamed from: tencent.da.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1509a implements ObjectEncoder {

    /* renamed from: a */
    public static final /* synthetic */ C1509a f7473a = new C1509a();

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public final void mo4709a(Object obj, ObjectEncoderContext fVar) {
        Map.Entry entry = (Map.Entry) obj;
        ObjectEncoderContext fVar2 = fVar;
        fVar2.mo9101f(ProtobufDataEncoderContext.f7482g, entry.getKey());
        fVar2.mo9101f(ProtobufDataEncoderContext.f7483h, entry.getValue());
    }
}
