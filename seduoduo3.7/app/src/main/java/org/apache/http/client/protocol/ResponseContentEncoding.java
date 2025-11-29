package org.apache.http.client.protocol;

import java.io.IOException;
import java.util.Locale;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.client.entity.DecompressingEntity;
import org.apache.http.client.entity.DeflateInputStreamFactory;
import org.apache.http.client.entity.GZIPInputStreamFactory;
import org.apache.http.client.entity.InputStreamFactory;
import org.apache.http.config.Lookup;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class ResponseContentEncoding implements HttpResponseInterceptor {

    /* renamed from: a */
    public final Lookup<InputStreamFactory> f42742a;

    /* renamed from: b */
    public final boolean f42743b;

    public ResponseContentEncoding(Lookup<InputStreamFactory> lookup, boolean z) {
        this.f42742a = lookup == null ? RegistryBuilder.m1873b().m1874a("gzip", GZIPInputStreamFactory.m2018a()).m1874a("x-gzip", GZIPInputStreamFactory.m2018a()).m1874a("deflate", DeflateInputStreamFactory.m2019a()).m1875a() : lookup;
        this.f42743b = z;
    }

    @Override // org.apache.http.HttpResponseInterceptor
    /* renamed from: a */
    public void mo490a(HttpResponse httpResponse, HttpContext httpContext) throws HttpException, IOException {
        Header c;
        HeaderElement[] c2;
        HttpEntity a = httpResponse.mo701a();
        if (!(!HttpClientContext.m1981a(httpContext).m1968p().m2046n() || a == null || a.getContentLength() == 0 || (c = a.mo815c()) == null)) {
            for (HeaderElement headerElement : c.mo668c()) {
                String lowerCase = headerElement.getName().toLowerCase(Locale.ROOT);
                InputStreamFactory lookup = this.f42742a.lookup(lowerCase);
                if (lookup != null) {
                    httpResponse.mo699a(new DecompressingEntity(httpResponse.mo701a(), lookup));
                    httpResponse.mo732c("Content-Length");
                    httpResponse.mo732c("Content-Encoding");
                    httpResponse.mo732c("Content-MD5");
                } else if (!"identity".equals(lowerCase) && !this.f42743b) {
                    throw new HttpException("Unsupported Content-Encoding: " + headerElement.getName());
                }
            }
        }
    }

    public ResponseContentEncoding(Lookup<InputStreamFactory> lookup) {
        this(lookup, true);
    }

    public ResponseContentEncoding() {
        this(null);
    }
}
