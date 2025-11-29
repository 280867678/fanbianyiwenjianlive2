package org.apache.http.client.cache;

import java.io.Serializable;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.StatusLine;
import org.apache.http.client.utils.DateUtils;
import org.apache.http.message.HeaderGroup;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class HttpCacheEntry implements Serializable {

    /* renamed from: a */
    public final Date f42621a;

    /* renamed from: b */
    public final Date f42622b;

    /* renamed from: c */
    public final StatusLine f42623c;

    /* renamed from: d */
    public final HeaderGroup f42624d;

    /* renamed from: e */
    public final Resource f42625e;

    /* renamed from: f */
    public final Map<String, String> f42626f;

    /* renamed from: g */
    public final Date f42627g;

    public HttpCacheEntry(Date date, Date date2, StatusLine statusLine, Header[] headerArr, Resource resource, Map<String, String> map, String str) {
        Args.m475a(date, "Request date");
        Args.m475a(date2, "Response date");
        Args.m475a(statusLine, "Status line");
        Args.m475a(headerArr, "Response headers");
        this.f42621a = date;
        this.f42622b = date2;
        this.f42623c = statusLine;
        this.f42624d = new HeaderGroup();
        this.f42624d.m663a(headerArr);
        this.f42625e = resource;
        this.f42626f = map != null ? new HashMap(map) : null;
        this.f42627g = m2063n();
    }

    /* renamed from: a */
    public Header m2076a(String str) {
        if ("Hc-Request-Method".equalsIgnoreCase(str)) {
            return null;
        }
        return this.f42624d.m662b(str);
    }

    /* renamed from: b */
    public Header[] m2075b() {
        HeaderGroup headerGroup = new HeaderGroup();
        HeaderIterator e = this.f42624d.m655e();
        while (e.hasNext()) {
            Header header = (Header) e.next();
            if (!"Hc-Request-Method".equals(header.getName())) {
                headerGroup.m664a(header);
            }
        }
        return headerGroup.m657d();
    }

    /* renamed from: c */
    public Date m2073c() {
        return this.f42627g;
    }

    /* renamed from: d */
    public String m2072d() {
        return this.f42623c.mo678e();
    }

    /* renamed from: e */
    public Date m2071e() {
        return this.f42621a;
    }

    /* renamed from: f */
    public String m2070f() {
        Header b = this.f42624d.m662b("Hc-Request-Method");
        return b != null ? b.getValue() : "GET";
    }

    /* renamed from: g */
    public Resource m2069g() {
        return this.f42625e;
    }

    /* renamed from: h */
    public Date m2068h() {
        return this.f42622b;
    }

    /* renamed from: i */
    public int m2067i() {
        return this.f42623c.mo679d();
    }

    /* renamed from: j */
    public StatusLine m2066j() {
        return this.f42623c;
    }

    /* renamed from: l */
    public Map<String, String> m2065l() {
        return Collections.unmodifiableMap(this.f42626f);
    }

    /* renamed from: m */
    public boolean m2064m() {
        return m2076a("Vary") != null;
    }

    /* renamed from: n */
    public final Date m2063n() {
        Header a = m2076a("Date");
        if (a == null) {
            return null;
        }
        return DateUtils.m1955a(a.getValue());
    }

    public String toString() {
        return "[request date=" + this.f42621a + "; response date=" + this.f42622b + "; statusLine=" + this.f42623c + "]";
    }

    /* renamed from: b */
    public Header[] m2074b(String str) {
        if ("Hc-Request-Method".equalsIgnoreCase(str)) {
            return new Header[0];
        }
        return this.f42624d.m659c(str);
    }

    public HttpCacheEntry(Date date, Date date2, StatusLine statusLine, Header[] headerArr, Resource resource, String str) {
        this(date, date2, statusLine, headerArr, resource, new HashMap(), str);
    }
}
