package com.amap.api.p215b.p216a;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/* compiled from: StatisticsPubDataStrategy.java */
/* renamed from: com.amap.api.b.a.cc */
/* loaded from: classes.dex */
public class C2311cc extends AbstractC2312cd {
    public C2311cc() {
    }

    public C2311cc(AbstractC2312cd cdVar) {
        super(cdVar);
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2312cd
    /* renamed from: a */
    protected byte[] mo13339a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()));
        stringBuffer.append(" ");
        stringBuffer.append(UUID.randomUUID().toString());
        stringBuffer.append(" ");
        if (stringBuffer.length() != 53) {
            return new byte[0];
        }
        byte[] a = C2369s.m13085a(stringBuffer.toString());
        byte[] bArr2 = new byte[a.length + bArr.length];
        System.arraycopy(a, 0, bArr2, 0, a.length);
        System.arraycopy(bArr, 0, bArr2, a.length, bArr.length);
        return bArr2;
    }
}
