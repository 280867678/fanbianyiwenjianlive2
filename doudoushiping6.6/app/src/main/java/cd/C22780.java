package cd;

import android.content.Context;
import android.support.p022v7.widget.ActionMenuPresenter;
import android.view.View;

/* renamed from: cd.̗̖̙̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22780 extends C22752 {

    /* renamed from: ̗̖̗̙̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActionMenuPresenter f68916;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22780(ActionMenuPresenter actionMenuPresenter, Context context, SubMenuC22769 r9, View view) {
        super(context, r9, view, false, C22897.actionOverflowMenuStyle);
        this.f68916 = actionMenuPresenter;
        if (!((C22817) r9.getItem()).m73261()) {
            setAnchorView(actionMenuPresenter.̗̖̗̖̖̗̙ == null ? (View) ActionMenuPresenter.̗̙(actionMenuPresenter) : actionMenuPresenter.̗̖̗̖̖̗̙);
        }
        mo68981(actionMenuPresenter.̗̖̗̙̖̖̖);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.C22752
    public void onDismiss() {
        ActionMenuPresenter actionMenuPresenter = this.f68916;
        actionMenuPresenter.̗̙̗̙̖̗̖ = null;
        actionMenuPresenter.̗̖̗̙̖̗̙ = 0;
        super.onDismiss();
    }
}
