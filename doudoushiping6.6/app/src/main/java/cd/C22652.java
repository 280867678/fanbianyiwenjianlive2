package cd;

import android.view.View;

/* renamed from: cd.̖̙̙̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22652 extends AbstractView$OnAttachStateChangeListenerC22632 {

    /* renamed from: ̗̗̗̙̙̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22647 f68561;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22652(C22647 r1, View view) {
        super(view);
        this.f68561 = r1;
    }

    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̙̗̖̖̗ */
    protected boolean mo72977() {
        this.f68561.show();
        return true;
    }

    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̗̖̖̙̙̖ */
    protected boolean mo72975() {
        this.f68561.dismiss();
        return true;
    }

    @Override // cd.AbstractView$OnAttachStateChangeListenerC22632
    /* renamed from: ̙̗̙̙̙ */
    public AbstractC22759 mo72978() {
        return this.f68561.f68559.m73163();
    }
}
