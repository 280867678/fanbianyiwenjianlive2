package cd;

import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.Window;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̙̖̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22911 extends Window$CallbackC22788 {

    /* renamed from: ̙̗̖̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AbstractC22907 f69576;

    @Override // cd.Window$CallbackC22788, android.view.Window.Callback
    public void onContentChanged() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22911(AbstractC22907 r1, Window.Callback callback) {
        super(callback);
        this.f69576 = r1;
    }

    @Override // cd.Window$CallbackC22788, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f69576.dispatchKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // cd.Window$CallbackC22788, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return super.dispatchKeyShortcutEvent(keyEvent) || this.f69576.onKeyShortcut(keyEvent.getKeyCode(), keyEvent);
    }

    @Override // cd.Window$CallbackC22788, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof C22807)) {
            return super.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // cd.Window$CallbackC22788, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        C22807 r0 = menu instanceof C22807 ? (C22807) menu : null;
        if (i == 0 && r0 == null) {
            return false;
        }
        if (r0 != null) {
            r0.m73207(true);
        }
        boolean onPreparePanel = super.onPreparePanel(i, view, menu);
        if (r0 != null) {
            r0.m73207(false);
        }
        return onPreparePanel;
    }

    @Override // cd.Window$CallbackC22788, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        super.onMenuOpened(i, menu);
        this.f69576.onMenuOpened(i, menu);
        return true;
    }

    @Override // cd.Window$CallbackC22788, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
        this.f69576.onPanelClosed(i, menu);
    }
}
