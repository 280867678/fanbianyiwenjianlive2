package org.apache.http.impl.entity;

import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class StrictContentLengthStrategy implements ContentLengthStrategy {

    /* renamed from: a */
    public static final StrictContentLengthStrategy f43906a = new StrictContentLengthStrategy();

    /* renamed from: b */
    public final int f43907b;

    public StrictContentLengthStrategy(int i) {
        this.f43907b = i;
    }

    @Override // org.apache.http.entity.ContentLengthStrategy
    /* renamed from: a */
    public long mo835a(HttpMessage httpMessage) throws HttpException {
        Args.m475a(httpMessage, "HTTP message");
        Header e = httpMessage.mo727e("Transfer-Encoding");
        if (e != null) {
            String value = e.getValue();
            if ("chunked".equalsIgnoreCase(value)) {
                if (!httpMessage.mo697c().m2104c(HttpVersion.f42565e)) {
                    return -2L;
                }
                throw new ProtocolException("Chunked transfer encoding not allowed for " + httpMessage.mo697c());
            } else if ("identity".equalsIgnoreCase(value)) {
                return -1L;
            } else {
                throw new ProtocolException("Unsupported transfer encoding: " + value);
            }
        } else {
            Header e2 = httpMessage.mo727e("Content-Length");
            if (e2 == null) {
                return this.f43907b;
            }
            String value2 = e2.getValue();
            try {
                long parseLong = Long.parseLong(value2);
                if (parseLong >= 0) {
                    return parseLong;
                }
                throw new ProtocolException("Negative content length: " + value2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Invalid content length: " + value2);
            }
        }
    }

    public StrictContentLengthStrategy() {
        this(-1);
    }
}
