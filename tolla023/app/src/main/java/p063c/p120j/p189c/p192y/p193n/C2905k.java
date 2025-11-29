package p063c.p120j.p189c.p192y.p193n;

import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.AbstractC2833w;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.C2827t;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p190a0.EnumC2794b;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.y.n.k */
/* loaded from: classes.dex */
public final class C2905k extends AbstractC2831v<Time> {

    /* renamed from: a */
    public static final AbstractC2833w f12395a = new C2906a();

    /* renamed from: b */
    private final DateFormat f12396b = new SimpleDateFormat("hh:mm:ss a");

    /* renamed from: c.j.c.y.n.k$a */
    /* loaded from: classes.dex */
    static class C2906a implements AbstractC2833w {
        C2906a() {
        }

        @Override // p063c.p120j.p189c.AbstractC2833w
        /* renamed from: a */
        public <T> AbstractC2831v<T> mo16790a(C2807f c2807f, C2954a<T> c2954a) {
            if (c2954a.m16778c() == Time.class) {
                return new C2905k();
            }
            return null;
        }
    }

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: g */
    public synchronized Time mo16794d(C2792a c2792a) {
        if (c2792a.mo16897X() == EnumC2794b.NULL) {
            c2792a.mo16899T();
            return null;
        }
        try {
            return new Time(this.f12396b.parse(c2792a.mo16898V()).getTime());
        } catch (ParseException e) {
            throw new C2827t(e);
        }
    }

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: h */
    public synchronized void mo16793f(C2795c c2795c, Time time) {
        c2795c.mo16880Z(time == null ? null : this.f12396b.format((Date) time));
    }
}
