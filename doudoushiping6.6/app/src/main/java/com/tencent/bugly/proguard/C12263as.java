package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.as */
/* loaded from: classes5.dex */
public final class C12263as extends AbstractC12276k implements Cloneable {

    /* renamed from: o */
    private static /* synthetic */ boolean f41797o = !C12263as.class.desiredAssertionStatus();

    /* renamed from: m */
    private static C12262ar f41795m = new C12262ar();

    /* renamed from: n */
    private static Map<String, String> f41796n = new HashMap();

    /* renamed from: a */
    public boolean f41798a = true;

    /* renamed from: b */
    public boolean f41799b = true;

    /* renamed from: c */
    public boolean f41800c = true;

    /* renamed from: d */
    public String f41801d = "";

    /* renamed from: e */
    public String f41802e = "";

    /* renamed from: f */
    public C12262ar f41803f = null;

    /* renamed from: g */
    public Map<String, String> f41804g = null;

    /* renamed from: h */
    public long f41805h = 0;

    /* renamed from: j */
    private String f41807j = "";

    /* renamed from: k */
    private String f41808k = "";

    /* renamed from: l */
    private int f41809l = 0;

    /* renamed from: i */
    public int f41806i = 0;

    static {
        f41796n.put("", "");
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        C12263as asVar = (C12263as) obj;
        return C12277l.m30678a(this.f41798a, asVar.f41798a) && C12277l.m30678a(this.f41799b, asVar.f41799b) && C12277l.m30678a(this.f41800c, asVar.f41800c) && C12277l.m30680a(this.f41801d, asVar.f41801d) && C12277l.m30680a(this.f41802e, asVar.f41802e) && C12277l.m30680a(this.f41803f, asVar.f41803f) && C12277l.m30680a(this.f41804g, asVar.f41804g) && C12277l.m30681a(this.f41805h, asVar.f41805h) && C12277l.m30680a(this.f41807j, asVar.f41807j) && C12277l.m30680a(this.f41808k, asVar.f41808k) && C12277l.m30682a(this.f41809l, asVar.f41809l) && C12277l.m30682a(this.f41806i, asVar.f41806i);
    }

    public final int hashCode() {
        try {
            throw new Exception("Need define key first!");
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (f41797o) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30684a(C12275j jVar) {
        jVar.m30689a(this.f41798a, 0);
        jVar.m30689a(this.f41799b, 1);
        jVar.m30689a(this.f41800c, 2);
        String str = this.f41801d;
        if (str != null) {
            jVar.m30693a(str, 3);
        }
        String str2 = this.f41802e;
        if (str2 != null) {
            jVar.m30693a(str2, 4);
        }
        C12262ar arVar = this.f41803f;
        if (arVar != null) {
            jVar.m30696a((AbstractC12276k) arVar, 5);
        }
        Map<String, String> map = this.f41804g;
        if (map != null) {
            jVar.m30691a((Map) map, 6);
        }
        jVar.m30697a(this.f41805h, 7);
        String str3 = this.f41807j;
        if (str3 != null) {
            jVar.m30693a(str3, 8);
        }
        String str4 = this.f41808k;
        if (str4 != null) {
            jVar.m30693a(str4, 9);
        }
        jVar.m30698a(this.f41809l, 10);
        jVar.m30698a(this.f41806i, 11);
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30685a(C12273i iVar) {
        boolean z = this.f41798a;
        this.f41798a = iVar.m30721a(0, true);
        boolean z2 = this.f41799b;
        this.f41799b = iVar.m30721a(1, true);
        boolean z3 = this.f41800c;
        this.f41800c = iVar.m30721a(2, true);
        this.f41801d = iVar.m30710b(3, false);
        this.f41802e = iVar.m30710b(4, false);
        this.f41803f = (C12262ar) iVar.m30718a((AbstractC12276k) f41795m, 5, false);
        this.f41804g = (Map) iVar.m30717a((C12273i) f41796n, 6, false);
        this.f41805h = iVar.m30720a(this.f41805h, 7, false);
        this.f41807j = iVar.m30710b(8, false);
        this.f41808k = iVar.m30710b(9, false);
        this.f41809l = iVar.m30722a(this.f41809l, 10, false);
        this.f41806i = iVar.m30722a(this.f41806i, 11, false);
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30683a(StringBuilder sb, int i) {
        C12272h hVar = new C12272h(sb, i);
        hVar.m30731a(this.f41798a, "enable");
        hVar.m30731a(this.f41799b, "enableUserInfo");
        hVar.m30731a(this.f41800c, "enableQuery");
        hVar.m30734a(this.f41801d, "url");
        hVar.m30734a(this.f41802e, "expUrl");
        hVar.m30737a((AbstractC12276k) this.f41803f, "security");
        hVar.m30733a((Map) this.f41804g, "valueMap");
        hVar.m30738a(this.f41805h, "strategylastUpdateTime");
        hVar.m30734a(this.f41807j, "httpsUrl");
        hVar.m30734a(this.f41808k, "httpsExpUrl");
        hVar.m30739a(this.f41809l, "eventRecordCount");
        hVar.m30739a(this.f41806i, "eventTimeInterval");
    }
}
