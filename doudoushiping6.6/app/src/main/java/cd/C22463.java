package cd;

import com.cloudinject.feature.ann.Dex2C;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̖̙̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22463 {

    /* renamed from: ̖̖̖̗̙̖̙  reason: not valid java name and contains not printable characters */
    public static final int f68148 = 3;

    /* renamed from: ̖̖̙̙̗̗̖  reason: not valid java name and contains not printable characters */
    public static final int f68149 = 2;

    /* renamed from: ̖̙̖̗̖̖̙  reason: not valid java name and contains not printable characters */
    public static final int f68150 = 1;

    /* renamed from: ̙̖̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    public static final int f68151 = 2;

    /* renamed from: ̙̖̖̗̙̙̙  reason: not valid java name and contains not printable characters */
    public static final int f68152 = 4;

    /* renamed from: ̙̙̙̙̖̖̖  reason: not valid java name and contains not printable characters */
    public static final int f68153 = 1;

    /* renamed from: ̙̙̙̙̙̖̖  reason: not valid java name and contains not printable characters */
    private List<C22462> f68154 = new ArrayList();

    /* renamed from: ̗ */
    public static C22463 m69391(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C22463 r0 = new C22463();
        JSONArray optJSONArray = jSONObject.optJSONArray(CryptoBox.decrypt("AE94B1FDF788E016"));
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                C22462 r3 = new C22462();
                r3.m72815(m69392(optJSONObject, CryptoBox.decrypt("4B92A3DDC04674D4A53329E91FAA9D57")));
                r3.setType(optJSONObject.optInt(CryptoBox.decrypt("7D220898AA3E11C9")));
                r3.m72799(optJSONObject.optInt(CryptoBox.decrypt("57D462518C50403D3F0DA0193B2C596E")));
                r3.setMessage(m69392(optJSONObject, CryptoBox.decrypt("70966DBAA476F50B")));
                r3.setTitle(m69392(optJSONObject, CryptoBox.decrypt("822AEC1F8711C86C")));
                r3.m72801(m69392(optJSONObject, CryptoBox.decrypt("6F08F6E4ABB7AA63F0DEA6CFD356CA8F")));
                r3.m72802(optJSONObject.optInt(CryptoBox.decrypt("6F08F6E4ABB7AA63B9144E32A85F5B1A")));
                r3.m72800(m69392(optJSONObject, CryptoBox.decrypt("6F08F6E4ABB7AA63CE52FC3664571859")));
                r3.m72813(m69392(optJSONObject, CryptoBox.decrypt("2FABFE9EB6E74DC5BDA102A8ADFD1AC9")));
                r3.m72798(optJSONObject.optInt(CryptoBox.decrypt("BF8C69511D111B009460370D67FABC1EF30BE564BE1C4EF9")));
                r3.m72795(m69392(optJSONObject, CryptoBox.decrypt("3A67CA10D4F4AB7AC01499BDA18971AF")));
                r3.m72797(m69392(optJSONObject, CryptoBox.decrypt("4B96DF90E94B3789EFF420749F4A4A8F")));
                r3.m72814(optJSONObject.optInt(CryptoBox.decrypt("0502513CB57888F7A945BD1066B8E9CB735E88B426E2FE53")));
                r3.m72796(m69392(optJSONObject, CryptoBox.decrypt("98AC6D739DC00A921EA4A9D6E791013D")));
                r0.m72816().add(r3);
            }
        }
        return r0;
    }

    /* renamed from: ̖ */
    private static String m69392(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str);
    }

    /* renamed from: ̗̗̙̙̗̖  reason: not valid java name and contains not printable characters */
    public List<C22462> m72816() {
        return this.f68154;
    }

    /* renamed from: ̗̙ */
    public void m69390(List<C22462> list) {
        this.f68154 = list;
    }
}
