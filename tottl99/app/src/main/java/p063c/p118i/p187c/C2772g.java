package p063c.p118i.p187c;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p187c.p190y.C2817d;
import p063c.p118i.p187c.p190y.p191n.C2869n;

/* renamed from: c.i.c.g */
/* loaded from: classes.dex */
public final class C2772g {

    /* renamed from: h */
    private String f12216h;

    /* renamed from: a */
    private C2817d f12209a = C2817d.f12263a;

    /* renamed from: b */
    private EnumC2786u f12210b = EnumC2786u.DEFAULT;

    /* renamed from: c */
    private AbstractC2764e f12211c = EnumC2757d.IDENTITY;

    /* renamed from: d */
    private final Map<Type, AbstractC2773h<?>> f12212d = new HashMap();

    /* renamed from: e */
    private final List<AbstractC2791w> f12213e = new ArrayList();

    /* renamed from: f */
    private final List<AbstractC2791w> f12214f = new ArrayList();

    /* renamed from: g */
    private boolean f12215g = false;

    /* renamed from: i */
    private int f12217i = 2;

    /* renamed from: j */
    private int f12218j = 2;

    /* renamed from: k */
    private boolean f12219k = false;

    /* renamed from: l */
    private boolean f12220l = false;

    /* renamed from: m */
    private boolean f12221m = true;

    /* renamed from: n */
    private boolean f12222n = false;

    /* renamed from: o */
    private boolean f12223o = false;

    /* renamed from: p */
    private boolean f12224p = false;

    /* renamed from: a */
    private void m13564a(String str, int i, int i2, List<AbstractC2791w> list) {
        C2749a c2749a;
        C2749a c2749a2;
        C2749a c2749a3;
        if (str != null && !"".equals(str.trim())) {
            c2749a = new C2749a(Date.class, str);
            c2749a2 = new C2749a(Timestamp.class, str);
            c2749a3 = new C2749a(java.sql.Date.class, str);
        } else if (i == 2 || i2 == 2) {
            return;
        } else {
            C2749a c2749a4 = new C2749a(Date.class, i, i2);
            C2749a c2749a5 = new C2749a(Timestamp.class, i, i2);
            C2749a c2749a6 = new C2749a(java.sql.Date.class, i, i2);
            c2749a = c2749a4;
            c2749a2 = c2749a5;
            c2749a3 = c2749a6;
        }
        list.add(C2869n.m13790a(Date.class, c2749a));
        list.add(C2869n.m13790a(Timestamp.class, c2749a2));
        list.add(C2869n.m13790a(java.sql.Date.class, c2749a3));
    }

    /* renamed from: b */
    public C2765f mo9894b() {
        List<AbstractC2791w> arrayList = new ArrayList<>(this.f12213e.size() + this.f12214f.size() + 3);
        arrayList.addAll(this.f12213e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f12214f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        m13564a(this.f12216h, this.f12217i, this.f12218j, arrayList);
        return new C2765f(this.f12209a, this.f12211c, this.f12212d, this.f12215g, this.f12219k, this.f12223o, this.f12221m, this.f12222n, this.f12224p, this.f12220l, this.f12210b, this.f12216h, this.f12217i, this.f12218j, this.f12213e, this.f12214f, arrayList);
    }

    /* renamed from: c */
    public C2772g mo9895c() {
        this.f12215g = true;
        return this;
    }

    /* renamed from: d */
    public C2772g mo9896d(EnumC2757d enumC2757d) {
        this.f12211c = enumC2757d;
        return this;
    }

    /* renamed from: e */
    public C2772g mo9897e() {
        this.f12222n = true;
        return this;
    }
}
