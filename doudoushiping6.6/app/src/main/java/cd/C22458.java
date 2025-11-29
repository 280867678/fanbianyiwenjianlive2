package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̖̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22458 {

    /* renamed from: ̖̖̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    private C22393 f68125;

    /* renamed from: ̖̖̖̙̗̗̖  reason: not valid java name and contains not printable characters */
    private C22466 f68126;

    /* renamed from: ̖̖̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    private C22465 f68127;

    /* renamed from: ̖̙̖̖̗̙̗  reason: not valid java name and contains not printable characters */
    private C22394 f68128;

    /* renamed from: ̖̙̖̗̖̙̗  reason: not valid java name and contains not printable characters */
    private C22392 f68129;

    /* renamed from: ̙̖̙̙̗̖̙  reason: not valid java name and contains not printable characters */
    private C22467 f68130;

    /* renamed from: ̙̖̙̙̙̗̗  reason: not valid java name and contains not printable characters */
    private C22463 f68131;

    /* renamed from: ̗̗̙̗̙̙  reason: not valid java name and contains not printable characters */
    public C22467 m72788() {
        return this.f68130;
    }

    /* renamed from: ̗̙ */
    public void m69395(C22467 r1) {
        this.f68130 = r1;
    }

    /* renamed from: ̗̗̖̙̙̖  reason: not valid java name and contains not printable characters */
    public C22393 m72786() {
        return this.f68125;
    }

    /* renamed from: ̗ */
    public void m69399(C22393 r1) {
        this.f68125 = r1;
    }

    /* renamed from: ̗̗̙̗̙̗  reason: not valid java name and contains not printable characters */
    public C22392 m72787() {
        return this.f68129;
    }

    /* renamed from: ̗̙ */
    public void m69397(C22392 r1) {
        this.f68129 = r1;
    }

    /* renamed from: ̗̗̙̙̙̗  reason: not valid java name and contains not printable characters */
    public C22394 m72789() {
        return this.f68128;
    }

    /* renamed from: ̗̙ */
    public void m69396(C22394 r1) {
        this.f68128 = r1;
    }

    /* renamed from: ̗̗̖̙̗̙  reason: not valid java name and contains not printable characters */
    public C22465 m72785() {
        return this.f68127;
    }

    /* renamed from: ̗̗ */
    public void m69398(C22465 r1) {
        this.f68127 = r1;
    }

    /* renamed from: ̗̗̖̖̖̖  reason: not valid java name and contains not printable characters */
    public C22463 m72783() {
        return this.f68131;
    }

    /* renamed from: ̖ */
    public void m69401(C22463 r1) {
        this.f68131 = r1;
    }

    /* renamed from: ̗̗̖̙̗̗  reason: not valid java name and contains not printable characters */
    public C22466 m72784() {
        return this.f68126;
    }

    /* renamed from: ̖ */
    public void m69400(C22466 r1) {
        this.f68126 = r1;
    }

    /* renamed from: ̙̗̗  reason: not valid java name and contains not printable characters */
    public static C22458 m72782(String str) {
        C22458 r0 = new C22458();
        try {
            JSONObject optJSONObject = ((JSONObject) new JSONTokener(str).nextValue()).optJSONObject(CryptoBox.decrypt("67601CAEB8BD6A2A"));
            JSONObject optJSONObject2 = optJSONObject.optJSONObject(CryptoBox.decrypt("4921E9628C178027"));
            JSONObject optJSONObject3 = optJSONObject.optJSONObject(CryptoBox.decrypt("A18B67C5E881F863"));
            JSONObject optJSONObject4 = optJSONObject.optJSONObject(CryptoBox.decrypt("D1A3A4616B76FDC6"));
            JSONObject optJSONObject5 = optJSONObject.optJSONObject(CryptoBox.decrypt("68B05144A3322C6C"));
            JSONObject optJSONObject6 = optJSONObject.optJSONObject(CryptoBox.decrypt("61A87CDCA18609F004A1F4ED569593B9"));
            JSONObject optJSONObject7 = optJSONObject.optJSONObject(CryptoBox.decrypt("CD8A412AB49F234F"));
            JSONObject optJSONObject8 = optJSONObject.optJSONObject(CryptoBox.decrypt("6FF5CAF2056B19B1F13162BEC53D2426"));
            r0.m69395(C22467.m69387(optJSONObject2));
            r0.m69399(C22393.m69575(optJSONObject3));
            r0.m69397(C22392.m69576(optJSONObject4));
            r0.m69396(C22394.m69574(optJSONObject5));
            r0.m69398(C22465.m69389(optJSONObject6));
            r0.m69401(C22463.m69391(optJSONObject7));
            r0.m69400(C22466.m69388(optJSONObject8));
            C22489.m72872(str);
            return r0;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
