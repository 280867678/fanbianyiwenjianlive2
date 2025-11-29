package p063c.p120j.p189c.p192y.p193n;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.AbstractC2833w;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.C2827t;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p190a0.EnumC2794b;
import p063c.p120j.p189c.p192y.C2861e;
import p063c.p120j.p189c.p192y.C2873j;
import p063c.p120j.p189c.p192y.p193n.p194o.C2950a;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.y.n.c */
/* loaded from: classes.dex */
public final class C2887c extends AbstractC2831v<Date> {

    /* renamed from: a */
    public static final AbstractC2833w f12353a = new C2888a();

    /* renamed from: b */
    private final List<DateFormat> f12354b;

    /* renamed from: c.j.c.y.n.c$a */
    /* loaded from: classes.dex */
    static class C2888a implements AbstractC2833w {
        C2888a() {
        }

        @Override // p063c.p120j.p189c.AbstractC2833w
        /* renamed from: a */
        public <T> AbstractC2831v<T> mo16790a(C2807f c2807f, C2954a<T> c2954a) {
            if (c2954a.m16778c() == Date.class) {
                return new C2887c();
            }
            return null;
        }
    }

    public C2887c() {
        ArrayList arrayList = new ArrayList();
        this.f12354b = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (C2861e.m16946e()) {
            arrayList.add(C2873j.m16925c(2, 2));
        }
    }

    /* renamed from: g */
    private synchronized Date m16913g(String str) {
        for (DateFormat dateFormat : this.f12354b) {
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

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: h */
    public Date mo16794d(C2792a c2792a) {
        if (c2792a.mo16897X() == EnumC2794b.NULL) {
            c2792a.mo16899T();
            return null;
        }
        return m16913g(c2792a.mo16898V());
    }

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: i */
    public synchronized void mo16793f(C2795c c2795c, Date date) {
        if (date == null) {
            c2795c.mo16884M();
        } else {
            c2795c.mo16880Z(this.f12354b.get(0).format(date));
        }
    }
}
