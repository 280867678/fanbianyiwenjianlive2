package cd;

import android.support.p022v7.widget.ActionMenuPresenter;
import android.view.View;

/* renamed from: cd.̗̖̗̖̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22706 extends AbstractView$OnAttachStateChangeListenerC22632 {

    /* renamed from: ̗̙̗̖̗̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActionMenuPresenter.OverflowMenuButton f68739;

    /* renamed from: ̗̙̗̙̗̖̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActionMenuPresenter f68740;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22706(ActionMenuPresenter.OverflowMenuButton overflowMenuButton, View view, ActionMenuPresenter actionMenuPresenter) {
        super(view);
        this.f68739 = overflowMenuButton;
        this.f68740 = actionMenuPresenter;
    }

    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̙̗̙̙̙ */
    public AbstractC22759 mo72978() {
        if (this.f68739.̗̖̗̙̙̗̖.̗̙̗̖̗̙̗ == null) {
            return null;
        }
        return this.f68739.̗̖̗̙̙̗̖.̗̙̗̖̗̙̗.m73163();
    }

    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̙̗̖̖̗ */
    public boolean mo72977() {
        this.f68739.̗̖̗̙̙̗̖.showOverflowMenu();
        return true;
    }

    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̗̖̖̙̙̖ */
    public boolean mo72975() {
        if (this.f68739.̗̖̗̙̙̗̖.̗̙̗̙̗̙̙ != null) {
            return false;
        }
        this.f68739.̗̖̗̙̙̗̖.hideOverflowMenu();
        return true;
    }
}
