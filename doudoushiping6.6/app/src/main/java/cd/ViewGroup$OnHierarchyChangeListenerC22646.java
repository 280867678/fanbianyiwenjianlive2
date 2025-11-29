package cd;

import android.support.design.widget.CoordinatorLayout;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: cd.̖̙̙̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class ViewGroup$OnHierarchyChangeListenerC22646 implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: ̖̖̖̖̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ CoordinatorLayout f68553;

    public ViewGroup$OnHierarchyChangeListenerC22646(CoordinatorLayout coordinatorLayout) {
        this.f68553 = coordinatorLayout;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        if (this.f68553.̖̖̖̖̗̙ != null) {
            this.f68553.̖̖̖̖̗̙.onChildViewAdded(view, view2);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        this.f68553.̗̙̗̗(2);
        if (this.f68553.̖̖̖̖̗̙ != null) {
            this.f68553.̖̖̖̖̗̙.onChildViewRemoved(view, view2);
        }
    }
}
