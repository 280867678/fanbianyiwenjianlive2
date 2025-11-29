package cd;

import android.support.p022v7.widget.AppCompatSpinner;
import android.view.View;

/* renamed from: cd.̗̖̖̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22679 extends AbstractView$OnAttachStateChangeListenerC22632 {

    /* renamed from: ̗̗̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AppCompatSpinner f68626;

    /* renamed from: ̗̗̙̙̙̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22684 f68627;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22679(AppCompatSpinner appCompatSpinner, View view, C22684 r3) {
        super(view);
        this.f68626 = appCompatSpinner;
        this.f68627 = r3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cd.̗̖̖̗̗̗, cd.̗̖̙̗̖̖] */
    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̙̗̙̙̙ */
    public AbstractC22759 mo72978() {
        return this.f68627;
    }

    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̙̗̖̖̗ */
    public boolean mo72977() {
        if (AppCompatSpinner.̗(this.f68626).isShowing()) {
            return true;
        }
        AppCompatSpinner.̗(this.f68626).show();
        return true;
    }
}
