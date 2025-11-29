package tencent.p740x3;

import android.os.Looper;
import android.telephony.TelephonyManager;

/* renamed from: tencent.x3.b0 */
/* loaded from: classes.dex */
public final class C6345b0 extends AbstractRunnableC6484l2 {

    /* renamed from: a */
    public final /* synthetic */ C6629w f24130a;

    public C6345b0(C6629w wVar) {
        this.f24130a = wVar;
    }

    @Override // tencent.p740x3.AbstractRunnableC6484l2
    /* renamed from: a */
    public final void mo1479a() {
        Looper.prepare();
        TelephonyManager telephonyManager = (TelephonyManager) C6431h0.f24264a.getSystemService("phone");
        C6629w wVar = this.f24130a;
        if (wVar.f24781x == null) {
            wVar.f24781x = new C6671z(wVar);
        }
        telephonyManager.listen(wVar.f24781x, 256);
        Looper.loop();
    }
}
