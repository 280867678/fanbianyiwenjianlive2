package cd;

import android.view.Menu;
import android.view.View;
import android.view.Window;

/* renamed from: cd.̗̗̙̗̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22880 extends Window$CallbackC22788 {

    /* renamed from: ̙̗̗̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22870 f69489;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22880(C22870 r1, Window.Callback callback) {
        super(callback);
        this.f69489 = r1;
    }

    @Override // cd.Window$CallbackC22788, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        boolean onPreparePanel = super.onPreparePanel(i, view, menu);
        if (onPreparePanel && !this.f69489.f69440) {
            this.f69489.f69435.mo72943();
            this.f69489.f69440 = true;
        }
        return onPreparePanel;
    }

    @Override // cd.Window$CallbackC22788, android.view.Window.Callback
    public View onCreatePanelView(int i) {
        if (i == 0) {
            return new View(this.f69489.f69435.getContext());
        }
        return super.onCreatePanelView(i);
    }
}
