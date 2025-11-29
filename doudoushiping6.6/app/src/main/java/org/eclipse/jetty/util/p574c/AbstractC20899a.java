package org.eclipse.jetty.util.p574c;

/* renamed from: org.eclipse.jetty.util.c.a */
/* loaded from: classes.dex */
public abstract class AbstractC20899a implements AbstractC20904e {
    /* renamed from: b */
    protected abstract AbstractC20904e mo3402b(String str);

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public final AbstractC20904e mo3420a(String str) {
        if (m3448c(str)) {
            return this;
        }
        String a = mo3419a();
        if (!m3448c(a) && C20902d.m3432c() != this) {
            str = a + "." + str;
        }
        AbstractC20904e eVar = C20902d.m3421g().get(str);
        if (eVar != null) {
            return eVar;
        }
        AbstractC20904e b = mo3402b(str);
        AbstractC20904e putIfAbsent = C20902d.m3422f().putIfAbsent(str, b);
        return putIfAbsent == null ? b : putIfAbsent;
    }

    /* renamed from: c */
    private static boolean m3448c(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
