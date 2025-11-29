package cd;

import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import com.google.android.exoplayer2.C6240h;
import com.google.android.exoplayer2.trackselection.C6676a;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̙̙̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22540 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        try {
            Thread.sleep(C6676a.f21793f);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        while (!C22506.m72905().f68334) {
            if (!App.m73469().hasWindowFocus()) {
                try {
                    Thread.sleep(C6240h.f19327a);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            } else {
                System.exit(Integer.parseInt(CryptoBox.decrypt("9E98F6E3B41B05D2")));
                throw new RuntimeException();
            }
        }
    }
}
