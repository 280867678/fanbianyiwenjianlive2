package com.tencent.p352a.p353a.p354a.p355a;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.a.a.a.a.g */
/* loaded from: classes5.dex */
public final class C12165g {

    /* renamed from: V */
    private static C12165g f41249V;

    /* renamed from: U */
    private Map<Integer, AbstractC12164f> f41250U;

    /* renamed from: b */
    private int f41251b = 0;

    /* renamed from: c */
    private Context f41252c;

    private C12165g(Context context) {
        this.f41250U = null;
        this.f41252c = null;
        this.f41252c = context.getApplicationContext();
        this.f41250U = new HashMap(3);
        this.f41250U.put(1, new C12163e(context));
        this.f41250U.put(2, new C12160b(context));
        this.f41250U.put(4, new C12162d(context));
    }

    /* renamed from: C */
    public static synchronized C12165g m31143C(Context context) {
        C12165g gVar;
        synchronized (C12165g.class) {
            if (f41249V == null) {
                f41249V = new C12165g(context);
            }
            gVar = f41249V;
        }
        return gVar;
    }

    /* renamed from: b */
    private C12161c m31141b(List<Integer> list) {
        C12161c o;
        if (list.size() >= 0) {
            for (Integer num : list) {
                AbstractC12164f fVar = this.f41250U.get(num);
                if (!(fVar == null || (o = fVar.m31144o()) == null || !C12166h.m31133c(o.f41247c))) {
                    return o;
                }
            }
        }
        return new C12161c();
    }

    /* renamed from: a */
    public final void m31142a(String str) {
        C12161c p = m31140p();
        p.f41247c = str;
        if (!C12166h.m31134b(p.f41245a)) {
            p.f41245a = C12166h.m31139a(this.f41252c);
        }
        if (!C12166h.m31134b(p.f41246b)) {
            p.f41246b = C12166h.m31135b(this.f41252c);
        }
        p.f41244T = System.currentTimeMillis();
        for (Map.Entry<Integer, AbstractC12164f> entry : this.f41250U.entrySet()) {
            entry.getValue().m31147a(p);
        }
    }

    /* renamed from: p */
    public final C12161c m31140p() {
        return m31141b(new ArrayList(Arrays.asList(1, 2, 4)));
    }
}
