package org.apache.http.entity;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.http.Consts;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.ParseException;
import org.apache.http.message.BasicHeaderValueFormatter;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.util.TextUtils;

/* loaded from: classes3.dex */
public final class ContentType implements Serializable {

    /* renamed from: a */
    public static final ContentType f42941a = m1740a("application/atom+xml", Consts.f42556c);

    /* renamed from: b */
    public static final ContentType f42942b = m1740a("application/x-www-form-urlencoded", Consts.f42556c);

    /* renamed from: c */
    public static final ContentType f42943c = m1740a("application/json", Consts.f42554a);

    /* renamed from: d */
    public static final ContentType f42944d = m1740a("application/octet-stream", (Charset) null);

    /* renamed from: e */
    public static final ContentType f42945e = m1740a("application/soap+xml", Consts.f42554a);

    /* renamed from: f */
    public static final ContentType f42946f = m1740a("application/svg+xml", Consts.f42556c);

    /* renamed from: g */
    public static final ContentType f42947g = m1740a("application/xhtml+xml", Consts.f42556c);

    /* renamed from: h */
    public static final ContentType f42948h = m1740a("application/xml", Consts.f42556c);

    /* renamed from: i */
    public static final ContentType f42949i = m1741a("image/bmp");

    /* renamed from: j */
    public static final ContentType f42950j = m1741a("image/gif");

    /* renamed from: k */
    public static final ContentType f42951k = m1741a("image/jpeg");

    /* renamed from: l */
    public static final ContentType f42952l = m1741a("image/png");

    /* renamed from: m */
    public static final ContentType f42953m = m1741a("image/svg+xml");

    /* renamed from: n */
    public static final ContentType f42954n = m1741a("image/tiff");

    /* renamed from: o */
    public static final ContentType f42955o = m1741a("image/webp");

    /* renamed from: p */
    public static final ContentType f42956p = m1740a("multipart/form-data", Consts.f42556c);

    /* renamed from: q */
    public static final ContentType f42957q = m1740a("text/html", Consts.f42556c);

    /* renamed from: r */
    public static final ContentType f42958r = m1740a("text/plain", Consts.f42556c);

    /* renamed from: s */
    public static final ContentType f42959s = m1740a("text/xml", Consts.f42556c);

    /* renamed from: t */
    public static final ContentType f42960t = m1740a("*/*", (Charset) null);

    /* renamed from: u */
    public static final Map<String, ContentType> f42961u;

    /* renamed from: v */
    public static final ContentType f42962v;

    /* renamed from: w */
    public static final ContentType f42963w;

    /* renamed from: x */
    public final String f42964x;

    /* renamed from: y */
    public final Charset f42965y;

    /* renamed from: z */
    public final NameValuePair[] f42966z;

    static {
        ContentType[] contentTypeArr = {f42941a, f42942b, f42943c, f42946f, f42947g, f42948h, f42949i, f42950j, f42951k, f42952l, f42953m, f42954n, f42955o, f42956p, f42957q, f42958r, f42959s};
        HashMap hashMap = new HashMap();
        for (ContentType contentType : contentTypeArr) {
            hashMap.put(contentType.m1731c(), contentType);
        }
        f42961u = Collections.unmodifiableMap(hashMap);
        f42962v = f42958r;
        f42963w = f42944d;
    }

    public ContentType(String str, Charset charset) {
        this.f42964x = str;
        this.f42965y = charset;
        this.f42966z = null;
    }

    /* renamed from: a */
    public static ContentType m1740a(String str, Charset charset) {
        Args.m470b(str, "MIME type");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Args.m473a(m1729d(lowerCase), "MIME type may not contain reserved characters");
        return new ContentType(lowerCase, charset);
    }

    /* renamed from: d */
    public static boolean m1729d(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '\"' || charAt == ',' || charAt == ';') {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public Charset m1734b() {
        return this.f42965y;
    }

    /* renamed from: c */
    public String m1731c() {
        return this.f42964x;
    }

    public String toString() {
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(64);
        charArrayBuffer.m450a(this.f42964x);
        if (this.f42966z != null) {
            charArrayBuffer.m450a("; ");
            BasicHeaderValueFormatter.f44079b.m713a(charArrayBuffer, this.f42966z, false);
        } else if (this.f42965y != null) {
            charArrayBuffer.m450a("; charset=");
            charArrayBuffer.m450a(this.f42965y.name());
        }
        return charArrayBuffer.toString();
    }

    /* renamed from: b */
    public static ContentType m1732b(HttpEntity httpEntity) throws ParseException, UnsupportedCharsetException {
        ContentType a = m1736a(httpEntity);
        return a != null ? a : f42962v;
    }

    /* renamed from: c */
    public String m1730c(String str) {
        Args.m469c(str, "Parameter name");
        NameValuePair[] nameValuePairArr = this.f42966z;
        if (nameValuePairArr == null) {
            return null;
        }
        for (NameValuePair nameValuePair : nameValuePairArr) {
            if (nameValuePair.getName().equalsIgnoreCase(str)) {
                return nameValuePair.getValue();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static ContentType m1741a(String str) {
        return m1740a(str, (Charset) null);
    }

    /* renamed from: b */
    public static ContentType m1733b(String str) {
        if (str == null) {
            return null;
        }
        return f42961u.get(str);
    }

    public ContentType(String str, Charset charset, NameValuePair[] nameValuePairArr) {
        this.f42964x = str;
        this.f42965y = charset;
        this.f42966z = nameValuePairArr;
    }

    /* renamed from: a */
    public static ContentType m1737a(HeaderElement headerElement, boolean z) {
        return m1738a(headerElement.getName(), headerElement.mo726a(), z);
    }

    /* renamed from: a */
    public static ContentType m1738a(String str, NameValuePair[] nameValuePairArr, boolean z) {
        Charset charset;
        int length = nameValuePairArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            NameValuePair nameValuePair = nameValuePairArr[i];
            if (nameValuePair.getName().equalsIgnoreCase("charset")) {
                String value = nameValuePair.getValue();
                if (!TextUtils.m426b(value)) {
                    try {
                        charset = Charset.forName(value);
                    } catch (UnsupportedCharsetException e) {
                        if (z) {
                            throw e;
                        }
                    }
                }
            } else {
                i++;
            }
        }
        charset = null;
        if (nameValuePairArr == null || nameValuePairArr.length <= 0) {
            nameValuePairArr = null;
        }
        return new ContentType(str, charset, nameValuePairArr);
    }

    /* renamed from: a */
    public static ContentType m1739a(String str, NameValuePair... nameValuePairArr) throws UnsupportedCharsetException {
        Args.m470b(str, "MIME type");
        Args.m473a(m1729d(str.toLowerCase(Locale.ROOT)), "MIME type may not contain reserved characters");
        return m1738a(str, nameValuePairArr, true);
    }

    /* renamed from: a */
    public static ContentType m1736a(HttpEntity httpEntity) throws ParseException, UnsupportedCharsetException {
        Header contentType;
        if (!(httpEntity == null || (contentType = httpEntity.getContentType()) == null)) {
            HeaderElement[] c = contentType.mo668c();
            if (c.length > 0) {
                return m1737a(c[0], true);
            }
        }
        return null;
    }

    /* renamed from: a */
    public ContentType m1735a(NameValuePair... nameValuePairArr) throws UnsupportedCharsetException {
        if (nameValuePairArr.length == 0) {
            return this;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        NameValuePair[] nameValuePairArr2 = this.f42966z;
        if (nameValuePairArr2 != null) {
            for (NameValuePair nameValuePair : nameValuePairArr2) {
                linkedHashMap.put(nameValuePair.getName(), nameValuePair.getValue());
            }
        }
        for (NameValuePair nameValuePair2 : nameValuePairArr) {
            linkedHashMap.put(nameValuePair2.getName(), nameValuePair2.getValue());
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size() + 1);
        if (this.f42965y != null && !linkedHashMap.containsKey("charset")) {
            arrayList.add(new BasicNameValuePair("charset", this.f42965y.name()));
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new BasicNameValuePair((String) entry.getKey(), (String) entry.getValue()));
        }
        return m1738a(m1731c(), (NameValuePair[]) arrayList.toArray(new NameValuePair[arrayList.size()]), true);
    }
}
