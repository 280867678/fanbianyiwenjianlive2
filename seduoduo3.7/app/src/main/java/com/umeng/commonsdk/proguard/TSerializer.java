package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.TCompactProtocol;
import java.io.ByteArrayOutputStream;

/* renamed from: com.umeng.commonsdk.proguard.r */
/* loaded from: classes2.dex */
public class TSerializer {

    /* renamed from: a */
    public final ByteArrayOutputStream f34606a;

    /* renamed from: b */
    public final TIOStreamTransport f34607b;

    /* renamed from: c */
    public TProtocol f34608c;

    public TSerializer() {
        this(new TCompactProtocol.C5025a());
    }

    /* renamed from: a */
    public byte[] m6814a(TBase iVar) throws TException {
        this.f34606a.reset();
        iVar.mo6365b(this.f34608c);
        return this.f34606a.toByteArray();
    }

    public TSerializer(TProtocolFactory ajVar) {
        this.f34606a = new ByteArrayOutputStream();
        this.f34607b = new TIOStreamTransport(this.f34606a);
        this.f34608c = ajVar.mo6894a(this.f34607b);
    }
}
