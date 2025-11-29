package tencent.p740x3;

import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import tencent.p740x3.C6629w;

/* renamed from: tencent.x3.z */
/* loaded from: classes.dex */
public final class C6671z extends PhoneStateListener {

    /* renamed from: a */
    public long f24875a;

    /* renamed from: b */
    public final /* synthetic */ C6629w f24876b;

    public C6671z(C6629w wVar) {
        this.f24876b = wVar;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
        super.onSignalStrengthsChanged(signalStrength);
        long currentTimeMillis = System.currentTimeMillis();
        int i = C6629w.f24766z;
        if (currentTimeMillis - this.f24875a > 3600000) {
            this.f24875a = currentTimeMillis;
            r0.mo1542e(new C6629w.C6631b(signalStrength));
        }
    }
}
