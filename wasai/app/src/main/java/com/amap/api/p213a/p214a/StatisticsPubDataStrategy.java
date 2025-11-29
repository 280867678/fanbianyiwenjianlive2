package com.amap.api.p213a.p214a;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/* renamed from: com.amap.api.a.a.jt */
/* loaded from: classes.dex */
public class StatisticsPubDataStrategy extends UpdateDataStrategy {
    public StatisticsPubDataStrategy() {
    }

    public StatisticsPubDataStrategy(UpdateDataStrategy juVar) {
        super(juVar);
    }

    @Override // com.amap.api.p213a.p214a.UpdateDataStrategy
    /* renamed from: a */
    protected byte[] mo14329a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()));
        stringBuffer.append(" ");
        stringBuffer.append(UUID.randomUUID().toString());
        stringBuffer.append(" ");
        if (stringBuffer.length() != 53) {
            return new byte[0];
        }
        byte[] a = C2109gm.m14882a(stringBuffer.toString());
        byte[] bArr2 = new byte[a.length + bArr.length];
        System.arraycopy(a, 0, bArr2, 0, a.length);
        System.arraycopy(bArr, 0, bArr2, a.length, bArr.length);
        return bArr2;
    }
}
