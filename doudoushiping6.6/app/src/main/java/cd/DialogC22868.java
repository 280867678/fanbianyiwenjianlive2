package cd;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.RestrictTo;
import android.support.p022v7.app.ActionBar;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: cd.̗̗̙̖̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class DialogC22868 extends Dialog implements AbstractC22982 {

    /* renamed from: ̙̗̖̖̙̗  reason: not valid java name and contains not printable characters */
    private AbstractC22981 f69434;

    @Override // cd.AbstractC22982
    @AbstractC22926
    /* renamed from: ̖ */
    public AbstractC22849 mo68724(AbstractC22848 r1) {
        return null;
    }

    @Override // cd.AbstractC22982
    /* renamed from: ̖ */
    public void mo68723(AbstractC22849 r1) {
    }

    @Override // cd.AbstractC22982
    /* renamed from: ̗ */
    public void mo68722(AbstractC22849 r1) {
    }

    public DialogC22868(Context context) {
        this(context, 0);
    }

    public DialogC22868(Context context, int i) {
        super(context, m68896(context, i));
        m73309().onCreate(null);
        m73309().mo73383();
    }

    protected DialogC22868(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        m73309().m73447();
        super.onCreate(bundle);
        m73309().onCreate(bundle);
    }

    /* renamed from: ̖̙̙̖̖  reason: not valid java name and contains not printable characters */
    public ActionBar m73310() {
        return m73309().mo73384();
    }

    @Override // android.app.Dialog
    public void setContentView(@AbstractC22650 int i) {
        m73309().setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        m73309().setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m73309().setContentView(view, layoutParams);
    }

    @Override // android.app.Dialog
    @AbstractC22926
    public <T extends View> T findViewById(@AbstractC22559 int i) {
        return (T) m73309().findViewById(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m73309().setTitle(charSequence);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        m73309().setTitle(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m73309().addContentView(view, layoutParams);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        m73309().onStop();
    }

    /* renamed from: ̖̙̙̙  reason: not valid java name and contains not printable characters */
    public boolean m73311(int i) {
        return m73309().requestWindowFeature(i);
    }

    @Override // android.app.Dialog
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public void invalidateOptionsMenu() {
        m73309().invalidateOptionsMenu();
    }

    /* renamed from: ̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    public AbstractC22981 m73309() {
        if (this.f69434 == null) {
            this.f69434 = AbstractC22981.m68729(this, this);
        }
        return this.f69434;
    }

    /* renamed from: ̗̖ */
    private static int m68896(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C22897.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }
}
