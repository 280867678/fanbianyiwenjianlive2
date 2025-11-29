package com.p232b;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: ByteJoinDataStrategy.java */
/* renamed from: com.b.bd */
/* loaded from: classes.dex */
public final class C2564bd extends AbstractC2570bj {

    /* renamed from: a */
    ByteArrayOutputStream f12553a = new ByteArrayOutputStream();

    public C2564bd() {
    }

    public C2564bd(AbstractC2570bj bjVar) {
        super(bjVar);
    }

    @Override // com.p232b.AbstractC2570bj
    /* renamed from: a */
    protected final byte[] mo12406a(byte[] bArr) {
        byte[] byteArray = this.f12553a.toByteArray();
        try {
            this.f12553a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.f12553a = new ByteArrayOutputStream();
        return byteArray;
    }

    @Override // com.p232b.AbstractC2570bj
    /* renamed from: b */
    public final void mo12407b(byte[] bArr) {
        try {
            this.f12553a.write(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
