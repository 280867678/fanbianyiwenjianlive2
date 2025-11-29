package tencent.p558r7;

import java.math.BigInteger;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import tencent.p279i7.C2384c;
import tencent.p465o7.C3888ob;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.r3 */
/* loaded from: classes.dex */
public final class C4972r3 extends AbstractC4781b4 {

    /* renamed from: c */
    public String f19342c;

    /* renamed from: d */
    public String f19343d;

    /* renamed from: e */
    public int f19344e;

    /* renamed from: f */
    public String f19345f;

    /* renamed from: g */
    public long f19346g;

    /* renamed from: h */
    public final long f19347h;

    /* renamed from: i */
    public List f19348i;

    /* renamed from: j */
    public String f19349j;

    /* renamed from: k */
    public int f19350k;

    /* renamed from: l */
    public String f19351l;

    /* renamed from: m */
    public String f19352m;

    /* renamed from: n */
    public String f19353n;

    /* renamed from: o */
    public long f19354o = 0;

    /* renamed from: p */
    public String f19355p = null;

    public C4972r3(C4866i5 i5Var, long j) {
        super(i5Var);
        this.f19347h = j;
    }

    @Override // tencent.p558r7.AbstractC4781b4
    /* renamed from: k */
    public final boolean mo3936k() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0162 A[Catch: IllegalStateException -> 0x01ae, TryCatch #0 {IllegalStateException -> 0x01ae, blocks: (B:44:0x0149, B:47:0x015a, B:49:0x0162, B:52:0x0178, B:53:0x017c, B:55:0x0187, B:57:0x018d, B:59:0x0191, B:61:0x01a5, B:62:0x01a8, B:63:0x01aa), top: B:95:0x0149 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0191 A[Catch: IllegalStateException -> 0x01ae, TryCatch #0 {IllegalStateException -> 0x01ae, blocks: (B:44:0x0149, B:47:0x015a, B:49:0x0162, B:52:0x0178, B:53:0x017c, B:55:0x0187, B:57:0x018d, B:59:0x0191, B:61:0x01a5, B:62:0x01a8, B:63:0x01aa), top: B:95:0x0149 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0261  */
    @org.checkerframework.checker.nullness.qual.EnsuresNonNull({"appId", "appStore", "appName", "gmpAppId", "gaAppId"})
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m3950l() {
        /*
            Method dump skipped, instructions count: 632
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4972r3.m3950l():void");
    }

    /* renamed from: m */
    public final String m3949m() {
        m4334i();
        Objects.requireNonNull(this.f19342c, "null reference");
        return this.f19342c;
    }

    /* renamed from: n */
    public final String m3948n() {
        C3888ob.f15990b.mo5443c().mo5782c();
        if (this.f18755a.f18955g.m4241v(null, C4924n3.f19177j0)) {
            mo4266h();
        }
        m4334i();
        Objects.requireNonNull(this.f19351l, "null reference");
        return this.f19351l;
    }

    /* renamed from: o */
    public final void m3947o() {
        String str;
        mo4266h();
        if (!this.f18755a.m4158t().m4050p().m4186e(EnumC4848h.ANALYTICS_STORAGE)) {
            this.f18755a.mo4174d().f19585m.m3909a("Analytics Storage consent is not granted");
            str = null;
        } else {
            byte[] bArr = new byte[16];
            this.f18755a.m4178A().m3987t().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        }
        C5044x3 x3Var = this.f18755a.mo4174d().f19585m;
        Object[] objArr = new Object[1];
        objArr[0] = str == null ? "null" : "not null";
        x3Var.m3909a(String.format("Resetting session stitching token to %s", objArr));
        this.f19353n = str;
        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
        this.f19354o = System.currentTimeMillis();
    }
}
