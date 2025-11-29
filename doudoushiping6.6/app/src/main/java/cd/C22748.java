package cd;

import android.content.Context;
import android.support.annotation.RestrictTo;
import android.support.p019v4.internal.view.SupportMenuItem;
import android.support.p022v7.view.menu.MenuItemWrapperICS;
import android.view.ActionProvider;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC22935(16)
@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̙̖̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22748 extends MenuItemWrapperICS {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C22748(Context context, SupportMenuItem supportMenuItem) {
        super(context, supportMenuItem);
    }

    /* renamed from: ̗ */
    public C22822 m69120(ActionProvider actionProvider) {
        return new ActionProvider$VisibilityListenerC22747(this, this.mContext, actionProvider);
    }
}
