package p063c.p118i.p187c.p190y.p191n;

import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.AbstractC2809w;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.C2803t;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p188a0.EnumC2770b;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.n.k */
/* loaded from: classes.dex */
public final class C2881k extends AbstractC2807v<Time> {

    /* renamed from: a */
    public static final AbstractC2809w f12367a = new C2882a();

    /* renamed from: b */
    private final DateFormat f12368b = new SimpleDateFormat("hh:mm:ss a");

    /* renamed from: c.i.c.y.n.k$a */
    /* loaded from: classes.dex */
    static class C2882a implements AbstractC2809w {
        C2882a() {
        }

        @Override // p063c.p118i.p187c.AbstractC2809w
        /* renamed from: a */
        public <T> AbstractC2807v<T> mo15783a(C2783f c2783f, C2930a<T> c2930a) {
            if (c2930a.m15771c() == Time.class) {
                return new C2881k();
            }
            return null;
        }
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: g */
    public synchronized Time mo15787d(C2768a c2768a) {
        if (c2768a.mo15890V() == EnumC2770b.NULL) {
            c2768a.mo15892R();
            return null;
        }
        try {
            return new Time(this.f12368b.parse(c2768a.mo15891T()).getTime());
        } catch (ParseException e) {
            throw new C2803t(e);
        }
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: h */
    public synchronized void mo15786f(C2771c c2771c, Time time) {
        c2771c.mo15873X(time == null ? null : this.f12368b.format((Date) time));
    }
}
