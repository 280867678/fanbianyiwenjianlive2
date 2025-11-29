package com.flurry.sdk;

import com.flurry.sdk.C1087bq;
import com.flurry.sdk.C1222ex;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.flurry.sdk.bn */
/* loaded from: classes.dex */
public abstract class AbstractC1068bn extends C1232f {

    /* renamed from: a */
    public final String f2423a;

    /* renamed from: d */
    public AbstractC1067bm f2425d;

    /* renamed from: f */
    public C1081bp f2427f;

    /* renamed from: e */
    public Set<String> f2426e = new HashSet();

    /* renamed from: g */
    public C1023av f2428g = C1415n.m19299a().f3185b;

    /* renamed from: h */
    public AbstractC1416o<C1021au> f2429h = new AbstractC1416o<C1021au>() { // from class: com.flurry.sdk.bn.1
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1021au auVar) {
            C1021au auVar2 = auVar;
            String str = AbstractC1068bn.this.f2423a;
            C1150cy.m19597c(str, "NetworkAvailabilityChanged : NetworkAvailable = " + auVar2.f2287a);
            if (auVar2.f2287a) {
                AbstractC1068bn.this.m19779b();
            }
        }
    };

    /* renamed from: b */
    public String f2424b = "AnalyticsData_";

    public AbstractC1068bn(String str, String str2) {
        super(str2, C1222ex.m19477a(C1222ex.EnumC1224a.REPORTS));
        this.f2423a = str2;
        this.f2428g.subscribe(this.f2429h);
        this.f2427f = new C1081bp(str);
    }

    /* renamed from: e */
    private boolean m19776e() {
        return m19775f() <= 5;
    }

    /* renamed from: f */
    private int m19775f() {
        return this.f2426e.size();
    }

    /* renamed from: a */
    public abstract void mo19759a(int i, String str, String str2);

    /* renamed from: b */
    public final void m19779b() {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bn.3
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                AbstractC1068bn.this.m19777c();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [byte[], RequestObjectType] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m19777c() {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.sdk.AbstractC1068bn.m19777c():void");
    }

    /* renamed from: d */
    public abstract String mo19758d();

    /* renamed from: a */
    public final void m19784a() {
        final C1081bp bpVar = this.f2427f;
        String str = bpVar.f2455b;
        ArrayList<String> arrayList = new ArrayList();
        File fileStreamPath = C1038b.m19815a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        C1150cy.m19609a(5, "FlurryDataSenderIndex", "isOldIndexFilePresent: for " + str + fileStreamPath.exists());
        if (fileStreamPath.exists()) {
            List<String> a = bpVar.m19770a(str);
            if (a != null && a.size() > 0) {
                arrayList.addAll(a);
                for (String str2 : arrayList) {
                    bpVar.m19766b(str2);
                }
            }
            C1081bp.m19765c(str);
        } else {
            List<C1087bq> list = (List) new C1408l(C1038b.m19815a().getFileStreamPath(C1081bp.m19764d(bpVar.f2455b)), str, 1, new AbstractC1195dv<List<C1087bq>>() { // from class: com.flurry.sdk.bp.1
                @Override // com.flurry.sdk.AbstractC1195dv
                /* renamed from: a */
                public final AbstractC1190ds<List<C1087bq>> mo19523a(int i) {
                    return new C1187dr(new C1087bq.C1088a());
                }
            }).m19303a();
            if (list == null) {
                C1150cy.m19597c("FlurryDataSenderIndex", "New main file also not found. returning..");
                m19779b();
            }
            for (C1087bq bqVar : list) {
                arrayList.add(bqVar.f2462a);
            }
        }
        for (String str3 : arrayList) {
            List<String> e = bpVar.m19763e(str3);
            if (e != null && !e.isEmpty()) {
                bpVar.f2456c.put(str3, e);
            }
        }
        m19779b();
    }

    /* renamed from: b */
    public final void m19778b(byte[] bArr, String str, String str2) {
        String str3 = this.f2424b + str + "_" + str2;
        C1076bo boVar = new C1076bo(bArr);
        String str4 = boVar.f2449a;
        C1076bo.m19773b(str4).m19302a(boVar);
        C1150cy.m19609a(5, this.f2423a, "Saving Block File " + str4 + " at " + C1038b.m19815a().getFileStreamPath(C1076bo.m19774a(str4)));
        this.f2427f.m19771a(boVar, str3);
    }

    /* renamed from: a */
    public final void m19783a(AbstractC1067bm bmVar) {
        this.f2425d = bmVar;
    }

    /* renamed from: a */
    public final void m19780a(final byte[] bArr, final String str, final String str2) {
        if (bArr == null || bArr.length == 0) {
            C1150cy.m19609a(6, this.f2423a, "Report that has to be sent is EMPTY or NULL");
            return;
        }
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bn.2
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                AbstractC1068bn.this.m19778b(bArr, str, str2);
            }
        });
        m19779b();
    }

    /* renamed from: a */
    public static /* synthetic */ String m19781a(String str) {
        if (str != null && str.contains("<body>") && str.contains("</body>")) {
            return str.substring(str.indexOf("<body>") + 6, str.indexOf("</body>"));
        }
        StringBuilder sb = new StringBuilder("Can not parse http error message: ");
        if (str == null) {
            str = "NULL";
        }
        sb.append(str);
        return sb.toString();
    }
}
