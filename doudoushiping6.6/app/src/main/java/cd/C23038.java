package cd;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p019v4.view.GravityCompat;
import android.support.p019v4.widget.DrawerLayout;
import android.support.p022v7.widget.Toolbar;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̙̙̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C23038 implements DrawerLayout.DrawerListener {
    private final int mCloseDrawerContentDescRes;
    boolean mDrawerIndicatorEnabled;
    private final DrawerLayout mDrawerLayout;
    private boolean mHasCustomUpIndicator;
    private Drawable mHomeAsUpIndicator;
    private final int mOpenDrawerContentDescRes;

    /* renamed from: ̖̗̙̖̙̙  reason: not valid java name and contains not printable characters */
    private boolean f69743;

    /* renamed from: ̖̗̙̙̖̗  reason: not valid java name and contains not printable characters */
    View.OnClickListener f69744;

    /* renamed from: ̖̙̗̙̖̗  reason: not valid java name and contains not printable characters */
    private boolean f69745;

    /* renamed from: ̖̙̗̙̗̙  reason: not valid java name and contains not printable characters */
    private C22839 f69746;

    /* renamed from: ̙̙̗̖̗̙  reason: not valid java name and contains not printable characters */
    private final AbstractC22947 f69747;

    @Override // android.support.p019v4.widget.DrawerLayout.DrawerListener
    public void onDrawerStateChanged(int i) {
    }

    public C23038(Activity activity, DrawerLayout drawerLayout, @AbstractC22962 int i, @AbstractC22962 int i2) {
        this(activity, null, drawerLayout, null, i, i2);
    }

    public C23038(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, @AbstractC22962 int i, @AbstractC22962 int i2) {
        this(activity, toolbar, drawerLayout, null, i, i2);
    }

    C23038(Activity activity, Toolbar toolbar, DrawerLayout drawerLayout, C22839 r5, @AbstractC22962 int i, @AbstractC22962 int i2) {
        this.f69745 = true;
        this.mDrawerIndicatorEnabled = true;
        this.f69743 = false;
        if (toolbar != null) {
            this.f69747 = new C22950(toolbar);
            toolbar.setNavigationOnClickListener(new View$OnClickListenerC22948(this));
        } else if (activity instanceof AbstractC22946) {
            this.f69747 = ((AbstractC22946) activity).mo73417();
        } else if (Build.VERSION.SDK_INT >= 18) {
            this.f69747 = new C22951(activity);
        } else {
            this.f69747 = new C22952(activity);
        }
        this.mDrawerLayout = drawerLayout;
        this.mOpenDrawerContentDescRes = i;
        this.mCloseDrawerContentDescRes = i2;
        if (r5 == null) {
            this.f69746 = new C22839(this.f69747.mo73391());
        } else {
            this.f69746 = r5;
        }
        this.mHomeAsUpIndicator = getThemeUpIndicator();
    }

    public void syncState() {
        if (this.mDrawerLayout.isDrawerOpen(GravityCompat.START)) {
            setPosition(1.0f);
        } else {
            setPosition(0.0f);
        }
        if (this.mDrawerIndicatorEnabled) {
            setActionBarUpIndicator(this.f69746, this.mDrawerLayout.isDrawerOpen(GravityCompat.START) ? this.mCloseDrawerContentDescRes : this.mOpenDrawerContentDescRes);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (!this.mHasCustomUpIndicator) {
            this.mHomeAsUpIndicator = getThemeUpIndicator();
        }
        syncState();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != 16908332 || !this.mDrawerIndicatorEnabled) {
            return false;
        }
        toggle();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void toggle() {
        int drawerLockMode = this.mDrawerLayout.getDrawerLockMode(GravityCompat.START);
        if (this.mDrawerLayout.isDrawerVisible(GravityCompat.START) && drawerLockMode != 2) {
            this.mDrawerLayout.closeDrawer(GravityCompat.START);
        } else if (drawerLockMode != 1) {
            this.mDrawerLayout.openDrawer(GravityCompat.START);
        }
    }

    public void setHomeAsUpIndicator(Drawable drawable) {
        if (drawable == null) {
            this.mHomeAsUpIndicator = getThemeUpIndicator();
            this.mHasCustomUpIndicator = false;
        } else {
            this.mHomeAsUpIndicator = drawable;
            this.mHasCustomUpIndicator = true;
        }
        if (!this.mDrawerIndicatorEnabled) {
            setActionBarUpIndicator(this.mHomeAsUpIndicator, 0);
        }
    }

    public void setHomeAsUpIndicator(int i) {
        setHomeAsUpIndicator(i != 0 ? this.mDrawerLayout.getResources().getDrawable(i) : null);
    }

    public boolean isDrawerIndicatorEnabled() {
        return this.mDrawerIndicatorEnabled;
    }

    public void setDrawerIndicatorEnabled(boolean z) {
        if (z != this.mDrawerIndicatorEnabled) {
            if (z) {
                setActionBarUpIndicator(this.f69746, this.mDrawerLayout.isDrawerOpen(GravityCompat.START) ? this.mCloseDrawerContentDescRes : this.mOpenDrawerContentDescRes);
            } else {
                setActionBarUpIndicator(this.mHomeAsUpIndicator, 0);
            }
            this.mDrawerIndicatorEnabled = z;
        }
    }

    @AbstractC22905
    /* renamed from: ̙̙̙̗̙  reason: not valid java name and contains not printable characters */
    public C22839 m73456() {
        return this.f69746;
    }

    /* renamed from: ̗ */
    public void m68693(@AbstractC22905 C22839 r1) {
        this.f69746 = r1;
        syncState();
    }

    /* renamed from: ̖̖ */
    public void m68695(boolean z) {
        this.f69745 = z;
        if (!z) {
            setPosition(0.0f);
        }
    }

    /* renamed from: ̖̙̗̙̙  reason: not valid java name and contains not printable characters */
    public boolean m73454() {
        return this.f69745;
    }

    @Override // android.support.p019v4.widget.DrawerLayout.DrawerListener
    public void onDrawerSlide(View view, float f) {
        if (this.f69745) {
            setPosition(Math.min(1.0f, Math.max(0.0f, f)));
        } else {
            setPosition(0.0f);
        }
    }

    @Override // android.support.p019v4.widget.DrawerLayout.DrawerListener
    public void onDrawerOpened(View view) {
        setPosition(1.0f);
        if (this.mDrawerIndicatorEnabled) {
            setActionBarDescription(this.mCloseDrawerContentDescRes);
        }
    }

    @Override // android.support.p019v4.widget.DrawerLayout.DrawerListener
    public void onDrawerClosed(View view) {
        setPosition(0.0f);
        if (this.mDrawerIndicatorEnabled) {
            setActionBarDescription(this.mOpenDrawerContentDescRes);
        }
    }

    /* renamed from: ̙̙̖̖̗  reason: not valid java name and contains not printable characters */
    public View.OnClickListener m73455() {
        return this.f69744;
    }

    /* renamed from: ̗ */
    public void m68694(View.OnClickListener onClickListener) {
        this.f69744 = onClickListener;
    }

    void setActionBarUpIndicator(Drawable drawable, int i) {
        if (!this.f69743 && !this.f69747.mo73390()) {
            Log.w(CryptoBox.decrypt("2C92C6EE25B4C2C6F6483B548E4120FF91CBDE596F1B3B71"), CryptoBox.decrypt("52FFCAB48DC63E9D40BFC1D08A82D383E9809789B147D2474CF68475011FF481C350C76E3A64D3E722EC9EDA0B4802D1522523BC2985C1B55867A6FD6A28FF8C1050CA7290B5387073E5445EEE66F1EC77A44D3A25BD15D3219E9B2DF144F6D53469392823202B8E53B7E9A4B6DB720232E68E5BD18766A5BEF99D22807B5D9A7D0192F2CD880790"));
            this.f69743 = true;
        }
        this.f69747.setActionBarUpIndicator(drawable, i);
    }

    void setActionBarDescription(int i) {
        this.f69747.setActionBarDescription(i);
    }

    Drawable getThemeUpIndicator() {
        return this.f69747.getThemeUpIndicator();
    }

    private void setPosition(float f) {
        if (f == 1.0f) {
            this.f69746.m73282(true);
        } else if (f == 0.0f) {
            this.f69746.m73282(false);
        }
        this.f69746.setProgress(f);
    }
}
