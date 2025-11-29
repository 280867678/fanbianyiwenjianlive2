package com;

/* compiled from: ۢۢۢۖۢۢۢۢۢۖۖۢۢۢۖۢۖۖۖۢۢۢۢۖۖۢۖۢۢۖ */
/* renamed from: com.gG */
/* loaded from: classes6.dex */
public class C5176gG {

    /* renamed from: a */
    public C4490dd f15404a;

    /* renamed from: b */
    public String f15405b;

    /* renamed from: c */
    public C3965cf f15406c;

    /* renamed from: d */
    public AbstractC7607hr f15407d;

    /* renamed from: e */
    public Object f15408e;

    public C5176gG() {
        this.f15405b = "GET";
        this.f15406c = new C3965cf();
    }

    public C5176gG(C5177gH gHVar) {
        this.f15404a = gHVar.f15409a;
        this.f15405b = gHVar.f15410b;
        this.f15407d = gHVar.f15412d;
        this.f15408e = gHVar.f15413e;
        this.f15406c = gHVar.f15411c.m57190a();
    }

    /* renamed from: a */
    public C5176gG m52386a(C4490dd ddVar) {
        if (ddVar != null) {
            this.f15404a = ddVar;
            return this;
        }
        throw new NullPointerException("url == null");
    }

    /* renamed from: a */
    public C5176gG m52384a(String str, AbstractC7607hr hrVar) {
        if (str == null) {
            throw new NullPointerException("method == null");
        } else if (str.length() == 0) {
            throw new IllegalArgumentException("method.length() == 0");
        } else if (hrVar != null && !C11458rl.m33493b(str)) {
            throw new IllegalArgumentException("method " + str + " must not have a request body.");
        } else if (hrVar != null || !C11458rl.m33489c(str)) {
            this.f15405b = str;
            this.f15407d = hrVar;
            return this;
        } else {
            throw new IllegalArgumentException("method " + str + " must have a request body.");
        }
    }

    /* renamed from: a */
    public C5176gG m52383a(String str, String str2) {
        C3965cf cfVar = this.f15406c;
        cfVar.m57191b(str, str2);
        cfVar.m57193a(str);
        cfVar.f11649a.add(str);
        cfVar.f11649a.add(str2.trim());
        return this;
    }

    /* renamed from: a */
    public C5177gH m52387a() {
        if (this.f15404a != null) {
            return new C5177gH(this);
        }
        throw new IllegalStateException("url == null");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.C5176gG m52385a(java.lang.String r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L5a
            r1 = 1
            r2 = 0
            r4 = 0
            r5 = 3
            java.lang.String r3 = "ws:"
            r0 = r9
            boolean r0 = r0.regionMatches(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L17
            java.lang.String r0 = "http:"
            java.lang.StringBuilder r0 = com.C7565hQ.m44562a(r0)
            r1 = 3
            goto L2b
        L17:
            r3 = 1
            r4 = 0
            r6 = 0
            r7 = 4
            java.lang.String r5 = "wss:"
            r2 = r9
            boolean r0 = r2.regionMatches(r3, r4, r5, r6, r7)
            if (r0 == 0) goto L36
            java.lang.String r0 = "https:"
            java.lang.StringBuilder r0 = com.C7565hQ.m44562a(r0)
            r1 = 4
        L2b:
            java.lang.String r9 = r9.substring(r1)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
        L36:
            com.dc r0 = new com.dc
            r0.<init>()
            r1 = 0
            com.db r2 = r0.m55579a(r1, r9)
            com.db r3 = com.EnumC4488db.SUCCESS
            if (r2 != r3) goto L48
            com.dd r1 = r0.m55580a()
        L48:
            if (r1 == 0) goto L4e
            r8.m52386a(r1)
            return r8
        L4e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "unexpected url: "
            java.lang.String r9 = com.C7565hQ.m44560a(r1, r9)
            r0.<init>(r9)
            throw r0
        L5a:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            java.lang.String r0 = "url == null"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C5176gG.m52385a(java.lang.String):com.gG");
    }
}
