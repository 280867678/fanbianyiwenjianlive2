package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0060R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.GravityCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* renamed from: e */
    private static final String f1373e = "Toolbar";

    /* renamed from: A */
    private CharSequence f1374A;

    /* renamed from: B */
    private ColorStateList f1375B;

    /* renamed from: C */
    private ColorStateList f1376C;

    /* renamed from: D */
    private boolean f1377D;

    /* renamed from: E */
    private boolean f1378E;

    /* renamed from: F */
    private final ArrayList<View> f1379F;

    /* renamed from: G */
    private final ArrayList<View> f1380G;

    /* renamed from: H */
    private final int[] f1381H;

    /* renamed from: I */
    private final ActionMenuView.AbstractC0183d f1382I;

    /* renamed from: J */
    private ToolbarWidgetWrapper f1383J;

    /* renamed from: K */
    private ActionMenuPresenter f1384K;

    /* renamed from: L */
    private C0237a f1385L;

    /* renamed from: M */
    private MenuPresenter.AbstractC0163a f1386M;

    /* renamed from: N */
    private MenuBuilder.AbstractC0154a f1387N;

    /* renamed from: O */
    private boolean f1388O;

    /* renamed from: P */
    private final Runnable f1389P;

    /* renamed from: a */
    ImageButton f1390a;

    /* renamed from: b */
    View f1391b;

    /* renamed from: c */
    int f1392c;

    /* renamed from: d */
    AbstractC0238b f1393d;

    /* renamed from: f */
    private ActionMenuView f1394f;

    /* renamed from: g */
    private TextView f1395g;

    /* renamed from: h */
    private TextView f1396h;

    /* renamed from: i */
    private ImageButton f1397i;

    /* renamed from: j */
    private ImageView f1398j;

    /* renamed from: k */
    private Drawable f1399k;

    /* renamed from: l */
    private CharSequence f1400l;

    /* renamed from: m */
    private Context f1401m;

    /* renamed from: n */
    private int f1402n;

    /* renamed from: o */
    private int f1403o;

    /* renamed from: p */
    private int f1404p;

    /* renamed from: q */
    private int f1405q;

    /* renamed from: r */
    private int f1406r;

    /* renamed from: s */
    private int f1407s;

    /* renamed from: t */
    private int f1408t;

    /* renamed from: u */
    private int f1409u;

    /* renamed from: v */
    private RtlSpacingHelper f1410v;

    /* renamed from: w */
    private int f1411w;

    /* renamed from: x */
    private int f1412x;

    /* renamed from: y */
    private int f1413y;

    /* renamed from: z */
    private CharSequence f1414z;

    /* renamed from: androidx.appcompat.widget.Toolbar$b */
    /* loaded from: classes.dex */
    public interface AbstractC0238b {
        /* renamed from: a */
        boolean mo42753a(MenuItem menuItem);
    }

    public Toolbar(@NonNull Context context) {
        this(context, null);
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.toolbarStyle);
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1413y = 8388627;
        this.f1379F = new ArrayList<>();
        this.f1380G = new ArrayList<>();
        this.f1381H = new int[2];
        this.f1382I = new ActionMenuView.AbstractC0183d() { // from class: androidx.appcompat.widget.Toolbar.1
            @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0183d
            /* renamed from: a */
            public boolean mo42758a(MenuItem menuItem) {
                if (Toolbar.this.f1393d != null) {
                    return Toolbar.this.f1393d.mo42753a(menuItem);
                }
                return false;
            }
        };
        this.f1389P = new Runnable() { // from class: androidx.appcompat.widget.Toolbar.2
            @Override // java.lang.Runnable
            public void run() {
                Toolbar.this.m42776d();
            }
        };
        TintTypedArray a = TintTypedArray.m42708a(getContext(), attributeSet, C0060R.styleable.Toolbar, i, 0);
        ViewCompat.m39072a(this, context, C0060R.styleable.Toolbar, attributeSet, a.m42719a(), i, 0);
        this.f1403o = a.m42689g(C0060R.styleable.Toolbar_titleTextAppearance, 0);
        this.f1404p = a.m42689g(C0060R.styleable.Toolbar_subtitleTextAppearance, 0);
        this.f1413y = a.m42701c(C0060R.styleable.Toolbar_android_gravity, this.f1413y);
        this.f1392c = a.m42701c(C0060R.styleable.Toolbar_buttonGravity, 48);
        int d = a.m42698d(C0060R.styleable.Toolbar_titleMargin, 0);
        d = a.m42686j(C0060R.styleable.Toolbar_titleMargins) ? a.m42698d(C0060R.styleable.Toolbar_titleMargins, d) : d;
        this.f1409u = d;
        this.f1408t = d;
        this.f1407s = d;
        this.f1406r = d;
        int d2 = a.m42698d(C0060R.styleable.Toolbar_titleMarginStart, -1);
        if (d2 >= 0) {
            this.f1406r = d2;
        }
        int d3 = a.m42698d(C0060R.styleable.Toolbar_titleMarginEnd, -1);
        if (d3 >= 0) {
            this.f1407s = d3;
        }
        int d4 = a.m42698d(C0060R.styleable.Toolbar_titleMarginTop, -1);
        if (d4 >= 0) {
            this.f1408t = d4;
        }
        int d5 = a.m42698d(C0060R.styleable.Toolbar_titleMarginBottom, -1);
        if (d5 >= 0) {
            this.f1409u = d5;
        }
        this.f1405q = a.m42695e(C0060R.styleable.Toolbar_maxButtonHeight, -1);
        int d6 = a.m42698d(C0060R.styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int d7 = a.m42698d(C0060R.styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int e = a.m42695e(C0060R.styleable.Toolbar_contentInsetLeft, 0);
        int e2 = a.m42695e(C0060R.styleable.Toolbar_contentInsetRight, 0);
        m42759t();
        this.f1410v.m42351b(e, e2);
        if (!(d6 == Integer.MIN_VALUE && d7 == Integer.MIN_VALUE)) {
            this.f1410v.m42354a(d6, d7);
        }
        this.f1411w = a.m42698d(C0060R.styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.f1412x = a.m42698d(C0060R.styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f1399k = a.m42718a(C0060R.styleable.Toolbar_collapseIcon);
        this.f1400l = a.m42699d(C0060R.styleable.Toolbar_collapseContentDescription);
        CharSequence d8 = a.m42699d(C0060R.styleable.Toolbar_title);
        if (!TextUtils.isEmpty(d8)) {
            setTitle(d8);
        }
        CharSequence d9 = a.m42699d(C0060R.styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(d9)) {
            setSubtitle(d9);
        }
        this.f1401m = getContext();
        setPopupTheme(a.m42689g(C0060R.styleable.Toolbar_popupTheme, 0));
        Drawable a2 = a.m42718a(C0060R.styleable.Toolbar_navigationIcon);
        if (a2 != null) {
            setNavigationIcon(a2);
        }
        CharSequence d10 = a.m42699d(C0060R.styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(d10)) {
            setNavigationContentDescription(d10);
        }
        Drawable a3 = a.m42718a(C0060R.styleable.Toolbar_logo);
        if (a3 != null) {
            setLogo(a3);
        }
        CharSequence d11 = a.m42699d(C0060R.styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(d11)) {
            setLogoDescription(d11);
        }
        if (a.m42686j(C0060R.styleable.Toolbar_titleTextColor)) {
            setTitleTextColor(a.m42690g(C0060R.styleable.Toolbar_titleTextColor));
        }
        if (a.m42686j(C0060R.styleable.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(a.m42690g(C0060R.styleable.Toolbar_subtitleTextColor));
        }
        if (a.m42686j(C0060R.styleable.Toolbar_menu)) {
            m42801a(a.m42689g(C0060R.styleable.Toolbar_menu, 0));
        }
        a.m42694f();
    }

    public void setPopupTheme(@StyleRes int i) {
        if (this.f1402n != i) {
            this.f1402n = i;
            if (i == 0) {
                this.f1401m = getContext();
            } else {
                this.f1401m = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public int getPopupTheme() {
        return this.f1402n;
    }

    /* renamed from: a */
    public void m42799a(int i, int i2, int i3, int i4) {
        this.f1406r = i;
        this.f1408t = i2;
        this.f1407s = i3;
        this.f1409u = i4;
        requestLayout();
    }

    public int getTitleMarginStart() {
        return this.f1406r;
    }

    public void setTitleMarginStart(int i) {
        this.f1406r = i;
        requestLayout();
    }

    public int getTitleMarginTop() {
        return this.f1408t;
    }

    public void setTitleMarginTop(int i) {
        this.f1408t = i;
        requestLayout();
    }

    public int getTitleMarginEnd() {
        return this.f1407s;
    }

    public void setTitleMarginEnd(int i) {
        this.f1407s = i;
        requestLayout();
    }

    public int getTitleMarginBottom() {
        return this.f1409u;
    }

    public void setTitleMarginBottom(int i) {
        this.f1409u = i;
        requestLayout();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(i);
        }
        m42759t();
        RtlSpacingHelper xVar = this.f1410v;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        xVar.m42353a(z);
    }

    public void setLogo(@DrawableRes int i) {
        setLogo(AppCompatResources.m43834b(getContext(), i));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public boolean m42802a() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f1394f) != null && actionMenuView.m43050a();
    }

    /* renamed from: b */
    public boolean m42785b() {
        ActionMenuView actionMenuView = this.f1394f;
        return actionMenuView != null && actionMenuView.m43037g();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: c */
    public boolean m42779c() {
        ActionMenuView actionMenuView = this.f1394f;
        return actionMenuView != null && actionMenuView.m43036h();
    }

    /* renamed from: d */
    public boolean m42776d() {
        ActionMenuView actionMenuView = this.f1394f;
        return actionMenuView != null && actionMenuView.m43039e();
    }

    /* renamed from: e */
    public boolean m42774e() {
        ActionMenuView actionMenuView = this.f1394f;
        return actionMenuView != null && actionMenuView.m43038f();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m42789a(MenuBuilder fVar, ActionMenuPresenter actionMenuPresenter) {
        if (fVar != null || this.f1394f != null) {
            m42763p();
            MenuBuilder d = this.f1394f.m43040d();
            if (d != fVar) {
                if (d != null) {
                    d.m43212b(this.f1384K);
                    d.m43212b(this.f1385L);
                }
                if (this.f1385L == null) {
                    this.f1385L = new C0237a();
                }
                actionMenuPresenter.m43067c(true);
                if (fVar != null) {
                    fVar.m43220a(actionMenuPresenter, this.f1401m);
                    fVar.m43220a(this.f1385L, this.f1401m);
                } else {
                    actionMenuPresenter.mo17277a(this.f1401m, (MenuBuilder) null);
                    this.f1385L.mo17277a(this.f1401m, (MenuBuilder) null);
                    actionMenuPresenter.mo17265a(true);
                    this.f1385L.mo17265a(true);
                }
                this.f1394f.setPopupTheme(this.f1402n);
                this.f1394f.setPresenter(actionMenuPresenter);
                this.f1384K = actionMenuPresenter;
            }
        }
    }

    /* renamed from: f */
    public void m42773f() {
        ActionMenuView actionMenuView = this.f1394f;
        if (actionMenuView != null) {
            actionMenuView.m43035i();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: g */
    public boolean m42772g() {
        Layout layout;
        TextView textView = this.f1395g;
        if (textView == null || (layout = textView.getLayout()) == null) {
            return false;
        }
        int lineCount = layout.getLineCount();
        for (int i = 0; i < lineCount; i++) {
            if (layout.getEllipsisCount(i) > 0) {
                return true;
            }
        }
        return false;
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m42765n();
            if (!m42775d(this.f1398j)) {
                m42791a((View) this.f1398j, true);
            }
        } else {
            ImageView imageView = this.f1398j;
            if (imageView != null && m42775d(imageView)) {
                removeView(this.f1398j);
                this.f1380G.remove(this.f1398j);
            }
        }
        ImageView imageView2 = this.f1398j;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1398j;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public void setLogoDescription(@StringRes int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m42765n();
        }
        ImageView imageView = this.f1398j;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1398j;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    /* renamed from: n */
    private void m42765n() {
        if (this.f1398j == null) {
            this.f1398j = new AppCompatImageView(getContext());
        }
    }

    /* renamed from: h */
    public boolean m42771h() {
        C0237a aVar = this.f1385L;
        return (aVar == null || aVar.f1425b == null) ? false : true;
    }

    /* renamed from: i */
    public void m42770i() {
        C0237a aVar = this.f1385L;
        MenuItemImpl iVar = aVar == null ? null : aVar.f1425b;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    public CharSequence getTitle() {
        return this.f1414z;
    }

    public void setTitle(@StringRes int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1395g == null) {
                Context context = getContext();
                this.f1395g = new AppCompatTextView(context);
                this.f1395g.setSingleLine();
                this.f1395g.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1403o;
                if (i != 0) {
                    this.f1395g.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1375B;
                if (colorStateList != null) {
                    this.f1395g.setTextColor(colorStateList);
                }
            }
            if (!m42775d(this.f1395g)) {
                m42791a((View) this.f1395g, true);
            }
        } else {
            TextView textView = this.f1395g;
            if (textView != null && m42775d(textView)) {
                removeView(this.f1395g);
                this.f1380G.remove(this.f1395g);
            }
        }
        TextView textView2 = this.f1395g;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1414z = charSequence;
    }

    public CharSequence getSubtitle() {
        return this.f1374A;
    }

    public void setSubtitle(@StringRes int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1396h == null) {
                Context context = getContext();
                this.f1396h = new AppCompatTextView(context);
                this.f1396h.setSingleLine();
                this.f1396h.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1404p;
                if (i != 0) {
                    this.f1396h.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1376C;
                if (colorStateList != null) {
                    this.f1396h.setTextColor(colorStateList);
                }
            }
            if (!m42775d(this.f1396h)) {
                m42791a((View) this.f1396h, true);
            }
        } else {
            TextView textView = this.f1396h;
            if (textView != null && m42775d(textView)) {
                removeView(this.f1396h);
                this.f1380G.remove(this.f1396h);
            }
        }
        TextView textView2 = this.f1396h;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1374A = charSequence;
    }

    /* renamed from: a */
    public void m42798a(Context context, @StyleRes int i) {
        this.f1403o = i;
        TextView textView = this.f1395g;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    /* renamed from: b */
    public void m42782b(Context context, @StyleRes int i) {
        this.f1404p = i;
        TextView textView = this.f1396h;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public void setTitleTextColor(@ColorInt int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1375B = colorStateList;
        TextView textView = this.f1395g;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setSubtitleTextColor(@ColorInt int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1376C = colorStateList;
        TextView textView = this.f1396h;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    @Nullable
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f1397i;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public void setNavigationContentDescription(@StringRes int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m42762q();
        }
        ImageButton imageButton = this.f1397i;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(@DrawableRes int i) {
        setNavigationIcon(AppCompatResources.m43834b(getContext(), i));
    }

    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            m42762q();
            if (!m42775d(this.f1397i)) {
                m42791a((View) this.f1397i, true);
            }
        } else {
            ImageButton imageButton = this.f1397i;
            if (imageButton != null && m42775d(imageButton)) {
                removeView(this.f1397i);
                this.f1380G.remove(this.f1397i);
            }
        }
        ImageButton imageButton2 = this.f1397i;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    @Nullable
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1397i;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m42762q();
        this.f1397i.setOnClickListener(onClickListener);
    }

    @Nullable
    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1390a;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public void setCollapseContentDescription(@StringRes int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m42769j();
        }
        ImageButton imageButton = this.f1390a;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    @Nullable
    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1390a;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public void setCollapseIcon(@DrawableRes int i) {
        setCollapseIcon(AppCompatResources.m43834b(getContext(), i));
    }

    public void setCollapseIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            m42769j();
            this.f1390a.setImageDrawable(drawable);
            return;
        }
        ImageButton imageButton = this.f1390a;
        if (imageButton != null) {
            imageButton.setImageDrawable(this.f1399k);
        }
    }

    public Menu getMenu() {
        m42764o();
        return this.f1394f.getMenu();
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        m42764o();
        this.f1394f.setOverflowIcon(drawable);
    }

    @Nullable
    public Drawable getOverflowIcon() {
        m42764o();
        return this.f1394f.getOverflowIcon();
    }

    /* renamed from: o */
    private void m42764o() {
        m42763p();
        if (this.f1394f.m43040d() == null) {
            MenuBuilder fVar = (MenuBuilder) this.f1394f.getMenu();
            if (this.f1385L == null) {
                this.f1385L = new C0237a();
            }
            this.f1394f.setExpandedActionViewsExclusive(true);
            fVar.m43220a(this.f1385L, this.f1401m);
        }
    }

    /* renamed from: p */
    private void m42763p() {
        if (this.f1394f == null) {
            this.f1394f = new ActionMenuView(getContext());
            this.f1394f.setPopupTheme(this.f1402n);
            this.f1394f.setOnMenuItemClickListener(this.f1382I);
            this.f1394f.m43044a(this.f1386M, this.f1387N);
            LayoutParams k = generateDefaultLayoutParams();
            k.f78a = 8388613 | (this.f1392c & 112);
            this.f1394f.setLayoutParams(k);
            m42791a((View) this.f1394f, false);
        }
    }

    private MenuInflater getMenuInflater() {
        return new SupportMenuInflater(getContext());
    }

    /* renamed from: a */
    public void m42801a(@MenuRes int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    public void setOnMenuItemClickListener(AbstractC0238b bVar) {
        this.f1393d = bVar;
    }

    /* renamed from: a */
    public void m42800a(int i, int i2) {
        m42759t();
        this.f1410v.m42354a(i, i2);
    }

    public int getContentInsetStart() {
        RtlSpacingHelper xVar = this.f1410v;
        if (xVar != null) {
            return xVar.m42350c();
        }
        return 0;
    }

    public int getContentInsetEnd() {
        RtlSpacingHelper xVar = this.f1410v;
        if (xVar != null) {
            return xVar.m42349d();
        }
        return 0;
    }

    /* renamed from: b */
    public void m42783b(int i, int i2) {
        m42759t();
        this.f1410v.m42351b(i, i2);
    }

    public int getContentInsetLeft() {
        RtlSpacingHelper xVar = this.f1410v;
        if (xVar != null) {
            return xVar.m42355a();
        }
        return 0;
    }

    public int getContentInsetRight() {
        RtlSpacingHelper xVar = this.f1410v;
        if (xVar != null) {
            return xVar.m42352b();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.f1411w;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f1411w) {
            this.f1411w = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public int getContentInsetEndWithActions() {
        int i = this.f1412x;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f1412x) {
            this.f1412x = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f1411w, 0));
        }
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        boolean z;
        ActionMenuView actionMenuView = this.f1394f;
        if (actionMenuView != null) {
            MenuBuilder d = actionMenuView.m43040d();
            z = d != null && d.hasVisibleItems();
        } else {
            z = false;
        }
        if (z) {
            return Math.max(getContentInsetEnd(), Math.max(this.f1412x, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        if (ViewCompat.m38953p(this) == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (ViewCompat.m38953p(this) == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    /* renamed from: q */
    private void m42762q() {
        if (this.f1397i == null) {
            this.f1397i = new AppCompatImageButton(getContext(), null, C0060R.attr.toolbarNavigationButtonStyle);
            LayoutParams k = generateDefaultLayoutParams();
            k.f78a = 8388611 | (this.f1392c & 112);
            this.f1397i.setLayoutParams(k);
        }
    }

    /* renamed from: j */
    void m42769j() {
        if (this.f1390a == null) {
            this.f1390a = new AppCompatImageButton(getContext(), null, C0060R.attr.toolbarNavigationButtonStyle);
            this.f1390a.setImageDrawable(this.f1399k);
            this.f1390a.setContentDescription(this.f1400l);
            LayoutParams k = generateDefaultLayoutParams();
            k.f78a = 8388611 | (this.f1392c & 112);
            k.f1421e = 2;
            this.f1390a.setLayoutParams(k);
            this.f1390a.setOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.Toolbar.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Toolbar.this.m42770i();
                }
            });
        }
    }

    /* renamed from: a */
    private void m42791a(View view, boolean z) {
        LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams = generateDefaultLayoutParams();
        } else if (!checkLayoutParams(layoutParams2)) {
            layoutParams = generateLayoutParams(layoutParams2);
        } else {
            layoutParams = (LayoutParams) layoutParams2;
        }
        layoutParams.f1421e = 1;
        if (!z || this.f1391b == null) {
            addView(view, layoutParams);
            return;
        }
        view.setLayoutParams(layoutParams);
        this.f1380G.add(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        C0237a aVar = this.f1385L;
        if (!(aVar == null || aVar.f1425b == null)) {
            savedState.f1422a = this.f1385L.f1425b.getItemId();
        }
        savedState.f1423b = m42785b();
        return savedState;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        ActionMenuView actionMenuView = this.f1394f;
        MenuBuilder d = actionMenuView != null ? actionMenuView.m43040d() : null;
        if (!(savedState.f1422a == 0 || this.f1385L == null || d == null || (findItem = d.findItem(savedState.f1422a)) == null)) {
            findItem.expandActionView();
        }
        if (savedState.f1423b) {
            m42761r();
        }
    }

    /* renamed from: r */
    private void m42761r() {
        removeCallbacks(this.f1389P);
        post(this.f1389P);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1389P);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1377D = false;
        }
        if (!this.f1377D) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1377D = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1377D = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1378E = false;
        }
        if (!this.f1378E) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1378E = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1378E = false;
        }
        return true;
    }

    /* renamed from: a */
    private void m42794a(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* renamed from: a */
    private int m42793a(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + max + i2, marginLayoutParams.width), getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    /* renamed from: s */
    private boolean m42760s() {
        if (!this.f1388O) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m42796a(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        char c;
        char c2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr = this.f1381H;
        if (ViewUtils.m42660a(this)) {
            c2 = 1;
            c = 0;
        } else {
            c2 = 0;
            c = 1;
        }
        if (m42796a(this.f1397i)) {
            m42794a(this.f1397i, i, 0, i2, 0, this.f1405q);
            i5 = this.f1397i.getMeasuredWidth() + m42781b(this.f1397i);
            i4 = Math.max(0, this.f1397i.getMeasuredHeight() + m42777c(this.f1397i));
            i3 = View.combineMeasuredStates(0, this.f1397i.getMeasuredState());
        } else {
            i5 = 0;
            i4 = 0;
            i3 = 0;
        }
        if (m42796a(this.f1390a)) {
            m42794a(this.f1390a, i, 0, i2, 0, this.f1405q);
            i5 = this.f1390a.getMeasuredWidth() + m42781b(this.f1390a);
            i4 = Math.max(i4, this.f1390a.getMeasuredHeight() + m42777c(this.f1390a));
            i3 = View.combineMeasuredStates(i3, this.f1390a.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = 0 + Math.max(currentContentInsetStart, i5);
        iArr[c2] = Math.max(0, currentContentInsetStart - i5);
        if (m42796a(this.f1394f)) {
            m42794a(this.f1394f, i, max, i2, 0, this.f1405q);
            i6 = this.f1394f.getMeasuredWidth() + m42781b(this.f1394f);
            i4 = Math.max(i4, this.f1394f.getMeasuredHeight() + m42777c(this.f1394f));
            i3 = View.combineMeasuredStates(i3, this.f1394f.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i6);
        iArr[c] = Math.max(0, currentContentInsetEnd - i6);
        if (m42796a(this.f1391b)) {
            max2 += m42793a(this.f1391b, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.f1391b.getMeasuredHeight() + m42777c(this.f1391b));
            i3 = View.combineMeasuredStates(i3, this.f1391b.getMeasuredState());
        }
        if (m42796a(this.f1398j)) {
            max2 += m42793a(this.f1398j, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.f1398j.getMeasuredHeight() + m42777c(this.f1398j));
            i3 = View.combineMeasuredStates(i3, this.f1398j.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (((LayoutParams) childAt.getLayoutParams()).f1421e == 0 && m42796a(childAt)) {
                max2 += m42793a(childAt, i, max2, i2, 0, iArr);
                i4 = Math.max(i4, childAt.getMeasuredHeight() + m42777c(childAt));
                i3 = View.combineMeasuredStates(i3, childAt.getMeasuredState());
            }
        }
        int i11 = this.f1408t + this.f1409u;
        int i12 = this.f1406r + this.f1407s;
        if (m42796a(this.f1395g)) {
            m42793a(this.f1395g, i, max2 + i12, i2, i11, iArr);
            i8 = this.f1395g.getMeasuredWidth() + m42781b(this.f1395g);
            i7 = this.f1395g.getMeasuredHeight() + m42777c(this.f1395g);
            i9 = View.combineMeasuredStates(i3, this.f1395g.getMeasuredState());
        } else {
            i9 = i3;
            i8 = 0;
            i7 = 0;
        }
        if (m42796a(this.f1396h)) {
            i8 = Math.max(i8, m42793a(this.f1396h, i, max2 + i12, i2, i7 + i11, iArr));
            i7 += this.f1396h.getMeasuredHeight() + m42777c(this.f1396h);
            i9 = View.combineMeasuredStates(i9, this.f1396h.getMeasuredState());
        }
        int max3 = Math.max(i4, i7);
        int paddingLeft = max2 + i8 + getPaddingLeft() + getPaddingRight();
        int paddingTop = max3 + getPaddingTop() + getPaddingBottom();
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, (-16777216) & i9);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, i9 << 16);
        if (m42760s()) {
            resolveSizeAndState2 = 0;
        }
        setMeasuredDimension(resolveSizeAndState, resolveSizeAndState2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        TextView textView;
        TextView textView2;
        boolean z2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        char c;
        int i18;
        int i19;
        boolean z3 = ViewCompat.m38953p(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i20 = width - paddingRight;
        int[] iArr = this.f1381H;
        iArr[1] = 0;
        iArr[0] = 0;
        int E = ViewCompat.m39113E(this);
        int min = E >= 0 ? Math.min(E, i4 - i2) : 0;
        if (!m42796a(this.f1397i)) {
            i6 = paddingLeft;
            i5 = i20;
        } else if (z3) {
            i5 = m42780b(this.f1397i, i20, iArr, min);
            i6 = paddingLeft;
        } else {
            i6 = m42792a(this.f1397i, paddingLeft, iArr, min);
            i5 = i20;
        }
        if (m42796a(this.f1390a)) {
            if (z3) {
                i5 = m42780b(this.f1390a, i5, iArr, min);
            } else {
                i6 = m42792a(this.f1390a, i6, iArr, min);
            }
        }
        if (m42796a(this.f1394f)) {
            if (z3) {
                i6 = m42792a(this.f1394f, i6, iArr, min);
            } else {
                i5 = m42780b(this.f1394f, i5, iArr, min);
            }
        }
        int currentContentInsetLeft = getCurrentContentInsetLeft();
        int currentContentInsetRight = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft - i6);
        iArr[1] = Math.max(0, currentContentInsetRight - (i20 - i5));
        int max = Math.max(i6, currentContentInsetLeft);
        int min2 = Math.min(i5, i20 - currentContentInsetRight);
        if (m42796a(this.f1391b)) {
            if (z3) {
                min2 = m42780b(this.f1391b, min2, iArr, min);
            } else {
                max = m42792a(this.f1391b, max, iArr, min);
            }
        }
        if (m42796a(this.f1398j)) {
            if (z3) {
                min2 = m42780b(this.f1398j, min2, iArr, min);
            } else {
                max = m42792a(this.f1398j, max, iArr, min);
            }
        }
        boolean a = m42796a(this.f1395g);
        boolean a2 = m42796a(this.f1396h);
        if (a) {
            LayoutParams layoutParams = (LayoutParams) this.f1395g.getLayoutParams();
            i7 = paddingRight;
            i8 = layoutParams.topMargin + this.f1395g.getMeasuredHeight() + layoutParams.bottomMargin + 0;
        } else {
            i7 = paddingRight;
            i8 = 0;
        }
        if (a2) {
            LayoutParams layoutParams2 = (LayoutParams) this.f1396h.getLayoutParams();
            i9 = width;
            i8 += layoutParams2.topMargin + this.f1396h.getMeasuredHeight() + layoutParams2.bottomMargin;
        } else {
            i9 = width;
        }
        if (a || a2) {
            if (a) {
                textView = this.f1395g;
            } else {
                textView = this.f1396h;
            }
            if (a2) {
                textView2 = this.f1396h;
            } else {
                textView2 = this.f1395g;
            }
            LayoutParams layoutParams3 = (LayoutParams) textView.getLayoutParams();
            LayoutParams layoutParams4 = (LayoutParams) textView2.getLayoutParams();
            if ((!a || this.f1395g.getMeasuredWidth() <= 0) && (!a2 || this.f1396h.getMeasuredWidth() <= 0)) {
                i11 = paddingLeft;
                z2 = false;
            } else {
                i11 = paddingLeft;
                z2 = true;
            }
            int i21 = this.f1413y & 112;
            i10 = min;
            if (i21 == 48) {
                i13 = max;
                i14 = getPaddingTop() + layoutParams3.topMargin + this.f1408t;
            } else if (i21 != 80) {
                int i22 = (((height - paddingTop) - paddingBottom) - i8) / 2;
                i13 = max;
                if (i22 < layoutParams3.topMargin + this.f1408t) {
                    i22 = layoutParams3.topMargin + this.f1408t;
                } else {
                    int i23 = (((height - paddingBottom) - i8) - i22) - paddingTop;
                    if (i23 < layoutParams3.bottomMargin + this.f1409u) {
                        i22 = Math.max(0, i22 - ((layoutParams4.bottomMargin + this.f1409u) - i23));
                    }
                }
                i14 = paddingTop + i22;
            } else {
                i13 = max;
                i14 = (((height - paddingBottom) - layoutParams4.bottomMargin) - this.f1409u) - i8;
            }
            if (z3) {
                if (z2) {
                    i17 = this.f1406r;
                    c = 1;
                } else {
                    c = 1;
                    i17 = 0;
                }
                int i24 = i17 - iArr[c];
                min2 -= Math.max(0, i24);
                iArr[c] = Math.max(0, -i24);
                if (a) {
                    int measuredWidth = min2 - this.f1395g.getMeasuredWidth();
                    int measuredHeight = this.f1395g.getMeasuredHeight() + i14;
                    this.f1395g.layout(measuredWidth, i14, min2, measuredHeight);
                    i18 = measuredWidth - this.f1407s;
                    i14 = measuredHeight + ((LayoutParams) this.f1395g.getLayoutParams()).bottomMargin;
                } else {
                    i18 = min2;
                }
                if (a2) {
                    LayoutParams layoutParams5 = (LayoutParams) this.f1396h.getLayoutParams();
                    int i25 = i14 + layoutParams5.topMargin;
                    this.f1396h.layout(min2 - this.f1396h.getMeasuredWidth(), i25, min2, this.f1396h.getMeasuredHeight() + i25);
                    i19 = min2 - this.f1407s;
                    int i26 = layoutParams5.bottomMargin;
                } else {
                    i19 = min2;
                }
                if (z2) {
                    min2 = Math.min(i18, i19);
                }
                max = i13;
                i12 = 0;
            } else {
                i12 = 0;
                int i27 = (z2 ? this.f1406r : 0) - iArr[0];
                max = i13 + Math.max(0, i27);
                iArr[0] = Math.max(0, -i27);
                if (a) {
                    int measuredWidth2 = this.f1395g.getMeasuredWidth() + max;
                    int measuredHeight2 = this.f1395g.getMeasuredHeight() + i14;
                    this.f1395g.layout(max, i14, measuredWidth2, measuredHeight2);
                    i15 = measuredWidth2 + this.f1407s;
                    i14 = measuredHeight2 + ((LayoutParams) this.f1395g.getLayoutParams()).bottomMargin;
                } else {
                    i15 = max;
                }
                if (a2) {
                    LayoutParams layoutParams6 = (LayoutParams) this.f1396h.getLayoutParams();
                    int i28 = i14 + layoutParams6.topMargin;
                    int measuredWidth3 = this.f1396h.getMeasuredWidth() + max;
                    this.f1396h.layout(max, i28, measuredWidth3, this.f1396h.getMeasuredHeight() + i28);
                    i16 = measuredWidth3 + this.f1407s;
                    int i29 = layoutParams6.bottomMargin;
                } else {
                    i16 = max;
                }
                if (z2) {
                    max = Math.max(i15, i16);
                }
            }
        } else {
            i11 = paddingLeft;
            i10 = min;
            i12 = 0;
        }
        m42787a(this.f1379F, 3);
        int size = this.f1379F.size();
        for (int i30 = 0; i30 < size; i30++) {
            max = m42792a(this.f1379F.get(i30), max, iArr, i10);
        }
        m42787a(this.f1379F, 5);
        int size2 = this.f1379F.size();
        for (int i31 = 0; i31 < size2; i31++) {
            min2 = m42780b(this.f1379F.get(i31), min2, iArr, i10);
        }
        m42787a(this.f1379F, 1);
        int a3 = m42786a(this.f1379F, iArr);
        int i32 = (i11 + (((i9 - i11) - i7) / 2)) - (a3 / 2);
        int i33 = a3 + i32;
        if (i32 >= max) {
            max = i33 > min2 ? i32 - (i33 - min2) : i32;
        }
        int size3 = this.f1379F.size();
        while (i12 < size3) {
            max = m42792a(this.f1379F.get(i12), max, iArr, i10);
            i12++;
        }
        this.f1379F.clear();
    }

    /* renamed from: a */
    private int m42786a(List<View> list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = i2;
        int i4 = i;
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            View view = list.get(i5);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i7 = layoutParams.leftMargin - i4;
            int i8 = layoutParams.rightMargin - i3;
            int max = Math.max(0, i7);
            int max2 = Math.max(0, i8);
            int max3 = Math.max(0, -i7);
            int max4 = Math.max(0, -i8);
            i6 += max + view.getMeasuredWidth() + max2;
            i5++;
            i3 = max4;
            i4 = max3;
        }
        return i6;
    }

    /* renamed from: a */
    private int m42792a(View view, int i, int[] iArr, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = layoutParams.leftMargin - iArr[0];
        int max = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int a = m42795a(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, a, max + measuredWidth, view.getMeasuredHeight() + a);
        return max + measuredWidth + layoutParams.rightMargin;
    }

    /* renamed from: b */
    private int m42780b(View view, int i, int[] iArr, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = layoutParams.rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int a = m42795a(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, a, max, view.getMeasuredHeight() + a);
        return max - (measuredWidth + layoutParams.leftMargin);
    }

    /* renamed from: a */
    private int m42795a(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int b = m42784b(layoutParams.f78a);
        if (b == 48) {
            return getPaddingTop() - i2;
        }
        if (b == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - layoutParams.bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i3 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        if (i3 < layoutParams.topMargin) {
            i3 = layoutParams.topMargin;
        } else {
            int i4 = (((height - paddingBottom) - measuredHeight) - i3) - paddingTop;
            if (i4 < layoutParams.bottomMargin) {
                i3 = Math.max(0, i3 - (layoutParams.bottomMargin - i4));
            }
        }
        return paddingTop + i3;
    }

    /* renamed from: b */
    private int m42784b(int i) {
        int i2 = i & 112;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.f1413y & 112;
    }

    /* renamed from: a */
    private void m42787a(List<View> list, int i) {
        boolean z = ViewCompat.m38953p(this) == 1;
        int childCount = getChildCount();
        int a = GravityCompat.m38406a(i, ViewCompat.m38953p(this));
        list.clear();
        if (z) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f1421e == 0 && m42796a(childAt) && m42778c(layoutParams.f78a) == a) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.f1421e == 0 && m42796a(childAt2) && m42778c(layoutParams2.f78a) == a) {
                list.add(childAt2);
            }
        }
    }

    /* renamed from: c */
    private int m42778c(int i) {
        int p = ViewCompat.m38953p(this);
        int a = GravityCompat.m38406a(i, p) & 7;
        return (a == 1 || a == 3 || a == 5) ? a : p == 1 ? 5 : 3;
    }

    /* renamed from: a */
    private boolean m42796a(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: b */
    private int m42781b(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return MarginLayoutParamsCompat.m38391a(marginLayoutParams) + MarginLayoutParamsCompat.m38389b(marginLayoutParams);
    }

    /* renamed from: c */
    private int m42777c(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ActionBar.LayoutParams) {
            return new LayoutParams((ActionBar.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DecorToolbar getWrapper() {
        if (this.f1383J == null) {
            this.f1383J = new ToolbarWidgetWrapper(this, true);
        }
        return this.f1383J;
    }

    /* renamed from: l */
    void m42767l() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (!(((LayoutParams) childAt.getLayoutParams()).f1421e == 2 || childAt == this.f1394f)) {
                removeViewAt(childCount);
                this.f1380G.add(childAt);
            }
        }
    }

    /* renamed from: m */
    void m42766m() {
        for (int size = this.f1380G.size() - 1; size >= 0; size--) {
            addView(this.f1380G.get(size));
        }
        this.f1380G.clear();
    }

    /* renamed from: d */
    private boolean m42775d(View view) {
        return view.getParent() == this || this.f1380G.contains(view);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setCollapsible(boolean z) {
        this.f1388O = z;
        requestLayout();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m42788a(MenuPresenter.AbstractC0163a aVar, MenuBuilder.AbstractC0154a aVar2) {
        this.f1386M = aVar;
        this.f1387N = aVar2;
        ActionMenuView actionMenuView = this.f1394f;
        if (actionMenuView != null) {
            actionMenuView.m43044a(aVar, aVar2);
        }
    }

    /* renamed from: t */
    private void m42759t() {
        if (this.f1410v == null) {
            this.f1410v = new RtlSpacingHelper();
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.TESTS})
    final TextView getTitleTextView() {
        return this.f1395g;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.TESTS})
    final TextView getSubtitleTextView() {
        return this.f1396h;
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.f1384K;
    }

    Context getPopupContext() {
        return this.f1401m;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ActionBar.LayoutParams {

        /* renamed from: b */
        static final int f1418b = 0;

        /* renamed from: c */
        static final int f1419c = 1;

        /* renamed from: d */
        static final int f1420d = 2;

        /* renamed from: e */
        int f1421e;

        public LayoutParams(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1421e = 0;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f1421e = 0;
            this.f78a = 8388627;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2);
            this.f1421e = 0;
            this.f78a = i3;
        }

        public LayoutParams(int i) {
            this(-2, -1, i);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ActionBar.LayoutParams) layoutParams);
            this.f1421e = 0;
            this.f1421e = layoutParams.f1421e;
        }

        public LayoutParams(ActionBar.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1421e = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1421e = 0;
            m42757a(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1421e = 0;
        }

        /* renamed from: a */
        void m42757a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.leftMargin = marginLayoutParams.leftMargin;
            this.topMargin = marginLayoutParams.topMargin;
            this.rightMargin = marginLayoutParams.rightMargin;
            this.bottomMargin = marginLayoutParams.bottomMargin;
        }
    }

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.widget.Toolbar.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f1422a;

        /* renamed from: b */
        boolean f1423b;

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1422a = parcel.readInt();
            this.f1423b = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f1422a);
            parcel.writeInt(this.f1423b ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.Toolbar$a */
    /* loaded from: classes.dex */
    public class C0237a implements MenuPresenter {

        /* renamed from: a */
        MenuBuilder f1424a;

        /* renamed from: b */
        MenuItemImpl f1425b;

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public MenuView mo17272a(ViewGroup viewGroup) {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo17274a(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo17270a(MenuBuilder fVar, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo17268a(MenuPresenter.AbstractC0163a aVar) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public boolean mo17267a(SubMenuBuilder rVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: b */
        public boolean mo17264b() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: c */
        public int mo17258c() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: f */
        public Parcelable mo17252f() {
            return null;
        }

        C0237a() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo17277a(Context context, MenuBuilder fVar) {
            MenuItemImpl iVar;
            MenuBuilder fVar2 = this.f1424a;
            if (!(fVar2 == null || (iVar = this.f1425b) == null)) {
                fVar2.mo43112d(iVar);
            }
            this.f1424a = fVar;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo17265a(boolean z) {
            if (this.f1425b != null) {
                MenuBuilder fVar = this.f1424a;
                boolean z2 = false;
                if (fVar != null) {
                    int size = fVar.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        } else if (this.f1424a.getItem(i) == this.f1425b) {
                            z2 = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                if (!z2) {
                    mo17260b(this.f1424a, this.f1425b);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public boolean mo17271a(MenuBuilder fVar, MenuItemImpl iVar) {
            Toolbar.this.m42769j();
            ViewParent parent = Toolbar.this.f1390a.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1390a);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1390a);
            }
            Toolbar.this.f1391b = iVar.getActionView();
            this.f1425b = iVar;
            ViewParent parent2 = Toolbar.this.f1391b.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1391b);
                }
                LayoutParams k = Toolbar.this.generateDefaultLayoutParams();
                k.f78a = 8388611 | (Toolbar.this.f1392c & 112);
                k.f1421e = 2;
                Toolbar.this.f1391b.setLayoutParams(k);
                Toolbar toolbar4 = Toolbar.this;
                toolbar4.addView(toolbar4.f1391b);
            }
            Toolbar.this.m42767l();
            Toolbar.this.requestLayout();
            iVar.m43164e(true);
            if (Toolbar.this.f1391b instanceof CollapsibleActionView) {
                ((CollapsibleActionView) Toolbar.this.f1391b).mo42874a();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: b */
        public boolean mo17260b(MenuBuilder fVar, MenuItemImpl iVar) {
            if (Toolbar.this.f1391b instanceof CollapsibleActionView) {
                ((CollapsibleActionView) Toolbar.this.f1391b).mo42860b();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1391b);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1390a);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1391b = null;
            toolbar3.m42766m();
            this.f1425b = null;
            Toolbar.this.requestLayout();
            iVar.m43164e(false);
            return true;
        }
    }
}
