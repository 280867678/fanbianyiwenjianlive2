package p421f.p427u.p429e.p430a;

import java.lang.reflect.Field;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.u.e.a.e */
/* loaded from: classes2.dex */
public final class C7206e {
    /* renamed from: a */
    private static final void m1903a(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    /* renamed from: b */
    private static final AbstractC7205d m1902b(AbstractC7202a abstractC7202a) {
        return (AbstractC7205d) abstractC7202a.getClass().getAnnotation(AbstractC7205d.class);
    }

    /* renamed from: c */
    private static final int m1901c(AbstractC7202a abstractC7202a) {
        try {
            Field declaredField = abstractC7202a.getClass().getDeclaredField("label");
            C7261l.m1864d(declaredField, "field");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(abstractC7202a);
            if (!(obj instanceof Integer)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: d */
    public static final StackTraceElement m1900d(AbstractC7202a abstractC7202a) {
        String str;
        C7261l.m1863e(abstractC7202a, "$this$getStackTraceElementImpl");
        AbstractC7205d m1902b = m1902b(abstractC7202a);
        if (m1902b != null) {
            m1903a(1, m1902b.m1904v());
            int m1901c = m1901c(abstractC7202a);
            int i = m1901c < 0 ? -1 : m1902b.m1906l()[m1901c];
            String m1896b = C7208g.f29169c.m1896b(abstractC7202a);
            if (m1896b == null) {
                str = m1902b.m1908c();
            } else {
                str = m1896b + '/' + m1902b.m1908c();
            }
            return new StackTraceElement(str, m1902b.m1905m(), m1902b.m1907f(), i);
        }
        return null;
    }
}
