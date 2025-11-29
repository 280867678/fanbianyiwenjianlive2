package cd;

import android.os.SystemClock;
import android.view.MenuItem;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̗̖̗̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22800 implements AbstractC22648 {

    /* renamed from: ̗̖̖̗̖̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View$OnKeyListenerC22795 f68988;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22800(View$OnKeyListenerC22795 r1) {
        this.f68988 = r1;
    }

    @Override // cd.AbstractC22648
    /* renamed from: ̖ */
    public void mo69083(@AbstractC22905 C22807 r1, @AbstractC22905 MenuItem menuItem) {
        this.f68988.f68969.removeCallbacksAndMessages(r1);
    }

    @Override // cd.AbstractC22648
    /* renamed from: ̗̙ */
    public void mo69082(@AbstractC22905 C22807 r6, @AbstractC22905 MenuItem menuItem) {
        C22805 r1 = null;
        this.f68988.f68969.removeCallbacksAndMessages(null);
        int size = this.f68988.f68967.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (r6 == this.f68988.f68967.get(i).f68998) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            int i2 = i + 1;
            if (i2 < this.f68988.f68967.size()) {
                r1 = this.f68988.f68967.get(i2);
            }
            this.f68988.f68969.postAtTime(new RunnableC22799(this, r1, menuItem, r6), r6, SystemClock.uptimeMillis() + 200);
        }
    }
}
