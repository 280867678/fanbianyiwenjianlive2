package p063c.p118i.p187c.p190y.p191n;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.AbstractC2809w;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.C2803t;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p188a0.EnumC2770b;
import p063c.p118i.p187c.p190y.C2837e;
import p063c.p118i.p187c.p190y.C2849j;
import p063c.p118i.p187c.p190y.p191n.p192o.C2926a;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.n.c */
/* loaded from: classes.dex */
public final class C2863c extends AbstractC2807v<Date> {

    /* renamed from: a */
    public static final AbstractC2809w f12325a = new C2864a();

    /* renamed from: b */
    private final List<DateFormat> f12326b;

    /* renamed from: c.i.c.y.n.c$a */
    /* loaded from: classes.dex */
    static class C2864a implements AbstractC2809w {
        C2864a() {
        }

        @Override // p063c.p118i.p187c.AbstractC2809w
        /* renamed from: a */
        public <T> AbstractC2807v<T> mo15783a(C2783f c2783f, C2930a<T> c2930a) {
            if (c2930a.m15771c() == Date.class) {
                return new C2863c();
            }
            return null;
        }
    }

    public C2863c() {
        ArrayList arrayList = new ArrayList();
        this.f12326b = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (C2837e.m15939e()) {
            arrayList.add(C2849j.m15918c(2, 2));
        }
    }

    /* renamed from: g */
    private synchronized Date m15906g(String str) {
        for (DateFormat dateFormat : this.f12326b) {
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

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: h */
    public Date mo15787d(C2768a c2768a) {
        if (c2768a.mo15890V() == EnumC2770b.NULL) {
            c2768a.mo15892R();
            return null;
        }
        return m15906g(c2768a.mo15891T());
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: i */
    public synchronized void mo15786f(C2771c c2771c, Date date) {
        if (date == null) {
            c2771c.mo15877K();
        } else {
            c2771c.mo15873X(this.f12326b.get(0).format(date));
        }
    }
}
