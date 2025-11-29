package p063c.p118i.p187c;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p187c.p190y.C2835d;
import p063c.p118i.p187c.p190y.p191n.C2887n;

/* renamed from: c.i.c.g */
/* loaded from: classes.dex */
public final class C2790g {

    /* renamed from: h */
    private String f12222h;

    /* renamed from: a */
    private C2835d f12215a = C2835d.f12269a;

    /* renamed from: b */
    private EnumC2804u f12216b = EnumC2804u.DEFAULT;

    /* renamed from: c */
    private AbstractC2782e f12217c = EnumC2775d.IDENTITY;

    /* renamed from: d */
    private final Map<Type, AbstractC2791h<?>> f12218d = new HashMap();

    /* renamed from: e */
    private final List<AbstractC2809w> f12219e = new ArrayList();

    /* renamed from: f */
    private final List<AbstractC2809w> f12220f = new ArrayList();

    /* renamed from: g */
    private boolean f12221g = false;

    /* renamed from: i */
    private int f12223i = 2;

    /* renamed from: j */
    private int f12224j = 2;

    /* renamed from: k */
    private boolean f12225k = false;

    /* renamed from: l */
    private boolean f12226l = false;

    /* renamed from: m */
    private boolean f12227m = true;

    /* renamed from: n */
    private boolean f12228n = false;

    /* renamed from: o */
    private boolean f12229o = false;

    /* renamed from: p */
    private boolean f12230p = false;

    /* renamed from: a */
    private void m16017a(String str, int i, int i2, List<AbstractC2809w> list) {
        C2767a c2767a;
        C2767a c2767a2;
        C2767a c2767a3;
        if (str != null && !"".equals(str.trim())) {
            c2767a = new C2767a(Date.class, str);
            c2767a2 = new C2767a(Timestamp.class, str);
            c2767a3 = new C2767a(java.sql.Date.class, str);
        } else if (i == 2 || i2 == 2) {
            return;
        } else {
            C2767a c2767a4 = new C2767a(Date.class, i, i2);
            C2767a c2767a5 = new C2767a(Timestamp.class, i, i2);
            C2767a c2767a6 = new C2767a(java.sql.Date.class, i, i2);
            c2767a = c2767a4;
            c2767a2 = c2767a5;
            c2767a3 = c2767a6;
        }
        list.add(C2887n.m15849a(Date.class, c2767a));
        list.add(C2887n.m15849a(Timestamp.class, c2767a2));
        list.add(C2887n.m15849a(java.sql.Date.class, c2767a3));
    }

    /* renamed from: b */
    public C2783f m16016b() {
        List<AbstractC2809w> arrayList = new ArrayList<>(this.f12219e.size() + this.f12220f.size() + 3);
        arrayList.addAll(this.f12219e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f12220f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        m16017a(this.f12222h, this.f12223i, this.f12224j, arrayList);
        return new C2783f(this.f12215a, this.f12217c, this.f12218d, this.f12221g, this.f12225k, this.f12229o, this.f12227m, this.f12228n, this.f12230p, this.f12226l, this.f12216b, this.f12222h, this.f12223i, this.f12224j, this.f12219e, this.f12220f, arrayList);
    }

    /* renamed from: c */
    public C2790g m16015c() {
        this.f12221g = true;
        return this;
    }

    /* renamed from: d */
    public C2790g m16014d(EnumC2775d enumC2775d) {
        this.f12217c = enumC2775d;
        return this;
    }

    /* renamed from: e */
    public C2790g m16013e() {
        this.f12228n = true;
        return this;
    }
}
