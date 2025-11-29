package tencent.p276i4;

import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;

/* compiled from: AutoBatchedLogRequestEncoder.java */
/* renamed from: tencent.i4.e */
/* loaded from: classes.dex */
public final class C2358e implements ObjectEncoder<LogEvent> {

    /* renamed from: a */
    public static final C2358e f10529a = new C2358e();

    /* renamed from: b */
    public static final FieldDescriptor f10530b = FieldDescriptor.m9901a("eventTimeMs");

    /* renamed from: c */
    public static final FieldDescriptor f10531c = FieldDescriptor.m9901a("eventCode");

    /* renamed from: d */
    public static final FieldDescriptor f10532d = FieldDescriptor.m9901a("eventUptimeMs");

    /* renamed from: e */
    public static final FieldDescriptor f10533e = FieldDescriptor.m9901a("sourceExtension");

    /* renamed from: f */
    public static final FieldDescriptor f10534f = FieldDescriptor.m9901a("sourceExtensionJsonProto3");

    /* renamed from: g */
    public static final FieldDescriptor f10535g = FieldDescriptor.m9901a("timezoneOffsetSeconds");

    /* renamed from: h */
    public static final FieldDescriptor f10536h = FieldDescriptor.m9901a("networkConnectionInfo");

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        LogEvent qVar = (LogEvent) obj;
        ObjectEncoderContext fVar2 = fVar;
        fVar2.mo9105b(f10530b, qVar.mo8183b());
        fVar2.mo9101f(f10531c, qVar.mo8184a());
        fVar2.mo9105b(f10532d, qVar.mo8182c());
        fVar2.mo9101f(f10533e, qVar.mo8180e());
        fVar2.mo9101f(f10534f, qVar.mo8179f());
        fVar2.mo9105b(f10535g, qVar.mo8178g());
        fVar2.mo9101f(f10536h, qVar.mo8181d());
    }
}
