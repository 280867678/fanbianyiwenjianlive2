package cd;

import android.support.p022v7.app.AlertController;
import android.view.View;
import android.widget.AbsListView;

/* renamed from: cd.̗̙̗̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22959 implements AbsListView.OnScrollListener {

    /* renamed from: ̖̗̖̖̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertController f69632;

    /* renamed from: ̖̗̖̙̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View f69633;

    /* renamed from: ̙̖̗̗̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View f69634;

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }

    public C22959(AlertController alertController, View view, View view2) {
        this.f69632 = alertController;
        this.f69633 = view;
        this.f69634 = view2;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        AlertController.̗(absListView, this.f69633, this.f69634);
    }
}
