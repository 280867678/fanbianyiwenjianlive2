package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONObject;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̖̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22467 {

    /* renamed from: ̖̖̖̗̖̖̖  reason: not valid java name and contains not printable characters */
    public static final int f68169 = 6;

    /* renamed from: ̖̖̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    public static final int f68170 = 2;

    /* renamed from: ̖̖̙̖̙̖̖  reason: not valid java name and contains not printable characters */
    public static final int f68171 = 1;

    /* renamed from: ̖̙̖̗̙̙̙  reason: not valid java name and contains not printable characters */
    public static final int f68172 = 1;

    /* renamed from: ̖̙̙̖̙̗̗  reason: not valid java name and contains not printable characters */
    public static final int f68173 = 3;

    /* renamed from: ̙̖̙̙̗̙̙  reason: not valid java name and contains not printable characters */
    public static final int f68174 = 4;

    /* renamed from: ̙̙̖̖̖̗̖  reason: not valid java name and contains not printable characters */
    public static final int f68175 = 4;

    /* renamed from: ̙̙̙̖̗̗̖  reason: not valid java name and contains not printable characters */
    public static final int f68176 = 3;

    /* renamed from: ̙̙̙̖̗̗̗  reason: not valid java name and contains not printable characters */
    public static final int f68177 = 2;

    /* renamed from: ̙̙̙̗̙̖̙  reason: not valid java name and contains not printable characters */
    public static final int f68178 = 5;
    private String message;

    /* renamed from: ̖̖̖̗̖̗̙  reason: not valid java name and contains not printable characters */
    private String f68179;

    /* renamed from: ̖̖̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    private String f68180;

    /* renamed from: ̖̖̖̗̙̙̙  reason: not valid java name and contains not printable characters */
    private String f68181;

    /* renamed from: ̖̖̙̙̙̗̖  reason: not valid java name and contains not printable characters */
    private int f68182;

    /* renamed from: ̖̖̙̙̙̗̗  reason: not valid java name and contains not printable characters */
    private int f68183;

    /* renamed from: ̖̙̖̖̗̙̖  reason: not valid java name and contains not printable characters */
    private int f68184;

    /* renamed from: ̖̙̙̖̙̗̙  reason: not valid java name and contains not printable characters */
    private String f68185;

    /* renamed from: ̖̙̙̙̗̗̙  reason: not valid java name and contains not printable characters */
    private int f68186;

    /* renamed from: ̖̙̙̙̗̙̖  reason: not valid java name and contains not printable characters */
    private String f68187;

    /* renamed from: ̙̖̖̙̙̗̗  reason: not valid java name and contains not printable characters */
    private int f68188;

    /* renamed from: ̙̖̙̖̖̗̗  reason: not valid java name and contains not printable characters */
    private String f68189;

    /* renamed from: ̙̙̖̙̗̗̙  reason: not valid java name and contains not printable characters */
    private int f68190;

    /* renamed from: ̙̙̖̙̗̙̖  reason: not valid java name and contains not printable characters */
    private String f68191;

    /* renamed from: ̙̙̙̗̖̙̙  reason: not valid java name and contains not printable characters */
    private String f68192;

    /* renamed from: ̖ */
    public static C22467 m69387(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C22467 r0 = new C22467();
        r0.m72864(jSONObject.optInt(CryptoBox.decrypt("2EA925A154DD38434C27599300333512")));
        r0.m72861(jSONObject.optInt(CryptoBox.decrypt("5FD3E3A6B13BB2ED0033FE94865770F7")));
        r0.m72863(jSONObject.optInt(CryptoBox.decrypt("269C787CE79DB7C73479E1E9A0C34524")));
        r0.setTitle(jSONObject.optString(CryptoBox.decrypt("822AEC1F8711C86C")));
        r0.setMessage(jSONObject.optString(CryptoBox.decrypt("70966DBAA476F50B")));
        r0.m72841(jSONObject.optString(CryptoBox.decrypt("4B96DF90E94B3789EFF420749F4A4A8F")));
        r0.m72862(jSONObject.optInt(CryptoBox.decrypt("0502513CB57888F7A945BD1066B8E9CB735E88B426E2FE53")));
        r0.m72840(jSONObject.optString(CryptoBox.decrypt("98AC6D739DC00A921EA4A9D6E791013D")));
        r0.m72860(jSONObject.optString(CryptoBox.decrypt("2FABFE9EB6E74DC5BDA102A8ADFD1AC9")));
        r0.m72842(jSONObject.optInt(CryptoBox.decrypt("BF8C69511D111B009460370D67FABC1EF30BE564BE1C4EF9")));
        r0.m72839(jSONObject.optString(CryptoBox.decrypt("3A67CA10D4F4AB7AC01499BDA18971AF")));
        r0.m72846(jSONObject.optString(CryptoBox.decrypt("6F08F6E4ABB7AA63F0DEA6CFD356CA8F")));
        r0.m72845(jSONObject.optInt(CryptoBox.decrypt("57D462518C50403D3F0DA0193B2C596E")));
        r0.m72844(jSONObject.optString(CryptoBox.decrypt("A58AE1B89CCEB749")));
        r0.m72843(jSONObject.optString(CryptoBox.decrypt("B5826E6D7CC90BE5D367A1F2B1ADBF7A")));
        return r0;
    }

    /* renamed from: ̗̗̙̗̗̖  reason: not valid java name and contains not printable characters */
    public int m72857() {
        return this.f68188;
    }

    /* renamed from: ̗̙̙̙̖  reason: not valid java name and contains not printable characters */
    public void m72864(int i) {
        this.f68188 = i;
    }

    /* renamed from: ̗̗̖̙̗̖  reason: not valid java name and contains not printable characters */
    public int m72853() {
        return this.f68190;
    }

    /* renamed from: ̗̖̙̖̖  reason: not valid java name and contains not printable characters */
    public void m72845(int i) {
        this.f68190 = i;
    }

    /* renamed from: ̗̗̖̗̙̗  reason: not valid java name and contains not printable characters */
    public int m72851() {
        return this.f68186;
    }

    /* renamed from: ̗̙̗̖̙  reason: not valid java name and contains not printable characters */
    public void m72861(int i) {
        this.f68186 = i;
    }

    /* renamed from: ̗̗̗̙̖̙  reason: not valid java name and contains not printable characters */
    public String m72855() {
        return this.f68192;
    }

    /* renamed from: ̗̖̙̖  reason: not valid java name and contains not printable characters */
    public void m72844(String str) {
        this.f68192 = str;
    }

    public String getTitle() {
        return this.f68181;
    }

    public void setTitle(String str) {
        this.f68181 = str;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    /* renamed from: ̗̗̙̗̙̖  reason: not valid java name and contains not printable characters */
    public String m72859() {
        return this.f68189;
    }

    /* renamed from: ̗̙̖̙  reason: not valid java name and contains not printable characters */
    public void m72860(String str) {
        this.f68189 = str;
    }

    /* renamed from: ̗̗̖̗̖̙  reason: not valid java name and contains not printable characters */
    public String m72848() {
        return this.f68191;
    }

    /* renamed from: ̗̖̙̙  reason: not valid java name and contains not printable characters */
    public void m72846(String str) {
        this.f68191 = str;
    }

    /* renamed from: ̗̗̖̗̖̖  reason: not valid java name and contains not printable characters */
    public String m72847() {
        return this.f68180;
    }

    /* renamed from: ̗̖̖̙  reason: not valid java name and contains not printable characters */
    public void m72841(String str) {
        this.f68180 = str;
    }

    /* renamed from: ̗̗̖̗̙̙  reason: not valid java name and contains not printable characters */
    public int m72852() {
        return this.f68183;
    }

    /* renamed from: ̗̙̗̙̗  reason: not valid java name and contains not printable characters */
    public void m72862(int i) {
        this.f68183 = i;
    }

    /* renamed from: ̗̗̖̗̗̗  reason: not valid java name and contains not printable characters */
    public int m72849() {
        return this.f68184;
    }

    /* renamed from: ̗̖̖̙̖  reason: not valid java name and contains not printable characters */
    public void m72842(int i) {
        this.f68184 = i;
    }

    /* renamed from: ̗̗̖̗̗̙  reason: not valid java name and contains not printable characters */
    public String m72850() {
        return this.f68185;
    }

    /* renamed from: ̗̖̖̗  reason: not valid java name and contains not printable characters */
    public void m72840(String str) {
        this.f68185 = str;
    }

    /* renamed from: ̗̗̙̗̗̗  reason: not valid java name and contains not printable characters */
    public String m72858() {
        return this.f68187;
    }

    /* renamed from: ̗̖̖̖  reason: not valid java name and contains not printable characters */
    public void m72839(String str) {
        this.f68187 = str;
    }

    /* renamed from: ̗̗̗̙̙̙  reason: not valid java name and contains not printable characters */
    public int m72856() {
        return this.f68182;
    }

    /* renamed from: ̗̙̙̖̙  reason: not valid java name and contains not printable characters */
    public void m72863(int i) {
        this.f68182 = i;
    }

    /* renamed from: ̗̗̗̙̖̗  reason: not valid java name and contains not printable characters */
    public String m72854() {
        return this.f68179;
    }

    /* renamed from: ̗̖̗̙  reason: not valid java name and contains not printable characters */
    public void m72843(String str) {
        this.f68179 = str;
    }
}
