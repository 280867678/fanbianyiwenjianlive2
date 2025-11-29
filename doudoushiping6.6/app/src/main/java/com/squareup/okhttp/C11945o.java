package com.squareup.okhttp;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.squareup.okhttp.o */
/* loaded from: classes5.dex */
public final class C11945o {

    /* renamed from: a */
    private static final String f40638a = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";

    /* renamed from: b */
    private static final String f40639b = "\"([^\"]*)\"";

    /* renamed from: c */
    private static final Pattern f40640c = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: d */
    private static final Pattern f40641d = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: e */
    private final String f40642e;

    /* renamed from: f */
    private final String f40643f;

    /* renamed from: g */
    private final String f40644g;

    /* renamed from: h */
    private final String f40645h;

    private C11945o(String str, String str2, String str3, String str4) {
        this.f40642e = str;
        this.f40643f = str2;
        this.f40644g = str3;
        this.f40645h = str4;
    }

    /* renamed from: a */
    public static C11945o m32061a(String str) {
        Matcher matcher = f40640c.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String lowerCase = matcher.group(1).toLowerCase(Locale.US);
        String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
        Matcher matcher2 = f40641d.matcher(str);
        String str2 = null;
        for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            String group = matcher2.group(1);
            if (group != null && group.equalsIgnoreCase("charset")) {
                if (str2 == null) {
                    str2 = matcher2.group(2) != null ? matcher2.group(2) : matcher2.group(3);
                } else {
                    throw new IllegalArgumentException("Multiple charsets: " + str);
                }
            }
        }
        return new C11945o(str, lowerCase, lowerCase2, str2);
    }

    /* renamed from: a */
    public String m32062a() {
        return this.f40643f;
    }

    /* renamed from: b */
    public String m32059b() {
        return this.f40644g;
    }

    /* renamed from: c */
    public Charset m32058c() {
        String str = this.f40645h;
        if (str != null) {
            return Charset.forName(str);
        }
        return null;
    }

    /* renamed from: a */
    public Charset m32060a(Charset charset) {
        String str = this.f40645h;
        return str != null ? Charset.forName(str) : charset;
    }

    public String toString() {
        return this.f40642e;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C11945o) && ((C11945o) obj).f40642e.equals(this.f40642e);
    }

    public int hashCode() {
        return this.f40642e.hashCode();
    }
}
