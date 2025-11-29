package d.g.a.a;

import java.io.IOException;
import java.net.URI;
import org.apache.http.Header;
import org.apache.http.HttpResponse;

/* compiled from: ResponseHandlerInterface.java */
/* loaded from: classes.dex */
public interface u {
    void a(int i2);

    void a(int i2, int i3);

    void a(int i2, Header[] headerArr, byte[] bArr);

    void a(int i2, Header[] headerArr, byte[] bArr, Throwable th);

    void a(URI uri);

    void a(HttpResponse httpResponse) throws IOException;

    void a(boolean z);

    void a(Header[] headerArr);

    Header[] a();

    boolean b();

    void c();

    void d();

    void e();

    URI f();
}
