package cd;

import android.view.ActionMode;
import android.view.Window;

/* renamed from: cd.̗̙̖̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22925 extends C22914 {

    /* renamed from: ̙̗̖̗̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22919 f69595;

    @Override // cd.C22914, cd.Window$CallbackC22788, android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22925(C22919 r1, Window.Callback callback) {
        super(r1, callback);
        this.f69595 = r1;
    }

    @Override // cd.Window$CallbackC22788, android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        if (!this.f69595.m73398() || i != 0) {
            return super.onWindowStartingActionMode(callback, i);
        }
        return m68791(callback);
    }
}
