package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.C0060R;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.menu.MenuPresenter;

/* renamed from: androidx.appcompat.view.menu.g */
/* loaded from: classes.dex */
class MenuDialogHelper implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnKeyListener, MenuPresenter.AbstractC0163a {

    /* renamed from: a */
    ListMenuPresenter f800a;

    /* renamed from: b */
    private MenuBuilder f801b;

    /* renamed from: c */
    private AlertDialog f802c;

    /* renamed from: d */
    private MenuPresenter.AbstractC0163a f803d;

    public MenuDialogHelper(MenuBuilder fVar) {
        this.f801b = fVar;
    }

    /* renamed from: a */
    public void m43181a(IBinder iBinder) {
        MenuBuilder fVar = this.f801b;
        AlertDialog.C0112a aVar = new AlertDialog.C0112a(fVar.m43197g());
        this.f800a = new ListMenuPresenter(aVar.m43626a(), C0060R.C0063layout.abc_list_menu_item_layout);
        this.f800a.mo17268a(this);
        this.f801b.m43221a(this.f800a);
        aVar.m43610a(this.f800a.m43248a(), this);
        View q = fVar.m43185q();
        if (q != null) {
            aVar.m43614a(q);
        } else {
            aVar.m43615a(fVar.m43186p()).m43609a(fVar.m43187o());
        }
        aVar.m43619a((DialogInterface.OnKeyListener) this);
        this.f802c = aVar.m43603b();
        this.f802c.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f802c.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f802c.show();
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
                Window window2 = this.f802c.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f802c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f801b.m43211b(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f801b.performShortcut(i, keyEvent, 0);
    }

    /* renamed from: a */
    public void m43180a(MenuPresenter.AbstractC0163a aVar) {
        this.f803d = aVar;
    }

    /* renamed from: a */
    public void m43182a() {
        AlertDialog cVar = this.f802c;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f800a.mo17270a(this.f801b, true);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0163a
    /* renamed from: a */
    public void mo43031a(@NonNull MenuBuilder fVar, boolean z) {
        if (z || fVar == this.f801b) {
            m43182a();
        }
        MenuPresenter.AbstractC0163a aVar = this.f803d;
        if (aVar != null) {
            aVar.mo43031a(fVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0163a
    /* renamed from: a */
    public boolean mo43032a(@NonNull MenuBuilder fVar) {
        MenuPresenter.AbstractC0163a aVar = this.f803d;
        if (aVar != null) {
            return aVar.mo43032a(fVar);
        }
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f801b.m43225a((MenuItemImpl) this.f800a.m43248a().getItem(i), 0);
    }
}
