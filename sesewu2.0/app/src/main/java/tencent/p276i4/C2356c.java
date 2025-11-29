package tencent.p276i4;

import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;

/* compiled from: AutoBatchedLogRequestEncoder.java */
/* renamed from: tencent.i4.c */
/* loaded from: classes.dex */
public final class C2356c implements ObjectEncoder<BatchedLogRequest> {

    /* renamed from: a */
    public static final C2356c f10524a = new C2356c();

    /* renamed from: b */
    public static final FieldDescriptor f10525b = FieldDescriptor.m9901a("logRequest");

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        fVar.mo9101f(f10525b, ((BatchedLogRequest) obj).mo8187a());
    }
}
