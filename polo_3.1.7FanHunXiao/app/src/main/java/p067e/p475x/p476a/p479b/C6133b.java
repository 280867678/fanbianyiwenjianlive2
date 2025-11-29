package p067e.p475x.p476a.p479b;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import org.apache.http.HttpResponse;
import p067e.p475x.p476a.p479b.p480g.C6139a;

/* renamed from: e.x.a.b.b */
/* loaded from: classes2.dex */
public class C6133b {

    /* renamed from: a */
    public byte[] f20520a;

    public C6133b(HttpResponse httpResponse) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        this.f20520a = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedInputStream bufferedInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(httpResponse.getEntity().getContent());
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            C6139a.m721a(bufferedInputStream, byteArrayOutputStream);
            this.f20520a = byteArrayOutputStream.toByteArray();
            C6139a.m722a(bufferedInputStream);
            C6139a.m722a(byteArrayOutputStream);
            if (httpResponse.getStatusLine() != null) {
                httpResponse.getStatusLine().getStatusCode();
            }
            int length = this.f20520a.length;
            httpResponse.getAllHeaders();
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream2 = bufferedInputStream;
            C6139a.m722a(bufferedInputStream2);
            C6139a.m722a(byteArrayOutputStream);
            throw th;
        }
    }

    /* renamed from: a */
    public byte[] m737a() {
        return this.f20520a;
    }
}
