package cd;

import android.widget.Toast;
import com.cloudinject.feature.App;
import java.util.concurrent.atomic.AtomicBoolean;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̗̙̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22505 extends AbstractC22380<String> {

    /* renamed from: ̙̖̙̖̖̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22506 f68329;

    /* renamed from: ̙̙̖̙̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ String f68330;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22505(C22506 r1, String str) {
        this.f68329 = r1;
        this.f68330 = str;
    }

    @Override // rxc.Observer
    public void onError(Throwable th) {
        AtomicBoolean atomicBoolean;
        C22402.m69556(CryptoBox.decrypt("805A980004A00CAD21E07C9FCCC62F896256420CAD72102C"), C22406.m69549(App.getContext(), th));
        Toast.makeText(App.getContext(), CryptoBox.decrypt("4F80A23F73A8074A5B2DDB8468A8947B9BFBDB6DE651A666EE6BEA864CDCBF0352ECE5842984AD86"), 0).show();
        atomicBoolean = this.f68329.f68335;
        if (atomicBoolean.get()) {
            this.f68329.m72903();
        }
    }

    /* renamed from: ̖̙̖  reason: not valid java name and contains not printable characters */
    public void onNext(String str) {
        C22452 r3 = C22452.m72766(str);
        if (r3.m72768()) {
            this.f68329.f68334 = true;
            C22489.m72871(this.f68330);
            this.f68329.m72904();
        } else {
            this.f68329.m72903();
        }
        Toast.makeText(App.getContext(), r3.m72769().m72792(), 1).show();
    }
}
