package org.nanohttpd.protocols.http.p591a;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: org.nanohttpd.protocols.http.a.a */
/* loaded from: classes.dex */
public class C21418a {

    /* renamed from: a */
    private static final String f66180a = "US-ASCII";

    /* renamed from: b */
    private static final String f66181b = "multipart/form-data";

    /* renamed from: c */
    private static final String f66182c = "[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)";

    /* renamed from: d */
    private static final Pattern f66183d = Pattern.compile(f66182c, 2);

    /* renamed from: e */
    private static final String f66184e = "[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?";

    /* renamed from: f */
    private static final Pattern f66185f = Pattern.compile(f66184e, 2);

    /* renamed from: g */
    private static final String f66186g = "[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?";

    /* renamed from: h */
    private static final Pattern f66187h = Pattern.compile(f66186g, 2);

    /* renamed from: i */
    private final String f66188i;

    /* renamed from: j */
    private final String f66189j;

    /* renamed from: k */
    private final String f66190k;

    /* renamed from: l */
    private final String f66191l;

    public C21418a(String str) {
        this.f66188i = str;
        if (str != null) {
            this.f66189j = m1612a(str, f66183d, "", 1);
            this.f66190k = m1612a(str, f66185f, null, 2);
        } else {
            this.f66189j = "";
            this.f66190k = "UTF-8";
        }
        if ("multipart/form-data".equalsIgnoreCase(this.f66189j)) {
            this.f66191l = m1612a(str, f66187h, null, 2);
        } else {
            this.f66191l = null;
        }
    }

    /* renamed from: a */
    private String m1612a(String str, Pattern pattern, String str2, int i) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? matcher.group(i) : str2;
    }

    /* renamed from: a */
    public String m1613a() {
        return this.f66188i;
    }

    /* renamed from: b */
    public String m1611b() {
        return this.f66189j;
    }

    /* renamed from: c */
    public String m1610c() {
        String str = this.f66190k;
        return str == null ? "US-ASCII" : str;
    }

    /* renamed from: d */
    public String m1609d() {
        return this.f66191l;
    }

    /* renamed from: e */
    public boolean m1608e() {
        return "multipart/form-data".equalsIgnoreCase(this.f66189j);
    }

    /* renamed from: f */
    public C21418a m1607f() {
        if (this.f66190k != null) {
            return this;
        }
        return new C21418a(this.f66188i + "; charset=UTF-8");
    }
}
