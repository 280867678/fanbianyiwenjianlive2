package org.apache.http.message;

import java.io.Serializable;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.ParseException;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class BasicHeader implements Header, Cloneable, Serializable {

    /* renamed from: a */
    public static final HeaderElement[] f44064a = new HeaderElement[0];

    /* renamed from: b */
    public final String f44065b;

    /* renamed from: c */
    public final String f44066c;

    public BasicHeader(String str, String str2) {
        Args.m475a(str, "Name");
        this.f44065b = str;
        this.f44066c = str2;
    }

    @Override // org.apache.http.Header
    /* renamed from: c */
    public HeaderElement[] mo668c() throws ParseException {
        if (getValue() != null) {
            return BasicHeaderValueParser.m708a(getValue(), (HeaderValueParser) null);
        }
        return f44064a;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.NameValuePair
    public String getName() {
        return this.f44065b;
    }

    @Override // org.apache.http.NameValuePair
    public String getValue() {
        return this.f44066c;
    }

    public String toString() {
        return BasicLineFormatter.f44097b.mo652a((CharArrayBuffer) null, this).toString();
    }
}
