package cd;

import android.content.Intent;
import android.view.MenuItem;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̙̗̙̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class MenuItem$OnMenuItemClickListenerC22617 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: ̙̖̖̖̙̙̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22613 f68491;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MenuItem$OnMenuItemClickListenerC22617(C22613 r1) {
        this.f68491 = r1;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = C22719.m69160(this.f68491.mContext, this.f68491.f68482).m73126(menuItem.getItemId());
        if (intent == null) {
            return true;
        }
        String action = intent.getAction();
        if (CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672CC883835ACD83E891AD3799AF97A67F7").equals(action) || CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672CC883835ACD83E893F4CDB3C3CBF06C7FC7B4DD16AA7CF4F").equals(action)) {
            this.f68491.m69296(intent);
        }
        this.f68491.mContext.startActivity(intent);
        return true;
    }
}
