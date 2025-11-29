package com.amap.api.p213a.p214a;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* renamed from: com.amap.api.a.a.jo */
/* loaded from: classes.dex */
public class ByteJoinDataStrategy extends UpdateDataStrategy {

    /* renamed from: a */
    ByteArrayOutputStream f10366a = new ByteArrayOutputStream();

    public ByteJoinDataStrategy() {
    }

    public ByteJoinDataStrategy(UpdateDataStrategy juVar) {
        super(juVar);
    }

    @Override // com.amap.api.p213a.p214a.UpdateDataStrategy
    /* renamed from: a */
    protected byte[] mo14329a(byte[] bArr) {
        byte[] byteArray = this.f10366a.toByteArray();
        try {
            this.f10366a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.f10366a = new ByteArrayOutputStream();
        return byteArray;
    }

    @Override // com.amap.api.p213a.p214a.UpdateDataStrategy
    /* renamed from: b */
    public void mo14331b(byte[] bArr) {
        try {
            this.f10366a.write(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
