package e.x.a.b;

import e.x.a.b.g.a;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import org.apache.http.HttpResponse;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f14257a;

    public b(HttpResponse httpResponse) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        this.f14257a = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedInputStream bufferedInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(httpResponse.getEntity().getContent());
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            a.a(bufferedInputStream, byteArrayOutputStream);
            this.f14257a = byteArrayOutputStream.toByteArray();
            a.a(bufferedInputStream);
            a.a(byteArrayOutputStream);
            if (httpResponse.getStatusLine() != null) {
                httpResponse.getStatusLine().getStatusCode();
            }
            int length = this.f14257a.length;
            httpResponse.getAllHeaders();
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream2 = bufferedInputStream;
            a.a(bufferedInputStream2);
            a.a(byteArrayOutputStream);
            throw th;
        }
    }

    public byte[] a() {
        return this.f14257a;
    }
}
