package com.danikula.videocache.p150c.p151a;

import android.content.Context;
import android.support.p019v4.content.ContextCompat;
import com.danikula.videocache.p150c.C4435h;
import com.danikula.videocache.p150c.p151a.C4416i;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p026c.p027a.C1002b;

/* renamed from: com.danikula.videocache.c.a.h */
/* loaded from: classes2.dex */
public class C4415h {

    /* renamed from: a */
    public static final long f12894a = 1048576;

    /* renamed from: b */
    public static final long f12895b = 0;

    /* renamed from: c */
    public static final long f12896c = 104857600;

    /* renamed from: d */
    public static final long f12897d = 209715200;

    /* renamed from: e */
    public static final long f12898e = 314572800;

    /* renamed from: f */
    public static final long f12899f = 524288000;

    /* renamed from: g */
    public static final long f12900g = 1073741824;

    /* renamed from: h */
    public static final long f12901h = 2147483648L;

    /* renamed from: i */
    public static final long f12902i = 4294967296L;

    /* renamed from: j */
    public static final long f12903j = 6442450944L;

    /* renamed from: k */
    public static final long f12904k = 8589934592L;

    /* renamed from: l */
    public static final long f12905l = 10737418240L;

    /* renamed from: m */
    public static final long f12906m = 1099511627776L;

    /* renamed from: n */
    private static C4415h f12907n;

    /* renamed from: p */
    private C4424p f12909p;

    /* renamed from: q */
    private AbstractC4410c f12910q;

    /* renamed from: o */
    private List<C4416i> f12908o = new ArrayList();

    /* renamed from: r */
    private final String[] f12911r = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: a */
    public static C4415h m55881a() {
        if (f12907n == null) {
            f12907n = new C4415h();
        }
        return f12907n;
    }

    public C4415h() {
        m55871e();
    }

    /* renamed from: a */
    public void m55876a(File file, String str) {
        try {
            m55872d();
            this.f12909p = new C4424p(file, str);
            m55874b();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    private void m55871e() {
        C4416i iVar = new C4416i(1, 0L, f12899f);
        C4416i iVar2 = new C4416i(2, 524288001L, 1073741824L);
        C4416i iVar3 = new C4416i(3, 1073741825L, 2147483648L);
        C4416i iVar4 = new C4416i(4, 2147483649L, 4294967296L);
        C4416i iVar5 = new C4416i(5, 4294967297L, f12903j);
        C4416i iVar6 = new C4416i(6, 6442450945L, 8589934592L);
        C4416i iVar7 = new C4416i(7, 8589934593L, f12905l);
        C4416i iVar8 = new C4416i(8, 10737418241L, f12906m);
        this.f12908o.add(iVar);
        this.f12908o.add(iVar2);
        this.f12908o.add(iVar3);
        this.f12908o.add(iVar4);
        this.f12908o.add(iVar5);
        this.f12908o.add(iVar6);
        this.f12908o.add(iVar7);
        this.f12908o.add(iVar8);
    }

    /* renamed from: b */
    public void m55874b() {
        try {
            boolean d = this.f12909p.m55853d();
            C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
            a.mo70352c("checkCache hasCachePlay: " + d, new Object[0]);
            if (!d) {
                this.f12909p.m55860a();
                C4425q first = this.f12909p.m55852e().getFirst();
                this.f12910q = m55877a(this.f12909p, first);
                this.f12910q.mo55901c();
                this.f12910q = m55877a(this.f12909p, first);
            } else {
                this.f12910q = m55877a(this.f12909p, this.f12909p.m55852e().getFirst());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m55875a(String str) {
        AbstractC4410c cVar = this.f12910q;
        if (cVar != null) {
            try {
                cVar.mo55902a(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public boolean m55873c() {
        AbstractC4410c cVar = this.f12910q;
        return cVar != null && (cVar instanceof C4411d);
    }

    /* renamed from: a */
    public boolean m55879a(Context context) {
        String[] strArr = this.f12911r;
        int length = strArr.length;
        int i = 0;
        boolean z = false;
        while (i < length) {
            if (!m55878a(context, strArr[i])) {
                return false;
            }
            i++;
            z = true;
        }
        return z;
    }

    /* renamed from: a */
    private boolean m55878a(Context context, String str) {
        return ContextCompat.checkSelfPermission(context, str) == 0;
    }

    /* renamed from: d */
    public void m55872d() {
        this.f12909p = null;
        this.f12910q = null;
    }

    /* renamed from: a */
    private AbstractC4410c m55877a(C4424p pVar, C4425q qVar) {
        int a = m55880a(C4435h.m55796b());
        C1002b.AbstractC1005b a2 = C1002b.m70391a("TTT");
        a2.mo70352c("strategyType:" + a, new Object[0]);
        return new C4416i.C4417a(a, pVar, qVar).m55862a();
    }

    /* renamed from: a */
    private int m55880a(long j) {
        for (C4416i iVar : this.f12908o) {
            if (iVar.m55863d().m55898a((C4413f<Long>) Long.valueOf(j))) {
                return iVar.m55870a();
            }
        }
        return 1;
    }
}
