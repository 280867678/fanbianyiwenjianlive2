package p063c.p120j.p189c;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p120j.p189c.p192y.C2859d;
import p063c.p120j.p189c.p192y.p193n.C2911n;

/* renamed from: c.j.c.g */
/* loaded from: classes.dex */
public final class C2814g {

    /* renamed from: h */
    private String f12250h;

    /* renamed from: a */
    private C2859d f12243a = C2859d.f12297a;

    /* renamed from: b */
    private EnumC2828u f12244b = EnumC2828u.DEFAULT;

    /* renamed from: c */
    private AbstractC2806e f12245c = EnumC2799d.IDENTITY;

    /* renamed from: d */
    private final Map<Type, AbstractC2815h<?>> f12246d = new HashMap();

    /* renamed from: e */
    private final List<AbstractC2833w> f12247e = new ArrayList();

    /* renamed from: f */
    private final List<AbstractC2833w> f12248f = new ArrayList();

    /* renamed from: g */
    private boolean f12249g = false;

    /* renamed from: i */
    private int f12251i = 2;

    /* renamed from: j */
    private int f12252j = 2;

    /* renamed from: k */
    private boolean f12253k = false;

    /* renamed from: l */
    private boolean f12254l = false;

    /* renamed from: m */
    private boolean f12255m = true;

    /* renamed from: n */
    private boolean f12256n = false;

    /* renamed from: o */
    private boolean f12257o = false;

    /* renamed from: p */
    private boolean f12258p = false;

    /* renamed from: a */
    private void m17024a(String str, int i, int i2, List<AbstractC2833w> list) {
        C2791a c2791a;
        C2791a c2791a2;
        C2791a c2791a3;
        if (str != null && !"".equals(str.trim())) {
            c2791a = new C2791a(Date.class, str);
            c2791a2 = new C2791a(Timestamp.class, str);
            c2791a3 = new C2791a(java.sql.Date.class, str);
        } else if (i == 2 || i2 == 2) {
            return;
        } else {
            C2791a c2791a4 = new C2791a(Date.class, i, i2);
            C2791a c2791a5 = new C2791a(Timestamp.class, i, i2);
            C2791a c2791a6 = new C2791a(java.sql.Date.class, i, i2);
            c2791a = c2791a4;
            c2791a2 = c2791a5;
            c2791a3 = c2791a6;
        }
        list.add(C2911n.m16856a(Date.class, c2791a));
        list.add(C2911n.m16856a(Timestamp.class, c2791a2));
        list.add(C2911n.m16856a(java.sql.Date.class, c2791a3));
    }

    /* renamed from: b */
    public C2807f m17023b() {
        List<AbstractC2833w> arrayList = new ArrayList<>(this.f12247e.size() + this.f12248f.size() + 3);
        arrayList.addAll(this.f12247e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f12248f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        m17024a(this.f12250h, this.f12251i, this.f12252j, arrayList);
        return new C2807f(this.f12243a, this.f12245c, this.f12246d, this.f12249g, this.f12253k, this.f12257o, this.f12255m, this.f12256n, this.f12258p, this.f12254l, this.f12244b, this.f12250h, this.f12251i, this.f12252j, this.f12247e, this.f12248f, arrayList);
    }

    /* renamed from: c */
    public C2814g m17022c() {
        this.f12249g = true;
        return this;
    }

    /* renamed from: d */
    public C2814g m17021d(EnumC2799d enumC2799d) {
        this.f12245c = enumC2799d;
        return this;
    }

    /* renamed from: e */
    public C2814g m17020e() {
        this.f12256n = true;
        return this;
    }
}
