package cd;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC22993
/* renamed from: cd.̗̙̖̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22921 {

    /* renamed from: ̖̗̖̗̖̗  reason: not valid java name and contains not printable characters */
    private boolean f69588;

    /* renamed from: ̙̗̖̗̙̗  reason: not valid java name and contains not printable characters */
    private IntentFilter f69589;

    /* renamed from: ̙̗̖̗̙̙  reason: not valid java name and contains not printable characters */
    private BroadcastReceiver f69590;

    /* renamed from: ̙̗̖̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22915 f69591;

    /* renamed from: ̙̗̙̖̖̖  reason: not valid java name and contains not printable characters */
    private C22885 f69592;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22921(C22915 r1, @AbstractC22905 C22885 r2) {
        this.f69591 = r1;
        this.f69592 = r2;
        this.f69588 = r2.m73366();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖̖̗̖̙  reason: not valid java name and contains not printable characters */
    public final int m73403() {
        this.f69588 = this.f69592.m73366();
        return this.f69588 ? 2 : 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖̖̖̗̙  reason: not valid java name and contains not printable characters */
    public final void m73402() {
        boolean z = this.f69592.m73366();
        if (z != this.f69588) {
            this.f69588 = z;
            this.f69591.m73400();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void setup() {
        cleanup();
        if (this.f69590 == null) {
            this.f69590 = new C22920(this);
        }
        if (this.f69589 == null) {
            this.f69589 = new IntentFilter();
            this.f69589.addAction(CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672F2F9AF93D6C219BB5EF3EAB4D7142664"));
            this.f69589.addAction(CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672F2F9AF93D6C219BB251C5EFE759D224C25157C22107A9231"));
            this.f69589.addAction(CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672F2F9AF93D6C219BBF1018090188ED43A"));
        }
        this.f69591.mContext.registerReceiver(this.f69590, this.f69589);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void cleanup() {
        if (this.f69590 != null) {
            this.f69591.mContext.unregisterReceiver(this.f69590);
            this.f69590 = null;
        }
    }
}
