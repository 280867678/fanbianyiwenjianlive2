package cd;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import com.cloudinject.feature.ann.Dex2C;

@Dex2C
/* renamed from: cd.̖̖̖̖̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class AlertDialogC22315 extends AlertDialog {

    /* renamed from: ̖̙̙̗̖̖̙  reason: not valid java name and contains not printable characters */
    private Button f67879;

    /* renamed from: ̙̖̖̗̙̗̖  reason: not valid java name and contains not printable characters */
    private Button f67880;

    /* renamed from: ̙̖̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    private View.OnClickListener f67881;

    /* renamed from: ̙̙̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    private Button f67882;

    /* renamed from: ̙̙̖̗̙̙̙  reason: not valid java name and contains not printable characters */
    private View.OnClickListener f67883;

    /* renamed from: ̙̙̙̙̖̗̖  reason: not valid java name and contains not printable characters */
    private View.OnClickListener f67884;

    public AlertDialogC22315(Context context) {
        super(context);
    }

    /* renamed from: ̗ */
    public void m69662(String str, View.OnClickListener onClickListener) {
        this.f67881 = onClickListener;
        setButton(-1, str, (DialogInterface.OnClickListener) null);
    }

    /* renamed from: ̖ */
    public void m69663(String str, View.OnClickListener onClickListener) {
        this.f67884 = onClickListener;
        setButton(-2, str, (DialogInterface.OnClickListener) null);
    }

    /* renamed from: ̗̙ */
    public void m69661(String str, View.OnClickListener onClickListener) {
        this.f67883 = onClickListener;
        setButton(-3, str, (DialogInterface.OnClickListener) null);
    }

    @Override // android.app.Dialog
    public void show() {
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2;
        View.OnClickListener onClickListener3;
        super.show();
        this.f67879 = getButton(-1);
        Button button = this.f67879;
        if (!(button == null || (onClickListener3 = this.f67881) == null)) {
            button.setOnClickListener(onClickListener3);
        }
        this.f67880 = getButton(-2);
        Button button2 = this.f67880;
        if (!(button2 == null || (onClickListener2 = this.f67884) == null)) {
            button2.setOnClickListener(onClickListener2);
        }
        this.f67882 = getButton(-3);
        Button button3 = this.f67882;
        if (button3 != null && (onClickListener = this.f67883) != null) {
            button3.setOnClickListener(onClickListener);
        }
    }
}
