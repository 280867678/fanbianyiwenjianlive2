package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.R;
import androidx.appcompat.app.c;
import androidx.appcompat.view.menu.m;

/* compiled from: MenuDialogHelper.java */
/* loaded from: classes.dex */
class g implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {
    private f o0;
    private c p0;
    d q0;
    private m.a r0;

    public g(f fVar) {
        this.o0 = fVar;
    }

    public void a(IBinder iBinder) {
        f fVar = this.o0;
        c.a aVar = new c.a(fVar.f());
        this.q0 = new d(aVar.b(), R.layout.abc_list_menu_item_layout);
        this.q0.a(this);
        this.o0.a(this.q0);
        aVar.a(this.q0.b(), this);
        View j = fVar.j();
        if (j != null) {
            aVar.a(j);
        } else {
            aVar.a(fVar.h()).b(fVar.i());
        }
        aVar.a((DialogInterface.OnKeyListener) this);
        this.p0 = aVar.a();
        this.p0.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.p0.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.p0.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.o0.a((i) this.q0.b().getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.q0.a(this.o0, true);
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
                Window window2 = this.p0.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.p0.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.o0.a(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.o0.performShortcut(i, keyEvent, 0);
    }

    public void a(m.a aVar) {
        this.r0 = aVar;
    }

    public void a() {
        c cVar = this.p0;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.m.a
    public void a(@NonNull f fVar, boolean z) {
        if (z || fVar == this.o0) {
            a();
        }
        m.a aVar = this.r0;
        if (aVar != null) {
            aVar.a(fVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.m.a
    public boolean a(@NonNull f fVar) {
        m.a aVar = this.r0;
        if (aVar != null) {
            return aVar.a(fVar);
        }
        return false;
    }
}
