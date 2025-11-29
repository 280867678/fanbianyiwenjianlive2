package tencent.p276i4;

import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;

/* compiled from: AutoBatchedLogRequestEncoder.java */
/* renamed from: tencent.i4.g */
/* loaded from: classes.dex */
public final class C2360g implements ObjectEncoder<NetworkConnectionInfo> {

    /* renamed from: a */
    public static final C2360g f10545a = new C2360g();

    /* renamed from: b */
    public static final FieldDescriptor f10546b = FieldDescriptor.m9901a("networkType");

    /* renamed from: c */
    public static final FieldDescriptor f10547c = FieldDescriptor.m9901a("mobileSubtype");

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        NetworkConnectionInfo tVar = (NetworkConnectionInfo) obj;
        ObjectEncoderContext fVar2 = fVar;
        fVar2.mo9101f(f10546b, tVar.mo8167b());
        fVar2.mo9101f(f10547c, tVar.mo8168a());
    }
}
