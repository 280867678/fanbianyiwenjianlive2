package com.p232b;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/* compiled from: StatisticsPubDataStrategy.java */
/* renamed from: com.b.bi */
/* loaded from: classes.dex */
public final class C2569bi extends AbstractC2570bj {
    public C2569bi() {
    }

    public C2569bi(AbstractC2570bj bjVar) {
        super(bjVar);
    }

    @Override // com.p232b.AbstractC2570bj
    /* renamed from: a */
    protected final byte[] mo12406a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()));
        stringBuffer.append(" ");
        stringBuffer.append(UUID.randomUUID().toString());
        stringBuffer.append(" ");
        if (stringBuffer.length() != 53) {
            return new byte[0];
        }
        byte[] a = C2653do.m11724a(stringBuffer.toString());
        byte[] bArr2 = new byte[a.length + bArr.length];
        System.arraycopy(a, 0, bArr2, 0, a.length);
        System.arraycopy(bArr, 0, bArr2, a.length, bArr.length);
        return bArr2;
    }
}
