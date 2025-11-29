package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.gp */
/* loaded from: classes.dex */
public class Base64EncryptProcessor extends EncryptProcessor {
    Base64EncryptProcessor() {
    }

    public Base64EncryptProcessor(EncryptProcessor gqVar) {
        super(gqVar);
    }

    @Override // com.amap.api.p213a.p214a.EncryptProcessor
    /* renamed from: a */
    protected byte[] mo14853a(byte[] bArr) {
        return C2109gm.m14882a(Encrypt.m14967c(bArr));
    }
}
