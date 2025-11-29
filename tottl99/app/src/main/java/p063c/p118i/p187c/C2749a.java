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
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p188a0.EnumC2752b;
import p063c.p118i.p187c.p190y.C2819e;
import p063c.p118i.p187c.p190y.C2831j;
import p063c.p118i.p187c.p190y.p191n.p192o.C2908a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.c.a */
/* loaded from: classes.dex */
public final class C2749a extends AbstractC2789v<Date> {

    /* renamed from: a */
    private final Class<? extends Date> f12152a;

    /* renamed from: b */
    private final List<DateFormat> f12153b;

    public C2749a(Class<? extends Date> cls, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.f12153b = arrayList;
        this.f12152a = m13447i(cls);
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (C2819e.m13664e()) {
            arrayList.add(C2831j.m13685c(i, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2749a(Class<? extends Date> cls, String str) {
        ArrayList arrayList = new ArrayList();
        this.f12153b = arrayList;
        this.f12152a = m13447i(cls);
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(new SimpleDateFormat(str));
        }
    }

    /* renamed from: g */
    private Date m13446g(String str) {
        synchronized (this.f12153b) {
            for (DateFormat dateFormat : this.f12153b) {
                try {
                    return dateFormat.parse(str);
                } catch (ParseException unused) {
                }
            }
            try {
                return C2908a.m13924c(str, new ParsePosition(0));
            } catch (ParseException e) {
                throw new C2785t(str, e);
            }
        }
    }

    /* renamed from: i */
    private static Class<? extends Date> m13447i(Class<? extends Date> cls) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: h */
    public Date mo9816d(C2750a c2750a) {
        if (c2750a.mo9835V() == EnumC2752b.NULL) {
            c2750a.mo9833R();
            return null;
        }
        Date m13446g = m13446g(c2750a.mo9834T());
        Class<? extends Date> cls = this.f12152a;
        if (cls == Date.class) {
            return m13446g;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(m13446g.getTime());
        }
        if (cls != java.sql.Date.class) {
            throw new AssertionError();
        }
        return new java.sql.Date(m13446g.getTime());
    }

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: j */
    public void mo9817f(C2753c c2753c, Date date) {
        if (date == null) {
            c2753c.mo9850K();
            return;
        }
        synchronized (this.f12153b) {
            c2753c.mo9858X(this.f12153b.get(0).format(date));
        }
    }

    public String toString() {
        StringBuilder sb;
        String simpleName;
        DateFormat dateFormat = this.f12153b.get(0);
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
