package cd;

import com.cloudinject.feature.ann.Dex2C;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̖̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22452 {

    /* renamed from: ̖̙̖̗̙̖̙  reason: not valid java name and contains not printable characters */
    public static final short f68109 = 1;

    /* renamed from: ̙̙̖̖̗̗̗  reason: not valid java name and contains not printable characters */
    public static final short f68110 = 0;
    private int status;

    /* renamed from: ̙̖̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    private C22459 f68111;

    /* renamed from: ̙̙̙̙̙̙̖  reason: not valid java name and contains not printable characters */
    private long f68112;

    /* renamed from: ̖̗̖  reason: not valid java name and contains not printable characters */
    public static C22452 m72766(String str) {
        C22452 r0 = new C22452();
        try {
            JSONObject jSONObject = (JSONObject) new JSONTokener(str).nextValue();
            r0.setStatus(jSONObject.optInt(CryptoBox.decrypt("B80AF01E3FFF56FD")));
            r0.m69404(jSONObject.optLong(CryptoBox.decrypt("FE4893123C5D6FDA")));
            r0.m69403(C22459.m72790(jSONObject.getJSONObject(CryptoBox.decrypt("67601CAEB8BD6A2A")).toString()));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return r0;
    }

    /* renamed from: ̗̗̙̙̗̙  reason: not valid java name and contains not printable characters */
    public C22459 m72769() {
        return this.f68111;
    }

    /* renamed from: ̗ */
    public void m69403(C22459 r1) {
        this.f68111 = r1;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    /* renamed from: ̗̗̖̙̖̖  reason: not valid java name and contains not printable characters */
    public long m72767() {
        return this.f68112;
    }

    /* renamed from: ̖ */
    public void m69404(long j) {
        this.f68112 = j;
    }

    /* renamed from: ̗̗̙̖̗̖  reason: not valid java name and contains not printable characters */
    public boolean m72768() {
        return this.status == 1;
    }
}
