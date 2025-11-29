package p423f.p429u.p431e.p432a;

import java.lang.reflect.Field;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.u.e.a.e */
/* loaded from: classes2.dex */
public final class C7179e {
    /* renamed from: a */
    private static final void m30570a(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    /* renamed from: b */
    private static final AbstractC7178d m30571b(AbstractC7175a abstractC7175a) {
        return (AbstractC7178d) abstractC7175a.getClass().getAnnotation(AbstractC7178d.class);
    }

    /* renamed from: c */
    private static final int m30572c(AbstractC7175a abstractC7175a) {
        try {
            Field declaredField = abstractC7175a.getClass().getDeclaredField("label");
            C7234l.m30616d(declaredField, "field");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(abstractC7175a);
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
    public static final StackTraceElement m30573d(AbstractC7175a abstractC7175a) {
        String str;
        C7234l.m30617e(abstractC7175a, "$this$getStackTraceElementImpl");
        AbstractC7178d m30571b = m30571b(abstractC7175a);
        if (m30571b != null) {
            m30570a(1, m30571b.mo25004v());
            int m30572c = m30572c(abstractC7175a);
            int i = m30572c < 0 ? -1 : m30571b.mo25002l()[m30572c];
            String mo25005b = C7181g.f26320c.mo25005b(abstractC7175a);
            if (mo25005b == null) {
                str = m30571b.mo25000c();
            } else {
                str = mo25005b + '/' + m30571b.mo25000c();
            }
            return new StackTraceElement(str, m30571b.mo25003m(), m30571b.mo25001f(), i);
        }
        return null;
    }
}
