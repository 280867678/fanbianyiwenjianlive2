package p063c.p118i.p187c.p190y.p191n;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.AbstractC2791w;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.C2785t;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p188a0.EnumC2752b;
import p063c.p118i.p187c.p190y.C2819e;
import p063c.p118i.p187c.p190y.C2831j;
import p063c.p118i.p187c.p190y.p191n.p192o.C2908a;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.y.n.c */
/* loaded from: classes.dex */
public final class C2845c extends AbstractC2789v<Date> {

    /* renamed from: a */
    public static final AbstractC2791w f12319a = new C2846a();

    /* renamed from: b */
    private final List<DateFormat> f12320b;

    /* renamed from: c.i.c.y.n.c$a */
    /* loaded from: classes.dex */
    static class C2846a implements AbstractC2791w {
        C2846a() {
        }

        @Override // p063c.p118i.p187c.AbstractC2791w
        /* renamed from: a */
        public <T> AbstractC2789v<T> mo9937a(C2765f c2765f, C2912a<T> c2912a) {
            if (c2912a.mo10110c() == Date.class) {
                return new C2845c();
            }
            return null;
        }
    }

    public C2845c() {
        ArrayList arrayList = new ArrayList();
        this.f12320b = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (C2819e.m13664e()) {
            arrayList.add(C2831j.m13685c(2, 2));
        }
    }

    /* renamed from: g */
    private synchronized Date m13707g(String str) {
        for (DateFormat dateFormat : this.f12320b) {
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

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: h */
    public Date mo9816d(C2750a c2750a) {
        if (c2750a.mo9835V() == EnumC2752b.NULL) {
            c2750a.mo9833R();
            return null;
        }
        return m13707g(c2750a.mo9834T());
    }

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: i */
    public synchronized void mo9817f(C2753c c2753c, Date date) {
        if (date == null) {
            c2753c.mo9850K();
        } else {
            c2753c.mo9858X(this.f12320b.get(0).format(date));
        }
    }
}
