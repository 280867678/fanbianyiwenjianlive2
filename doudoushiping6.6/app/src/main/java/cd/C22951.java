package cd;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;

@AbstractC22935(18)
/* renamed from: cd.̗̙̗̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22951 implements AbstractC22947 {
    final Activity mActivity;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22951(Activity activity) {
        this.mActivity = activity;
    }

    @Override // cd.AbstractC22947
    public Drawable getThemeUpIndicator() {
        TypedArray obtainStyledAttributes = mo73391().obtainStyledAttributes(null, new int[]{16843531}, 16843470, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        return drawable;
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
            actionBar.setHomeAsUpIndicator(drawable);
            actionBar.setHomeActionContentDescription(i);
        }
    }

    @Override // cd.AbstractC22947
    public void setActionBarDescription(int i) {
        ActionBar actionBar = this.mActivity.getActionBar();
        if (actionBar != null) {
            actionBar.setHomeActionContentDescription(i);
        }
    }
}
