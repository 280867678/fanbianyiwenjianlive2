package android.support.p036v7.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.support.p036v7.app.AlertDialog;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.menu.MenuPresenter;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* renamed from: android.support.v7.view.menu.i */
/* loaded from: classes.dex */
class MenuDialogHelper implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnKeyListener, MenuPresenter.AbstractC0614a {

    /* renamed from: a */
    ListMenuPresenter f3257a;

    /* renamed from: b */
    private MenuBuilder f3258b;

    /* renamed from: c */
    private AlertDialog f3259c;

    /* renamed from: d */
    private MenuPresenter.AbstractC0614a f3260d;

    public MenuDialogHelper(MenuBuilder hVar) {
        this.f3258b = hVar;
    }

    /* renamed from: a */
    public void m22970a(IBinder iBinder) {
        MenuBuilder hVar = this.f3258b;
        AlertDialog.C0541a aVar = new AlertDialog.C0541a(hVar.m22985f());
        this.f3257a = new ListMenuPresenter(aVar.m23345a(), C0512a.C0519g.abc_list_menu_item_layout);
        this.f3257a.mo22435a(this);
        this.f3258b.m23008a(this.f3257a);
        aVar.m23340a(this.f3257a.m23026a(), this);
        View p = hVar.m22974p();
        if (p != null) {
            aVar.m23341a(p);
        } else {
            aVar.m23342a(hVar.m22975o()).m23339a(hVar.m22976n());
        }
        aVar.m23343a(this);
        this.f3259c = aVar.m23336b();
        this.f3259c.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f3259c.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f3259c.show();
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
                Window window2 = this.f3259c.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f3259c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f3258b.m22998a(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f3258b.performShortcut(i, keyEvent, 0);
    }

    /* renamed from: a */
    public void m22971a() {
        AlertDialog cVar = this.f3259c;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f3257a.mo21885a(this.f3258b, true);
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter.AbstractC0614a
    /* renamed from: a */
    public void mo21853a(MenuBuilder hVar, boolean z) {
        if (z || hVar == this.f3258b) {
            m22971a();
        }
        MenuPresenter.AbstractC0614a aVar = this.f3260d;
        if (aVar != null) {
            aVar.mo21853a(hVar, z);
        }
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter.AbstractC0614a
    /* renamed from: a */
    public boolean mo21854a(MenuBuilder hVar) {
        MenuPresenter.AbstractC0614a aVar = this.f3260d;
        if (aVar != null) {
            return aVar.mo21854a(hVar);
        }
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f3258b.m23004a((MenuItemImpl) this.f3257a.m23026a().getItem(i), 0);
    }
}
