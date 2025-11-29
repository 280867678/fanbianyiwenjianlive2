package cd;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p022v7.widget.Toolbar;

/* renamed from: cd.̗̙̗̖̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22950 implements AbstractC22947 {

    /* renamed from: ̙̖̗̖̙̖  reason: not valid java name and contains not printable characters */
    final Toolbar f69624;

    /* renamed from: ̙̖̗̗̖̙  reason: not valid java name and contains not printable characters */
    final Drawable f69625;

    /* renamed from: ̙̙̗̗̙̙  reason: not valid java name and contains not printable characters */
    final CharSequence f69626;

    @Override // cd.AbstractC22947
    /* renamed from: ̙̖̖̙̗ */
    public boolean mo73390() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22950(Toolbar toolbar) {
        this.f69624 = toolbar;
        this.f69625 = toolbar.getNavigationIcon();
        this.f69626 = toolbar.getNavigationContentDescription();
    }

    @Override // cd.AbstractC22947
    public void setActionBarUpIndicator(Drawable drawable, @AbstractC22962 int i) {
        this.f69624.setNavigationIcon(drawable);
        setActionBarDescription(i);
    }

    @Override // cd.AbstractC22947
    public void setActionBarDescription(@AbstractC22962 int i) {
        if (i == 0) {
            this.f69624.setNavigationContentDescription(this.f69626);
        } else {
            this.f69624.setNavigationContentDescription(i);
        }
    }

    @Override // cd.AbstractC22947
    public Drawable getThemeUpIndicator() {
        return this.f69625;
    }

    @Override // cd.AbstractC22947
    /* renamed from: ̙̙̖̙̖ */
    public Context mo73391() {
        return this.f69624.getContext();
    }
}
