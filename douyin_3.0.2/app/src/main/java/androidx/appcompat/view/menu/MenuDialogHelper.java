package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.C0060R;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.menu.MenuPresenter;

/* renamed from: androidx.appcompat.view.menu.g */
/* loaded from: classes.dex */
class MenuDialogHelper implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnKeyListener, MenuPresenter.AbstractC0159a {

    /* renamed from: a */
    ListMenuPresenter f807a;

    /* renamed from: b */
    private MenuBuilder f808b;

    /* renamed from: c */
    private AlertDialog f809c;

    /* renamed from: d */
    private MenuPresenter.AbstractC0159a f810d;

    public MenuDialogHelper(MenuBuilder fVar) {
        this.f808b = fVar;
    }

    /* renamed from: a */
    public void m38257a(IBinder iBinder) {
        MenuBuilder fVar = this.f808b;
        AlertDialog.C0109a aVar = new AlertDialog.C0109a(fVar.m38273g());
        this.f807a = new ListMenuPresenter(aVar.m38701a(), C0060R.C0063layout.abc_list_menu_item_layout);
        this.f807a.mo14683a(this);
        this.f808b.m38297a(this.f807a);
        aVar.m38685a(this.f807a.m38324a(), this);
        View q = fVar.m38261q();
        if (q != null) {
            aVar.m38689a(q);
        } else {
            aVar.m38690a(fVar.m38262p()).m38684a(fVar.m38263o());
        }
        aVar.m38694a((DialogInterface.OnKeyListener) this);
        this.f809c = aVar.m38678b();
        this.f809c.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f809c.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f809c.show();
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
                Window window2 = this.f809c.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f809c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f808b.m38287b(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f808b.performShortcut(i, keyEvent, 0);
    }

    /* renamed from: a */
    public void m38256a(MenuPresenter.AbstractC0159a aVar) {
        this.f810d = aVar;
    }

    /* renamed from: a */
    public void m38258a() {
        AlertDialog cVar = this.f809c;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f807a.mo14685a(this.f808b, true);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0159a
    /* renamed from: a */
    public void mo38108a(MenuBuilder fVar, boolean z) {
        if (z || fVar == this.f808b) {
            m38258a();
        }
        MenuPresenter.AbstractC0159a aVar = this.f810d;
        if (aVar != null) {
            aVar.mo38108a(fVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0159a
    /* renamed from: a */
    public boolean mo38109a(MenuBuilder fVar) {
        MenuPresenter.AbstractC0159a aVar = this.f810d;
        if (aVar != null) {
            return aVar.mo38109a(fVar);
        }
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f808b.m38301a((MenuItemImpl) this.f807a.m38324a().getItem(i), 0);
    }
}
