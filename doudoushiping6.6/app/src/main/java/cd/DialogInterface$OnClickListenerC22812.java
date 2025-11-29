package cd;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* renamed from: cd.̗̗̖̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class DialogInterface$OnClickListenerC22812 implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnKeyListener, AbstractC22756 {

    /* renamed from: ̗̖̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    private C22807 f69034;

    /* renamed from: ̗̖̙̗̖̖̖  reason: not valid java name and contains not printable characters */
    C22803 f69035;

    /* renamed from: ̗̙̖̗̙̗̖  reason: not valid java name and contains not printable characters */
    private DialogInterfaceC22978 f69036;

    /* renamed from: ̗̙̙̗̖̙̗  reason: not valid java name and contains not printable characters */
    private AbstractC22756 f69037;

    public DialogInterface$OnClickListenerC22812(C22807 r1) {
        this.f69034 = r1;
    }

    /* renamed from: ̗ */
    public void m69046(IBinder iBinder) {
        C22807 r0 = this.f69034;
        C22977 r1 = new C22977(r0.getContext());
        this.f69035 = new C22803(r1.getContext(), C22826.abc_list_menu_item_layout);
        this.f69035.mo69081(this);
        this.f69034.m69062(this.f69035);
        r1.m68745(this.f69035.getAdapter(), this);
        View view = r0.m73213();
        if (view != null) {
            r1.m73433(view);
        } else {
            r1.m68735(r0.m73211()).m68734(r0.m73222());
        }
        r1.m68751((DialogInterface.OnKeyListener) this);
        this.f69036 = r1.m73429();
        this.f69036.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f69036.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f69036.show();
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
                Window window2 = this.f69036.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f69036.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f69034.m73214(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f69034.performShortcut(i, keyEvent, 0);
    }

    /* renamed from: ̗̙ */
    public void m69045(AbstractC22756 r1) {
        this.f69037 = r1;
    }

    public void dismiss() {
        DialogInterfaceC22978 r0 = this.f69036;
        if (r0 != null) {
            r0.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f69035.mo69079(this.f69034, true);
    }

    @Override // cd.AbstractC22756
    /* renamed from: ̖ */
    public void mo68778(C22807 r2, boolean z) {
        if (z || r2 == this.f69034) {
            dismiss();
        }
        AbstractC22756 r0 = this.f69037;
        if (r0 != null) {
            r0.mo68778(r2, z);
        }
    }

    @Override // cd.AbstractC22756
    /* renamed from: ̗̙ */
    public boolean mo68777(C22807 r2) {
        AbstractC22756 r0 = this.f69037;
        if (r0 != null) {
            return r0.mo68777(r2);
        }
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f69034.m69064((C22817) this.f69035.getAdapter().getItem(i), 0);
    }
}
