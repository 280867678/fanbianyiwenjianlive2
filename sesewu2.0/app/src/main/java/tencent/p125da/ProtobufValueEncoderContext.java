package tencent.p125da;

import tencent.p030aa.EncodingException;
import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ValueEncoderContext;

/* renamed from: tencent.da.i */
/* loaded from: classes.dex */
public class ProtobufValueEncoderContext implements ValueEncoderContext {

    /* renamed from: a */
    public boolean f7496a = false;

    /* renamed from: b */
    public boolean f7497b = false;

    /* renamed from: c */
    public FieldDescriptor f7498c;

    /* renamed from: d */
    public final ProtobufDataEncoderContext f7499d;

    public ProtobufValueEncoderContext(ProtobufDataEncoderContext gVar) {
        this.f7499d = gVar;
    }

    @Override // tencent.p030aa.ValueEncoderContext
    /* renamed from: d */
    public ValueEncoderContext mo9091d(String str) {
        if (!this.f7496a) {
            this.f7496a = true;
            this.f7499d.m9103d(this.f7498c, str, this.f7497b);
            return this;
        }
        throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
    }

    @Override // tencent.p030aa.ValueEncoderContext
    /* renamed from: e */
    public ValueEncoderContext mo9090e(boolean z) {
        if (!this.f7496a) {
            this.f7496a = true;
            this.f7499d.m9102e(this.f7498c, z ? 1 : 0, this.f7497b);
            return this;
        }
        throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
    }
}
