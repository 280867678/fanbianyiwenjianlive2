package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.go */
/* loaded from: classes.dex */
public class ADDNumEncryptProcessor extends EncryptProcessor {
    ADDNumEncryptProcessor() {
    }

    public ADDNumEncryptProcessor(EncryptProcessor gqVar) {
        super(gqVar);
    }

    @Override // com.amap.api.p213a.p214a.EncryptProcessor
    /* renamed from: a */
    protected byte[] mo14853a(byte[] bArr) {
        return C2109gm.m14882a(C2109gm.m14878a(bArr) + "||1");
    }
}
