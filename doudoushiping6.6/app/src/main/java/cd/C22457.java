package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̖̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22457 {

    /* renamed from: ̖̖̖̗̖̖̙  reason: not valid java name and contains not printable characters */
    private int f68120;

    /* renamed from: ̖̖̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    private int f68121;

    /* renamed from: ̖̖̙̙̗̗̗  reason: not valid java name and contains not printable characters */
    private int f68122;

    /* renamed from: ̙̖̖̙̗̖̙  reason: not valid java name and contains not printable characters */
    private int f68123;

    /* renamed from: ̙̙̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    private int f68124;

    /* renamed from: ̗̙̙̗  reason: not valid java name and contains not printable characters */
    public static C22457 m72771(String str) {
        C22457 r0 = new C22457();
        try {
            JSONObject jSONObject = (JSONObject) new JSONTokener(str).nextValue();
            r0.m72781(jSONObject.optInt(CryptoBox.decrypt("A2ECDE587D1C7C48A4AC4061647F0717")));
            r0.m72779(jSONObject.optInt(CryptoBox.decrypt("8EDEDB9AAAB6D41F3CD996783F11F229")));
            r0.m72773(jSONObject.optInt(CryptoBox.decrypt("C8721ECEE5722052F77953B9C62900B67F6949A18A9841C7")));
            r0.m72780(jSONObject.optInt(CryptoBox.decrypt("417AFA8C45487ECE")));
            r0.m72772(jSONObject.optInt(CryptoBox.decrypt("8EDEDB9AAAB6D41F59A4B53E0ECF6732")));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return r0;
    }

    /* renamed from: ̗ */
    private static int m69402(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return 0;
        }
        return jSONObject.optInt(str);
    }

    /* renamed from: ̗̗̖̖̗̗  reason: not valid java name and contains not printable characters */
    public int m72775() {
        return this.f68122;
    }

    /* renamed from: ̗̙̖̗̗  reason: not valid java name and contains not printable characters */
    public void m72780(int i) {
        this.f68122 = i;
    }

    /* renamed from: ̗̗̙̙̙̖  reason: not valid java name and contains not printable characters */
    public int m72778() {
        return this.f68124;
    }

    /* renamed from: ̗̖̙̙̙  reason: not valid java name and contains not printable characters */
    public void m72773(int i) {
        this.f68124 = i;
    }

    /* renamed from: ̗̗̖̖̗̖  reason: not valid java name and contains not printable characters */
    public int m72774() {
        return this.f68123;
    }

    /* renamed from: ̗̙̖̗̖  reason: not valid java name and contains not printable characters */
    public void m72779(int i) {
        this.f68123 = i;
    }

    /* renamed from: ̗̗̙̙̗̗  reason: not valid java name and contains not printable characters */
    public int m72777() {
        return this.f68120;
    }

    /* renamed from: ̗̙̗̙̙  reason: not valid java name and contains not printable characters */
    public void m72781(int i) {
        this.f68120 = i;
    }

    /* renamed from: ̗̗̙̗̖̖  reason: not valid java name and contains not printable characters */
    public int m72776() {
        return this.f68121;
    }

    /* renamed from: ̗̖̙̙̗  reason: not valid java name and contains not printable characters */
    public void m72772(int i) {
        this.f68121 = i;
    }
}
