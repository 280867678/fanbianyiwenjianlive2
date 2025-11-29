package org.apache.http.impl;

import org.apache.http.ConnectionReuseStrategy;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;

/* loaded from: classes3.dex */
public class DefaultConnectionReuseStrategy implements ConnectionReuseStrategy {

    /* renamed from: a */
    public static final DefaultConnectionReuseStrategy f43058a = new DefaultConnectionReuseStrategy();

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
        if (java.lang.Integer.parseInt(r9[0].getValue()) < 0) goto L33;
     */
    @Override // org.apache.http.ConnectionReuseStrategy
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo1496a(org.apache.http.HttpResponse r8, org.apache.http.protocol.HttpContext r9) {
        /*
            r7 = this;
            java.lang.String r0 = "HTTP response"
            org.apache.http.util.Args.m475a(r8, r0)
            java.lang.String r0 = "HTTP context"
            org.apache.http.util.Args.m475a(r9, r0)
            org.apache.http.StatusLine r0 = r8.mo696f()
            int r0 = r0.mo679d()
            java.lang.String r1 = "Transfer-Encoding"
            java.lang.String r2 = "Content-Length"
            r3 = 0
            r4 = 204(0xcc, float:2.86E-43)
            if (r0 != r4) goto L34
            org.apache.http.Header r0 = r8.mo727e(r2)
            if (r0 == 0) goto L2d
            java.lang.String r0 = r0.getValue()     // Catch: java.lang.NumberFormatException -> L2c
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L2c
            if (r0 <= 0) goto L2d
            return r3
        L2c:
        L2d:
            org.apache.http.Header r0 = r8.mo727e(r1)
            if (r0 == 0) goto L34
            return r3
        L34:
            java.lang.String r0 = "http.request"
            java.lang.Object r9 = r9.getAttribute(r0)
            org.apache.http.HttpRequest r9 = (org.apache.http.HttpRequest) r9
            java.lang.String r0 = "Close"
            java.lang.String r4 = "Connection"
            if (r9 == 0) goto L5c
            org.apache.http.message.BasicTokenIterator r5 = new org.apache.http.message.BasicTokenIterator     // Catch: org.apache.http.ParseException -> L5b
            org.apache.http.HeaderIterator r6 = r9.mo735b(r4)     // Catch: org.apache.http.ParseException -> L5b
            r5.<init>(r6)     // Catch: org.apache.http.ParseException -> L5b
        L4b:
            boolean r6 = r5.hasNext()     // Catch: org.apache.http.ParseException -> L5b
            if (r6 == 0) goto L5c
            java.lang.String r6 = r5.nextToken()     // Catch: org.apache.http.ParseException -> L5b
            boolean r6 = r0.equalsIgnoreCase(r6)     // Catch: org.apache.http.ParseException -> L5b
            if (r6 == 0) goto L4b
        L5b:
            return r3
        L5c:
            org.apache.http.StatusLine r5 = r8.mo696f()
            org.apache.http.ProtocolVersion r5 = r5.mo680c()
            org.apache.http.Header r1 = r8.mo727e(r1)
            r6 = 1
            if (r1 == 0) goto L78
            java.lang.String r9 = r1.getValue()
            java.lang.String r1 = "chunked"
            boolean r9 = r1.equalsIgnoreCase(r9)
            if (r9 != 0) goto L92
            return r3
        L78:
            boolean r9 = r7.m1672a(r9, r8)
            if (r9 == 0) goto L92
            org.apache.http.Header[] r9 = r8.mo740a(r2)
            int r1 = r9.length
            if (r1 != r6) goto L91
            r9 = r9[r3]
            java.lang.String r9 = r9.getValue()     // Catch: java.lang.NumberFormatException -> L91
            int r9 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> L91
            if (r9 >= 0) goto L92
        L91:
            return r3
        L92:
            org.apache.http.HeaderIterator r9 = r8.mo735b(r4)
            boolean r1 = r9.hasNext()
            if (r1 != 0) goto La2
            java.lang.String r9 = "Proxy-Connection"
            org.apache.http.HeaderIterator r9 = r8.mo735b(r9)
        La2:
            boolean r8 = r9.hasNext()
            if (r8 == 0) goto Lcd
            org.apache.http.message.BasicTokenIterator r8 = new org.apache.http.message.BasicTokenIterator     // Catch: org.apache.http.ParseException -> Lcc
            r8.<init>(r9)     // Catch: org.apache.http.ParseException -> Lcc
            r9 = 0
        Lae:
            boolean r1 = r8.hasNext()     // Catch: org.apache.http.ParseException -> Lcc
            if (r1 == 0) goto Lc9
            java.lang.String r1 = r8.nextToken()     // Catch: org.apache.http.ParseException -> Lcc
            boolean r2 = r0.equalsIgnoreCase(r1)     // Catch: org.apache.http.ParseException -> Lcc
            if (r2 == 0) goto Lbf
            return r3
        Lbf:
            java.lang.String r2 = "Keep-Alive"
            boolean r1 = r2.equalsIgnoreCase(r1)     // Catch: org.apache.http.ParseException -> Lcc
            if (r1 == 0) goto Lae
            r9 = 1
            goto Lae
        Lc9:
            if (r9 == 0) goto Lcd
            return r6
        Lcc:
            return r3
        Lcd:
            org.apache.http.HttpVersion r8 = org.apache.http.HttpVersion.f42565e
            boolean r8 = r5.m2104c(r8)
            r8 = r8 ^ r6
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.DefaultConnectionReuseStrategy.mo1496a(org.apache.http.HttpResponse, org.apache.http.protocol.HttpContext):boolean");
    }

    /* renamed from: a */
    public final boolean m1672a(HttpRequest httpRequest, HttpResponse httpResponse) {
        int d;
        return ((httpRequest != null && httpRequest.mo702h().getMethod().equalsIgnoreCase("HEAD")) || (d = httpResponse.mo696f().mo679d()) < 200 || d == 204 || d == 304 || d == 205) ? false : true;
    }
}
