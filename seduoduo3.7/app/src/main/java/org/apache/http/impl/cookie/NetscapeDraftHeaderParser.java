package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.BitSet;
import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.ParseException;
import org.apache.http.message.BasicHeaderElement;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.message.ParserCursor;
import org.apache.http.message.TokenParser;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class NetscapeDraftHeaderParser {

    /* renamed from: a */
    public static final NetscapeDraftHeaderParser f43861a = new NetscapeDraftHeaderParser();

    /* renamed from: b */
    public static final BitSet f43862b = TokenParser.m636a(61, 59);

    /* renamed from: c */
    public static final BitSet f43863c = TokenParser.m636a(59);

    /* renamed from: d */
    public final TokenParser f43864d = TokenParser.f44125a;

    /* renamed from: a */
    public HeaderElement m869a(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) throws ParseException {
        Args.m475a(charArrayBuffer, "Char array buffer");
        Args.m475a(parserCursor, "Parser cursor");
        NameValuePair b = m868b(charArrayBuffer, parserCursor);
        ArrayList arrayList = new ArrayList();
        while (!parserCursor.m645a()) {
            arrayList.add(m868b(charArrayBuffer, parserCursor));
        }
        return new BasicHeaderElement(b.getName(), b.getValue(), (NameValuePair[]) arrayList.toArray(new NameValuePair[arrayList.size()]));
    }

    /* renamed from: b */
    public final NameValuePair m868b(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) {
        String a = this.f43864d.m638a(charArrayBuffer, parserCursor, f43862b);
        if (parserCursor.m645a()) {
            return new BasicNameValuePair(a, null);
        }
        char charAt = charArrayBuffer.charAt(parserCursor.m643b());
        parserCursor.m644a(parserCursor.m643b() + 1);
        if (charAt != '=') {
            return new BasicNameValuePair(a, null);
        }
        String a2 = this.f43864d.m638a(charArrayBuffer, parserCursor, f43863c);
        if (!parserCursor.m645a()) {
            parserCursor.m644a(parserCursor.m643b() + 1);
        }
        return new BasicNameValuePair(a, a2);
    }
}
