package org.apache.http.client.utils;

import java.lang.reflect.Method;

@Deprecated
/* loaded from: classes3.dex */
public class JdkIdn implements Idn {

    /* renamed from: a */
    public final Method f42749a;

    public JdkIdn() throws ClassNotFoundException {
        try {
            this.f42749a = Class.forName("java.net.IDN").getMethod("toUnicode", String.class);
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException(e.getMessage(), e);
        } catch (SecurityException e2) {
            throw new IllegalStateException(e2.getMessage(), e2);
        }
    }
}
