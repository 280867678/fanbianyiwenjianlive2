package com.flurry.sdk;

import com.flurry.sdk.bq;
import com.flurry.sdk.ex;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class bn extends f {

    /* renamed from: a  reason: collision with root package name */
    public final String f1651a;

    /* renamed from: d  reason: collision with root package name */
    public bm f1653d;

    /* renamed from: f  reason: collision with root package name */
    public bp f1655f;

    /* renamed from: e  reason: collision with root package name */
    public Set<String> f1654e = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    public av f1656g = n.a().f2324b;

    /* renamed from: h  reason: collision with root package name */
    public o<au> f1657h = new o<au>() { // from class: com.flurry.sdk.bn.1
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(au auVar) {
            au auVar2 = auVar;
            String str = bn.this.f1651a;
            cy.c(str, "NetworkAvailabilityChanged : NetworkAvailable = " + auVar2.f1526a);
            if (auVar2.f1526a) {
                bn.this.b();
            }
        }
    };

    /* renamed from: b  reason: collision with root package name */
    public String f1652b = "AnalyticsData_";

    public bn(String str, String str2) {
        super(str2, ex.a(ex.a.REPORTS));
        this.f1651a = str2;
        this.f1656g.subscribe(this.f1657h);
        this.f1655f = new bp(str);
    }

    private boolean e() {
        return f() <= 5;
    }

    private int f() {
        return this.f1654e.size();
    }

    public abstract void a(int i2, String str, String str2);

    public final void b() {
        runAsync(new eb() { // from class: com.flurry.sdk.bn.3
            @Override // com.flurry.sdk.eb
            public final void a() {
                bn.this.c();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [byte[], RequestObjectType] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.sdk.bn.c():void");
    }

    public abstract String d();

    public final void a() {
        final bp bpVar = this.f1655f;
        String str = bpVar.f1683b;
        ArrayList<String> arrayList = new ArrayList();
        File fileStreamPath = b.a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        cy.a(5, "FlurryDataSenderIndex", "isOldIndexFilePresent: for " + str + fileStreamPath.exists());
        if (fileStreamPath.exists()) {
            List<String> a2 = bpVar.a(str);
            if (a2 != null && a2.size() > 0) {
                arrayList.addAll(a2);
                for (String str2 : arrayList) {
                    bpVar.b(str2);
                }
            }
            bp.c(str);
        } else {
            List<bq> list = (List) new l(b.a().getFileStreamPath(bp.d(bpVar.f1683b)), str, 1, new dv<List<bq>>() { // from class: com.flurry.sdk.bp.1
                @Override // com.flurry.sdk.dv
                public final ds<List<bq>> a(int i2) {
                    return new dr(new bq.a());
                }
            }).a();
            if (list == null) {
                cy.c("FlurryDataSenderIndex", "New main file also not found. returning..");
                b();
            }
            for (bq bqVar : list) {
                arrayList.add(bqVar.f1690a);
            }
        }
        for (String str3 : arrayList) {
            List<String> e2 = bpVar.e(str3);
            if (e2 != null && !e2.isEmpty()) {
                bpVar.f1684c.put(str3, e2);
            }
        }
        b();
    }

    public final void b(byte[] bArr, String str, String str2) {
        String str3 = this.f1652b + str + "_" + str2;
        bo boVar = new bo(bArr);
        String str4 = boVar.f1677a;
        bo.b(str4).a(boVar);
        cy.a(5, this.f1651a, "Saving Block File " + str4 + " at " + b.a().getFileStreamPath(bo.a(str4)));
        this.f1655f.a(boVar, str3);
    }

    public final void a(bm bmVar) {
        this.f1653d = bmVar;
    }

    public final void a(final byte[] bArr, final String str, final String str2) {
        if (bArr == null || bArr.length == 0) {
            cy.a(6, this.f1651a, "Report that has to be sent is EMPTY or NULL");
            return;
        }
        runAsync(new eb() { // from class: com.flurry.sdk.bn.2
            @Override // com.flurry.sdk.eb
            public final void a() {
                bn.this.b(bArr, str, str2);
            }
        });
        b();
    }

    public static /* synthetic */ String a(String str) {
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
