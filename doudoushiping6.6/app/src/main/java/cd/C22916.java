package cd;

import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.Window;
import java.util.List;

/* renamed from: cd.̗̙̖̖̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22916 extends C22925 {

    /* renamed from: ̙̗̖̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22910 f69584;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22916(C22910 r1, Window.Callback callback) {
        super(r1, callback);
        this.f69584 = r1;
    }

    @Override // cd.Window$CallbackC22788, android.view.Window.Callback
    public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
        C22936 r0 = this.f69584.̗̙(0, true);
        if (r0 == null || r0.f69609 == null) {
            super.onProvideKeyboardShortcuts(list, menu, i);
        } else {
            super.onProvideKeyboardShortcuts(list, r0.f69609, i);
        }
    }
}
