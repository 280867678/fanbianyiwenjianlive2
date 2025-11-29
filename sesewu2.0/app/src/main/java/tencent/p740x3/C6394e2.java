package tencent.p740x3;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import tencent.p676v1.C5708a;

/* renamed from: tencent.x3.e2 */
/* loaded from: classes.dex */
public final class C6394e2 implements AbstractC6380d2<String> {
    @Override // tencent.p740x3.AbstractC6380d2
    /* renamed from: a */
    public final /* synthetic */ void mo1468a(OutputStream outputStream, String str) {
        String str2 = str;
        if (outputStream != null && str2 != null) {
            byte[] bytes = str2.getBytes("utf-8");
            outputStream.write(bytes, 0, bytes.length);
        }
    }

    @Override // tencent.p740x3.AbstractC6380d2
    /* renamed from: b */
    public final /* synthetic */ String mo1467b(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C5708a.m2903c(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toString();
    }
}
