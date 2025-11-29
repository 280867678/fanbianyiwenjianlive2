package org.apache.http.util;

import java.lang.reflect.Method;

@Deprecated
/* loaded from: classes3.dex */
public final class ExceptionUtils {

    /* renamed from: a */
    public static final Method f44220a = m434a();

    /* renamed from: a */
    public static Method m434a() {
        try {
            return Throwable.class.getMethod("initCause", Throwable.class);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
