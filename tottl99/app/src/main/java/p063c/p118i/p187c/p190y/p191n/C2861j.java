package p063c.p118i.p187c.p190y.p191n;

import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.AbstractC2791w;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.C2785t;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p188a0.EnumC2752b;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.y.n.j */
/* loaded from: classes.dex */
public final class C2861j extends AbstractC2789v<Date> {

    /* renamed from: a */
    public static final AbstractC2791w f12359a = new C2862a();

    /* renamed from: b */
    private final DateFormat f12360b = new SimpleDateFormat("MMM d, yyyy");

    /* renamed from: c.i.c.y.n.j$a */
    /* loaded from: classes.dex */
    static class C2862a implements AbstractC2791w {
        C2862a() {
        }

        @Override // p063c.p118i.p187c.AbstractC2791w
        /* renamed from: a */
        public <T> AbstractC2789v<T> mo9937a(C2765f c2765f, C2912a<T> c2912a) {
            if (c2912a.mo10110c() == Date.class) {
                return new C2861j();
            }
            return null;
        }
    }

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: g */
    public synchronized Date mo9816d(C2750a c2750a) {
        if (c2750a.mo9835V() == EnumC2752b.NULL) {
            c2750a.mo9833R();
            return null;
        }
        try {
            return new Date(this.f12360b.parse(c2750a.mo9834T()).getTime());
        } catch (ParseException e) {
            throw new C2785t(e);
        }
    }

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: h */
    public synchronized void mo9817f(C2753c c2753c, Date date) {
        c2753c.mo9858X(date == null ? null : this.f12360b.format((java.util.Date) date));
    }
}
