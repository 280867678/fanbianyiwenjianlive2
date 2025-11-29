package cd;

import android.content.Context;
import android.support.p019v4.view.ActionProvider;
import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;

/* renamed from: cd.̗̖̙̖̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class ActionProvider$VisibilityListenerC22747 extends C22822 implements ActionProvider.VisibilityListener {

    /* renamed from: ̗̖̙̗̖̗̖  reason: not valid java name and contains not printable characters */
    ActionProvider.VisibilityListener f68858;

    /* renamed from: ̗̙̙̗̗̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22748 f68859;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionProvider$VisibilityListenerC22747(C22748 r1, Context context, android.view.ActionProvider actionProvider) {
        super(r1, context, actionProvider);
        this.f68859 = r1;
    }

    @Override // android.support.p019v4.view.ActionProvider
    public View onCreateActionView(MenuItem menuItem) {
        return this.f69211.onCreateActionView(menuItem);
    }

    @Override // android.support.p019v4.view.ActionProvider
    public boolean overridesItemVisibility() {
        return this.f69211.overridesItemVisibility();
    }

    @Override // android.support.p019v4.view.ActionProvider
    public boolean isVisible() {
        return this.f69211.isVisible();
    }

    @Override // android.support.p019v4.view.ActionProvider
    public void refreshVisibility() {
        this.f69211.refreshVisibility();
    }

    @Override // android.support.p019v4.view.ActionProvider
    public void setVisibilityListener(ActionProvider.VisibilityListener visibilityListener) {
        this.f68858 = visibilityListener;
        this.f69211.setVisibilityListener(visibilityListener != null ? this : null);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public void onActionProviderVisibilityChanged(boolean z) {
        ActionProvider.VisibilityListener visibilityListener = this.f68858;
        if (visibilityListener != null) {
            visibilityListener.onActionProviderVisibilityChanged(z);
        }
    }
}
