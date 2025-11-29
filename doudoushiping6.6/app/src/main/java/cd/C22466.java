package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONObject;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̖̙̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22466 {

    /* renamed from: ̙̙̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    private String f68168;

    /* renamed from: ̗̙ */
    public static C22466 m69388(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C22466 r0 = new C22466();
        r0.m72838(jSONObject.optString(CryptoBox.decrypt("BE295176021BD4EF")));
        return r0;
    }

    /* renamed from: ̗̗̗̙̖̖  reason: not valid java name and contains not printable characters */
    public String m72837() {
        return this.f68168;
    }

    /* renamed from: ̗̙̙̖  reason: not valid java name and contains not printable characters */
    public void m72838(String str) {
        this.f68168 = str;
    }
}
