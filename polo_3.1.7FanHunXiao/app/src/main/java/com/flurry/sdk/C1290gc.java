package com.flurry.sdk;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.security.DigestOutputStream;

/* renamed from: com.flurry.sdk.gc */
/* loaded from: classes.dex */
public final class C1290gc {
    /* renamed from: a */
    public final synchronized byte[] m19376a(AbstractC1397jq jqVar) {
        byte[] bArr;
        Throwable th;
        DataOutputStream dataOutputStream;
        bArr = null;
        try {
            C1379j jVar = new C1379j();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(640);
            DigestOutputStream digestOutputStream = new DigestOutputStream(byteArrayOutputStream, jVar);
            dataOutputStream = new DataOutputStream(digestOutputStream);
            try {
                C1150cy.m19609a(3, "FrameSerializer", "Adding frame " + jqVar.mo19325a() + " payload " + jqVar.mo19322e());
                dataOutputStream.writeByte(jqVar.mo19320g());
                int i = jqVar.mo19325a().f3155N;
                byte[] bArr2 = {(byte) (i >> 16), (byte) (i >> 8), (byte) (i >> 0)};
                for (int i2 = 0; i2 < 3; i2++) {
                    dataOutputStream.write(bArr2[i2]);
                }
                dataOutputStream.writeLong(jqVar.mo19324c());
                dataOutputStream.writeLong(jqVar.mo19323d());
                byte[] bytes = jqVar.mo19322e().getBytes("UTF-8");
                dataOutputStream.writeInt(bytes.length);
                dataOutputStream.write(bytes);
                if (jqVar.mo19319h()) {
                    digestOutputStream.on(false);
                    dataOutputStream.writeInt(jVar.m19340a());
                }
                dataOutputStream.close();
                bArr = byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                th = th2;
                C1150cy.m19608a(3, "FrameSerializer", "Error when generating report", th);
                C1200dz.m19510a(dataOutputStream);
                return bArr;
            }
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream = null;
        }
        C1200dz.m19510a(dataOutputStream);
        return bArr;
    }
}
