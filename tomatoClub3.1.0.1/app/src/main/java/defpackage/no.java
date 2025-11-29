package defpackage;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import org.apache.http.HttpResponse;

/* renamed from: no  reason: default package */
/* loaded from: classes2.dex */
public class no {
    private byte[] a;

    public no(HttpResponse httpResponse) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        this.a = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedInputStream bufferedInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(httpResponse.getEntity().getContent());
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            so.a(bufferedInputStream, byteArrayOutputStream);
            this.a = byteArrayOutputStream.toByteArray();
            so.a(bufferedInputStream);
            so.a(byteArrayOutputStream);
            if (httpResponse.getStatusLine() != null) {
                httpResponse.getStatusLine().getStatusCode();
            }
            int length = this.a.length;
            httpResponse.getAllHeaders();
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream2 = bufferedInputStream;
            so.a(bufferedInputStream2);
            so.a(byteArrayOutputStream);
            throw th;
        }
    }

    public byte[] a() {
        return this.a;
    }
}
