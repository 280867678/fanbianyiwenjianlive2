package tencent.p740x3;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import tencent.p676v1.C5708a;

/* renamed from: tencent.x3.a2 */
/* loaded from: classes.dex */
public final class C6338a2 implements AbstractC6380d2<byte[]> {
    @Override // tencent.p740x3.AbstractC6380d2
    /* renamed from: a */
    public final /* synthetic */ void mo1468a(OutputStream outputStream, byte[] bArr) {
        byte[] bArr2 = bArr;
        if (outputStream != null && bArr2 != null) {
            outputStream.write(bArr2, 0, bArr2.length);
        }
    }

    @Override // tencent.p740x3.AbstractC6380d2
    /* renamed from: b */
    public final /* synthetic */ byte[] mo1467b(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C5708a.m2903c(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}
