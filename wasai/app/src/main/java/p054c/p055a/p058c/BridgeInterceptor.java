package p054c.p055a.p058c;

import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.util.List;
import p054c.Cookie;
import p054c.CookieJar;
import p054c.Headers;
import p054c.Interceptor;
import p054c.MediaType;
import p054c.Request;
import p054c.RequestBody;
import p054c.Response;
import p054c.p055a.Util;
import p054c.p055a.Version;
import p462d.GzipSource;
import p462d.Okio;

/* renamed from: c.a.c.a */
/* loaded from: classes.dex */
public final class BridgeInterceptor implements Interceptor {

    /* renamed from: a */
    private final CookieJar f4535a;

    public BridgeInterceptor(CookieJar mVar) {
        this.f4535a = mVar;
    }

    @Override // p054c.Interceptor
    public Response intercept(Interceptor.AbstractC0895a aVar) throws IOException {
        Request a = aVar.mo20973a();
        Request.C0872a f = a.m21190f();
        RequestBody d = a.m21192d();
        if (d != null) {
            MediaType contentType = d.contentType();
            if (contentType != null) {
                f.m21179a(HttpConstants.Header.CONTENT_TYPE, contentType.toString());
            }
            long contentLength = d.contentLength();
            if (contentLength != -1) {
                f.m21179a(HttpConstants.Header.CONTENT_LENGTH, Long.toString(contentLength));
                f.m21177b(HttpConstants.Header.TRANSFER_ENCODING);
            } else {
                f.m21179a(HttpConstants.Header.TRANSFER_ENCODING, "chunked");
                f.m21177b(HttpConstants.Header.CONTENT_LENGTH);
            }
        }
        boolean z = false;
        if (a.m21195a(HttpConstants.Header.HOST) == null) {
            f.m21179a(HttpConstants.Header.HOST, Util.m21482a(a.m21196a(), false));
        }
        if (a.m21195a(HttpConstants.Header.CONNECTION) == null) {
            f.m21179a(HttpConstants.Header.CONNECTION, "Keep-Alive");
        }
        if (a.m21195a("Accept-Encoding") == null && a.m21195a("Range") == null) {
            z = true;
            f.m21179a("Accept-Encoding", "gzip");
        }
        List<Cookie> a2 = this.f4535a.mo21071a(a.m21196a());
        if (!a2.isEmpty()) {
            f.m21179a("Cookie", m21456a(a2));
        }
        if (a.m21195a(HttpConstants.Header.USER_AGENT) == null) {
            f.m21179a(HttpConstants.Header.USER_AGENT, Version.m21424a());
        }
        Response a3 = aVar.mo20972a(f.m21178b());
        HttpHeaders.m21451a(this.f4535a, a.m21196a(), a3.m21168f());
        Response.C0876a a4 = a3.m21166h().m21159a(a);
        if (z && "gzip".equalsIgnoreCase(a3.m21174a(COSRequestHeaderKey.CONTENT_ENCODING)) && HttpHeaders.m21446b(a3)) {
            GzipSource jVar = new GzipSource(a3.m21167g().mo21138d());
            Headers a5 = a3.m21168f().m21043b().m21036b(COSRequestHeaderKey.CONTENT_ENCODING).m21036b(HttpConstants.Header.CONTENT_LENGTH).m21039a();
            a4.m21155a(a5);
            a4.m21157a(new RealResponseBody(a5, Okio.m259a(jVar)));
        }
        return a4.m21162a();
    }

    /* renamed from: a */
    private String m21456a(List<Cookie> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            Cookie lVar = list.get(i);
            sb.append(lVar.m21082a());
            sb.append('=');
            sb.append(lVar.m21073b());
        }
        return sb.toString();
    }
}
