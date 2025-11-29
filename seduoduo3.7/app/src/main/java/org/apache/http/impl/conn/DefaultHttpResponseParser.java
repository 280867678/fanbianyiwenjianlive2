package org.apache.http.impl.conn;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseFactory;
import org.apache.http.config.MessageConstraints;
import org.apache.http.impl.DefaultHttpResponseFactory;
import org.apache.http.impl.p395io.AbstractMessageParser;
import org.apache.http.message.LineParser;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class DefaultHttpResponseParser extends AbstractMessageParser<HttpResponse> {

    /* renamed from: g */
    public final Log f43679g;

    /* renamed from: h */
    public final HttpResponseFactory f43680h;

    /* renamed from: i */
    public final CharArrayBuffer f43681i;

    @Deprecated
    public DefaultHttpResponseParser(SessionInputBuffer sessionInputBuffer, LineParser lineParser, HttpResponseFactory httpResponseFactory, HttpParams httpParams) {
        super(sessionInputBuffer, lineParser, httpParams);
        this.f43679g = LogFactory.m2191c(DefaultHttpResponseParser.class);
        Args.m475a(httpResponseFactory, "Response factory");
        this.f43680h = httpResponseFactory;
        this.f43681i = new CharArrayBuffer(128);
    }

    /* renamed from: a */
    public boolean m1055a(CharArrayBuffer charArrayBuffer, int i) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0078, code lost:
        throw new org.apache.http.ProtocolException("The server failed to respond with a valid HTTP response");
     */
    @Override // org.apache.http.impl.p395io.AbstractMessageParser
    /* renamed from: a  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.apache.http.HttpResponse mo778a(org.apache.http.p396io.SessionInputBuffer r8) throws java.io.IOException, org.apache.http.HttpException {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
        L2:
            org.apache.http.util.CharArrayBuffer r2 = r7.f43681i
            r2.clear()
            org.apache.http.util.CharArrayBuffer r2 = r7.f43681i
            int r2 = r8.mo744a(r2)
            r3 = -1
            if (r2 != r3) goto L1b
            if (r1 == 0) goto L13
            goto L1b
        L13:
            org.apache.http.NoHttpResponseException r8 = new org.apache.http.NoHttpResponseException
            java.lang.String r0 = "The target server failed to respond"
            r8.<init>(r0)
            throw r8
        L1b:
            org.apache.http.message.ParserCursor r4 = new org.apache.http.message.ParserCursor
            org.apache.http.util.CharArrayBuffer r5 = r7.f43681i
            int r5 = r5.length()
            r4.<init>(r0, r5)
            org.apache.http.message.LineParser r5 = r7.f43958d
            org.apache.http.util.CharArrayBuffer r6 = r7.f43681i
            boolean r5 = r5.mo648a(r6, r4)
            if (r5 == 0) goto L40
            org.apache.http.message.LineParser r8 = r7.f43958d
            org.apache.http.util.CharArrayBuffer r0 = r7.f43681i
            org.apache.http.StatusLine r8 = r8.mo647b(r0, r4)
            org.apache.http.HttpResponseFactory r0 = r7.f43680h
            r1 = 0
            org.apache.http.HttpResponse r8 = r0.mo1668a(r8, r1)
            return r8
        L40:
            if (r2 == r3) goto L71
            org.apache.http.util.CharArrayBuffer r2 = r7.f43681i
            boolean r2 = r7.m1055a(r2, r1)
            if (r2 != 0) goto L71
            org.apache.commons.logging.Log r2 = r7.f43679g
            boolean r2 = r2.mo2133c()
            if (r2 == 0) goto L6e
            org.apache.commons.logging.Log r2 = r7.f43679g
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Garbage in response: "
            r3.append(r4)
            org.apache.http.util.CharArrayBuffer r4 = r7.f43681i
            java.lang.String r4 = r4.toString()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.mo2143a(r3)
        L6e:
            int r1 = r1 + 1
            goto L2
        L71:
            org.apache.http.ProtocolException r8 = new org.apache.http.ProtocolException
            java.lang.String r0 = "The server failed to respond with a valid HTTP response"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.conn.DefaultHttpResponseParser.mo778a(org.apache.http.io.SessionInputBuffer):org.apache.http.HttpResponse");
    }

    public DefaultHttpResponseParser(SessionInputBuffer sessionInputBuffer, LineParser lineParser, HttpResponseFactory httpResponseFactory, MessageConstraints messageConstraints) {
        super(sessionInputBuffer, lineParser, messageConstraints);
        this.f43679g = LogFactory.m2191c(DefaultHttpResponseParser.class);
        this.f43680h = httpResponseFactory == null ? DefaultHttpResponseFactory.f43064a : httpResponseFactory;
        this.f43681i = new CharArrayBuffer(128);
    }
}
