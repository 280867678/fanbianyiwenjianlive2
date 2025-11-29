package org.apache.http.impl.entity;

import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.ParseException;
import org.apache.http.ProtocolException;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class LaxContentLengthStrategy implements ContentLengthStrategy {

    /* renamed from: a */
    public static final LaxContentLengthStrategy f43904a = new LaxContentLengthStrategy();

    /* renamed from: b */
    public final int f43905b;

    public LaxContentLengthStrategy(int i) {
        this.f43905b = i;
    }

    @Override // org.apache.http.entity.ContentLengthStrategy
    /* renamed from: a */
    public long mo835a(HttpMessage httpMessage) throws HttpException {
        long j;
        Args.m475a(httpMessage, "HTTP message");
        Header e = httpMessage.mo727e("Transfer-Encoding");
        if (e != null) {
            try {
                HeaderElement[] c = e.mo668c();
                int length = c.length;
                return (!"identity".equalsIgnoreCase(e.getValue()) && length > 0 && "chunked".equalsIgnoreCase(c[length + (-1)].getName())) ? -2L : -1L;
            } catch (ParseException e2) {
                throw new ProtocolException("Invalid Transfer-Encoding header value: " + e, e2);
            }
        } else if (httpMessage.mo727e("Content-Length") == null) {
            return this.f43905b;
        } else {
            Header[] a = httpMessage.mo740a("Content-Length");
            int length2 = a.length - 1;
            while (true) {
                if (length2 < 0) {
                    j = -1;
                    break;
                }
                try {
                    j = Long.parseLong(a[length2].getValue());
                    break;
                } catch (NumberFormatException unused) {
                    length2--;
                }
            }
            if (j >= 0) {
                return j;
            }
            return -1L;
        }
    }

    public LaxContentLengthStrategy() {
        this(-1);
    }
}
