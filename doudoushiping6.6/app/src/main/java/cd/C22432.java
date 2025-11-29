package cd;

import android.app.Activity;
import android.widget.Toast;
import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̖̖̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22432 extends AbstractC22380<String> {

    /* renamed from: ̙̙̖̙̗̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22433 f68071;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22432(C22433 r1) {
        this.f68071 = r1;
    }

    @Override // rxc.Observer
    @Dex2C
    public void onError(Throwable th) {
        AtomicBoolean atomicBoolean;
        AtomicInteger atomicInteger;
        AtomicBoolean atomicBoolean2;
        th.printStackTrace();
        try {
            atomicInteger = this.f68071.f68074;
            if (atomicInteger.getAndAdd(1) < 1 || C22491.f68288) {
                if (!C22450.f68102.containsKey(CryptoBox.decrypt("D831E7BB9E94ABF4"))) {
                    C22450.f68102.put(CryptoBox.decrypt("D831E7BB9E94ABF4"), "");
                    C22450 r5 = new C22450();
                    r5.setHost(CryptoBox.decrypt("D831E7BB9E94ABF4"));
                    r5.m72764(CryptoBox.decrypt("6699B57D100066D4FDE008D0C05ACBBF"));
                    r5.m69415(new String[]{CryptoBox.decrypt("805DC61EDA235195E08E2B9BAEA3D64FE4CAEDE81E02921AF5E92E609F9E764771DE2A73DE3A4D814F8FC1561DF692783BF8785C05CD18A0C5F1154696CDC617C64AE4D8FF7CD773207B8887A80AF964"), CryptoBox.decrypt("805DC61EDA2351955C55BAC4E212008B8A1C8B596F88FE7C4C8B9CAD8D107AEB5AB23443ADBA5E777219D98E4B7E31737EF7B5DFE054E43874F2ECAD1AB19BB2"), CryptoBox.decrypt("805DC61EDA235195794DD2D5DC48C0A4A149B844610E15DFEC46E64350E0F19AD14373C53717954C56C7CF69A54AEDB61B483EBA6DC0F920FA923730E7DDDA943011A4D4B9A9F316")});
                    r5.m72765();
                }
                return;
            }
            C22402.m69556(CryptoBox.decrypt("1A9D6DD3D7B942BEC338CFD61E9F75BC60A61858FE4E3377"), C22406.m69549(App.getContext(), th));
            if (!C22415.m69520(C22489.m72874())) {
                C22458 r52 = C22458.m72782(C22489.m72874());
                if (r52 == null) {
                    Toast.makeText(App.getContext(), CryptoBox.decrypt("97859F29C6208CFD30C7F245B0D6116C5960913C14EC97249EADBC1FF9F47E591C0D3FE3031ECE55422077AF1686A84F5C1A8FABF892B2D004487AD7A2AFCAE9AA7E58FC53664DD3"), 1).show();
                    for (Activity activity : App.f69798) {
                        if (activity != null) {
                            activity.finish();
                        }
                    }
                    return;
                }
                this.f68071.m69431(r52);
                atomicBoolean2 = this.f68071.f68073;
                atomicBoolean2.set(false);
                return;
            }
            Toast.makeText(App.getContext(), CryptoBox.decrypt("97859F29C6208CFD30C7F245B0D6116C5960913C14EC97249EADBC1FF9F47E591C0D3FE3031ECE55422077AF1686A84F5C1A8FABF892B2D004487AD7A2AFCAE9AA7E58FC53664DD3"), 1).show();
            for (Activity activity2 : App.f69798) {
                if (activity2 != null) {
                    activity2.finish();
                }
            }
        } finally {
            atomicBoolean = this.f68071.f68073;
            atomicBoolean.set(false);
        }
    }

    @Dex2C
    /* renamed from: ̖̙̖  reason: not valid java name and contains not printable characters */
    public void onNext(String str) {
        AtomicBoolean atomicBoolean;
        this.f68071.m69431(C22458.m72782(str));
        atomicBoolean = this.f68071.f68073;
        atomicBoolean.set(false);
    }
}
