package cd;

import org.json.JSONObject;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̙̖̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22393 {

    /* renamed from: ̙̙̙̗̖̖̙  reason: not valid java name and contains not printable characters */
    private String f68016;

    /* renamed from: ̙̙ */
    public static C22393 m69575(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C22393 r0 = new C22393();
        r0.m72707(jSONObject.optString(CryptoBox.decrypt("9DA80C95B6FD5B2A")));
        return r0;
    }

    /* renamed from: ̗̗̗̖̙̙  reason: not valid java name and contains not printable characters */
    public String m72708() {
        return this.f68016;
    }

    /* renamed from: ̗̖̗̖  reason: not valid java name and contains not printable characters */
    public void m72707(String str) {
        this.f68016 = str;
    }
}
