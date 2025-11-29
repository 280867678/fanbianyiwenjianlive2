package tencent.p740x3;

import org.json.JSONObject;

/* renamed from: tencent.x3.h5 */
/* loaded from: classes.dex */
public final class C6438h5 extends AbstractC6601t6 {

    /* renamed from: b */
    public final String f24297b;

    /* renamed from: c */
    public final String f24298c;

    /* renamed from: d */
    public final String f24299d;

    /* renamed from: e */
    public final String f24300e;

    public C6438h5(String str, String str2, String str3, String str4) {
        this.f24297b = str;
        this.f24298c = str2 == null ? "" : str2;
        this.f24299d = str3;
        this.f24300e = str4;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        String str = this.f24297b;
        if (str != null) {
            a.put("fl.app.version", str);
        }
        String str2 = this.f24298c;
        if (str2 != null) {
            a.put("fl.app.version.override", str2);
        }
        String str3 = this.f24299d;
        if (str3 != null) {
            a.put("fl.app.version.code", str3);
        }
        String str4 = this.f24300e;
        if (str4 != null) {
            a.put("fl.bundle.id", str4);
        }
        a.put("fl.build.environment", 3);
        return a;
    }
}
