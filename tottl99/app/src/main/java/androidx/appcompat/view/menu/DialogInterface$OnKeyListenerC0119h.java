package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.DialogInterfaceC0055b;
import androidx.appcompat.view.menu.AbstractC0131m;
import p006b.p007a.C0851g;

/* renamed from: androidx.appcompat.view.menu.h */
/* loaded from: classes.dex */
class DialogInterface$OnKeyListenerC0119h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, AbstractC0131m.AbstractC0132a {

    /* renamed from: a */
    private C0116g f564a;

    /* renamed from: b */
    private DialogInterfaceC0055b f565b;

    /* renamed from: c */
    C0113e f566c;

    /* renamed from: d */
    private AbstractC0131m.AbstractC0132a f567d;

    public DialogInterface$OnKeyListenerC0119h(C0116g c0116g) {
        this.f564a = c0116g;
    }

    /* renamed from: a */
    public void mo680a() {
        DialogInterfaceC0055b dialogInterfaceC0055b = this.f565b;
        if (dialogInterfaceC0055b != null) {
            dialogInterfaceC0055b.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m.AbstractC0132a
    /* renamed from: b */
    public void mo339b(C0116g c0116g, boolean z) {
        if (z || c0116g == this.f564a) {
            mo680a();
        }
        AbstractC0131m.AbstractC0132a abstractC0132a = this.f567d;
        if (abstractC0132a != null) {
            abstractC0132a.mo339b(c0116g, z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m.AbstractC0132a
    /* renamed from: c */
    public boolean mo340c(C0116g c0116g) {
        AbstractC0131m.AbstractC0132a abstractC0132a = this.f567d;
        if (abstractC0132a != null) {
            return abstractC0132a.mo340c(c0116g);
        }
        return false;
    }

    /* renamed from: d */
    public void mo681d(IBinder iBinder) {
        C0116g c0116g = this.f564a;
        DialogInterfaceC0055b.C0056a c0056a = new DialogInterfaceC0055b.C0056a(c0116g.mo676w());
        C0113e c0113e = new C0113e(c0056a.getContext(), C0851g.f4377l);
        this.f566c = c0113e;
        c0113e.mo541h(this);
        this.f564a.mo638b(this.f566c);
        c0056a.mo255a(this.f566c.mo583a(), this);
        View mo604A = c0116g.mo604A();
        if (mo604A != null) {
            c0056a.mo257c(mo604A);
        } else {
            c0056a.mo259d(c0116g.mo678y()).setTitle(c0116g.mo679z());
        }
        c0056a.mo264h(this);
        DialogInterfaceC0055b create = c0056a.create();
        this.f565b = create;
        create.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f565b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f565b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f564a.mo616N((C0120i) this.f566c.mo583a().getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f566c.mo536b(this.f564a, true);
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
                Window window2 = this.f565b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f565b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f564a.mo647e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f564a.performShortcut(i, keyEvent, 0);
    }
}
