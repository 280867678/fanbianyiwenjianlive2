package cd;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.cloudinject.feature.ann.Dex2C;

@Dex2C
/* renamed from: cd.̖̖̗̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class AlertDialogC22379 extends AlertDialog {

    /* renamed from: ̖̙̖̗̖̖̗  reason: not valid java name and contains not printable characters */
    private View f67952;

    /* renamed from: ̖̙̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    private View f67953;

    /* renamed from: ̙̖̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    private View.OnClickListener f67954;

    /* renamed from: ̙̙̖̗̙̖̖  reason: not valid java name and contains not printable characters */
    private View f67955;

    /* renamed from: ̙̙̖̗̙̙̙  reason: not valid java name and contains not printable characters */
    private View.OnClickListener f67956;

    /* renamed from: ̙̙̙̙̖̗̖  reason: not valid java name and contains not printable characters */
    private View.OnClickListener f67957;

    /* renamed from: ̙̙̙̙̙̗̙  reason: not valid java name and contains not printable characters */
    private boolean f67958 = true;

    public AlertDialogC22379(Context context) {
        super(context);
    }

    /* renamed from: ̗ */
    public void mo69582(String str, View.OnClickListener onClickListener) {
        this.f67954 = onClickListener;
        setButton(-1, str, (DialogInterface.OnClickListener) null);
    }

    /* renamed from: ̖ */
    public void mo69583(String str, View.OnClickListener onClickListener) {
        this.f67957 = onClickListener;
        setButton(-2, str, (DialogInterface.OnClickListener) null);
    }

    /* renamed from: ̗̙ */
    public void mo69581(String str, View.OnClickListener onClickListener) {
        this.f67956 = onClickListener;
        setButton(-3, str, (DialogInterface.OnClickListener) null);
    }

    public void setMessage(String str) {
        super.setMessage((CharSequence) str);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        this.f67958 = z;
    }

    public boolean isCancelable() {
        return this.f67958;
    }

    @Override // android.app.Dialog
    public void show() {
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2;
        View.OnClickListener onClickListener3;
        super.show();
        this.f67952 = getButton(-1);
        View view = this.f67952;
        if (!(view == null || (onClickListener3 = this.f67954) == null)) {
            view.setOnClickListener(onClickListener3);
        }
        this.f67955 = getButton(-2);
        View view2 = this.f67955;
        if (!(view2 == null || (onClickListener2 = this.f67957) == null)) {
            view2.setOnClickListener(onClickListener2);
        }
        this.f67953 = getButton(-3);
        View view3 = this.f67953;
        if (view3 != null && (onClickListener = this.f67956) != null) {
            view3.setOnClickListener(onClickListener);
        }
    }
}
