package tencent.p276i4;

import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;

/* compiled from: AutoBatchedLogRequestEncoder.java */
/* renamed from: tencent.i4.d */
/* loaded from: classes.dex */
public final class C2357d implements ObjectEncoder<ClientInfo> {

    /* renamed from: a */
    public static final C2357d f10526a = new C2357d();

    /* renamed from: b */
    public static final FieldDescriptor f10527b = FieldDescriptor.m9901a("clientType");

    /* renamed from: c */
    public static final FieldDescriptor f10528c = FieldDescriptor.m9901a("androidClientInfo");

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        ClientInfo pVar = (ClientInfo) obj;
        ObjectEncoderContext fVar2 = fVar;
        fVar2.mo9101f(f10527b, pVar.mo8185b());
        fVar2.mo9101f(f10528c, pVar.mo8186a());
    }
}
