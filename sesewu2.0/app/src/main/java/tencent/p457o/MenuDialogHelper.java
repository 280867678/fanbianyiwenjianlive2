package tencent.p457o;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import tencent.p302j.AlertDialog;
import tencent.p457o.ListMenuPresenter;
import tencent.p457o.MenuPresenter;

/* renamed from: tencent.o.h */
/* loaded from: classes.dex */
public class MenuDialogHelper implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, MenuPresenter.AbstractC3581a {

    /* renamed from: a */
    public MenuBuilder f15150a;

    /* renamed from: b */
    public AlertDialog f15151b;

    /* renamed from: c */
    public ListMenuPresenter f15152c;

    public MenuDialogHelper(MenuBuilder gVar) {
        this.f15150a = gVar;
    }

    @Override // tencent.p457o.MenuPresenter.AbstractC3581a
    /* renamed from: a */
    public void mo5216a(MenuBuilder gVar, boolean z) {
        AlertDialog cVar;
        if ((z || gVar == this.f15150a) && (cVar = this.f15151b) != null) {
            cVar.dismiss();
        }
    }

    @Override // tencent.p457o.MenuPresenter.AbstractC3581a
    /* renamed from: b */
    public boolean mo5215b(MenuBuilder gVar) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f15150a.m6663r(((ListMenuPresenter.C3571a) this.f15152c.m6679e()).getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        ListMenuPresenter eVar = this.f15152c;
        MenuBuilder gVar = this.f15150a;
        MenuPresenter.AbstractC3581a aVar = eVar.f15116e;
        if (aVar != null) {
            aVar.mo5216a(gVar, true);
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f15151b.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f15151b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f15150a.m6670c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f15150a.performShortcut(i, keyEvent, 0);
    }
}
