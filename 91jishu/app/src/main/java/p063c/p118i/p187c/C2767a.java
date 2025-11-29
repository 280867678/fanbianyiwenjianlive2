package p063c.p118i.p187c;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p188a0.EnumC2770b;
import p063c.p118i.p187c.p190y.C2837e;
import p063c.p118i.p187c.p190y.C2849j;
import p063c.p118i.p187c.p190y.p191n.p192o.C2926a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.c.a */
/* loaded from: classes.dex */
public final class C2767a extends AbstractC2807v<Date> {

    /* renamed from: a */
    private final Class<? extends Date> f12158a;

    /* renamed from: b */
    private final List<DateFormat> f12159b;

    public C2767a(Class<? extends Date> cls, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.f12159b = arrayList;
        this.f12158a = m16092i(cls);
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (C2837e.m15939e()) {
            arrayList.add(C2849j.m15918c(i, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2767a(Class<? extends Date> cls, String str) {
        ArrayList arrayList = new ArrayList();
        this.f12159b = arrayList;
        this.f12158a = m16092i(cls);
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(new SimpleDateFormat(str));
        }
    }

    /* renamed from: g */
    private Date m16094g(String str) {
        synchronized (this.f12159b) {
            for (DateFormat dateFormat : this.f12159b) {
                try {
                    return dateFormat.parse(str);
                } catch (ParseException unused) {
                }
            }
            try {
                return C2926a.m15780c(str, new ParsePosition(0));
            } catch (ParseException e) {
                throw new C2803t(str, e);
            }
        }
    }

    /* renamed from: i */
    private static Class<? extends Date> m16092i(Class<? extends Date> cls) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: h */
    public Date mo15787d(C2768a c2768a) {
        if (c2768a.mo15890V() == EnumC2770b.NULL) {
            c2768a.mo15892R();
            return null;
        }
        Date m16094g = m16094g(c2768a.mo15891T());
        Class<? extends Date> cls = this.f12158a;
        if (cls == Date.class) {
            return m16094g;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(m16094g.getTime());
        }
        if (cls != java.sql.Date.class) {
            throw new AssertionError();
        }
        return new java.sql.Date(m16094g.getTime());
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: j */
    public void mo15786f(C2771c c2771c, Date date) {
        if (date == null) {
            c2771c.mo15877K();
            return;
        }
        synchronized (this.f12159b) {
            c2771c.mo15873X(this.f12159b.get(0).format(date));
        }
    }

    public String toString() {
        StringBuilder sb;
        String simpleName;
        DateFormat dateFormat = this.f12159b.get(0);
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
