package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONObject;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̖̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22465 {
    public static final int ACTION_COPY = 3;

    /* renamed from: ̖̖̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    public static final int f68155 = 0;

    /* renamed from: ̖̖̙̖̙̖̖  reason: not valid java name and contains not printable characters */
    public static final int f68156 = 2;

    /* renamed from: ̙̙̖̗̖̖̙  reason: not valid java name and contains not printable characters */
    public static final int f68157 = 1;
    private String message;

    /* renamed from: ̖̖̖̗̖̗̙  reason: not valid java name and contains not printable characters */
    private String f68158;

    /* renamed from: ̖̖̖̗̙̖̗  reason: not valid java name and contains not printable characters */
    private int f68159;

    /* renamed from: ̖̖̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    private String f68160;

    /* renamed from: ̖̖̙̙̙̗̗  reason: not valid java name and contains not printable characters */
    private int f68161;

    /* renamed from: ̖̙̖̖̗̙̖  reason: not valid java name and contains not printable characters */
    private int f68162;

    /* renamed from: ̖̙̙̖̙̗̙  reason: not valid java name and contains not printable characters */
    private String f68163;

    /* renamed from: ̖̙̙̙̗̙̖  reason: not valid java name and contains not printable characters */
    private String f68164;

    /* renamed from: ̙̖̖̙̗̙̙  reason: not valid java name and contains not printable characters */
    private String f68165;

    /* renamed from: ̙̖̖̙̙̗̖  reason: not valid java name and contains not printable characters */
    private String f68166;

    /* renamed from: ̙̖̙̖̖̗̗  reason: not valid java name and contains not printable characters */
    private String f68167;

    /* renamed from: ̗̗ */
    public static C22465 m69389(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C22465 r0 = new C22465();
        r0.setMessage(jSONObject.optString(CryptoBox.decrypt("70966DBAA476F50B")));
        r0.m72833(jSONObject.optString(CryptoBox.decrypt("4A76E1C8F8C10B59")));
        r0.m72820(jSONObject.optString(CryptoBox.decrypt("4B96DF90E94B3789EFF420749F4A4A8F")));
        r0.m72836(jSONObject.optInt(CryptoBox.decrypt("0502513CB57888F7A945BD1066B8E9CB735E88B426E2FE53")));
        r0.m72818(jSONObject.optString(CryptoBox.decrypt("98AC6D739DC00A921EA4A9D6E791013D")));
        r0.m72834(jSONObject.optString(CryptoBox.decrypt("2FABFE9EB6E74DC5BDA102A8ADFD1AC9")));
        r0.m72821(jSONObject.optInt(CryptoBox.decrypt("BF8C69511D111B009460370D67FABC1EF30BE564BE1C4EF9")));
        r0.m72817(jSONObject.optString(CryptoBox.decrypt("3A67CA10D4F4AB7AC01499BDA18971AF")));
        r0.m72819(jSONObject.optInt(CryptoBox.decrypt("C84261386B30D67728A934D29D8C697E")));
        r0.m72835(jSONObject.optString(CryptoBox.decrypt("C84261386B30D677887D1EA344E5DC55")));
        r0.m72822(jSONObject.optString(CryptoBox.decrypt("B5826E6D7CC90BE5D367A1F2B1ADBF7A")));
        return r0;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    /* renamed from: ̗̗̗̖̖̙  reason: not valid java name and contains not printable characters */
    public String m72828() {
        return this.f68165;
    }

    /* renamed from: ̗̙̖̗  reason: not valid java name and contains not printable characters */
    public void m72833(String str) {
        this.f68165 = str;
    }

    /* renamed from: ̗̗̖̗̖̖  reason: not valid java name and contains not printable characters */
    public String m72823() {
        return this.f68160;
    }

    /* renamed from: ̗̖̖̙  reason: not valid java name and contains not printable characters */
    public void m72820(String str) {
        this.f68160 = str;
    }

    /* renamed from: ̗̗̖̗̙̙  reason: not valid java name and contains not printable characters */
    public int m72827() {
        return this.f68161;
    }

    /* renamed from: ̗̙̗̙̗  reason: not valid java name and contains not printable characters */
    public void m72836(int i) {
        this.f68161 = i;
    }

    /* renamed from: ̗̗̖̗̙̖  reason: not valid java name and contains not printable characters */
    public int m72826() {
        return this.f68159;
    }

    /* renamed from: ̗̖̖̗̙  reason: not valid java name and contains not printable characters */
    public void m72819(int i) {
        this.f68159 = i;
    }

    /* renamed from: ̗̗̗̙̙̗  reason: not valid java name and contains not printable characters */
    public String m72830() {
        return this.f68166;
    }

    /* renamed from: ̗̙̗̙  reason: not valid java name and contains not printable characters */
    public void m72835(String str) {
        this.f68166 = str;
    }

    /* renamed from: ̗̗̖̗̗̙  reason: not valid java name and contains not printable characters */
    public String m72825() {
        return this.f68163;
    }

    /* renamed from: ̗̖̖̗  reason: not valid java name and contains not printable characters */
    public void m72818(String str) {
        this.f68163 = str;
    }

    /* renamed from: ̗̗̙̗̙̖  reason: not valid java name and contains not printable characters */
    public String m72832() {
        return this.f68167;
    }

    /* renamed from: ̗̙̖̙  reason: not valid java name and contains not printable characters */
    public void m72834(String str) {
        this.f68167 = str;
    }

    /* renamed from: ̗̗̖̗̗̗  reason: not valid java name and contains not printable characters */
    public int m72824() {
        return this.f68162;
    }

    /* renamed from: ̗̖̖̙̖  reason: not valid java name and contains not printable characters */
    public void m72821(int i) {
        this.f68162 = i;
    }

    /* renamed from: ̗̗̙̗̗̗  reason: not valid java name and contains not printable characters */
    public String m72831() {
        return this.f68164;
    }

    /* renamed from: ̗̖̖̖  reason: not valid java name and contains not printable characters */
    public void m72817(String str) {
        this.f68164 = str;
    }

    /* renamed from: ̗̗̗̙̖̗  reason: not valid java name and contains not printable characters */
    public String m72829() {
        return this.f68158;
    }

    /* renamed from: ̗̖̗̙  reason: not valid java name and contains not printable characters */
    public void m72822(String str) {
        this.f68158 = str;
    }
}
