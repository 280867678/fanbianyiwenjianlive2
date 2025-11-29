package tencent.p558r7;

import android.text.TextUtils;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import tencent.p465o7.C3687b5;
import tencent.p465o7.C3705c8;
import tencent.p465o7.C3797ia;
import tencent.p465o7.C3805j3;
import tencent.p465o7.C3820k3;
import tencent.p465o7.C3835l3;
import tencent.p465o7.C3850m3;
import tencent.p465o7.C3865n3;
import tencent.p465o7.C3919qc;
import tencent.p465o7.C3920qd;
import tencent.p465o7.C3923r1;
import tencent.p465o7.C3925r3;
import tencent.p465o7.C3935rd;
import tencent.p465o7.C3997w0;
import tencent.p465o7.C4044z4;
import tencent.p643u.ArrayMap;
import tencent.p643u.C5538f;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.a5 */
/* loaded from: classes.dex */
public final class C4769a5 extends AbstractC5026v9 implements AbstractC4824f {

    /* renamed from: d */
    public final Map f18644d = new ArrayMap();

    /* renamed from: e */
    public final Map f18645e = new ArrayMap();

    /* renamed from: f */
    public final Map f18646f = new ArrayMap();

    /* renamed from: g */
    public final Map f18647g = new ArrayMap();

    /* renamed from: h */
    public final Map f18648h = new ArrayMap();

    /* renamed from: l */
    public final Map f18652l = new ArrayMap();

    /* renamed from: m */
    public final Map f18653m = new ArrayMap();

    /* renamed from: n */
    public final Map f18654n = new ArrayMap();

    /* renamed from: i */
    public final Map f18649i = new ArrayMap();

    /* renamed from: j */
    public final C5538f f18650j = new C5045x4(this);

    /* renamed from: k */
    public final C5057y4 f18651k = new C5057y4(this);

    public C4769a5(C4859ha haVar) {
        super(haVar);
    }

    /* renamed from: p */
    public static final Map m4372p(C3865n3 n3Var) {
        ArrayMap aVar = new ArrayMap();
        for (C3925r3 r3Var : n3Var.m5847E()) {
            aVar.put(r3Var.m5765t(), r3Var.m5764u());
        }
        return aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x03a3, code lost:
        r3 = r20;
        r1 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x03ab, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x03ac, code lost:
        r6.f18755a.mo4174d().f19578f.m3907c("Error storing event filter. appId", tencent.p558r7.C5068z3.m3890t(r28), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x03bf, code lost:
        r0 = r0.m5767z().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x03cb, code lost:
        if (r0.hasNext() == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x03cd, code lost:
        r1 = (tencent.p465o7.C3685b3) r0.next();
        r6.m3916i();
        r6.mo4266h();
        tencent.p681v6.C5817h0.m2436n(r28);
        java.util.Objects.requireNonNull(r1, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x03e7, code lost:
        if (android.text.TextUtils.isEmpty(r1.m6389w()) == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x03e9, code lost:
        r0 = r6.f18755a.mo4174d().f19581i;
        r5 = tencent.p558r7.C5068z3.m3890t(r28);
        r8 = java.lang.Integer.valueOf(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x03ff, code lost:
        if (r1.m6395B() == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0401, code lost:
        r1 = java.lang.Integer.valueOf(r1.m6393s());
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x040a, code lost:
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x040b, code lost:
        r0.m3906d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r5, r8, java.lang.String.valueOf(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0414, code lost:
        r12 = r1.m5991i();
        r13 = new android.content.ContentValues();
        r13.put(r3, r28);
        r0 = r0;
        r13.put("audience_id", java.lang.Integer.valueOf(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x042d, code lost:
        if (r1.m6395B() == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x042f, code lost:
        r0 = java.lang.Integer.valueOf(r1.m6393s());
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0438, code lost:
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0439, code lost:
        r13.put("filter_id", r0);
        r3 = r3;
        r13.put("property_name", r1.m6389w());
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x044b, code lost:
        if (r1.m6394C() == false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x044d, code lost:
        r0 = java.lang.Boolean.valueOf(r1.m6396A());
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0456, code lost:
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0457, code lost:
        r13.put("session_scoped", r0);
        r13.put("data", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0469, code lost:
        if (r6.m4089A().insertWithOnConflict("property_filters", null, r13, 5) != (-1)) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x046b, code lost:
        r6.f18755a.mo4174d().f19578f.m3908b("Failed to insert property filter (got -1). appId", tencent.p558r7.C5068z3.m3890t(r28));
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0483, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0484, code lost:
        r6.f18755a.mo4174d().f19578f.m3907c("Error storing property filter. appId", tencent.p558r7.C5068z3.m3890t(r28), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0495, code lost:
        r6.m3916i();
        r6.mo4266h();
        tencent.p681v6.C5817h0.m2436n(r28);
        r0 = r6.m4089A();
        r8 = r17;
        r0.delete("property_filters", r8, new java.lang.String[]{r28, java.lang.String.valueOf(r11)});
        r0.delete(r20, r8, new java.lang.String[]{r28, java.lang.String.valueOf(r11)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x04c2, code lost:
        r8 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x04c4, code lost:
        r17 = r8;
        r19 = r9;
        r3 = r20;
        r1 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0667, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x02a5, code lost:
        r12 = r0.m5767z().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x02b1, code lost:
        if (r12.hasNext() == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x02bd, code lost:
        if (((tencent.p465o7.C3685b3) r12.next()).m6395B() != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x02bf, code lost:
        r6.f18755a.mo4174d().f19581i.m3907c("Property filter with no ID. Audience definition ignored. appId, audienceId", tencent.p558r7.C5068z3.m3890t(r28), java.lang.Integer.valueOf(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02d8, code lost:
        r12 = r0.m5768y().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02e4, code lost:
        r20 = r3;
        r3 = "app_id";
        r23 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x02f4, code lost:
        if (r12.hasNext() == false) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x02f6, code lost:
        r13 = (tencent.p465o7.C3954t2) r12.next();
        r6.m3916i();
        r6.mo4266h();
        tencent.p681v6.C5817h0.m2436n(r28);
        java.util.Objects.requireNonNull(r13, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0310, code lost:
        if (android.text.TextUtils.isEmpty(r13.m5698y()) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0312, code lost:
        r0 = r6.f18755a.mo4174d().f19581i;
        r3 = tencent.p558r7.C5068z3.m3890t(r28);
        r5 = java.lang.Integer.valueOf(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0328, code lost:
        if (r13.m5706G() == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x032a, code lost:
        r8 = java.lang.Integer.valueOf(r13.m5703t());
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0333, code lost:
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0334, code lost:
        r0.m3906d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r3, r5, java.lang.String.valueOf(r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x033d, code lost:
        r1 = r13.m5991i();
        r12 = r12;
        r12 = new android.content.ContentValues();
        r12.put(r3, r28);
        r12.put("audience_id", java.lang.Integer.valueOf(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0356, code lost:
        if (r13.m5706G() == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0358, code lost:
        r3 = java.lang.Integer.valueOf(r13.m5703t());
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0361, code lost:
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0362, code lost:
        r12.put("filter_id", r3);
        r12.put("event_name", r13.m5698y());
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0372, code lost:
        if (r13.m5705H() == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0374, code lost:
        r3 = java.lang.Boolean.valueOf(r13.m5708E());
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x037d, code lost:
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x037e, code lost:
        r12.put("session_scoped", r3);
        r12.put("data", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0390, code lost:
        if (r6.m4089A().insertWithOnConflict(r20, null, r12, 5) != (-1)) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0392, code lost:
        r6.f18755a.mo4174d().f19578f.m3908b("Failed to insert event filter (got -1). appId", tencent.p558r7.C5068z3.m3890t(r28));
     */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m4383A(java.lang.String r28, byte[] r29, java.lang.String r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 1652
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4769a5.m4383A(java.lang.String, byte[], java.lang.String, java.lang.String):boolean");
    }

    /* renamed from: B */
    public final boolean m4382B(String str) {
        mo4266h();
        m4374n(str);
        return this.f18645e.get(str) != null && ((Set) this.f18645e.get(str)).contains("app_instance_id");
    }

    /* renamed from: C */
    public final boolean m4381C(String str) {
        mo4266h();
        m4374n(str);
        return this.f18645e.get(str) != null && (((Set) this.f18645e.get(str)).contains("device_model") || ((Set) this.f18645e.get(str)).contains("device_info"));
    }

    /* renamed from: D */
    public final boolean m4380D(String str) {
        mo4266h();
        m4374n(str);
        return this.f18645e.get(str) != null && ((Set) this.f18645e.get(str)).contains("enhanced_user_id");
    }

    /* renamed from: E */
    public final boolean m4379E(String str) {
        mo4266h();
        m4374n(str);
        return this.f18645e.get(str) != null && ((Set) this.f18645e.get(str)).contains("google_signals");
    }

    /* renamed from: F */
    public final boolean m4378F(String str) {
        mo4266h();
        m4374n(str);
        return this.f18645e.get(str) != null && (((Set) this.f18645e.get(str)).contains(UMCommonContent.f4386x) || ((Set) this.f18645e.get(str)).contains("device_info"));
    }

    /* renamed from: G */
    public final boolean m4377G(String str) {
        mo4266h();
        m4374n(str);
        return this.f18645e.get(str) != null && ((Set) this.f18645e.get(str)).contains("user_id");
    }

    @Override // tencent.p558r7.AbstractC4824f
    /* renamed from: b */
    public final String mo4269b(String str, String str2) {
        mo4266h();
        m4374n(str);
        Map map = (Map) this.f18644d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // tencent.p558r7.AbstractC5026v9
    /* renamed from: k */
    public final boolean mo3914k() {
        return false;
    }

    /* renamed from: l */
    public final C3865n3 m4376l(String str, byte[] bArr) {
        if (bArr == null) {
            return C3865n3.m5835y();
        }
        try {
            C3865n3 n3Var = (C3865n3) ((C3850m3) C4883ja.m4147B(C3865n3.m5837w(), bArr)).m5789i();
            C5044x3 x3Var = this.f18755a.mo4174d().f19586n;
            String str2 = null;
            Long valueOf = n3Var.m5842J() ? Long.valueOf(n3Var.m5839u()) : null;
            if (n3Var.m5843I()) {
                str2 = n3Var.m5834z();
            }
            x3Var.m3907c("Parsed config. version, gmp_app_id", valueOf, str2);
            return n3Var;
        } catch (RuntimeException e) {
            this.f18755a.mo4174d().f19581i.m3907c("Unable to merge remote config. appId", C5068z3.m3890t(str), e);
            return C3865n3.m5835y();
        } catch (C3705c8 e2) {
            this.f18755a.mo4174d().f19581i.m3907c("Unable to merge remote config. appId", C5068z3.m3890t(str), e2);
            return C3865n3.m5835y();
        }
    }

    /* renamed from: m */
    public final void m4375m(String str, C3850m3 m3Var) {
        HashSet hashSet = new HashSet();
        ArrayMap aVar = new ArrayMap();
        ArrayMap aVar2 = new ArrayMap();
        ArrayMap aVar3 = new ArrayMap();
        C3919qc.m5779b();
        if (this.f18755a.f18955g.m4241v(null, C4924n3.f19209z0)) {
            for (C3805j3 j3Var : Collections.unmodifiableList(((C3865n3) m3Var.f16029b).m5849C())) {
                hashSet.add(j3Var.m6109t());
            }
        }
        for (int i = 0; i < ((C3865n3) m3Var.f16029b).m5840t(); i++) {
            C3820k3 k3Var = (C3820k3) ((C3865n3) m3Var.f16029b).m5838v(i).m5667k();
            if (TextUtils.isEmpty(k3Var.m6094m())) {
                this.f18755a.mo4174d().f19581i.m3909a("EventConfig contained null event name");
            } else {
                String m = k3Var.m6094m();
                String b = C4831f6.m4257b(k3Var.m6094m());
                if (!TextUtils.isEmpty(b)) {
                    if (k3Var.f16030c) {
                        k3Var.m5787k();
                        k3Var.f16030c = false;
                    }
                    C3835l3.m6070v((C3835l3) k3Var.f16029b, b);
                    if (m3Var.f16030c) {
                        m3Var.m5787k();
                        m3Var.f16030c = false;
                    }
                    C3865n3.m5846F((C3865n3) m3Var.f16029b, i, (C3835l3) k3Var.m5789i());
                }
                if (((C3835l3) k3Var.f16029b).m6067y() && ((C3835l3) k3Var.f16029b).m6069w()) {
                    aVar.put(m, Boolean.TRUE);
                }
                if (((C3835l3) k3Var.f16029b).m6066z() && ((C3835l3) k3Var.f16029b).m6068x()) {
                    aVar2.put(k3Var.m6094m(), Boolean.TRUE);
                }
                if (((C3835l3) k3Var.f16029b).m6074A()) {
                    if (k3Var.m6095l() < 2 || k3Var.m6095l() > 65535) {
                        this.f18755a.mo4174d().f19581i.m3907c("Invalid sampling rate. Event name, sample rate", k3Var.m6094m(), Integer.valueOf(k3Var.m6095l()));
                    } else {
                        aVar3.put(k3Var.m6094m(), Integer.valueOf(k3Var.m6095l()));
                    }
                }
            }
        }
        this.f18645e.put(str, hashSet);
        this.f18646f.put(str, aVar);
        this.f18647g.put(str, aVar2);
        this.f18649i.put(str, aVar3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x009f, code lost:
        if (r2 == null) goto L27;
     */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0124: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:34:0x0124 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0127  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4374n(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4769a5.m4374n(java.lang.String):void");
    }

    /* renamed from: o */
    public final void m4373o(final String str, C3865n3 n3Var) {
        if (n3Var.m5841s() != 0) {
            this.f18755a.mo4174d().f19586n.m3908b("EES programs found", Integer.valueOf(n3Var.m5841s()));
            C3687b5 b5Var = (C3687b5) n3Var.m5848D().get(0);
            try {
                C3997w0 w0Var = new C3997w0();
                w0Var.f16118a.f15710d.f16124a.put("internal.remoteConfig", new Callable() { // from class: tencent.r7.u4
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return new C3797ia("internal.remoteConfig", new C5069z4(C4769a5.this, str));
                    }
                });
                w0Var.f16118a.f15710d.f16124a.put("internal.appMetadata", new Callable() { // from class: tencent.r7.w4
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        final C4769a5 a5Var = C4769a5.this;
                        final String str2 = str;
                        return new C3935rd(new Callable() { // from class: tencent.r7.v4
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                C4769a5 a5Var2 = C4769a5.this;
                                String str3 = str2;
                                C4908m mVar = a5Var2.f19470b.f18906c;
                                C4859ha.m4221I(mVar);
                                C4782b5 C = mVar.m4087C(str3);
                                HashMap hashMap = new HashMap();
                                hashMap.put("platform", "android");
                                hashMap.put(UMCommonContent.f4376n, str3);
                                a5Var2.f18755a.f18955g.m4246q();
                                hashMap.put("gmp_version", 61000L);
                                if (C != null) {
                                    String P = C.m4317P();
                                    if (P != null) {
                                        hashMap.put("app_version", P);
                                    }
                                    hashMap.put("app_version_int", Long.valueOf(C.m4331B()));
                                    hashMap.put("dynamite_version", Long.valueOf(C.m4328E()));
                                }
                                return hashMap;
                            }
                        });
                    }
                });
                w0Var.f16118a.f15710d.f16124a.put("internal.logger", new Callable() { // from class: tencent.r7.t4
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return new C3920qd(C4769a5.this.f18651k);
                    }
                });
                w0Var.m5607a(b5Var);
                this.f18650j.m3252c(str, w0Var);
                this.f18755a.mo4174d().f19586n.m3907c("EES program loaded for appId, activities", str, Integer.valueOf(b5Var.m6364s().m5569s()));
                for (C4044z4 z4Var : b5Var.m6364s().m5566v()) {
                    this.f18755a.mo4174d().f19586n.m3908b("EES program activity", z4Var.m5486t());
                }
            } catch (C3923r1 unused) {
                this.f18755a.mo4174d().f19578f.m3908b("Failed to load EES program. appId", str);
            }
        } else {
            C5538f fVar = this.f18650j;
            Objects.requireNonNull(fVar);
            Objects.requireNonNull(str, "key == null");
            synchronized (fVar) {
                if (fVar.f20909a.remove(str) != null) {
                    fVar.f20910b--;
                }
            }
        }
    }

    /* renamed from: q */
    public final int m4371q(String str, String str2) {
        Integer num;
        mo4266h();
        m4374n(str);
        Map map = (Map) this.f18649i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    /* renamed from: r */
    public final C3865n3 m4370r(String str) {
        m3916i();
        mo4266h();
        C5817h0.m2436n(str);
        m4374n(str);
        return (C3865n3) this.f18648h.get(str);
    }

    /* renamed from: s */
    public final String m4369s(String str) {
        mo4266h();
        m4374n(str);
        return (String) this.f18652l.get(str);
    }

    /* renamed from: t */
    public final Set m4368t(String str) {
        mo4266h();
        m4374n(str);
        return (Set) this.f18645e.get(str);
    }

    /* renamed from: u */
    public final boolean m4367u(String str) {
        mo4266h();
        C3865n3 r = m4370r(str);
        if (r == null) {
            return false;
        }
        return r.m5844H();
    }

    /* renamed from: v */
    public final boolean m4366v(String str) {
        C3865n3 n3Var;
        return (TextUtils.isEmpty(str) || (n3Var = (C3865n3) this.f18648h.get(str)) == null || n3Var.m5841s() == 0) ? false : true;
    }

    /* renamed from: w */
    public final boolean m4365w(String str) {
        return "1".equals(mo4269b(str, "measurement.upload.blacklist_internal"));
    }

    /* renamed from: x */
    public final boolean m4364x(String str, String str2) {
        Boolean bool;
        mo4266h();
        m4374n(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f18647g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: y */
    public final boolean m4363y(String str, String str2) {
        Boolean bool;
        mo4266h();
        m4374n(str);
        if ("1".equals(mo4269b(str, "measurement.upload.blacklist_internal")) && C4943oa.m4017V(str2)) {
            return true;
        }
        if ("1".equals(mo4269b(str, "measurement.upload.blacklist_public")) && C4943oa.m4016W(str2)) {
            return true;
        }
        Map map = (Map) this.f18646f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: z */
    public final boolean m4362z(String str) {
        return "1".equals(mo4269b(str, "measurement.upload.blacklist_public"));
    }
}
