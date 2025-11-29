package tencent.p276i4;

import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;

/* compiled from: AutoBatchedLogRequestEncoder.java */
/* renamed from: tencent.i4.f */
/* loaded from: classes.dex */
public final class C2359f implements ObjectEncoder<LogRequest> {

    /* renamed from: a */
    public static final C2359f f10537a = new C2359f();

    /* renamed from: b */
    public static final FieldDescriptor f10538b = FieldDescriptor.m9901a("requestTimeMs");

    /* renamed from: c */
    public static final FieldDescriptor f10539c = FieldDescriptor.m9901a("requestUptimeMs");

    /* renamed from: d */
    public static final FieldDescriptor f10540d = FieldDescriptor.m9901a("clientInfo");

    /* renamed from: e */
    public static final FieldDescriptor f10541e = FieldDescriptor.m9901a("logSource");

    /* renamed from: f */
    public static final FieldDescriptor f10542f = FieldDescriptor.m9901a("logSourceName");

    /* renamed from: g */
    public static final FieldDescriptor f10543g = FieldDescriptor.m9901a("logEvent");

    /* renamed from: h */
    public static final FieldDescriptor f10544h = FieldDescriptor.m9901a("qosTier");

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        LogRequest rVar = (LogRequest) obj;
        ObjectEncoderContext fVar2 = fVar;
        fVar2.mo9105b(f10538b, rVar.mo8172f());
        fVar2.mo9105b(f10539c, rVar.mo8171g());
        fVar2.mo9101f(f10540d, rVar.mo8177a());
        fVar2.mo9101f(f10541e, rVar.mo8175c());
        fVar2.mo9101f(f10542f, rVar.mo8174d());
        fVar2.mo9101f(f10543g, rVar.mo8176b());
        fVar2.mo9101f(f10544h, rVar.mo8173e());
    }
}
