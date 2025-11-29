package i.c;

import i.c.i.i;
import i.c.i.m;
import i.c.j.d;
import i.c.k.c;
import java.io.Closeable;
import java.util.Map;

/* compiled from: MDC.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    static final String f12718a = "http://www.slf4j.org/codes.html#null_MDCA";

    /* renamed from: b  reason: collision with root package name */
    static final String f12719b = "http://www.slf4j.org/codes.html#no_static_mdc_binder";

    /* renamed from: c  reason: collision with root package name */
    static c f12720c;

    /* compiled from: MDC.java */
    /* loaded from: classes.dex */
    public static class b implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        private final String f12721a;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            e.b(this.f12721a);
        }

        private b(String str) {
            this.f12721a = str;
        }
    }

    static {
        try {
            f12720c = a();
        } catch (Exception e2) {
            m.a("MDC binding unsuccessful.", e2);
        } catch (NoClassDefFoundError e3) {
            f12720c = new i();
            String message = e3.getMessage();
            if (message == null || !message.contains("StaticMDCBinder")) {
                throw e3;
            }
            m.a("Failed to load class \"org.slf4j.impl.StaticMDCBinder\".");
            m.a("Defaulting to no-operation MDCAdapter implementation.");
            m.a("See http://www.slf4j.org/codes.html#no_static_mdc_binder for further details.");
        }
    }

    private e() {
    }

    private static c a() throws NoClassDefFoundError {
        try {
            return d.c().a();
        } catch (NoSuchMethodError unused) {
            return d.SINGLETON.a();
        }
    }

    public static b b(String str, String str2) throws IllegalArgumentException {
        a(str, str2);
        return new b(str);
    }

    public static Map<String, String> c() {
        c cVar = f12720c;
        if (cVar != null) {
            return cVar.a();
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    public static c d() {
        return f12720c;
    }

    public static void a(String str, String str2) throws IllegalArgumentException {
        if (str != null) {
            c cVar = f12720c;
            if (cVar != null) {
                cVar.a(str, str2);
                return;
            }
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        throw new IllegalArgumentException("key parameter cannot be null");
    }

    public static void b(String str) throws IllegalArgumentException {
        if (str != null) {
            c cVar = f12720c;
            if (cVar != null) {
                cVar.remove(str);
                return;
            }
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        throw new IllegalArgumentException("key parameter cannot be null");
    }

    public static String a(String str) throws IllegalArgumentException {
        if (str != null) {
            c cVar = f12720c;
            if (cVar != null) {
                return cVar.a(str);
            }
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        throw new IllegalArgumentException("key parameter cannot be null");
    }

    public static void b() {
        c cVar = f12720c;
        if (cVar != null) {
            cVar.clear();
            return;
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    public static void a(Map<String, String> map) {
        c cVar = f12720c;
        if (cVar != null) {
            cVar.a(map);
            return;
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }
}
