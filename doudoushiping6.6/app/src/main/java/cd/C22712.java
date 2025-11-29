package cd;

import android.content.Context;
import android.support.p019v4.view.GravityCompat;
import android.support.p022v7.widget.ActionMenuPresenter;
import android.view.View;

/* renamed from: cd.̗̖̗̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22712 extends C22752 {

    /* renamed from: ̗̖̗̙̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActionMenuPresenter f68747;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22712(ActionMenuPresenter actionMenuPresenter, Context context, C22807 r9, View view, boolean z) {
        super(context, r9, view, z, C22897.actionOverflowMenuStyle);
        this.f68747 = actionMenuPresenter;
        setGravity(GravityCompat.END);
        mo68981(actionMenuPresenter.̗̖̗̙̖̖̖);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.C22752
    public void onDismiss() {
        if (ActionMenuPresenter.̗(this.f68747) != null) {
            ActionMenuPresenter.̖(this.f68747).close();
        }
        this.f68747.̗̙̗̖̗̙̗ = null;
        super.onDismiss();
    }
}
