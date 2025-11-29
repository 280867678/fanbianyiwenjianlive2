package com.koushikdutta.async.http;

import java.util.Hashtable;
import java.util.Locale;

public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1") {
    },
    HTTP_2("h2-13") {
    };
    

    /* renamed from: e */
    public static final Hashtable<String, Protocol> f1580e = new Hashtable<>();

    /* renamed from: g */
    public final String f1582g;

    static {
        f1580e.put(HTTP_1_0.toString(), HTTP_1_0);
        f1580e.put(HTTP_1_1.toString(), HTTP_1_1);
        f1580e.put(SPDY_3.toString(), SPDY_3);
        f1580e.put(HTTP_2.toString(), HTTP_2);
    }

    /* access modifiers changed from: public */
    Protocol(String str) {
        this.f1582g = str;
    }

    /* renamed from: a */
    public static Protocol m1979a(String str) {
        if (str == null) {
            return null;
        }
        return f1580e.get(str.toLowerCase(Locale.US));
    }

    public String toString() {
        return this.f1582g;
    }
}
