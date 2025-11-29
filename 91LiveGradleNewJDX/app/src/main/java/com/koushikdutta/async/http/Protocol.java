package com.koushikdutta.async.http;

import java.util.Hashtable;
import java.util.Locale;

/* loaded from: classes3.dex */
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1") { // from class: com.koushikdutta.async.http.Protocol.1
    },
    HTTP_2("h2-13") { // from class: com.koushikdutta.async.http.Protocol.2
    };
    
    public static final Hashtable<String, Protocol> e = new Hashtable<>();
    public final String g;

    static {
        e.put(HTTP_1_0.toString(), HTTP_1_0);
        e.put(HTTP_1_1.toString(), HTTP_1_1);
        e.put(SPDY_3.toString(), SPDY_3);
        e.put(HTTP_2.toString(), HTTP_2);
    }

    Protocol(String str) {
        this.g = str;
    }

    public static Protocol a(String str) {
        if (str == null) {
            return null;
        }
        return e.get(str.toLowerCase(Locale.US));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.g;
    }
}
