package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.TCompactProtocol;

/* renamed from: com.umeng.commonsdk.proguard.l */
/* loaded from: classes2.dex */
public class TDeserializer {

    /* renamed from: a */
    public final TProtocol f34604a;

    /* renamed from: b */
    public final TMemoryInputTransport f34605b;

    public TDeserializer() {
        this(new TCompactProtocol.C5025a());
    }

    /* renamed from: a */
    public void m6815a(TBase iVar, byte[] bArr) throws TException {
        try {
            this.f34605b.m6893b(bArr);
            iVar.mo6367a(this.f34604a);
        } finally {
            this.f34605b.m6892d();
            this.f34604a.mo6924b();
        }
    }

    public TDeserializer(TProtocolFactory ajVar) {
        this.f34605b = new TMemoryInputTransport();
        this.f34604a = ajVar.mo6894a(this.f34605b);
    }
}
