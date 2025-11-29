package cd;

import android.support.p019v4.widget.NestedScrollView;
import android.support.p022v7.app.AlertController;
import android.view.View;

/* renamed from: cd.̗̙̗̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22961 implements NestedScrollView.OnScrollChangeListener {

    /* renamed from: ̖̗̖̖̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertController f69638;

    /* renamed from: ̖̗̖̙̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View f69639;

    /* renamed from: ̙̖̗̗̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View f69640;

    public C22961(AlertController alertController, View view, View view2) {
        this.f69638 = alertController;
        this.f69639 = view;
        this.f69640 = view2;
    }

    @Override // android.support.p019v4.widget.NestedScrollView.OnScrollChangeListener
    public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        AlertController.̗(nestedScrollView, this.f69639, this.f69640);
    }
}
