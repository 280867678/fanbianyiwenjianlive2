package com.fasterxml.jackson.core;

import org.slf4j.Marker;

/* renamed from: com.fasterxml.jackson.core.a */
/* loaded from: classes3.dex */
public final class C4767a {

    /* renamed from: a */
    static final String f13936a = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";

    /* renamed from: b */
    public static final Base64Variant f13937b = new Base64Variant("MIME", f13936a, true, '=', 76);

    /* renamed from: c */
    public static final Base64Variant f13938c = new Base64Variant(f13937b, "MIME-NO-LINEFEEDS", Integer.MAX_VALUE);

    /* renamed from: d */
    public static final Base64Variant f13939d = new Base64Variant(f13937b, "PEM", true, '=', 64);

    /* renamed from: e */
    public static final Base64Variant f13940e;

    static {
        StringBuilder sb = new StringBuilder(f13936a);
        sb.setCharAt(sb.indexOf(Marker.ANY_NON_NULL_MARKER), '-');
        sb.setCharAt(sb.indexOf("/"), '_');
        f13940e = new Base64Variant("MODIFIED-FOR-URL", sb.toString(), false, (char) 0, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static Base64Variant m54792a() {
        return f13938c;
    }

    /* renamed from: a */
    public static Base64Variant m54791a(String str) throws IllegalArgumentException {
        String str2;
        if (f13937b._name.equals(str)) {
            return f13937b;
        }
        if (f13938c._name.equals(str)) {
            return f13938c;
        }
        if (f13939d._name.equals(str)) {
            return f13939d;
        }
        if (f13940e._name.equals(str)) {
            return f13940e;
        }
        if (str == null) {
            str2 = "<null>";
        } else {
            str2 = "'" + str + "'";
        }
        throw new IllegalArgumentException("No Base64Variant with name " + str2);
    }
}
