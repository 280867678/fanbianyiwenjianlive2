package org.eclipse.jetty.server;

import java.io.IOException;
import org.eclipse.jetty.p561io.AbstractC20591d;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.p562a.AbstractC20563a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.d */
/* loaded from: classes.dex */
public class C20695d extends AbstractC20675b implements AbstractC20563a {

    /* renamed from: p */
    private static final int f64310p = Integer.getInteger("org.mortbay.jetty.NO_PROGRESS_INFO", 100).intValue();

    /* renamed from: q */
    private static final int f64311q = Integer.getInteger("org.mortbay.jetty.NO_PROGRESS_CLOSE", 200).intValue();

    /* renamed from: r */
    private static final AbstractC20904e f64312r = C20902d.m3444a(C20695d.class);

    /* renamed from: s */
    private int f64313s;

    /* renamed from: t */
    private final AbstractC20591d f64314t;

    /* renamed from: u */
    private boolean f64315u = true;

    public C20695d(AbstractC20741h hVar, AbstractC20604n nVar, C20810w wVar) {
        super(hVar, nVar, wVar);
        this.f64314t = (AbstractC20591d) nVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(10:(2:10|(1:12))(2:13|(15:17|170|19|(1:29)|30|(1:32)|33|176|34|(1:38)(1:37)|(1:(5:41|(1:45)|46|(1:50)|51)(1:52))|(2:56|57)|58|183|95))|176|34|(0)|38|(0)|(3:54|56|57)|58|183|95)|170|19|(5:21|23|25|27|29)|30|(0)|33) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ec, code lost:
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f1, code lost:
        if (r12 != false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01fb, code lost:
        if (r17.f64240k.mo3964T_() == 101) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01fd, code lost:
        r6 = (org.eclipse.jetty.p561io.AbstractC20603m) r17.f64236f.mo3907a("org.eclipse.jetty.io.Connection");
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0205, code lost:
        mo4937w();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x020e, code lost:
        if (r17.f64238h.mo5752o() == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0218, code lost:
        org.eclipse.jetty.server.C20695d.f64312r.mo3414a("Safety net oshut!!!  IF YOU SEE THIS, PLEASE RAISE BUGZILLA", new java.lang.Object[0]);
        r17.f63967j.mo4646c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0225, code lost:
        r17.f64315u = false;
        org.eclipse.jetty.server.C20695d.f64312r.mo3394c("Disabled read interest while writing response {}", r17.f63967j);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x024c, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0305, code lost:
        r17.f64234d.mo5592p();
        r17.f64238h.mo5758e();
        r5 = 1;
        r17.f64314t.mo5471a(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0316, code lost:
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0319, code lost:
        r17.f64313s += r5;
        r4 = org.eclipse.jetty.server.C20695d.f64310p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0320, code lost:
        if (r4 > 0) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0322, code lost:
        r5 = r17.f64313s;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0326, code lost:
        if ((r5 % r4) == 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x032e, code lost:
        org.eclipse.jetty.server.C20695d.f64312r.mo3400b("EndPoint making no progress: " + r17.f64313s + com.tomatolive.library.utils.ConstantUtils.PLACEHOLDER_STR_ONE + r17.f63967j + com.tomatolive.library.utils.ConstantUtils.PLACEHOLDER_STR_ONE + r17, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0354, code lost:
        r2 = org.eclipse.jetty.server.C20695d.f64311q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0356, code lost:
        if (r2 > 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x035c, code lost:
        org.eclipse.jetty.server.C20695d.f64312r.mo3414a("Closing EndPoint making no progress: " + r17.f64313s + com.tomatolive.library.utils.ConstantUtils.PLACEHOLDER_STR_ONE + r17.f63967j + com.tomatolive.library.utils.ConstantUtils.PLACEHOLDER_STR_ONE + r17, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0386, code lost:
        if ((r17.f63967j instanceof org.eclipse.jetty.p561io.p562a.C20570h) != false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0388, code lost:
        ((org.eclipse.jetty.p561io.p562a.C20570h) r17.f63967j).m5586z().close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0394, code lost:
        r17.f64313s = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0103, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0111, code lost:
        if (org.eclipse.jetty.server.C20695d.f64312r.mo3403b() != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0113, code lost:
        org.eclipse.jetty.server.C20695d.f64312r.mo3394c("uri=" + r17.f64233c, new java.lang.Object[0]);
        org.eclipse.jetty.server.C20695d.f64312r.mo3394c("fields=" + r17.f64235e, new java.lang.Object[0]);
        org.eclipse.jetty.server.C20695d.f64312r.mo3393c(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014c, code lost:
        r17.f64238h.mo5766a(r0.getStatus(), r0.getReason(), null, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015b, code lost:
        r9 = r13 | true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
        r0 = r17.f64234d.mo5597h();
        r10 = r17.f64238h.mo5755k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0169, code lost:
        if (r0 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016d, code lost:
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x016f, code lost:
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0170, code lost:
        if (r0 != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0172, code lost:
        if (r10 != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017c, code lost:
        if (r17.f64240k.mo3964T_() == 101) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0188, code lost:
        r12 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0189, code lost:
        mo4937w();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0192, code lost:
        if (r17.f64238h.mo5752o() == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x019c, code lost:
        org.eclipse.jetty.server.C20695d.f64312r.mo3414a("Safety net oshut!!!  IF YOU SEE THIS, PLEASE RAISE BUGZILLA", new java.lang.Object[0]);
        r17.f63967j.mo4646c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a9, code lost:
        r17.f64315u = false;
        org.eclipse.jetty.server.C20695d.f64312r.mo3394c("Disabled read interest while writing response {}", r17.f63967j);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01b7, code lost:
        if (r13 != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01c5, code lost:
        org.eclipse.jetty.server.C20695d.f64312r.mo3394c("suspended {}", r17);
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d1, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d2, code lost:
        r13 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d6, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01d7, code lost:
        r15 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /* JADX WARN: Type inference failed for: r0v51, types: [org.eclipse.jetty.io.m] */
    /* JADX WARN: Type inference failed for: r0v83, types: [org.eclipse.jetty.io.m] */
    @Override // org.eclipse.jetty.server.AbstractC20675b, org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.eclipse.jetty.p561io.AbstractC20603m mo4533c() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 921
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.C20695d.mo4533c():org.eclipse.jetty.io.m");
    }

    @Override // org.eclipse.jetty.p561io.p562a.AbstractC20563a
    /* renamed from: o */
    public void mo4524o() throws IOException {
        if (this.f64238h.mo5754l() && !this.f64236f.m4190X().mo4985i()) {
            this.f63967j.mo4644j();
        }
        if (this.f64234d.mo5598g()) {
            this.f64234d.mo5599b(false);
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20675b
    /* renamed from: w */
    public void mo4937w() {
        this.f64315u = true;
        f64312r.mo3394c("Enabled read interest {}", this.f63967j);
        super.mo4937w();
    }

    @Override // org.eclipse.jetty.server.AbstractC20675b, org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: e */
    public boolean mo4530e() {
        return !this.f64315u || super.mo4530e();
    }
}
