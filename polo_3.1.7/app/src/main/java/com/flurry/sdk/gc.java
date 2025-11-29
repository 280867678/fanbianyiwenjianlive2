package com.flurry.sdk;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.security.DigestOutputStream;

/* loaded from: classes.dex */
public final class gc {
    public final synchronized byte[] a(jq jqVar) {
        byte[] bArr;
        Throwable th;
        DataOutputStream dataOutputStream;
        bArr = null;
        try {
            j jVar = new j();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(640);
            DigestOutputStream digestOutputStream = new DigestOutputStream(byteArrayOutputStream, jVar);
            dataOutputStream = new DataOutputStream(digestOutputStream);
            try {
                cy.a(3, "FrameSerializer", "Adding frame " + jqVar.a() + " payload " + jqVar.e());
                dataOutputStream.writeByte(jqVar.g());
                int i2 = jqVar.a().N;
                byte[] bArr2 = {(byte) (i2 >> 16), (byte) (i2 >> 8), (byte) (i2 >> 0)};
                for (int i3 = 0; i3 < 3; i3++) {
                    dataOutputStream.write(bArr2[i3]);
                }
                dataOutputStream.writeLong(jqVar.c());
                dataOutputStream.writeLong(jqVar.d());
                byte[] bytes = jqVar.e().getBytes("UTF-8");
                dataOutputStream.writeInt(bytes.length);
                dataOutputStream.write(bytes);
                if (jqVar.h()) {
                    digestOutputStream.on(false);
                    dataOutputStream.writeInt(jVar.a());
                }
                dataOutputStream.close();
                bArr = byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                th = th2;
                cy.a(3, "FrameSerializer", "Error when generating report", th);
                dz.a(dataOutputStream);
                return bArr;
            }
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream = null;
        }
        dz.a(dataOutputStream);
        return bArr;
    }
}
