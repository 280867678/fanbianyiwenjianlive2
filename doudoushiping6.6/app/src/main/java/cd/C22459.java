package cd;

import com.cloudinject.feature.ann.Dex2C;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̖̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22459<T> {

    /* renamed from: ̖̖̖̙̗̗̙  reason: not valid java name and contains not printable characters */
    public static final int f68132 = 1;
    private List<T> list;
    private T result;

    /* renamed from: ̖̖̙̙̙̖̖  reason: not valid java name and contains not printable characters */
    private int f68133;

    /* renamed from: ̖̙̖̗̙̖̗  reason: not valid java name and contains not printable characters */
    private String f68134;

    /* renamed from: ̗̙̙̙  reason: not valid java name and contains not printable characters */
    public static C22459 m72790(String str) {
        C22459 r0 = new C22459();
        try {
            JSONObject jSONObject = (JSONObject) new JSONTokener(str).nextValue();
            r0.m72793(jSONObject.optInt(CryptoBox.decrypt("464882E38882D524")));
            r0.m72794(jSONObject.optString(CryptoBox.decrypt("FD381358665D4B1D")));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return r0;
    }

    /* renamed from: ̗̗̙̗̖̙  reason: not valid java name and contains not printable characters */
    public String m72792() {
        return this.f68134;
    }

    /* renamed from: ̙̗̙  reason: not valid java name and contains not printable characters */
    public void m72794(String str) {
        this.f68134 = str;
    }

    public int getCode() {
        return this.f68133;
    }

    /* renamed from: ̗̙̖̙̖  reason: not valid java name and contains not printable characters */
    public void m72793(int i) {
        this.f68133 = i;
    }

    public T getResult() {
        return this.result;
    }

    /* renamed from: ̙̖ */
    public void m69393(T t) {
        this.result = t;
    }

    /* renamed from: ̗̗̙̗̖̗  reason: not valid java name and contains not printable characters */
    public List<T> m72791() {
        return this.list;
    }

    /* renamed from: ̖ */
    public void m69394(List<T> list) {
        this.list = list;
    }
}
