package p063c.p120j.p189c;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p190a0.EnumC2794b;
import p063c.p120j.p189c.p192y.C2861e;
import p063c.p120j.p189c.p192y.C2873j;
import p063c.p120j.p189c.p192y.p193n.p194o.C2950a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.c.a */
/* loaded from: classes.dex */
public final class C2791a extends AbstractC2831v<Date> {

    /* renamed from: a */
    private final Class<? extends Date> f12186a;

    /* renamed from: b */
    private final List<DateFormat> f12187b;

    public C2791a(Class<? extends Date> cls, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.f12187b = arrayList;
        this.f12186a = m17099i(cls);
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (C2861e.m16946e()) {
            arrayList.add(C2873j.m16925c(i, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2791a(Class<? extends Date> cls, String str) {
        ArrayList arrayList = new ArrayList();
        this.f12187b = arrayList;
        this.f12186a = m17099i(cls);
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(new SimpleDateFormat(str));
        }
    }

    /* renamed from: g */
    private Date m17101g(String str) {
        synchronized (this.f12187b) {
            for (DateFormat dateFormat : this.f12187b) {
                try {
                    return dateFormat.parse(str);
                } catch (ParseException unused) {
                }
            }
            try {
                return C2950a.m16787c(str, new ParsePosition(0));
            } catch (ParseException e) {
                throw new C2827t(str, e);
            }
        }
    }

    /* renamed from: i */
    private static Class<? extends Date> m17099i(Class<? extends Date> cls) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: h */
    public Date mo16794d(C2792a c2792a) {
        if (c2792a.mo16897X() == EnumC2794b.NULL) {
            c2792a.mo16899T();
            return null;
        }
        Date m17101g = m17101g(c2792a.mo16898V());
        Class<? extends Date> cls = this.f12186a;
        if (cls == Date.class) {
            return m17101g;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(m17101g.getTime());
        }
        if (cls != java.sql.Date.class) {
            throw new AssertionError();
        }
        return new java.sql.Date(m17101g.getTime());
    }

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: j */
    public void mo16793f(C2795c c2795c, Date date) {
        if (date == null) {
            c2795c.mo16884M();
            return;
        }
        synchronized (this.f12187b) {
            c2795c.mo16880Z(this.f12187b.get(0).format(date));
        }
    }

    public String toString() {
        StringBuilder sb;
        String simpleName;
        DateFormat dateFormat = this.f12187b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            sb = new StringBuilder();
            sb.append("DefaultDateTypeAdapter(");
            simpleName = ((SimpleDateFormat) dateFormat).toPattern();
        } else {
            sb = new StringBuilder();
            sb.append("DefaultDateTypeAdapter(");
            simpleName = dateFormat.getClass().getSimpleName();
        }
        sb.append(simpleName);
        sb.append(')');
        return sb.toString();
    }
}
