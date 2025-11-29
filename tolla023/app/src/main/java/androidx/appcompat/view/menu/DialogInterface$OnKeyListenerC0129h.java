package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.DialogInterfaceC0065b;
import androidx.appcompat.view.menu.AbstractC0141m;
import p006b.p007a.C0877g;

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
    public void m27179a() {
        DialogInterfaceC0065b dialogInterfaceC0065b = this.f565b;
        if (dialogInterfaceC0065b != null) {
            dialogInterfaceC0065b.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
    /* renamed from: b */
    public void mo26798b(C0126g c0126g, boolean z) {
        if (z || c0126g == this.f564a) {
            m27179a();
        }
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f567d;
        if (abstractC0142a != null) {
            abstractC0142a.mo26798b(c0126g, z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
    /* renamed from: c */
    public boolean mo26797c(C0126g c0126g) {
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f567d;
        if (abstractC0142a != null) {
            return abstractC0142a.mo26797c(c0126g);
        }
        return false;
    }

    /* renamed from: d */
    public void m27178d(IBinder iBinder) {
        C0126g c0126g = this.f564a;
        DialogInterfaceC0065b.C0066a c0066a = new DialogInterfaceC0065b.C0066a(c0126g.m27183w());
        C0123e c0123e = new C0123e(c0066a.getContext(), C0877g.f4368l);
        this.f566c = c0123e;
        c0123e.mo27129h(this);
        this.f564a.m27207b(this.f566c);
        c0066a.m27464a(this.f566c.m27238a(), this);
        View m27228A = c0126g.m27228A();
        if (m27228A != null) {
            c0066a.m27462c(m27228A);
        } else {
            c0066a.m27461d(c0126g.m27181y()).setTitle(c0126g.m27180z());
        }
        c0066a.m27457h(this);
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
        this.f564a.m27220N((C0130i) this.f566c.m27238a().getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f566c.mo10294b(this.f564a, true);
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
                this.f564a.m27201e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f564a.performShortcut(i, keyEvent, 0);
    }
}
