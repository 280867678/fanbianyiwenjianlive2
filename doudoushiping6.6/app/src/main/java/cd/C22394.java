package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONObject;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̙̖̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22394 {

    /* renamed from: ̖̖̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    public static final int f68017 = 2;

    /* renamed from: ̖̖̙̖̙̖̖  reason: not valid java name and contains not printable characters */
    public static final int f68018 = 1;

    /* renamed from: ̖̙̙̖̙̗̗  reason: not valid java name and contains not printable characters */
    public static final int f68019 = 3;

    /* renamed from: ̙̙̖̖̖̗̖  reason: not valid java name and contains not printable characters */
    public static final int f68020 = 4;
    private int second;
    private String url;

    /* renamed from: ̖̖̙̖̖̖̖  reason: not valid java name and contains not printable characters */
    private String f68021;

    /* renamed from: ̙̙̖̙̗̗̙  reason: not valid java name and contains not printable characters */
    private int f68022;

    public int getSecond() {
        return this.second;
    }

    public void setSecond(int i) {
        this.second = i;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    /* renamed from: ̗̗̖̙̗̖  reason: not valid java name and contains not printable characters */
    public int m72712() {
        return this.f68022;
    }

    /* renamed from: ̗̖̙̖̖  reason: not valid java name and contains not printable characters */
    public void m72710(int i) {
        this.f68022 = i;
    }

    /* renamed from: ̗̗̖̗̗̖  reason: not valid java name and contains not printable characters */
    public String m72711() {
        return this.f68021;
    }

    /* renamed from: ̗̖̗̗  reason: not valid java name and contains not printable characters */
    public void m72709(String str) {
        this.f68021 = str;
    }

    /* renamed from: ̗̖ */
    public static C22394 m69574(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C22394 r0 = new C22394();
        r0.setUrl(jSONObject.optString(CryptoBox.decrypt("6F4BDEFA93498BB6")));
        r0.setSecond(jSONObject.optInt(CryptoBox.decrypt("B8CFEA4C64F77E48")));
        r0.m72710(jSONObject.optInt(CryptoBox.decrypt("57D462518C50403D3F0DA0193B2C596E")));
        r0.m72709(jSONObject.optString(CryptoBox.decrypt("94128B4AEA4078713876815251F22E68")));
        return r0;
    }
}
