package com.google.android.exoplayer2.util;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.security.DigestOutputStream;

/* renamed from: com.google.android.exoplayer2.util.dd */
/* loaded from: classes6.dex */
public final class C1319dd {
    public final synchronized byte[] OooO00o(AbstractC1499ig igVar) {
        byte[] bArr;
        Throwable th;
        DataOutputStream dataOutputStream;
        bArr = null;
        try {
            C1855sf sfVar = new C1855sf();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(640);
            DigestOutputStream digestOutputStream = new DigestOutputStream(byteArrayOutputStream, sfVar);
            dataOutputStream = new DataOutputStream(digestOutputStream);
            try {
                C1779qa.OooO0OO(3, "FrameSerializer", "Adding frame " + igVar.mo938a() + " payload " + igVar.OooO0O0());
                dataOutputStream.writeByte(igVar.OooO0OO());
                int i = igVar.mo938a().OooO0Oo;
                byte[] bArr2 = {(byte) (i >> 16), (byte) (i >> 8), (byte) (i >> 0)};
                for (int i2 = 0; i2 < 3; i2++) {
                    dataOutputStream.write(bArr2[i2]);
                }
                dataOutputStream.writeLong(igVar.mo962c());
                dataOutputStream.writeLong(igVar.OooO00o());
                byte[] bytes = igVar.OooO0O0().getBytes("UTF-8");
                dataOutputStream.writeInt(bytes.length);
                dataOutputStream.write(bytes);
                if (igVar.OooO0Oo()) {
                    digestOutputStream.on(false);
                    dataOutputStream.writeInt(sfVar.OooO00o());
                }
                dataOutputStream.close();
                bArr = byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                th = th2;
                C1779qa.OooO0Oo(3, "FrameSerializer", "Error when generating report", th);
                C1780qb.OooO0o(dataOutputStream);
                return bArr;
            }
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream = null;
        }
        C1780qb.OooO0o(dataOutputStream);
        return bArr;
    }
}
