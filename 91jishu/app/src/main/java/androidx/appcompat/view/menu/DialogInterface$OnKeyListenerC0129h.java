package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.DialogInterfaceC0065b;
import androidx.appcompat.view.menu.AbstractC0141m;
import p006b.p007a.C0869g;

/* renamed from: androidx.appcompat.view.menu.h */
/* loaded from: classes.dex */
class DialogInterface$OnKeyListenerC0129h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, AbstractC0141m.AbstractC0142a {

    /* renamed from: a */
    private C0126g f564a;

    /* renamed from: b */
    private DialogInterfaceC0065b f565b;

    /* renamed from: c */
    C0123e f566c;

    /* renamed from: d */
    private AbstractC0141m.AbstractC0142a f567d;

    public DialogInterface$OnKeyListenerC0129h(C0126g c0126g) {
        this.f564a = c0126g;
    }

    /* renamed from: a */
    public void m26144a() {
        DialogInterfaceC0065b dialogInterfaceC0065b = this.f565b;
        if (dialogInterfaceC0065b != null) {
            dialogInterfaceC0065b.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
    /* renamed from: b */
    public void mo25763b(C0126g c0126g, boolean z) {
        if (z || c0126g == this.f564a) {
            m26144a();
        }
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f567d;
        if (abstractC0142a != null) {
            abstractC0142a.mo25763b(c0126g, z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
    /* renamed from: c */
    public boolean mo25762c(C0126g c0126g) {
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f567d;
        if (abstractC0142a != null) {
            return abstractC0142a.mo25762c(c0126g);
        }
        return false;
    }

    /* renamed from: d */
    public void m26143d(IBinder iBinder) {
        C0126g c0126g = this.f564a;
        DialogInterfaceC0065b.C0066a c0066a = new DialogInterfaceC0065b.C0066a(c0126g.m26148w());
        C0123e c0123e = new C0123e(c0066a.getContext(), C0869g.f4383l);
        this.f566c = c0123e;
        c0123e.mo26094h(this);
        this.f564a.m26172b(this.f566c);
        c0066a.m26429a(this.f566c.m26203a(), this);
        View m26193A = c0126g.m26193A();
        if (m26193A != null) {
            c0066a.m26427c(m26193A);
        } else {
            c0066a.m26426d(c0126g.m26146y()).setTitle(c0126g.m26145z());
        }
        c0066a.m26422h(this);
        DialogInterfaceC0065b create = c0066a.create();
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
        this.f564a.m26185N((C0130i) this.f566c.m26203a().getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f566c.mo9384b(this.f564a, true);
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
                this.f564a.m26166e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f564a.performShortcut(i, keyEvent, 0);
    }
}
