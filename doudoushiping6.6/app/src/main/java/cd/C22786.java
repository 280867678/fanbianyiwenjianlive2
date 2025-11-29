package cd;

import android.support.p022v7.view.menu.ActionMenuItemView;

/* renamed from: cd.̗̗̖̖̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22786 extends AbstractView$OnAttachStateChangeListenerC22632 {

    /* renamed from: ̗̖̙̖̗̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActionMenuItemView f68921;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22786(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f68921 = actionMenuItemView;
    }

    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̙̗̙̙̙ */
    public AbstractC22759 mo72978() {
        if (this.f68921.̗̙̖̖̖̗̗ != null) {
            return this.f68921.̗̙̖̖̖̗̗.mo73092();
        }
        return null;
    }

    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̙̗̖̖̗ */
    protected boolean mo72977() {
        AbstractC22759 r0;
        return this.f68921.̗̖̙̖̗̙̗ != null && this.f68921.̗̖̙̖̗̙̗.m69044(this.f68921.̗̙̖̗̙̖̙) && (r0 = mo72978()) != null && r0.isShowing();
    }
}
