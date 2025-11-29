package com.tencent.bugly.proguard;

import com.tencent.open.SocialConstants;
import java.util.HashMap;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.ap */
/* loaded from: classes.dex */
public final class C3938ap extends AbstractC3951k implements Cloneable {

    /* renamed from: o */
    private static /* synthetic */ boolean f18462o = !C3938ap.class.desiredAssertionStatus();

    /* renamed from: m */
    private static C3937ao f18460m = new C3937ao();

    /* renamed from: n */
    private static Map<String, String> f18461n = new HashMap();

    /* renamed from: a */
    public boolean f18463a = true;

    /* renamed from: b */
    public boolean f18464b = true;

    /* renamed from: c */
    public boolean f18465c = true;

    /* renamed from: d */
    public String f18466d = "";

    /* renamed from: e */
    public String f18467e = "";

    /* renamed from: f */
    public C3937ao f18468f = null;

    /* renamed from: g */
    public Map<String, String> f18469g = null;

    /* renamed from: h */
    public long f18470h = 0;

    /* renamed from: j */
    private String f18472j = "";

    /* renamed from: k */
    private String f18473k = "";

    /* renamed from: l */
    private int f18474l = 0;

    /* renamed from: i */
    public int f18471i = 0;

    static {
        f18461n.put("", "");
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        C3938ap apVar = (C3938ap) obj;
        return C3952l.m5954a(this.f18463a, apVar.f18463a) && C3952l.m5954a(this.f18464b, apVar.f18464b) && C3952l.m5954a(this.f18465c, apVar.f18465c) && C3952l.m5956a(this.f18466d, apVar.f18466d) && C3952l.m5956a(this.f18467e, apVar.f18467e) && C3952l.m5956a(this.f18468f, apVar.f18468f) && C3952l.m5956a(this.f18469g, apVar.f18469g) && C3952l.m5957a(this.f18470h, apVar.f18470h) && C3952l.m5956a(this.f18472j, apVar.f18472j) && C3952l.m5956a(this.f18473k, apVar.f18473k) && C3952l.m5958a(this.f18474l, apVar.f18474l) && C3952l.m5958a(this.f18471i, apVar.f18471i);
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
            if (f18462o) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5960a(C3950j jVar) {
        jVar.m5965a(this.f18463a, 0);
        jVar.m5965a(this.f18464b, 1);
        jVar.m5965a(this.f18465c, 2);
        String str = this.f18466d;
        if (str != null) {
            jVar.m5969a(str, 3);
        }
        String str2 = this.f18467e;
        if (str2 != null) {
            jVar.m5969a(str2, 4);
        }
        C3937ao aoVar = this.f18468f;
        if (aoVar != null) {
            jVar.m5972a((AbstractC3951k) aoVar, 5);
        }
        Map<String, String> map = this.f18469g;
        if (map != null) {
            jVar.m5967a((Map) map, 6);
        }
        jVar.m5973a(this.f18470h, 7);
        String str3 = this.f18472j;
        if (str3 != null) {
            jVar.m5969a(str3, 8);
        }
        String str4 = this.f18473k;
        if (str4 != null) {
            jVar.m5969a(str4, 9);
        }
        jVar.m5974a(this.f18474l, 10);
        jVar.m5974a(this.f18471i, 11);
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5961a(C3948i iVar) {
        boolean z = this.f18463a;
        this.f18463a = iVar.m5997a(0, true);
        boolean z2 = this.f18464b;
        this.f18464b = iVar.m5997a(1, true);
        boolean z3 = this.f18465c;
        this.f18465c = iVar.m5997a(2, true);
        this.f18466d = iVar.m5986b(3, false);
        this.f18467e = iVar.m5986b(4, false);
        this.f18468f = (C3937ao) iVar.m5994a((AbstractC3951k) f18460m, 5, false);
        this.f18469g = (Map) iVar.m5993a((C3948i) f18461n, 6, false);
        this.f18470h = iVar.m5996a(this.f18470h, 7, false);
        this.f18472j = iVar.m5986b(8, false);
        this.f18473k = iVar.m5986b(9, false);
        this.f18474l = iVar.m5998a(this.f18474l, 10, false);
        this.f18471i = iVar.m5998a(this.f18471i, 11, false);
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5959a(StringBuilder sb, int i) {
        C3947h hVar = new C3947h(sb, i);
        hVar.m6007a(this.f18463a, "enable");
        hVar.m6007a(this.f18464b, "enableUserInfo");
        hVar.m6007a(this.f18465c, "enableQuery");
        hVar.m6010a(this.f18466d, SocialConstants.PARAM_URL);
        hVar.m6010a(this.f18467e, "expUrl");
        hVar.m6013a((AbstractC3951k) this.f18468f, "security");
        hVar.m6009a((Map) this.f18469g, "valueMap");
        hVar.m6014a(this.f18470h, "strategylastUpdateTime");
        hVar.m6010a(this.f18472j, "httpsUrl");
        hVar.m6010a(this.f18473k, "httpsExpUrl");
        hVar.m6015a(this.f18474l, "eventRecordCount");
        hVar.m6015a(this.f18471i, "eventTimeInterval");
    }
}
