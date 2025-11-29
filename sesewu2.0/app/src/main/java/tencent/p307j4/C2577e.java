package tencent.p307j4;

import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;

/* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* renamed from: tencent.j4.e */
/* loaded from: classes.dex */
public final class C2577e implements ObjectEncoder<ProtoEncoderDoNotUse> {

    /* renamed from: a */
    public static final C2577e f11434a = new C2577e();

    /* renamed from: b */
    public static final FieldDescriptor f11435b = FieldDescriptor.m9901a("clientMetrics");

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        fVar.mo9101f(f11435b, ((ProtoEncoderDoNotUse) obj).m7841a());
    }
}
