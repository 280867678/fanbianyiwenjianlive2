package cd;

import android.support.p022v7.widget.ScrollingTabContainerView;
import android.view.View;

/* renamed from: cd.̖̙̗̖̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnClickListenerC22589 implements View.OnClickListener {

    /* renamed from: ̗̗̗̙̗̖̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ScrollingTabContainerView f68462;

    public View$OnClickListenerC22589(ScrollingTabContainerView scrollingTabContainerView) {
        this.f68462 = scrollingTabContainerView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ((ScrollingTabContainerView.TabView) view).̗̙̙̗̙̗().select();
        int childCount = this.f68462.̗̗̗̖̙̙̖.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.f68462.̗̗̗̖̙̙̖.getChildAt(i);
            childAt.setSelected(childAt == view);
        }
    }
}
