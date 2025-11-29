package org.apache.http.message;

import java.io.Serializable;
import org.apache.http.FormattedHeader;
import org.apache.http.HeaderElement;
import org.apache.http.ParseException;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class BufferedHeader implements FormattedHeader, Cloneable, Serializable {

    /* renamed from: a */
    public final String f44117a;

    /* renamed from: b */
    public final CharArrayBuffer f44118b;

    /* renamed from: c */
    public final int f44119c;

    public BufferedHeader(CharArrayBuffer charArrayBuffer) throws ParseException {
        Args.m475a(charArrayBuffer, "Char array buffer");
        int c = charArrayBuffer.m441c(58);
        if (c != -1) {
            String b = charArrayBuffer.m443b(0, c);
            if (!b.isEmpty()) {
                this.f44118b = charArrayBuffer;
                this.f44117a = b;
                this.f44119c = c + 1;
                return;
            }
            throw new ParseException("Invalid header: " + charArrayBuffer.toString());
        }
        throw new ParseException("Invalid header: " + charArrayBuffer.toString());
    }

    @Override // org.apache.http.Header
    /* renamed from: c */
    public HeaderElement[] mo668c() throws ParseException {
        ParserCursor parserCursor = new ParserCursor(0, this.f44118b.length());
        parserCursor.m644a(this.f44119c);
        return BasicHeaderValueParser.f44081b.mo653b(this.f44118b, parserCursor);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.FormattedHeader
    /* renamed from: d */
    public int mo667d() {
        return this.f44119c;
    }

    @Override // org.apache.http.NameValuePair
    public String getName() {
        return this.f44117a;
    }

    @Override // org.apache.http.NameValuePair
    public String getValue() {
        CharArrayBuffer charArrayBuffer = this.f44118b;
        return charArrayBuffer.m443b(this.f44119c, charArrayBuffer.length());
    }

    @Override // org.apache.http.FormattedHeader
    /* renamed from: m */
    public CharArrayBuffer mo666m() {
        return this.f44118b;
    }

    public String toString() {
        return this.f44118b.toString();
    }
}
