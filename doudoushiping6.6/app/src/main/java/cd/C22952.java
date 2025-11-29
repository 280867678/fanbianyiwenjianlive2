package cd;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;

/* renamed from: cd.̗̙̗̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22952 implements AbstractC22947 {
    final Activity mActivity;

    /* renamed from: ̙̙̗̖̗̗  reason: not valid java name and contains not printable characters */
    C22955 f69627;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22952(Activity activity) {
        this.mActivity = activity;
    }

    @Override // cd.AbstractC22947
    public Drawable getThemeUpIndicator() {
        return C22956.m68771(this.mActivity);
    }

    @Override // cd.AbstractC22947
    /* renamed from: ̙̙̖̙̖ */
    public Context mo73391() {
        ActionBar actionBar = this.mActivity.getActionBar();
        if (actionBar != null) {
            return actionBar.getThemedContext();
        }
        return this.mActivity;
    }

    @Override // cd.AbstractC22947
    /* renamed from: ̙̖̖̙̗ */
    public boolean mo73390() {
        ActionBar actionBar = this.mActivity.getActionBar();
        return (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) ? false : true;
    }

    @Override // cd.AbstractC22947
    public void setActionBarUpIndicator(Drawable drawable, int i) {
        ActionBar actionBar = this.mActivity.getActionBar();
        if (actionBar != null) {
            actionBar.setDisplayShowHomeEnabled(true);
            this.f69627 = C22956.m68772(this.f69627, this.mActivity, drawable, i);
            actionBar.setDisplayShowHomeEnabled(false);
        }
    }

    @Override // cd.AbstractC22947
    public void setActionBarDescription(int i) {
        this.f69627 = C22956.m68773(this.f69627, this.mActivity, i);
    }
}
