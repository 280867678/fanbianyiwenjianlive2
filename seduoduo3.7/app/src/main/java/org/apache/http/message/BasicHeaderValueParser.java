package org.apache.http.message;

import java.util.ArrayList;
import java.util.BitSet;
import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.ParseException;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class BasicHeaderValueParser implements HeaderValueParser {
    @Deprecated

    /* renamed from: a */
    public static final BasicHeaderValueParser f44080a = new BasicHeaderValueParser();

    /* renamed from: b */
    public static final BasicHeaderValueParser f44081b = new BasicHeaderValueParser();

    /* renamed from: c */
    public static final BitSet f44082c = TokenParser.m636a(61, 59, 44);

    /* renamed from: d */
    public static final BitSet f44083d = TokenParser.m636a(59, 44);

    /* renamed from: e */
    public final TokenParser f44084e = TokenParser.f44125a;

    /* renamed from: a */
    public static HeaderElement[] m708a(String str, HeaderValueParser headerValueParser) throws ParseException {
        Args.m475a(str, "Value");
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.m450a(str);
        ParserCursor parserCursor = new ParserCursor(0, str.length());
        if (headerValueParser == null) {
            headerValueParser = f44081b;
        }
        return headerValueParser.mo653b(charArrayBuffer, parserCursor);
    }

    @Override // org.apache.http.message.HeaderValueParser
    /* renamed from: b */
    public HeaderElement[] mo653b(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) {
        Args.m475a(charArrayBuffer, "Char array buffer");
        Args.m475a(parserCursor, "Parser cursor");
        ArrayList arrayList = new ArrayList();
        while (!parserCursor.m645a()) {
            HeaderElement a = mo654a(charArrayBuffer, parserCursor);
            if (!a.getName().isEmpty() || a.getValue() != null) {
                arrayList.add(a);
            }
        }
        return (HeaderElement[]) arrayList.toArray(new HeaderElement[arrayList.size()]);
    }

    /* renamed from: c */
    public NameValuePair m707c(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) {
        Args.m475a(charArrayBuffer, "Char array buffer");
        Args.m475a(parserCursor, "Parser cursor");
        String a = this.f44084e.m638a(charArrayBuffer, parserCursor, f44082c);
        if (parserCursor.m645a()) {
            return new BasicNameValuePair(a, null);
        }
        char charAt = charArrayBuffer.charAt(parserCursor.m643b());
        parserCursor.m644a(parserCursor.m643b() + 1);
        if (charAt != '=') {
            return m710a(a, (String) null);
        }
        String b = this.f44084e.m635b(charArrayBuffer, parserCursor, f44083d);
        if (!parserCursor.m645a()) {
            parserCursor.m644a(parserCursor.m643b() + 1);
        }
        return m710a(a, b);
    }

    /* renamed from: d */
    public NameValuePair[] m706d(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) {
        Args.m475a(charArrayBuffer, "Char array buffer");
        Args.m475a(parserCursor, "Parser cursor");
        this.f44084e.m640a(charArrayBuffer, parserCursor);
        ArrayList arrayList = new ArrayList();
        while (!parserCursor.m645a()) {
            arrayList.add(m707c(charArrayBuffer, parserCursor));
            if (charArrayBuffer.charAt(parserCursor.m643b() - 1) == ',') {
                break;
            }
        }
        return (NameValuePair[]) arrayList.toArray(new NameValuePair[arrayList.size()]);
    }

    @Override // org.apache.http.message.HeaderValueParser
    /* renamed from: a */
    public HeaderElement mo654a(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) {
        Args.m475a(charArrayBuffer, "Char array buffer");
        Args.m475a(parserCursor, "Parser cursor");
        NameValuePair c = m707c(charArrayBuffer, parserCursor);
        return m709a(c.getName(), c.getValue(), (parserCursor.m645a() || charArrayBuffer.charAt(parserCursor.m643b() + (-1)) == ',') ? null : m706d(charArrayBuffer, parserCursor));
    }

    /* renamed from: a */
    public HeaderElement m709a(String str, String str2, NameValuePair[] nameValuePairArr) {
        return new BasicHeaderElement(str, str2, nameValuePairArr);
    }

    /* renamed from: a */
    public NameValuePair m710a(String str, String str2) {
        return new BasicNameValuePair(str, str2);
    }
}
