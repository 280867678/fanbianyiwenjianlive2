package cd;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.ViewPropertyAnimatorCompat;
import android.support.p022v7.widget.ActionMenuPresenter;
import android.support.p022v7.widget.AppCompatSpinner;
import android.support.p022v7.widget.ScrollingTabContainerView;
import android.support.p022v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̖̙̖̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22565 implements AbstractC22696 {
    private static final String TAG = "ToolbarWidgetWrapper";

    /* renamed from: ̙̖̙̖̖̖̖  reason: not valid java name and contains not printable characters */
    private static final long f68408 = 200;

    /* renamed from: ̙̙̖̙̖̗̗  reason: not valid java name and contains not printable characters */
    private static final int f68409 = 3;
    CharSequence mTitle;

    /* renamed from: ̖̖̖̖̖̗̙  reason: not valid java name and contains not printable characters */
    private int f68410;

    /* renamed from: ̖̖̖̖̗̙̙  reason: not valid java name and contains not printable characters */
    private CharSequence f68411;

    /* renamed from: ̖̖̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    private boolean f68412;

    /* renamed from: ̖̖̙̙̖̙̖  reason: not valid java name and contains not printable characters */
    private Drawable f68413;

    /* renamed from: ̖̙̖̙̙̙̙  reason: not valid java name and contains not printable characters */
    boolean f68414;

    /* renamed from: ̖̙̙̙̖̖̖  reason: not valid java name and contains not printable characters */
    private Spinner f68415;

    /* renamed from: ̗̖̖̗̗̙̖  reason: not valid java name and contains not printable characters */
    private CharSequence f68416;

    /* renamed from: ̗̖̙̖̙̖̗  reason: not valid java name and contains not printable characters */
    private View f68417;

    /* renamed from: ̗̖̙̗̗̗̙  reason: not valid java name and contains not printable characters */
    private ActionMenuPresenter f68418;

    /* renamed from: ̙̖̗̖̙̖  reason: not valid java name and contains not printable characters */
    Toolbar f68419;

    /* renamed from: ̙̗̗̖̗̗  reason: not valid java name and contains not printable characters */
    Window.Callback f68420;

    /* renamed from: ̙̗̙̙̙̙  reason: not valid java name and contains not printable characters */
    private Drawable f68421;

    /* renamed from: ̙̙̖̖̖̙̗  reason: not valid java name and contains not printable characters */
    private int f68422;

    /* renamed from: ̙̙̖̖̗̖̙  reason: not valid java name and contains not printable characters */
    private View f68423;

    /* renamed from: ̙̙̖̙̙̙̖  reason: not valid java name and contains not printable characters */
    private Drawable f68424;

    /* renamed from: ̙̙̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    private Drawable f68425;

    /* renamed from: ̙̙̙̖̖̗̗  reason: not valid java name and contains not printable characters */
    private int f68426;

    @Override // cd.AbstractC22696
    public void setHomeButtonEnabled(boolean z) {
    }

    public C22565(Toolbar toolbar, boolean z) {
        this(toolbar, z, C22832.abc_action_bar_up_description, C22900.abc_ic_ab_back_material);
    }

    public C22565(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.f68422 = 0;
        this.f68410 = 0;
        this.f68419 = toolbar;
        this.mTitle = toolbar.getTitle();
        this.f68416 = toolbar.getSubtitle();
        this.f68412 = this.mTitle != null;
        this.f68413 = toolbar.getNavigationIcon();
        C22558 r4 = C22558.m69313(toolbar.getContext(), null, C22830.ActionBar, C22897.actionBarStyle, 0);
        this.f68424 = r4.getDrawable(C22830.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence text = r4.getText(C22830.ActionBar_title);
            if (!TextUtils.isEmpty(text)) {
                setTitle(text);
            }
            CharSequence text2 = r4.getText(C22830.ActionBar_subtitle);
            if (!TextUtils.isEmpty(text2)) {
                setSubtitle(text2);
            }
            Drawable drawable2 = r4.getDrawable(C22830.ActionBar_logo);
            if (drawable2 != null) {
                setLogo(drawable2);
            }
            Drawable drawable3 = r4.getDrawable(C22830.ActionBar_icon);
            if (drawable3 != null) {
                setIcon(drawable3);
            }
            if (this.f68413 == null && (drawable = this.f68424) != null) {
                setNavigationIcon(drawable);
            }
            setDisplayOptions(r4.getInt(C22830.ActionBar_displayOptions, 0));
            int resourceId = r4.getResourceId(C22830.ActionBar_customNavigationLayout, 0);
            if (resourceId != 0) {
                setCustomView(LayoutInflater.from(this.f68419.getContext()).inflate(resourceId, (ViewGroup) this.f68419, false));
                setDisplayOptions(this.f68426 | 16);
            }
            int layoutDimension = r4.getLayoutDimension(C22830.ActionBar_height, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = this.f68419.getLayoutParams();
                layoutParams.height = layoutDimension;
                this.f68419.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = r4.getDimensionPixelOffset(C22830.ActionBar_contentInsetStart, -1);
            int dimensionPixelOffset2 = r4.getDimensionPixelOffset(C22830.ActionBar_contentInsetEnd, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                this.f68419.setContentInsetsRelative(Math.max(dimensionPixelOffset, 0), Math.max(dimensionPixelOffset2, 0));
            }
            int resourceId2 = r4.getResourceId(C22830.ActionBar_titleTextStyle, 0);
            if (resourceId2 != 0) {
                Toolbar toolbar2 = this.f68419;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), resourceId2);
            }
            int resourceId3 = r4.getResourceId(C22830.ActionBar_subtitleTextStyle, 0);
            if (resourceId3 != 0) {
                Toolbar toolbar3 = this.f68419;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), resourceId3);
            }
            int resourceId4 = r4.getResourceId(C22830.ActionBar_popupTheme, 0);
            if (resourceId4 != 0) {
                this.f68419.setPopupTheme(resourceId4);
            }
        } else {
            this.f68426 = m72936();
        }
        r4.recycle();
        mo72953(i);
        this.f68411 = this.f68419.getNavigationContentDescription();
        this.f68419.setNavigationOnClickListener(new View$OnClickListenerC22571(this));
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̙̗̗̙  reason: not valid java name and contains not printable characters */
    public void mo72953(int i) {
        if (i != this.f68410) {
            this.f68410 = i;
            if (TextUtils.isEmpty(this.f68419.getNavigationContentDescription())) {
                setNavigationContentDescription(this.f68410);
            }
        }
    }

    /* renamed from: ̗̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    private int m72936() {
        if (this.f68419.getNavigationIcon() == null) {
            return 11;
        }
        this.f68424 = this.f68419.getNavigationIcon();
        return 15;
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗̙̙̙̖̖  reason: not valid java name and contains not printable characters */
    public ViewGroup mo72949() {
        return this.f68419;
    }

    @Override // cd.AbstractC22696
    public Context getContext() {
        return this.f68419.getContext();
    }

    @Override // cd.AbstractC22696
    public boolean hasExpandedActionView() {
        return this.f68419.hasExpandedActionView();
    }

    @Override // cd.AbstractC22696
    public void collapseActionView() {
        this.f68419.collapseActionView();
    }

    @Override // cd.AbstractC22696
    public void setWindowCallback(Window.Callback callback) {
        this.f68420 = callback;
    }

    @Override // cd.AbstractC22696
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.f68412) {
            m72937(charSequence);
        }
    }

    @Override // cd.AbstractC22696
    public CharSequence getTitle() {
        return this.f68419.getTitle();
    }

    @Override // cd.AbstractC22696
    public void setTitle(CharSequence charSequence) {
        this.f68412 = true;
        m72937(charSequence);
    }

    /* renamed from: ̗̗̗  reason: not valid java name and contains not printable characters */
    private void m72937(CharSequence charSequence) {
        this.mTitle = charSequence;
        if ((this.f68426 & 8) != 0) {
            this.f68419.setTitle(charSequence);
        }
    }

    @Override // cd.AbstractC22696
    public CharSequence getSubtitle() {
        return this.f68419.getSubtitle();
    }

    @Override // cd.AbstractC22696
    public void setSubtitle(CharSequence charSequence) {
        this.f68416 = charSequence;
        if ((this.f68426 & 8) != 0) {
            this.f68419.setSubtitle(charSequence);
        }
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    public void mo72945() {
        Log.i(CryptoBox.decrypt("15BDFE7949D04DA3558B0A39516376B280A3E3CC46E15B69"), CryptoBox.decrypt("060BDEF0FFE297E823D22B5753FAC9DD50E217374BADDCA03F54BF63C7050E9C"));
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗̖̖̖̗̖  reason: not valid java name and contains not printable characters */
    public void mo72941() {
        Log.i(CryptoBox.decrypt("15BDFE7949D04DA3558B0A39516376B280A3E3CC46E15B69"), CryptoBox.decrypt("060BDEF0FFE297E823D22B5753FAC9DD50E217374BADDCA03F54BF63C7050E9C"));
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̙̖̖̖̖  reason: not valid java name and contains not printable characters */
    public boolean mo72950() {
        return this.f68421 != null;
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    public boolean mo72954() {
        return this.f68425 != null;
    }

    @Override // cd.AbstractC22696
    public void setIcon(int i) {
        setIcon(i != 0 ? C22835.getDrawable(getContext(), i) : null);
    }

    @Override // cd.AbstractC22696
    public void setIcon(Drawable drawable) {
        this.f68421 = drawable;
        m72933();
    }

    @Override // cd.AbstractC22696
    public void setLogo(int i) {
        setLogo(i != 0 ? C22835.getDrawable(getContext(), i) : null);
    }

    @Override // cd.AbstractC22696
    public void setLogo(Drawable drawable) {
        this.f68425 = drawable;
        m72933();
    }

    /* renamed from: ̗̖̗̗̖̙  reason: not valid java name and contains not printable characters */
    private void m72933() {
        Drawable drawable;
        int i = this.f68426;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) != 0) {
            drawable = this.f68425;
            if (drawable == null) {
                drawable = this.f68421;
            }
        } else {
            drawable = this.f68421;
        }
        this.f68419.setLogo(drawable);
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    public boolean mo72944() {
        return this.f68419.̗̖̖̙̗̙();
    }

    @Override // cd.AbstractC22696
    public boolean isOverflowMenuShowing() {
        return this.f68419.isOverflowMenuShowing();
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗̙̖̙̗̗  reason: not valid java name and contains not printable characters */
    public boolean mo72947() {
        return this.f68419.̗̙̖̙̗̗();
    }

    @Override // cd.AbstractC22696
    public boolean showOverflowMenu() {
        return this.f68419.showOverflowMenu();
    }

    @Override // cd.AbstractC22696
    public boolean hideOverflowMenu() {
        return this.f68419.hideOverflowMenu();
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗̖̖̙̗̗  reason: not valid java name and contains not printable characters */
    public void mo72943() {
        this.f68414 = true;
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗ */
    public void mo69180(Menu menu, AbstractC22756 r4) {
        if (this.f68418 == null) {
            this.f68418 = new ActionMenuPresenter(this.f68419.getContext());
            this.f68418.setId(C22828.action_menu_presenter);
        }
        this.f68418.̖(r4);
        this.f68419.̗((C22807) menu, this.f68418);
    }

    @Override // cd.AbstractC22696
    public void dismissPopupMenus() {
        this.f68419.dismissPopupMenus();
    }

    @Override // cd.AbstractC22696
    public int getDisplayOptions() {
        return this.f68426;
    }

    @Override // cd.AbstractC22696
    public void setDisplayOptions(int i) {
        View view;
        int i2 = this.f68426 ^ i;
        this.f68426 = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m72935();
                }
                m72934();
            }
            if ((i2 & 3) != 0) {
                m72933();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f68419.setTitle(this.mTitle);
                    this.f68419.setSubtitle(this.f68416);
                } else {
                    this.f68419.setTitle((CharSequence) null);
                    this.f68419.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) != 0 && (view = this.f68417) != null) {
                if ((i & 16) != 0) {
                    this.f68419.addView(view);
                } else {
                    this.f68419.removeView(view);
                }
            }
        }
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗ */
    public void mo69181(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f68423;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f68419;
            if (parent == toolbar) {
                toolbar.removeView(this.f68423);
            }
        }
        this.f68423 = scrollingTabContainerView;
        if (scrollingTabContainerView != null && this.f68422 == 2) {
            this.f68419.addView(this.f68423, 0);
            Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f68423.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.gravity = 8388691;
            scrollingTabContainerView.setAllowCollapse(true);
        }
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̙̖̗̖̖  reason: not valid java name and contains not printable characters */
    public boolean mo72951() {
        return this.f68423 != null;
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̖̙̖̗̗  reason: not valid java name and contains not printable characters */
    public boolean mo72939() {
        return this.f68419.̖̙̖̗̗();
    }

    @Override // cd.AbstractC22696
    public void setCollapsible(boolean z) {
        this.f68419.setCollapsible(z);
    }

    @Override // cd.AbstractC22696
    public int getNavigationMode() {
        return this.f68422;
    }

    @Override // cd.AbstractC22696
    public void setNavigationMode(int i) {
        int i2 = this.f68422;
        if (i != i2) {
            switch (i2) {
                case 1:
                    Spinner spinner = this.f68415;
                    if (spinner != null) {
                        ViewParent parent = spinner.getParent();
                        Toolbar toolbar = this.f68419;
                        if (parent == toolbar) {
                            toolbar.removeView(this.f68415);
                            break;
                        }
                    }
                    break;
                case 2:
                    View view = this.f68423;
                    if (view != null) {
                        ViewParent parent2 = view.getParent();
                        Toolbar toolbar2 = this.f68419;
                        if (parent2 == toolbar2) {
                            toolbar2.removeView(this.f68423);
                            break;
                        }
                    }
                    break;
            }
            this.f68422 = i;
            switch (i) {
                case 0:
                    return;
                case 1:
                    m72938();
                    this.f68419.addView(this.f68415, 0);
                    return;
                case 2:
                    View view2 = this.f68423;
                    if (view2 != null) {
                        this.f68419.addView(view2, 0);
                        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f68423.getLayoutParams();
                        layoutParams.width = -2;
                        layoutParams.height = -2;
                        layoutParams.gravity = 8388691;
                        return;
                    }
                    return;
                default:
                    throw new IllegalArgumentException(CryptoBox.decrypt("A2B2098CDD5139B463887958FBED04A048C80874FBCB04D348D86B74E8AB5ED5") + i);
            }
        }
    }

    /* renamed from: ̗̙̗̗̖̙  reason: not valid java name and contains not printable characters */
    private void m72938() {
        if (this.f68415 == null) {
            this.f68415 = new AppCompatSpinner(getContext(), null, C22897.actionDropDownStyle);
            this.f68415.setLayoutParams(new Toolbar.LayoutParams(-2, -2, 8388627));
        }
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗ */
    public void mo69179(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener) {
        m72938();
        this.f68415.setAdapter(spinnerAdapter);
        this.f68415.setOnItemSelectedListener(onItemSelectedListener);
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̙̗̖̖  reason: not valid java name and contains not printable characters */
    public void mo72952(int i) {
        Spinner spinner = this.f68415;
        if (spinner != null) {
            spinner.setSelection(i);
            return;
        }
        throw new IllegalStateException("Can't set dropdown selected position without an adapter");
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    public int mo72942() {
        Spinner spinner = this.f68415;
        if (spinner != null) {
            return spinner.getSelectedItemPosition();
        }
        return 0;
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗̙̖̗̗̗  reason: not valid java name and contains not printable characters */
    public int mo72946() {
        Spinner spinner = this.f68415;
        if (spinner != null) {
            return spinner.getCount();
        }
        return 0;
    }

    @Override // cd.AbstractC22696
    public void setCustomView(View view) {
        View view2 = this.f68417;
        if (!(view2 == null || (this.f68426 & 16) == 0)) {
            this.f68419.removeView(view2);
        }
        this.f68417 = view;
        if (view != null && (this.f68426 & 16) != 0) {
            this.f68419.addView(this.f68417);
        }
    }

    @Override // cd.AbstractC22696
    public View getCustomView() {
        return this.f68417;
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̖̙̗̗  reason: not valid java name and contains not printable characters */
    public void mo72940(int i) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = mo69182(i, f68408);
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.start();
        }
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗ */
    public ViewPropertyAnimatorCompat mo69182(int i, long j) {
        return ViewCompat.animate(this.f68419).alpha(i == 0 ? 1.0f : 0.0f).setDuration(j).setListener(new C22570(this, i));
    }

    @Override // cd.AbstractC22696
    public void setNavigationIcon(Drawable drawable) {
        this.f68413 = drawable;
        m72934();
    }

    @Override // cd.AbstractC22696
    public void setNavigationIcon(int i) {
        setNavigationIcon(i != 0 ? C22835.getDrawable(getContext(), i) : null);
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    public void mo72948(Drawable drawable) {
        if (this.f68424 != drawable) {
            this.f68424 = drawable;
            m72934();
        }
    }

    /* renamed from: ̗̖̗̙̖̖  reason: not valid java name and contains not printable characters */
    private void m72934() {
        if ((this.f68426 & 4) != 0) {
            Toolbar toolbar = this.f68419;
            Drawable drawable = this.f68413;
            if (drawable == null) {
                drawable = this.f68424;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.f68419.setNavigationIcon((Drawable) null);
    }

    @Override // cd.AbstractC22696
    public void setNavigationContentDescription(CharSequence charSequence) {
        this.f68411 = charSequence;
        m72935();
    }

    @Override // cd.AbstractC22696
    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i == 0 ? null : getContext().getString(i));
    }

    /* renamed from: ̗̖̗̙̗̙  reason: not valid java name and contains not printable characters */
    private void m72935() {
        if ((this.f68426 & 4) == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.f68411)) {
            this.f68419.setNavigationContentDescription(this.f68410);
        } else {
            this.f68419.setNavigationContentDescription(this.f68411);
        }
    }

    @Override // cd.AbstractC22696
    public void saveHierarchyState(SparseArray<Parcelable> sparseArray) {
        this.f68419.saveHierarchyState(sparseArray);
    }

    @Override // cd.AbstractC22696
    public void restoreHierarchyState(SparseArray<Parcelable> sparseArray) {
        this.f68419.restoreHierarchyState(sparseArray);
    }

    @Override // cd.AbstractC22696
    public void setBackgroundDrawable(Drawable drawable) {
        ViewCompat.setBackground(this.f68419, drawable);
    }

    @Override // cd.AbstractC22696
    public int getHeight() {
        return this.f68419.getHeight();
    }

    @Override // cd.AbstractC22696
    public void setVisibility(int i) {
        this.f68419.setVisibility(i);
    }

    @Override // cd.AbstractC22696
    public int getVisibility() {
        return this.f68419.getVisibility();
    }

    @Override // cd.AbstractC22696
    /* renamed from: ̗ */
    public void mo69178(AbstractC22756 r2, AbstractC22814 r3) {
        this.f68419.̗(r2, r3);
    }

    @Override // cd.AbstractC22696
    public Menu getMenu() {
        return this.f68419.getMenu();
    }
}
