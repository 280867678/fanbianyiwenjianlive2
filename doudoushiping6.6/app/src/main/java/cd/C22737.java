package cd;

import android.support.p022v7.widget.ActivityChooserView;
import android.view.View;

/* renamed from: cd.̗̖̗̙̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22737 extends AbstractView$OnAttachStateChangeListenerC22632 {

    /* renamed from: ̗̖̗̗̙̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActivityChooserView f68835;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22737(ActivityChooserView activityChooserView, View view) {
        super(view);
        this.f68835 = activityChooserView;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.support.v7.widget.ListPopupWindow, cd.̗̖̙̗̖̖] */
    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̙̗̙̙̙ */
    public AbstractC22759 mo72978() {
        return this.f68835.getListPopupWindow();
    }

    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̙̗̖̖̗ */
    protected boolean mo72977() {
        this.f68835.̗̖̙̖̗̙();
        return true;
    }

    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̗̖̖̙̙̖ */
    protected boolean mo72975() {
        this.f68835.̗̖̖̖̖̗();
        return true;
    }
}
