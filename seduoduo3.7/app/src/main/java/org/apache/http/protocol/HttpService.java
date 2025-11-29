package org.apache.http.protocol;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import org.apache.http.ConnectionReuseStrategy;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseFactory;
import org.apache.http.MethodNotSupportedException;
import org.apache.http.ProtocolException;
import org.apache.http.UnsupportedHttpVersionException;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.util.EncodingUtils;

/* loaded from: classes3.dex */
public class HttpService {

    /* renamed from: a */
    public volatile HttpProcessor f44185a;

    /* renamed from: b */
    public volatile HttpRequestHandlerMapper f44186b;

    /* renamed from: c */
    public volatile ConnectionReuseStrategy f44187c;

    /* renamed from: d */
    public volatile HttpResponseFactory f44188d;

    /* renamed from: e */
    public volatile HttpExpectationVerifier f44189e;

    @Deprecated
    /* loaded from: classes3.dex */
    private static class HttpRequestHandlerResolverAdapter implements HttpRequestHandlerMapper {

        /* renamed from: a */
        public final HttpRequestHandlerResolver f44190a;

        @Override // org.apache.http.protocol.HttpRequestHandlerMapper
        /* renamed from: a */
        public HttpRequestHandler mo487a(HttpRequest httpRequest) {
            return this.f44190a.lookup(httpRequest.mo702h().getUri());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m491a(org.apache.http.HttpServerConnection r9, org.apache.http.protocol.HttpContext r10) throws java.io.IOException, org.apache.http.HttpException {
        /*
            r8 = this;
            java.lang.String r0 = "http.connection"
            r10.mo488a(r0, r9)
            r0 = 500(0x1f4, float:7.0E-43)
            r1 = 0
            org.apache.http.HttpRequest r2 = r9.mo1679H()     // Catch: org.apache.http.HttpException -> L84
            boolean r3 = r2 instanceof org.apache.http.HttpEntityEnclosingRequest     // Catch: org.apache.http.HttpException -> L82
            r4 = 200(0xc8, float:2.8E-43)
            if (r3 == 0) goto L5b
            r3 = r2
            org.apache.http.HttpEntityEnclosingRequest r3 = (org.apache.http.HttpEntityEnclosingRequest) r3     // Catch: org.apache.http.HttpException -> L82
            boolean r3 = r3.mo703i()     // Catch: org.apache.http.HttpException -> L82
            if (r3 == 0) goto L55
            org.apache.http.HttpResponseFactory r3 = r8.f44188d     // Catch: org.apache.http.HttpException -> L82
            org.apache.http.HttpVersion r5 = org.apache.http.HttpVersion.f42566f     // Catch: org.apache.http.HttpException -> L82
            r6 = 100
            org.apache.http.HttpResponse r3 = r3.mo1669a(r5, r6, r10)     // Catch: org.apache.http.HttpException -> L82
            org.apache.http.protocol.HttpExpectationVerifier r5 = r8.f44189e     // Catch: org.apache.http.HttpException -> L82
            if (r5 == 0) goto L3c
            org.apache.http.protocol.HttpExpectationVerifier r5 = r8.f44189e     // Catch: org.apache.http.HttpException -> L2f
            r5.m515a(r2, r3, r10)     // Catch: org.apache.http.HttpException -> L2f
            goto L3c
        L2f:
            r3 = move-exception
            org.apache.http.HttpResponseFactory r5 = r8.f44188d     // Catch: org.apache.http.HttpException -> L82
            org.apache.http.HttpVersion r6 = org.apache.http.HttpVersion.f42565e     // Catch: org.apache.http.HttpException -> L82
            org.apache.http.HttpResponse r5 = r5.mo1669a(r6, r0, r10)     // Catch: org.apache.http.HttpException -> L82
            r8.m494a(r3, r5)     // Catch: org.apache.http.HttpException -> L82
            r3 = r5
        L3c:
            org.apache.http.StatusLine r5 = r3.mo696f()     // Catch: org.apache.http.HttpException -> L82
            int r5 = r5.mo679d()     // Catch: org.apache.http.HttpException -> L82
            if (r5 >= r4) goto L53
            r9.mo1675c(r3)     // Catch: org.apache.http.HttpException -> L82
            r9.flush()     // Catch: org.apache.http.HttpException -> L82
            r3 = r2
            org.apache.http.HttpEntityEnclosingRequest r3 = (org.apache.http.HttpEntityEnclosingRequest) r3     // Catch: org.apache.http.HttpException -> L82
            r9.mo1678a(r3)     // Catch: org.apache.http.HttpException -> L82
            goto L5b
        L53:
            r1 = r3
            goto L5b
        L55:
            r3 = r2
            org.apache.http.HttpEntityEnclosingRequest r3 = (org.apache.http.HttpEntityEnclosingRequest) r3     // Catch: org.apache.http.HttpException -> L82
            r9.mo1678a(r3)     // Catch: org.apache.http.HttpException -> L82
        L5b:
            java.lang.String r3 = "http.request"
            r10.mo488a(r3, r2)     // Catch: org.apache.http.HttpException -> L82
            if (r1 != 0) goto L72
            org.apache.http.HttpResponseFactory r1 = r8.f44188d     // Catch: org.apache.http.HttpException -> L82
            org.apache.http.HttpVersion r3 = org.apache.http.HttpVersion.f42566f     // Catch: org.apache.http.HttpException -> L82
            org.apache.http.HttpResponse r1 = r1.mo1669a(r3, r4, r10)     // Catch: org.apache.http.HttpException -> L82
            org.apache.http.protocol.HttpProcessor r3 = r8.f44185a     // Catch: org.apache.http.HttpException -> L82
            r3.process(r2, r10)     // Catch: org.apache.http.HttpException -> L82
            r8.m492a(r2, r1, r10)     // Catch: org.apache.http.HttpException -> L82
        L72:
            boolean r3 = r2 instanceof org.apache.http.HttpEntityEnclosingRequest     // Catch: org.apache.http.HttpException -> L82
            if (r3 == 0) goto L80
            r3 = r2
            org.apache.http.HttpEntityEnclosingRequest r3 = (org.apache.http.HttpEntityEnclosingRequest) r3     // Catch: org.apache.http.HttpException -> L82
            org.apache.http.HttpEntity r3 = r3.mo705a()     // Catch: org.apache.http.HttpException -> L82
            org.apache.http.util.EntityUtils.m438a(r3)     // Catch: org.apache.http.HttpException -> L82
        L80:
            r0 = r1
            goto L93
        L82:
            r1 = move-exception
            goto L88
        L84:
            r2 = move-exception
            r7 = r2
            r2 = r1
            r1 = r7
        L88:
            org.apache.http.HttpResponseFactory r3 = r8.f44188d
            org.apache.http.HttpVersion r4 = org.apache.http.HttpVersion.f42565e
            org.apache.http.HttpResponse r0 = r3.mo1669a(r4, r0, r10)
            r8.m494a(r1, r0)
        L93:
            java.lang.String r1 = "http.response"
            r10.mo488a(r1, r0)
            org.apache.http.protocol.HttpProcessor r1 = r8.f44185a
            r1.mo490a(r0, r10)
            r9.mo1675c(r0)
            boolean r1 = r8.m493a(r2, r0)
            if (r1 == 0) goto La9
            r9.mo1676b(r0)
        La9:
            r9.flush()
            org.apache.http.ConnectionReuseStrategy r1 = r8.f44187c
            boolean r10 = r1.mo1496a(r0, r10)
            if (r10 != 0) goto Lb7
            r9.close()
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.protocol.HttpService.m491a(org.apache.http.HttpServerConnection, org.apache.http.protocol.HttpContext):void");
    }

    /* renamed from: a */
    public final boolean m493a(HttpRequest httpRequest, HttpResponse httpResponse) {
        int d;
        return ((httpRequest != null && "HEAD".equalsIgnoreCase(httpRequest.mo702h().getMethod())) || (d = httpResponse.mo696f().mo679d()) < 200 || d == 204 || d == 304 || d == 205) ? false : true;
    }

    /* renamed from: a */
    public void m494a(HttpException httpException, HttpResponse httpResponse) {
        if (httpException instanceof MethodNotSupportedException) {
            httpResponse.mo700a(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_COUNTS);
        } else if (httpException instanceof UnsupportedHttpVersionException) {
            httpResponse.mo700a(TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS);
        } else if (httpException instanceof ProtocolException) {
            httpResponse.mo700a(TbsListener.ErrorCode.INFO_CODE_BASE);
        } else {
            httpResponse.mo700a(TbsListener.ErrorCode.INFO_CODE_MINIQB);
        }
        String message = httpException.getMessage();
        if (message == null) {
            message = httpException.toString();
        }
        ByteArrayEntity byteArrayEntity = new ByteArrayEntity(EncodingUtils.m440a(message));
        byteArrayEntity.m1745b("text/plain; charset=US-ASCII");
        httpResponse.mo699a(byteArrayEntity);
    }

    /* renamed from: a */
    public void m492a(HttpRequest httpRequest, HttpResponse httpResponse, HttpContext httpContext) throws HttpException, IOException {
        HttpRequestHandler a = this.f44186b != null ? this.f44186b.mo487a(httpRequest) : null;
        if (a != null) {
            a.m495a(httpRequest, httpResponse, httpContext);
        } else {
            httpResponse.mo700a(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_COUNTS);
        }
    }
}
