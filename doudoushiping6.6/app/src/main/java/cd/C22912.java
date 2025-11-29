package cd;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p022v7.app.ActionBar;
import android.util.AttributeSet;

/* renamed from: cd.̗̙̖̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22912 implements AbstractC22947 {

    /* renamed from: ̙̗̖̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AbstractC22907 f69577;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22912(AbstractC22907 r1) {
        this.f69577 = r1;
    }

    @Override // cd.AbstractC22947
    public Drawable getThemeUpIndicator() {
        C22558 r0 = C22558.m69314(mo73391(), (AttributeSet) null, new int[]{C22897.homeAsUpIndicator});
        Drawable drawable = r0.getDrawable(0);
        r0.recycle();
        return drawable;
    }

    @Override // cd.AbstractC22947
    /* renamed from: ̙̙̖̙̖  reason: not valid java name and contains not printable characters */
    public Context mo73391() {
        return this.f69577.m73387();
    }

    @Override // cd.AbstractC22947
    /* renamed from: ̙̖̖̙̗  reason: not valid java name and contains not printable characters */
    public boolean mo73390() {
        ActionBar actionBar = this.f69577.mo73384();
        return (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) ? false : true;
    }

    @Override // cd.AbstractC22947
    public void setActionBarUpIndicator(Drawable drawable, int i) {
        ActionBar actionBar = this.f69577.mo73384();
        if (actionBar != null) {
            actionBar.setHomeAsUpIndicator(drawable);
            actionBar.setHomeActionContentDescription(i);
        }
    }

    @Override // cd.AbstractC22947
    public void setActionBarDescription(int i) {
        ActionBar actionBar = this.f69577.mo73384();
        if (actionBar != null) {
            actionBar.setHomeActionContentDescription(i);
        }
    }
}
