package com.flurry.sdk;

import com.flurry.sdk.C1087bq;
import com.flurry.sdk.C1156dd;
import com.flurry.sdk.C1161df;
import com.flurry.sdk.C1222ex;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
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
    */
    public final void m19777c() {
        if (!C1117c.m19702a()) {
            C1150cy.m19609a(5, this.f2423a, "Reports were not sent! No Internet connection!");
            return;
        }
        List<String> a = this.f2427f.m19772a();
        if (a.isEmpty()) {
            C1150cy.m19609a(4, this.f2423a, "No more reports to send.");
            return;
        }
        for (final String str : a) {
            if (m19776e()) {
                List<String> f = this.f2427f.m19762f(str);
                String str2 = this.f2423a;
                C1150cy.m19609a(4, str2, "Number of not sent blocks = " + f.size());
                for (final String str3 : f) {
                    if (!this.f2426e.contains(str3)) {
                        if (m19776e()) {
                            C1076bo a2 = C1076bo.m19773b(str3).m19303a();
                            if (a2 == null) {
                                C1150cy.m19609a(6, this.f2423a, "Internal ERROR! Cannot read!");
                                this.f2427f.m19769a(str3, str);
                            } else {
                                ?? r6 = a2.f2450b;
                                if (r6 == 0 || r6.length == 0) {
                                    C1150cy.m19609a(6, this.f2423a, "Internal ERROR! Report is empty!");
                                    this.f2427f.m19769a(str3, str);
                                } else {
                                    C1150cy.m19609a(5, this.f2423a, "Reading block info ".concat(String.valueOf(str3)));
                                    this.f2426e.add(str3);
                                    final String d = mo19758d();
                                    String str4 = this.f2423a;
                                    C1150cy.m19609a(4, str4, "FlurryDataSender: start upload data with id = " + str3 + " to " + d);
                                    C1156dd ddVar = new C1156dd();
                                    ddVar.f2649f = d;
                                    ddVar.f2760p = 100000;
                                    ddVar.f2650g = C1161df.EnumC1164a.kPost;
                                    ddVar.m19568a("Content-Type", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
                                    ddVar.m19568a("X-Flurry-Api-Key", C1063bi.m19795a().m19794b());
                                    ddVar.f2636c = new C1184do();
                                    ddVar.f2637d = new C1191dt();
                                    ddVar.f2635b = r6;
                                    C0979ac acVar = C1415n.m19299a().f3191h;
                                    ddVar.f2657n = acVar != null && acVar.f2171e;
                                    ddVar.f2634a = new C1156dd.AbstractC1158a<byte[], String>() { // from class: com.flurry.sdk.bn.4
                                        @Override // com.flurry.sdk.C1156dd.AbstractC1158a
                                        /* renamed from: a */
                                        public final /* synthetic */ void mo19487a(C1156dd<byte[], String> ddVar2, String str5) {
                                            final String str6 = str5;
                                            final int i = ddVar2.f2656m;
                                            if (i != 200) {
                                                AbstractC1068bn.this.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bn.4.1
                                                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                                                    /* renamed from: a */
                                                    public final void mo19295a() throws Exception {
                                                        AbstractC1068bn.this.mo19759a(i, AbstractC1068bn.m19781a(str6), str3);
                                                    }
                                                });
                                            }
                                            if ((i < 200 || i >= 300) && i != 400) {
                                                String str7 = AbstractC1068bn.this.f2423a;
                                                C1150cy.m19594e(str7, "Analytics report sent with error " + d);
                                                final AbstractC1068bn bnVar = AbstractC1068bn.this;
                                                final String str8 = str3;
                                                bnVar.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bn.6
                                                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                                                    /* renamed from: a */
                                                    public final void mo19295a() {
                                                        AbstractC1067bm bmVar = AbstractC1068bn.this.f2425d;
                                                        if (bmVar != null) {
                                                            bmVar.mo19469b();
                                                        }
                                                        if (!AbstractC1068bn.this.f2426e.remove(str8)) {
                                                            String str9 = AbstractC1068bn.this.f2423a;
                                                            C1150cy.m19609a(6, str9, "Internal error. Block with id = " + str8 + " was not in progress state");
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            String str9 = AbstractC1068bn.this.f2423a;
                                            C1150cy.m19594e(str9, "Analytics report sent to " + d);
                                            String str10 = AbstractC1068bn.this.f2423a;
                                            C1150cy.m19609a(3, str10, "FlurryDataSender: report " + str3 + " sent. HTTP response: " + i);
                                            String str11 = AbstractC1068bn.this.f2423a;
                                            StringBuilder sb = new StringBuilder("FlurryDataSender:");
                                            sb.append(AbstractC1068bn.m19781a(str6));
                                            C1150cy.m19609a(3, str11, sb.toString());
                                            if (str6 != null) {
                                                C1150cy.m19609a(3, AbstractC1068bn.this.f2423a, "HTTP response: ".concat(String.valueOf(str6)));
                                            }
                                            final AbstractC1068bn bnVar2 = AbstractC1068bn.this;
                                            final String str12 = str3;
                                            final String str13 = str;
                                            bnVar2.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bn.5
                                                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                                                /* renamed from: a */
                                                public final void mo19295a() {
                                                    AbstractC1067bm bmVar = AbstractC1068bn.this.f2425d;
                                                    if (bmVar != null) {
                                                        if (i == 200) {
                                                            bmVar.mo19470a();
                                                        } else {
                                                            bmVar.mo19469b();
                                                        }
                                                    }
                                                    if (!AbstractC1068bn.this.f2427f.m19769a(str12, str13)) {
                                                        String str14 = AbstractC1068bn.this.f2423a;
                                                        C1150cy.m19609a(6, str14, "Internal error. Block wasn't deleted with id = " + str12);
                                                    }
                                                    if (!AbstractC1068bn.this.f2426e.remove(str12)) {
                                                        String str15 = AbstractC1068bn.this.f2423a;
                                                        C1150cy.m19609a(6, str15, "Internal error. Block with id = " + str12 + " was not in progress state");
                                                    }
                                                }
                                            });
                                            AbstractC1068bn.this.m19779b();
                                        }
                                    };
                                    C1140ct.m19622a().m19615a(this, ddVar);
                                }
                            }
                        }
                    }
                }
            } else {
                return;
            }
        }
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
