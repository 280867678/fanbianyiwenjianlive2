package cd;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.RestrictTo;
import android.support.p022v7.app.AlertController;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

/* renamed from: cd.̗̙̗̙̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class DialogInterfaceC22978 extends DialogC22868 implements DialogInterface {

    /* renamed from: ̖̗̖̙̗̖  reason: not valid java name and contains not printable characters */
    static final int f69697 = 0;

    /* renamed from: ̙̗̖̖̖̖  reason: not valid java name and contains not printable characters */
    static final int f69698 = 1;

    /* renamed from: ̖̙̗̗̗̖  reason: not valid java name and contains not printable characters */
    final AlertController f69699;

    protected DialogInterfaceC22978(@AbstractC22905 Context context) {
        this(context, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DialogInterfaceC22978(@AbstractC22905 Context context, @AbstractC22958 int i) {
        super(context, m68731(context, i));
        this.f69699 = new AlertController(getContext(), this, getWindow());
    }

    protected DialogInterfaceC22978(@AbstractC22905 Context context, boolean z, @AbstractC22926 DialogInterface.OnCancelListener onCancelListener) {
        this(context, 0);
        setCancelable(z);
        setOnCancelListener(onCancelListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̗ */
    public static int m68731(@AbstractC22905 Context context, @AbstractC22958 int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C22897.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public Button getButton(int i) {
        return this.f69699.getButton(i);
    }

    public ListView getListView() {
        return this.f69699.getListView();
    }

    @Override // cd.DialogC22868, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f69699.setTitle(charSequence);
    }

    public void setCustomTitle(View view) {
        this.f69699.setCustomTitle(view);
    }

    public void setMessage(CharSequence charSequence) {
        this.f69699.setMessage(charSequence);
    }

    public void setView(View view) {
        this.f69699.setView(view);
    }

    public void setView(View view, int i, int i2, int i3, int i4) {
        this.f69699.setView(view, i, i2, i3, i4);
    }

    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: ̙̖̖̙  reason: not valid java name and contains not printable characters */
    void m73441(int i) {
        this.f69699.̙̖̖̙(i);
    }

    public void setButton(int i, CharSequence charSequence, Message message) {
        this.f69699.̗(i, charSequence, null, message, null);
    }

    public void setButton(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.f69699.̗(i, charSequence, onClickListener, null, null);
    }

    /* renamed from: ̗ */
    public void m68732(int i, CharSequence charSequence, Drawable drawable, DialogInterface.OnClickListener onClickListener) {
        this.f69699.̗(i, charSequence, onClickListener, null, drawable);
    }

    public void setIcon(int i) {
        this.f69699.setIcon(i);
    }

    public void setIcon(Drawable drawable) {
        this.f69699.setIcon(drawable);
    }

    public void setIconAttribute(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        this.f69699.setIcon(typedValue.resourceId);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.DialogC22868, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f69699.̙̙̙̗̗();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f69699.onKeyDown(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.f69699.onKeyUp(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }
}
