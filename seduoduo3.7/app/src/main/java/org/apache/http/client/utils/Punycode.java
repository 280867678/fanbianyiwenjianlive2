package org.apache.http.client.utils;

@Deprecated
/* loaded from: classes3.dex */
public class Punycode {

    /* renamed from: a */
    public static final Idn f42750a;

    static {
        Idn idn;
        try {
            idn = new JdkIdn();
        } catch (Exception unused) {
            idn = new Rfc3492Idn();
        }
        f42750a = idn;
    }
}
