package p063c.p118i.p187c.p190y.p191n;

import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.AbstractC2809w;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.C2803t;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p188a0.EnumC2770b;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.n.j */
/* loaded from: classes.dex */
public final class C2879j extends AbstractC2807v<Date> {

    /* renamed from: a */
    public static final AbstractC2809w f12365a = new C2880a();

    /* renamed from: b */
    private final DateFormat f12366b = new SimpleDateFormat("MMM d, yyyy");

    /* renamed from: c.i.c.y.n.j$a */
    /* loaded from: classes.dex */
    static class C2880a implements AbstractC2809w {
        C2880a() {
        }

        @Override // p063c.p118i.p187c.AbstractC2809w
        /* renamed from: a */
        public <T> AbstractC2807v<T> mo15783a(C2783f c2783f, C2930a<T> c2930a) {
            if (c2930a.m15771c() == Date.class) {
                return new C2879j();
            }
            return null;
        }
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: g */
    public synchronized Date mo15787d(C2768a c2768a) {
        if (c2768a.mo15890V() == EnumC2770b.NULL) {
            c2768a.mo15892R();
            return null;
        }
        try {
            return new Date(this.f12366b.parse(c2768a.mo15891T()).getTime());
        } catch (ParseException e) {
            throw new C2803t(e);
        }
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: h */
    public synchronized void mo15786f(C2771c c2771c, Date date) {
        c2771c.mo15873X(date == null ? null : this.f12366b.format((java.util.Date) date));
    }
}
