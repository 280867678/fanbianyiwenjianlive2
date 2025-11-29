package d.g.a.a;

import android.util.Log;
import java.io.IOException;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpResponseException;

/* compiled from: BinaryHttpResponseHandler.java */
/* loaded from: classes.dex */
public abstract class h extends c {
    private static final String p = "BinaryHttpResponseHandler";
    private String[] o;

    public h() {
        this.o = new String[]{"image/jpeg", "image/png", "image/gif", t.APPLICATION_OCTET_STREAM};
    }

    @Override // d.g.a.a.c, d.g.a.a.u
    public final void a(HttpResponse httpResponse) throws IOException {
        String[] k2;
        StatusLine statusLine = httpResponse.getStatusLine();
        Header[] headers = httpResponse.getHeaders("Content-Type");
        if (headers.length != 1) {
            a(statusLine.getStatusCode(), httpResponse.getAllHeaders(), null, new HttpResponseException(statusLine.getStatusCode(), "None, or more than one, Content-Type Header found!"));
            return;
        }
        Header header = headers[0];
        boolean z = false;
        for (String str : k()) {
            try {
                if (Pattern.matches(str, header.getValue())) {
                    z = true;
                }
            } catch (PatternSyntaxException e2) {
                Log.e(p, "Given pattern is not valid: " + str, e2);
            }
        }
        if (!z) {
            a(statusLine.getStatusCode(), httpResponse.getAllHeaders(), null, new HttpResponseException(statusLine.getStatusCode(), "Content-Type not allowed!"));
        } else {
            super.a(httpResponse);
        }
    }

    @Override // d.g.a.a.c
    public abstract void b(int i2, Header[] headerArr, byte[] bArr);

    @Override // d.g.a.a.c
    public abstract void b(int i2, Header[] headerArr, byte[] bArr, Throwable th);

    public String[] k() {
        return this.o;
    }

    public h(String[] strArr) {
        this.o = new String[]{"image/jpeg", "image/png", "image/gif", t.APPLICATION_OCTET_STREAM};
        if (strArr != null) {
            this.o = strArr;
        } else {
            Log.e(p, "Constructor passed allowedContentTypes was null !");
        }
    }
}
