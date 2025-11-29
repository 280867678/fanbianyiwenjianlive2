package com.amap.api.p215b.p216a;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: ByteJoinDataStrategy.java */
/* renamed from: com.amap.api.b.a.bx */
/* loaded from: classes.dex */
public class C2305bx extends AbstractC2312cd {

    /* renamed from: a */
    ByteArrayOutputStream f11201a = new ByteArrayOutputStream();

    public C2305bx() {
    }

    public C2305bx(AbstractC2312cd cdVar) {
        super(cdVar);
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2312cd
    /* renamed from: a */
    protected byte[] mo13339a(byte[] bArr) {
        byte[] byteArray = this.f11201a.toByteArray();
        try {
            this.f11201a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.f11201a = new ByteArrayOutputStream();
        return byteArray;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2312cd
    /* renamed from: b */
    public void mo13341b(byte[] bArr) {
        try {
            this.f11201a.write(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
