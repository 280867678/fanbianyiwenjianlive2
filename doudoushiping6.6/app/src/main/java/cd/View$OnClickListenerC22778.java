package cd;

import android.support.p022v7.widget.ActionBarContextView;
import android.view.View;

/* renamed from: cd.̗̖̙̙̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnClickListenerC22778 implements View.OnClickListener {

    /* renamed from: ̗̙̗̖̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActionBarContextView f68914;

    /* renamed from: ̗̙̗̙̙̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AbstractC22849 f68915;

    public View$OnClickListenerC22778(ActionBarContextView actionBarContextView, AbstractC22849 r2) {
        this.f68914 = actionBarContextView;
        this.f68915 = r2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f68915.finish();
    }
}
