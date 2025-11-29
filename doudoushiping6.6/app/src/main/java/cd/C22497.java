package cd;

import com.cloudinject.feature.App;
import java.io.File;
import org.json.JSONObject;
import org.json.JSONTokener;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̗̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22497 extends AbstractC22380<String> {

    /* renamed from: ̙̙̙̖̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22498 f68301;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22497(C22498 r1) {
        this.f68301 = r1;
    }

    @Override // rxc.Observer
    public void onError(Throwable th) {
        this.f68301.m72894();
        C22402.m69556(CryptoBox.decrypt("10DE8D428365BA04D026A1435513AFE79495ABE1EB8E8820"), C22406.m69549(App.getContext(), th));
        C22498.f68302 = false;
    }

    /* renamed from: ̖̙̖  reason: not valid java name and contains not printable characters */
    public void onNext(String str) {
        File file;
        try {
            JSONObject jSONObject = ((JSONObject) new JSONTokener(str).nextValue()).getJSONObject(CryptoBox.decrypt("67601CAEB8BD6A2A"));
            String optString = jSONObject.optString(CryptoBox.decrypt("27FFD0B1C8335859"));
            String optString2 = jSONObject.optString(CryptoBox.decrypt("DC9E886A46189C061ED1A008CDF331C8"));
            if (C22415.m72736(optString)) {
                this.f68301.m69374(optString, new C22411(CryptoBox.decrypt("1D186817FF6E4F9594857239CC26E52C")).decrypt(optString2));
            } else {
                C22498 r4 = this.f68301;
                file = this.f68301.f68304;
                r4.m72892(file.getAbsolutePath());
            }
        } catch (Exception e) {
            C22402.m69556(CryptoBox.decrypt("54E5CC0D544F155495501C3004C0759723029A648C0D6E92"), C22406.m69549(App.getContext(), e));
        }
    }
}
