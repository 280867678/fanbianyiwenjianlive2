package org.apache.http.message;

import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.StatusLine;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class BasicLineFormatter implements LineFormatter {
    @Deprecated

    /* renamed from: a */
    public static final BasicLineFormatter f44096a = new BasicLineFormatter();

    /* renamed from: b */
    public static final BasicLineFormatter f44097b = new BasicLineFormatter();

    /* renamed from: a */
    public CharArrayBuffer m694a(CharArrayBuffer charArrayBuffer) {
        if (charArrayBuffer == null) {
            return new CharArrayBuffer(64);
        }
        charArrayBuffer.clear();
        return charArrayBuffer;
    }

    /* renamed from: b */
    public void m691b(CharArrayBuffer charArrayBuffer, RequestLine requestLine) {
        String method = requestLine.getMethod();
        String uri = requestLine.getUri();
        charArrayBuffer.m453a(method.length() + 1 + uri.length() + 1 + m695a(requestLine.mo681c()));
        charArrayBuffer.m450a(method);
        charArrayBuffer.append(' ');
        charArrayBuffer.m450a(uri);
        charArrayBuffer.append(' ');
        m693a(charArrayBuffer, requestLine.mo681c());
    }

    /* renamed from: a */
    public CharArrayBuffer m693a(CharArrayBuffer charArrayBuffer, ProtocolVersion protocolVersion) {
        Args.m475a(protocolVersion, "Protocol version");
        int a = m695a(protocolVersion);
        if (charArrayBuffer == null) {
            charArrayBuffer = new CharArrayBuffer(a);
        } else {
            charArrayBuffer.m453a(a);
        }
        charArrayBuffer.m450a(protocolVersion.m2102e());
        charArrayBuffer.append('/');
        charArrayBuffer.m450a(Integer.toString(protocolVersion.m2105c()));
        charArrayBuffer.append('.');
        charArrayBuffer.m450a(Integer.toString(protocolVersion.m2103d()));
        return charArrayBuffer;
    }

    /* renamed from: b */
    public void m690b(CharArrayBuffer charArrayBuffer, StatusLine statusLine) {
        int a = m695a(statusLine.mo680c()) + 1 + 3 + 1;
        String e = statusLine.mo678e();
        if (e != null) {
            a += e.length();
        }
        charArrayBuffer.m453a(a);
        m693a(charArrayBuffer, statusLine.mo680c());
        charArrayBuffer.append(' ');
        charArrayBuffer.m450a(Integer.toString(statusLine.mo679d()));
        charArrayBuffer.append(' ');
        if (e != null) {
            charArrayBuffer.m450a(e);
        }
    }

    /* renamed from: a */
    public int m695a(ProtocolVersion protocolVersion) {
        return protocolVersion.m2102e().length() + 4;
    }

    @Override // org.apache.http.message.LineFormatter
    /* renamed from: a */
    public CharArrayBuffer mo651a(CharArrayBuffer charArrayBuffer, RequestLine requestLine) {
        Args.m475a(requestLine, "Request line");
        CharArrayBuffer a = m694a(charArrayBuffer);
        m691b(a, requestLine);
        return a;
    }

    @Override // org.apache.http.message.LineFormatter
    /* renamed from: a */
    public CharArrayBuffer mo650a(CharArrayBuffer charArrayBuffer, StatusLine statusLine) {
        Args.m475a(statusLine, "Status line");
        CharArrayBuffer a = m694a(charArrayBuffer);
        m690b(a, statusLine);
        return a;
    }

    @Override // org.apache.http.message.LineFormatter
    /* renamed from: a */
    public CharArrayBuffer mo652a(CharArrayBuffer charArrayBuffer, Header header) {
        Args.m475a(header, "Header");
        if (header instanceof FormattedHeader) {
            return ((FormattedHeader) header).mo666m();
        }
        CharArrayBuffer a = m694a(charArrayBuffer);
        m692b(a, header);
        return a;
    }

    /* renamed from: b */
    public void m692b(CharArrayBuffer charArrayBuffer, Header header) {
        String name = header.getName();
        String value = header.getValue();
        int length = name.length() + 2;
        if (value != null) {
            length += value.length();
        }
        charArrayBuffer.m453a(length);
        charArrayBuffer.m450a(name);
        charArrayBuffer.m450a(": ");
        if (value != null) {
            charArrayBuffer.m453a(charArrayBuffer.length() + value.length());
            for (int i = 0; i < value.length(); i++) {
                char charAt = value.charAt(i);
                if (charAt == '\r' || charAt == '\n' || charAt == '\f' || charAt == 11) {
                    charAt = ' ';
                }
                charArrayBuffer.append(charAt);
            }
        }
    }
}
