package org.apache.http.message;

import org.apache.http.Header;
import org.apache.http.HttpVersion;
import org.apache.http.ParseException;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.StatusLine;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class BasicLineParser implements LineParser {
    @Deprecated

    /* renamed from: a */
    public static final BasicLineParser f44098a = new BasicLineParser();

    /* renamed from: b */
    public static final BasicLineParser f44099b = new BasicLineParser();

    /* renamed from: c */
    public final ProtocolVersion f44100c;

    public BasicLineParser(ProtocolVersion protocolVersion) {
        this.f44100c = protocolVersion == null ? HttpVersion.f42566f : protocolVersion;
    }

    /* renamed from: a */
    public ProtocolVersion m689a(int i, int i2) {
        return this.f44100c.mo2108a(i, i2);
    }

    @Override // org.apache.http.message.LineParser
    /* renamed from: b */
    public StatusLine mo647b(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) throws ParseException {
        Args.m475a(charArrayBuffer, "Char array buffer");
        Args.m475a(parserCursor, "Parser cursor");
        int b = parserCursor.m643b();
        int c = parserCursor.m642c();
        try {
            ProtocolVersion d = m686d(charArrayBuffer, parserCursor);
            m685e(charArrayBuffer, parserCursor);
            int b2 = parserCursor.m643b();
            int a = charArrayBuffer.m451a(32, b2, c);
            if (a < 0) {
                a = c;
            }
            String b3 = charArrayBuffer.m443b(b2, a);
            for (int i = 0; i < b3.length(); i++) {
                if (!Character.isDigit(b3.charAt(i))) {
                    throw new ParseException("Status line contains invalid status code: " + charArrayBuffer.m452a(b, c));
                }
            }
            try {
                return m687a(d, Integer.parseInt(b3), a < c ? charArrayBuffer.m443b(a, c) : "");
            } catch (NumberFormatException unused) {
                throw new ParseException("Status line contains invalid status code: " + charArrayBuffer.m452a(b, c));
            }
        } catch (IndexOutOfBoundsException unused2) {
            throw new ParseException("Invalid status line: " + charArrayBuffer.m452a(b, c));
        }
    }

    @Override // org.apache.http.message.LineParser
    /* renamed from: c */
    public RequestLine mo646c(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) throws ParseException {
        Args.m475a(charArrayBuffer, "Char array buffer");
        Args.m475a(parserCursor, "Parser cursor");
        int b = parserCursor.m643b();
        int c = parserCursor.m642c();
        try {
            m685e(charArrayBuffer, parserCursor);
            int b2 = parserCursor.m643b();
            int a = charArrayBuffer.m451a(32, b2, c);
            if (a >= 0) {
                String b3 = charArrayBuffer.m443b(b2, a);
                parserCursor.m644a(a);
                m685e(charArrayBuffer, parserCursor);
                int b4 = parserCursor.m643b();
                int a2 = charArrayBuffer.m451a(32, b4, c);
                if (a2 >= 0) {
                    String b5 = charArrayBuffer.m443b(b4, a2);
                    parserCursor.m644a(a2);
                    ProtocolVersion d = m686d(charArrayBuffer, parserCursor);
                    m685e(charArrayBuffer, parserCursor);
                    if (parserCursor.m645a()) {
                        return m688a(b3, b5, d);
                    }
                    throw new ParseException("Invalid request line: " + charArrayBuffer.m452a(b, c));
                }
                throw new ParseException("Invalid request line: " + charArrayBuffer.m452a(b, c));
            }
            throw new ParseException("Invalid request line: " + charArrayBuffer.m452a(b, c));
        } catch (IndexOutOfBoundsException unused) {
            throw new ParseException("Invalid request line: " + charArrayBuffer.m452a(b, c));
        }
    }

    /* renamed from: d */
    public ProtocolVersion m686d(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) throws ParseException {
        Args.m475a(charArrayBuffer, "Char array buffer");
        Args.m475a(parserCursor, "Parser cursor");
        String e = this.f44100c.m2102e();
        int length = e.length();
        int b = parserCursor.m643b();
        int c = parserCursor.m642c();
        m685e(charArrayBuffer, parserCursor);
        int b2 = parserCursor.m643b();
        int i = b2 + length;
        if (i + 4 <= c) {
            boolean z = true;
            for (int i2 = 0; z && i2 < length; i2++) {
                z = charArrayBuffer.charAt(b2 + i2) == e.charAt(i2);
            }
            if (z) {
                z = charArrayBuffer.charAt(i) == '/';
            }
            if (z) {
                int i3 = b2 + length + 1;
                int a = charArrayBuffer.m451a(46, i3, c);
                if (a != -1) {
                    try {
                        int parseInt = Integer.parseInt(charArrayBuffer.m443b(i3, a));
                        int i4 = a + 1;
                        int a2 = charArrayBuffer.m451a(32, i4, c);
                        if (a2 == -1) {
                            a2 = c;
                        }
                        try {
                            int parseInt2 = Integer.parseInt(charArrayBuffer.m443b(i4, a2));
                            parserCursor.m644a(a2);
                            return m689a(parseInt, parseInt2);
                        } catch (NumberFormatException unused) {
                            throw new ParseException("Invalid protocol minor version number: " + charArrayBuffer.m452a(b, c));
                        }
                    } catch (NumberFormatException unused2) {
                        throw new ParseException("Invalid protocol major version number: " + charArrayBuffer.m452a(b, c));
                    }
                } else {
                    throw new ParseException("Invalid protocol version number: " + charArrayBuffer.m452a(b, c));
                }
            } else {
                throw new ParseException("Not a valid protocol version: " + charArrayBuffer.m452a(b, c));
            }
        } else {
            throw new ParseException("Not a valid protocol version: " + charArrayBuffer.m452a(b, c));
        }
    }

    /* renamed from: e */
    public void m685e(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) {
        int b = parserCursor.m643b();
        int c = parserCursor.m642c();
        while (b < c && HTTP.m523a(charArrayBuffer.charAt(b))) {
            b++;
        }
        parserCursor.m644a(b);
    }

    @Override // org.apache.http.message.LineParser
    /* renamed from: a */
    public boolean mo648a(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) {
        Args.m475a(charArrayBuffer, "Char array buffer");
        Args.m475a(parserCursor, "Parser cursor");
        int b = parserCursor.m643b();
        String e = this.f44100c.m2102e();
        int length = e.length();
        if (charArrayBuffer.length() < length + 4) {
            return false;
        }
        if (b < 0) {
            b = (charArrayBuffer.length() - 4) - length;
        } else if (b == 0) {
            while (b < charArrayBuffer.length() && HTTP.m523a(charArrayBuffer.charAt(b))) {
                b++;
            }
        }
        int i = b + length;
        if (i + 4 > charArrayBuffer.length()) {
            return false;
        }
        boolean z = true;
        for (int i2 = 0; z && i2 < length; i2++) {
            z = charArrayBuffer.charAt(b + i2) == e.charAt(i2);
        }
        return z ? charArrayBuffer.charAt(i) == '/' : z;
    }

    public BasicLineParser() {
        this(null);
    }

    /* renamed from: a */
    public RequestLine m688a(String str, String str2, ProtocolVersion protocolVersion) {
        return new BasicRequestLine(str, str2, protocolVersion);
    }

    /* renamed from: a */
    public StatusLine m687a(ProtocolVersion protocolVersion, int i, String str) {
        return new BasicStatusLine(protocolVersion, i, str);
    }

    @Override // org.apache.http.message.LineParser
    /* renamed from: a */
    public Header mo649a(CharArrayBuffer charArrayBuffer) throws ParseException {
        return new BufferedHeader(charArrayBuffer);
    }
}
