package org.slf4j;

import java.io.Closeable;
import java.util.Map;
import org.slf4j.helpers.C21545f;
import org.slf4j.helpers.C21548i;
import org.slf4j.impl.C21553c;
import org.slf4j.p600a.AbstractC21526c;

/* renamed from: org.slf4j.e */
/* loaded from: classes.dex */
public class C21531e {

    /* renamed from: a */
    static final String f66698a = "http://www.slf4j.org/codes.html#null_MDCA";

    /* renamed from: b */
    static final String f66699b = "http://www.slf4j.org/codes.html#no_static_mdc_binder";

    /* renamed from: c */
    static AbstractC21526c f66700c;

    /* renamed from: org.slf4j.e$a */
    /* loaded from: classes.dex */
    public static class C21533a implements Closeable {

        /* renamed from: a */
        private final String f66701a;

        private C21533a(String str) {
            this.f66701a = str;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C21531e.m1098b(this.f66701a);
        }
    }

    private C21531e() {
    }

    /* renamed from: d */
    private static AbstractC21526c m1095d() throws NoClassDefFoundError {
        try {
            return C21553c.m1007a().m1006b();
        } catch (NoSuchMethodError unused) {
            return C21553c.f66755a.m1006b();
        }
    }

    static {
        try {
            f66700c = m1095d();
        } catch (Exception e) {
            C21548i.m1022a("MDC binding unsuccessful.", e);
        } catch (NoClassDefFoundError e2) {
            f66700c = new C21545f();
            String message = e2.getMessage();
            if (message == null || !message.contains("StaticMDCBinder")) {
                throw e2;
            }
            C21548i.m1018c("Failed to load class \"org.slf4j.impl.StaticMDCBinder\".");
            C21548i.m1018c("Defaulting to no-operation MDCAdapter implementation.");
            C21548i.m1018c("See http://www.slf4j.org/codes.html#no_static_mdc_binder for further details.");
        }
    }

    /* renamed from: a */
    public static void m1101a(String str, String str2) throws IllegalArgumentException {
        if (str != null) {
            AbstractC21526c cVar = f66700c;
            if (cVar != null) {
                cVar.mo1040a(str, str2);
                return;
            }
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        throw new IllegalArgumentException("key parameter cannot be null");
    }

    /* renamed from: b */
    public static C21533a m1097b(String str, String str2) throws IllegalArgumentException {
        m1101a(str, str2);
        return new C21533a(str);
    }

    /* renamed from: a */
    public static String m1102a(String str) throws IllegalArgumentException {
        if (str != null) {
            AbstractC21526c cVar = f66700c;
            if (cVar != null) {
                return cVar.mo1041a(str);
            }
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        throw new IllegalArgumentException("key parameter cannot be null");
    }

    /* renamed from: b */
    public static void m1098b(String str) throws IllegalArgumentException {
        if (str != null) {
            AbstractC21526c cVar = f66700c;
            if (cVar != null) {
                cVar.mo1038b(str);
                return;
            }
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        throw new IllegalArgumentException("key parameter cannot be null");
    }

    /* renamed from: a */
    public static void m1103a() {
        AbstractC21526c cVar = f66700c;
        if (cVar != null) {
            cVar.mo1042a();
            return;
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    /* renamed from: b */
    public static Map<String, String> m1099b() {
        AbstractC21526c cVar = f66700c;
        if (cVar != null) {
            return cVar.mo1037c();
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    /* renamed from: a */
    public static void m1100a(Map<String, String> map) {
        AbstractC21526c cVar = f66700c;
        if (cVar != null) {
            cVar.mo1039a(map);
            return;
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    /* renamed from: c */
    public static AbstractC21526c m1096c() {
        return f66700c;
    }
}
