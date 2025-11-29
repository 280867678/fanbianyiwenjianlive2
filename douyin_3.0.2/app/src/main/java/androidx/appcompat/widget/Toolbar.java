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
    private static final String f1380e = "Toolbar";

    /* renamed from: A */
    private CharSequence f1381A;

    /* renamed from: B */
    private ColorStateList f1382B;

    /* renamed from: C */
    private ColorStateList f1383C;

    /* renamed from: D */
    private boolean f1384D;

    /* renamed from: E */
    private boolean f1385E;

    /* renamed from: F */
    private final ArrayList<View> f1386F;

    /* renamed from: G */
    private final ArrayList<View> f1387G;

    /* renamed from: H */
    private final int[] f1388H;

    /* renamed from: I */
    private final ActionMenuView.AbstractC0179d f1389I;

    /* renamed from: J */
    private ToolbarWidgetWrapper f1390J;

    /* renamed from: K */
    private ActionMenuPresenter f1391K;

    /* renamed from: L */
    private C0233a f1392L;

    /* renamed from: M */
    private MenuPresenter.AbstractC0159a f1393M;

    /* renamed from: N */
    private MenuBuilder.AbstractC0150a f1394N;

    /* renamed from: O */
    private boolean f1395O;

    /* renamed from: P */
    private final Runnable f1396P;

    /* renamed from: a */
    ImageButton f1397a;

    /* renamed from: b */
    View f1398b;

    /* renamed from: c */
    int f1399c;

    /* renamed from: d */
    AbstractC0234b f1400d;

    /* renamed from: f */
    private ActionMenuView f1401f;

    /* renamed from: g */
    private TextView f1402g;

    /* renamed from: h */
    private TextView f1403h;

    /* renamed from: i */
    private ImageButton f1404i;

    /* renamed from: j */
    private ImageView f1405j;

    /* renamed from: k */
    private Drawable f1406k;

    /* renamed from: l */
    private CharSequence f1407l;

    /* renamed from: m */
    private Context f1408m;

    /* renamed from: n */
    private int f1409n;

    /* renamed from: o */
    private int f1410o;

    /* renamed from: p */
    private int f1411p;

    /* renamed from: q */
    private int f1412q;

    /* renamed from: r */
    private int f1413r;

    /* renamed from: s */
    private int f1414s;

    /* renamed from: t */
    private int f1415t;

    /* renamed from: u */
    private int f1416u;

    /* renamed from: v */
    private RtlSpacingHelper f1417v;

    /* renamed from: w */
    private int f1418w;

    /* renamed from: x */
    private int f1419x;

    /* renamed from: y */
    private int f1420y;

    /* renamed from: z */
    private CharSequence f1421z;

    /* renamed from: androidx.appcompat.widget.Toolbar$b */
    /* loaded from: classes.dex */
    public interface AbstractC0234b {
        /* renamed from: a */
        boolean mo37831a(MenuItem menuItem);
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    public Toolbar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0060R.attr.toolbarStyle);
    }

    public Toolbar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1420y = 8388627;
        this.f1386F = new ArrayList<>();
        this.f1387G = new ArrayList<>();
        this.f1388H = new int[2];
        this.f1389I = new ActionMenuView.AbstractC0179d() { // from class: androidx.appcompat.widget.Toolbar.1
            @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0179d
            /* renamed from: a */
            public boolean mo37836a(MenuItem menuItem) {
                if (Toolbar.this.f1400d != null) {
                    return Toolbar.this.f1400d.mo37831a(menuItem);
                }
                return false;
            }
        };
        this.f1396P = new Runnable() { // from class: androidx.appcompat.widget.Toolbar.2
            @Override // java.lang.Runnable
            public void run() {
                Toolbar.this.m37855d();
            }
        };
        TintTypedArray a = TintTypedArray.m37787a(getContext(), attributeSet, C0060R.styleable.Toolbar, i, 0);
        this.f1410o = a.m37769g(C0060R.styleable.Toolbar_titleTextAppearance, 0);
        this.f1411p = a.m37769g(C0060R.styleable.Toolbar_subtitleTextAppearance, 0);
        this.f1420y = a.m37780c(C0060R.styleable.Toolbar_android_gravity, this.f1420y);
        this.f1399c = a.m37780c(C0060R.styleable.Toolbar_buttonGravity, 48);
        int d = a.m37777d(C0060R.styleable.Toolbar_titleMargin, 0);
        d = a.m37766j(C0060R.styleable.Toolbar_titleMargins) ? a.m37777d(C0060R.styleable.Toolbar_titleMargins, d) : d;
        this.f1416u = d;
        this.f1415t = d;
        this.f1414s = d;
        this.f1413r = d;
        int d2 = a.m37777d(C0060R.styleable.Toolbar_titleMarginStart, -1);
        if (d2 >= 0) {
            this.f1413r = d2;
        }
        int d3 = a.m37777d(C0060R.styleable.Toolbar_titleMarginEnd, -1);
        if (d3 >= 0) {
            this.f1414s = d3;
        }
        int d4 = a.m37777d(C0060R.styleable.Toolbar_titleMarginTop, -1);
        if (d4 >= 0) {
            this.f1415t = d4;
        }
        int d5 = a.m37777d(C0060R.styleable.Toolbar_titleMarginBottom, -1);
        if (d5 >= 0) {
            this.f1416u = d5;
        }
        this.f1412q = a.m37774e(C0060R.styleable.Toolbar_maxButtonHeight, -1);
        int d6 = a.m37777d(C0060R.styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int d7 = a.m37777d(C0060R.styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int e = a.m37774e(C0060R.styleable.Toolbar_contentInsetLeft, 0);
        int e2 = a.m37774e(C0060R.styleable.Toolbar_contentInsetRight, 0);
        m37837t();
        this.f1417v.m37429b(e, e2);
        if (!(d6 == Integer.MIN_VALUE && d7 == Integer.MIN_VALUE)) {
            this.f1417v.m37432a(d6, d7);
        }
        this.f1418w = a.m37777d(C0060R.styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.f1419x = a.m37777d(C0060R.styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f1406k = a.m37797a(C0060R.styleable.Toolbar_collapseIcon);
        this.f1407l = a.m37778d(C0060R.styleable.Toolbar_collapseContentDescription);
        CharSequence d8 = a.m37778d(C0060R.styleable.Toolbar_title);
        if (!TextUtils.isEmpty(d8)) {
            setTitle(d8);
        }
        CharSequence d9 = a.m37778d(C0060R.styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(d9)) {
            setSubtitle(d9);
        }
        this.f1408m = getContext();
        setPopupTheme(a.m37769g(C0060R.styleable.Toolbar_popupTheme, 0));
        Drawable a2 = a.m37797a(C0060R.styleable.Toolbar_navigationIcon);
        if (a2 != null) {
            setNavigationIcon(a2);
        }
        CharSequence d10 = a.m37778d(C0060R.styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(d10)) {
            setNavigationContentDescription(d10);
        }
        Drawable a3 = a.m37797a(C0060R.styleable.Toolbar_logo);
        if (a3 != null) {
            setLogo(a3);
        }
        CharSequence d11 = a.m37778d(C0060R.styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(d11)) {
            setLogoDescription(d11);
        }
        if (a.m37766j(C0060R.styleable.Toolbar_titleTextColor)) {
            setTitleTextColor(a.m37770g(C0060R.styleable.Toolbar_titleTextColor));
        }
        if (a.m37766j(C0060R.styleable.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(a.m37770g(C0060R.styleable.Toolbar_subtitleTextColor));
        }
        if (a.m37766j(C0060R.styleable.Toolbar_menu)) {
            m37880a(a.m37769g(C0060R.styleable.Toolbar_menu, 0));
        }
        a.m37776e();
    }

    public void setPopupTheme(@StyleRes int i) {
        if (this.f1409n != i) {
            this.f1409n = i;
            if (i == 0) {
                this.f1408m = getContext();
            } else {
                this.f1408m = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public int getPopupTheme() {
        return this.f1409n;
    }

    /* renamed from: a */
    public void m37878a(int i, int i2, int i3, int i4) {
        this.f1413r = i;
        this.f1415t = i2;
        this.f1414s = i3;
        this.f1416u = i4;
        requestLayout();
    }

    public int getTitleMarginStart() {
        return this.f1413r;
    }

    public void setTitleMarginStart(int i) {
        this.f1413r = i;
        requestLayout();
    }

    public int getTitleMarginTop() {
        return this.f1415t;
    }

    public void setTitleMarginTop(int i) {
        this.f1415t = i;
        requestLayout();
    }

    public int getTitleMarginEnd() {
        return this.f1414s;
    }

    public void setTitleMarginEnd(int i) {
        this.f1414s = i;
        requestLayout();
    }

    public int getTitleMarginBottom() {
        return this.f1416u;
    }

    public void setTitleMarginBottom(int i) {
        this.f1416u = i;
        requestLayout();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(i);
        }
        m37837t();
        RtlSpacingHelper xVar = this.f1417v;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        xVar.m37431a(z);
    }

    public void setLogo(@DrawableRes int i) {
        setLogo(AppCompatResources.m38901b(getContext(), i));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public boolean m37881a() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f1401f) != null && actionMenuView.m38127a();
    }

    /* renamed from: b */
    public boolean m37864b() {
        ActionMenuView actionMenuView = this.f1401f;
        return actionMenuView != null && actionMenuView.m38114g();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: c */
    public boolean m37858c() {
        ActionMenuView actionMenuView = this.f1401f;
        return actionMenuView != null && actionMenuView.m38113h();
    }

    /* renamed from: d */
    public boolean m37855d() {
        ActionMenuView actionMenuView = this.f1401f;
        return actionMenuView != null && actionMenuView.m38116e();
    }

    /* renamed from: e */
    public boolean m37853e() {
        ActionMenuView actionMenuView = this.f1401f;
        return actionMenuView != null && actionMenuView.m38115f();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m37868a(MenuBuilder fVar, ActionMenuPresenter actionMenuPresenter) {
        if (fVar != null || this.f1401f != null) {
            m37841p();
            MenuBuilder d = this.f1401f.m38117d();
            if (d != fVar) {
                if (d != null) {
                    d.m38288b(this.f1391K);
                    d.m38288b(this.f1392L);
                }
                if (this.f1392L == null) {
                    this.f1392L = new C0233a();
                }
                actionMenuPresenter.m38143c(true);
                if (fVar != null) {
                    fVar.m38296a(actionMenuPresenter, this.f1408m);
                    fVar.m38296a(this.f1392L, this.f1408m);
                } else {
                    actionMenuPresenter.mo14692a(this.f1408m, (MenuBuilder) null);
                    this.f1392L.mo14692a(this.f1408m, (MenuBuilder) null);
                    actionMenuPresenter.mo14680a(true);
                    this.f1392L.mo14680a(true);
                }
                this.f1401f.setPopupTheme(this.f1409n);
                this.f1401f.setPresenter(actionMenuPresenter);
                this.f1391K = actionMenuPresenter;
            }
        }
    }

    /* renamed from: f */
    public void m37851f() {
        ActionMenuView actionMenuView = this.f1401f;
        if (actionMenuView != null) {
            actionMenuView.m38112i();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: g */
    public boolean m37850g() {
        Layout layout;
        TextView textView = this.f1402g;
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
            m37843n();
            if (!m37852e(this.f1405j)) {
                m37870a((View) this.f1405j, true);
            }
        } else {
            ImageView imageView = this.f1405j;
            if (imageView != null && m37852e(imageView)) {
                removeView(this.f1405j);
                this.f1387G.remove(this.f1405j);
            }
        }
        ImageView imageView2 = this.f1405j;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1405j;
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
            m37843n();
        }
        ImageView imageView = this.f1405j;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1405j;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    /* renamed from: n */
    private void m37843n() {
        if (this.f1405j == null) {
            this.f1405j = new AppCompatImageView(getContext());
        }
    }

    /* renamed from: h */
    public boolean m37849h() {
        C0233a aVar = this.f1392L;
        return (aVar == null || aVar.f1432b == null) ? false : true;
    }

    /* renamed from: i */
    public void m37848i() {
        C0233a aVar = this.f1392L;
        MenuItemImpl iVar = aVar == null ? null : aVar.f1432b;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    public CharSequence getTitle() {
        return this.f1421z;
    }

    public void setTitle(@StringRes int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1402g == null) {
                Context context = getContext();
                this.f1402g = new AppCompatTextView(context);
                this.f1402g.setSingleLine();
                this.f1402g.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1410o;
                if (i != 0) {
                    this.f1402g.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1382B;
                if (colorStateList != null) {
                    this.f1402g.setTextColor(colorStateList);
                }
            }
            if (!m37852e(this.f1402g)) {
                m37870a((View) this.f1402g, true);
            }
        } else {
            TextView textView = this.f1402g;
            if (textView != null && m37852e(textView)) {
                removeView(this.f1402g);
                this.f1387G.remove(this.f1402g);
            }
        }
        TextView textView2 = this.f1402g;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1421z = charSequence;
    }

    public CharSequence getSubtitle() {
        return this.f1381A;
    }

    public void setSubtitle(@StringRes int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1403h == null) {
                Context context = getContext();
                this.f1403h = new AppCompatTextView(context);
                this.f1403h.setSingleLine();
                this.f1403h.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1411p;
                if (i != 0) {
                    this.f1403h.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1383C;
                if (colorStateList != null) {
                    this.f1403h.setTextColor(colorStateList);
                }
            }
            if (!m37852e(this.f1403h)) {
                m37870a((View) this.f1403h, true);
            }
        } else {
            TextView textView = this.f1403h;
            if (textView != null && m37852e(textView)) {
                removeView(this.f1403h);
                this.f1387G.remove(this.f1403h);
            }
        }
        TextView textView2 = this.f1403h;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1381A = charSequence;
    }

    /* renamed from: a */
    public void m37877a(Context context, @StyleRes int i) {
        this.f1410o = i;
        TextView textView = this.f1402g;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    /* renamed from: b */
    public void m37861b(Context context, @StyleRes int i) {
        this.f1411p = i;
        TextView textView = this.f1403h;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public void setTitleTextColor(@ColorInt int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1382B = colorStateList;
        TextView textView = this.f1402g;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setSubtitleTextColor(@ColorInt int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1383C = colorStateList;
        TextView textView = this.f1403h;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    @Nullable
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f1404i;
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
            m37840q();
        }
        ImageButton imageButton = this.f1404i;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(@DrawableRes int i) {
        setNavigationIcon(AppCompatResources.m38901b(getContext(), i));
    }

    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            m37840q();
            if (!m37852e(this.f1404i)) {
                m37870a((View) this.f1404i, true);
            }
        } else {
            ImageButton imageButton = this.f1404i;
            if (imageButton != null && m37852e(imageButton)) {
                removeView(this.f1404i);
                this.f1387G.remove(this.f1404i);
            }
        }
        ImageButton imageButton2 = this.f1404i;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    @Nullable
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1404i;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m37840q();
        this.f1404i.setOnClickListener(onClickListener);
    }

    @Nullable
    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1397a;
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
            m37847j();
        }
        ImageButton imageButton = this.f1397a;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    @Nullable
    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1397a;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public void setCollapseIcon(@DrawableRes int i) {
        setCollapseIcon(AppCompatResources.m38901b(getContext(), i));
    }

    public void setCollapseIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            m37847j();
            this.f1397a.setImageDrawable(drawable);
            return;
        }
        ImageButton imageButton = this.f1397a;
        if (imageButton != null) {
            imageButton.setImageDrawable(this.f1406k);
        }
    }

    public Menu getMenu() {
        m37842o();
        return this.f1401f.getMenu();
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        m37842o();
        this.f1401f.setOverflowIcon(drawable);
    }

    @Nullable
    public Drawable getOverflowIcon() {
        m37842o();
        return this.f1401f.getOverflowIcon();
    }

    /* renamed from: o */
    private void m37842o() {
        m37841p();
        if (this.f1401f.m38117d() == null) {
            MenuBuilder fVar = (MenuBuilder) this.f1401f.getMenu();
            if (this.f1392L == null) {
                this.f1392L = new C0233a();
            }
            this.f1401f.setExpandedActionViewsExclusive(true);
            fVar.m38296a(this.f1392L, this.f1408m);
        }
    }

    /* renamed from: p */
    private void m37841p() {
        if (this.f1401f == null) {
            this.f1401f = new ActionMenuView(getContext());
            this.f1401f.setPopupTheme(this.f1409n);
            this.f1401f.setOnMenuItemClickListener(this.f1389I);
            this.f1401f.m38121a(this.f1393M, this.f1394N);
            LayoutParams k = generateDefaultLayoutParams();
            k.f78a = 8388613 | (this.f1399c & 112);
            this.f1401f.setLayoutParams(k);
            m37870a((View) this.f1401f, false);
        }
    }

    private MenuInflater getMenuInflater() {
        return new SupportMenuInflater(getContext());
    }

    /* renamed from: a */
    public void m37880a(@MenuRes int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    public void setOnMenuItemClickListener(AbstractC0234b bVar) {
        this.f1400d = bVar;
    }

    /* renamed from: a */
    public void m37879a(int i, int i2) {
        m37837t();
        this.f1417v.m37432a(i, i2);
    }

    public int getContentInsetStart() {
        RtlSpacingHelper xVar = this.f1417v;
        if (xVar != null) {
            return xVar.m37428c();
        }
        return 0;
    }

    public int getContentInsetEnd() {
        RtlSpacingHelper xVar = this.f1417v;
        if (xVar != null) {
            return xVar.m37427d();
        }
        return 0;
    }

    /* renamed from: b */
    public void m37862b(int i, int i2) {
        m37837t();
        this.f1417v.m37429b(i, i2);
    }

    public int getContentInsetLeft() {
        RtlSpacingHelper xVar = this.f1417v;
        if (xVar != null) {
            return xVar.m37433a();
        }
        return 0;
    }

    public int getContentInsetRight() {
        RtlSpacingHelper xVar = this.f1417v;
        if (xVar != null) {
            return xVar.m37430b();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.f1418w;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f1418w) {
            this.f1418w = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public int getContentInsetEndWithActions() {
        int i = this.f1419x;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f1419x) {
            this.f1419x = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f1418w, 0));
        }
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        boolean z;
        ActionMenuView actionMenuView = this.f1401f;
        if (actionMenuView != null) {
            MenuBuilder d = actionMenuView.m38117d();
            z = d != null && d.hasVisibleItems();
        } else {
            z = false;
        }
        if (z) {
            return Math.max(getContentInsetEnd(), Math.max(this.f1419x, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        if (ViewCompat.m35191p(this) == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (ViewCompat.m35191p(this) == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    /* renamed from: q */
    private void m37840q() {
        if (this.f1404i == null) {
            this.f1404i = new AppCompatImageButton(getContext(), null, C0060R.attr.toolbarNavigationButtonStyle);
            LayoutParams k = generateDefaultLayoutParams();
            k.f78a = 8388611 | (this.f1399c & 112);
            this.f1404i.setLayoutParams(k);
        }
    }

    /* renamed from: j */
    void m37847j() {
        if (this.f1397a == null) {
            this.f1397a = new AppCompatImageButton(getContext(), null, C0060R.attr.toolbarNavigationButtonStyle);
            this.f1397a.setImageDrawable(this.f1406k);
            this.f1397a.setContentDescription(this.f1407l);
            LayoutParams k = generateDefaultLayoutParams();
            k.f78a = 8388611 | (this.f1399c & 112);
            k.f1428e = 2;
            this.f1397a.setLayoutParams(k);
            this.f1397a.setOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.Toolbar.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Toolbar.this.m37848i();
                }
            });
        }
    }

    /* renamed from: a */
    private void m37870a(View view, boolean z) {
        LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams = generateDefaultLayoutParams();
        } else if (!checkLayoutParams(layoutParams2)) {
            layoutParams = generateLayoutParams(layoutParams2);
        } else {
            layoutParams = (LayoutParams) layoutParams2;
        }
        layoutParams.f1428e = 1;
        if (!z || this.f1398b == null) {
            addView(view, layoutParams);
            return;
        }
        view.setLayoutParams(layoutParams);
        this.f1387G.add(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        C0233a aVar = this.f1392L;
        if (!(aVar == null || aVar.f1432b == null)) {
            savedState.f1429a = this.f1392L.f1432b.getItemId();
        }
        savedState.f1430b = m37864b();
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
        ActionMenuView actionMenuView = this.f1401f;
        MenuBuilder d = actionMenuView != null ? actionMenuView.m38117d() : null;
        if (!(savedState.f1429a == 0 || this.f1392L == null || d == null || (findItem = d.findItem(savedState.f1429a)) == null)) {
            findItem.expandActionView();
        }
        if (savedState.f1430b) {
            m37839r();
        }
    }

    /* renamed from: r */
    private void m37839r() {
        removeCallbacks(this.f1396P);
        post(this.f1396P);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1396P);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1384D = false;
        }
        if (!this.f1384D) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1384D = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1384D = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1385E = false;
        }
        if (!this.f1385E) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1385E = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1385E = false;
        }
        return true;
    }

    /* renamed from: a */
    private void m37873a(View view, int i, int i2, int i3, int i4, int i5) {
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
    private int m37872a(View view, int i, int i2, int i3, int i4, int[] iArr) {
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
    private boolean m37838s() {
        if (!this.f1395O) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m37875a(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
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
        int[] iArr = this.f1388H;
        if (ViewUtils.m37740a(this)) {
            c2 = 1;
            c = 0;
        } else {
            c2 = 0;
            c = 1;
        }
        if (m37875a(this.f1404i)) {
            m37873a(this.f1404i, i, 0, i2, 0, this.f1412q);
            i5 = this.f1404i.getMeasuredWidth() + m37860b(this.f1404i);
            i4 = Math.max(0, this.f1404i.getMeasuredHeight() + m37856c(this.f1404i));
            i3 = View.combineMeasuredStates(0, this.f1404i.getMeasuredState());
        } else {
            i5 = 0;
            i4 = 0;
            i3 = 0;
        }
        if (m37875a(this.f1397a)) {
            m37873a(this.f1397a, i, 0, i2, 0, this.f1412q);
            i5 = this.f1397a.getMeasuredWidth() + m37860b(this.f1397a);
            i4 = Math.max(i4, this.f1397a.getMeasuredHeight() + m37856c(this.f1397a));
            i3 = View.combineMeasuredStates(i3, this.f1397a.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = 0 + Math.max(currentContentInsetStart, i5);
        iArr[c2] = Math.max(0, currentContentInsetStart - i5);
        if (m37875a(this.f1401f)) {
            m37873a(this.f1401f, i, max, i2, 0, this.f1412q);
            i6 = this.f1401f.getMeasuredWidth() + m37860b(this.f1401f);
            i4 = Math.max(i4, this.f1401f.getMeasuredHeight() + m37856c(this.f1401f));
            i3 = View.combineMeasuredStates(i3, this.f1401f.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i6);
        iArr[c] = Math.max(0, currentContentInsetEnd - i6);
        if (m37875a(this.f1398b)) {
            max2 += m37872a(this.f1398b, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.f1398b.getMeasuredHeight() + m37856c(this.f1398b));
            i3 = View.combineMeasuredStates(i3, this.f1398b.getMeasuredState());
        }
        if (m37875a(this.f1405j)) {
            max2 += m37872a(this.f1405j, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.f1405j.getMeasuredHeight() + m37856c(this.f1405j));
            i3 = View.combineMeasuredStates(i3, this.f1405j.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (((LayoutParams) childAt.getLayoutParams()).f1428e == 0 && m37875a(childAt)) {
                max2 += m37872a(childAt, i, max2, i2, 0, iArr);
                i4 = Math.max(i4, childAt.getMeasuredHeight() + m37856c(childAt));
                i3 = View.combineMeasuredStates(i3, childAt.getMeasuredState());
            }
        }
        int i11 = this.f1415t + this.f1416u;
        int i12 = this.f1413r + this.f1414s;
        if (m37875a(this.f1402g)) {
            m37872a(this.f1402g, i, max2 + i12, i2, i11, iArr);
            i8 = this.f1402g.getMeasuredWidth() + m37860b(this.f1402g);
            i7 = this.f1402g.getMeasuredHeight() + m37856c(this.f1402g);
            i9 = View.combineMeasuredStates(i3, this.f1402g.getMeasuredState());
        } else {
            i9 = i3;
            i8 = 0;
            i7 = 0;
        }
        if (m37875a(this.f1403h)) {
            i8 = Math.max(i8, m37872a(this.f1403h, i, max2 + i12, i2, i7 + i11, iArr));
            i7 += this.f1403h.getMeasuredHeight() + m37856c(this.f1403h);
            i9 = View.combineMeasuredStates(i9, this.f1403h.getMeasuredState());
        }
        int max3 = Math.max(i4, i7);
        int paddingLeft = max2 + i8 + getPaddingLeft() + getPaddingRight();
        int paddingTop = max3 + getPaddingTop() + getPaddingBottom();
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, (-16777216) & i9);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, i9 << 16);
        if (m37838s()) {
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
        boolean z3 = ViewCompat.m35191p(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i20 = width - paddingRight;
        int[] iArr = this.f1388H;
        iArr[1] = 0;
        iArr[0] = 0;
        int E = ViewCompat.m35345E(this);
        int min = E >= 0 ? Math.min(E, i4 - i2) : 0;
        if (!m37875a(this.f1404i)) {
            i6 = paddingLeft;
            i5 = i20;
        } else if (z3) {
            i5 = m37859b(this.f1404i, i20, iArr, min);
            i6 = paddingLeft;
        } else {
            i6 = m37871a(this.f1404i, paddingLeft, iArr, min);
            i5 = i20;
        }
        if (m37875a(this.f1397a)) {
            if (z3) {
                i5 = m37859b(this.f1397a, i5, iArr, min);
            } else {
                i6 = m37871a(this.f1397a, i6, iArr, min);
            }
        }
        if (m37875a(this.f1401f)) {
            if (z3) {
                i6 = m37871a(this.f1401f, i6, iArr, min);
            } else {
                i5 = m37859b(this.f1401f, i5, iArr, min);
            }
        }
        int currentContentInsetLeft = getCurrentContentInsetLeft();
        int currentContentInsetRight = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft - i6);
        iArr[1] = Math.max(0, currentContentInsetRight - (i20 - i5));
        int max = Math.max(i6, currentContentInsetLeft);
        int min2 = Math.min(i5, i20 - currentContentInsetRight);
        if (m37875a(this.f1398b)) {
            if (z3) {
                min2 = m37859b(this.f1398b, min2, iArr, min);
            } else {
                max = m37871a(this.f1398b, max, iArr, min);
            }
        }
        if (m37875a(this.f1405j)) {
            if (z3) {
                min2 = m37859b(this.f1405j, min2, iArr, min);
            } else {
                max = m37871a(this.f1405j, max, iArr, min);
            }
        }
        boolean a = m37875a(this.f1402g);
        boolean a2 = m37875a(this.f1403h);
        if (a) {
            LayoutParams layoutParams = (LayoutParams) this.f1402g.getLayoutParams();
            i7 = paddingRight;
            i8 = layoutParams.topMargin + this.f1402g.getMeasuredHeight() + layoutParams.bottomMargin + 0;
        } else {
            i7 = paddingRight;
            i8 = 0;
        }
        if (a2) {
            LayoutParams layoutParams2 = (LayoutParams) this.f1403h.getLayoutParams();
            i9 = width;
            i8 += layoutParams2.topMargin + this.f1403h.getMeasuredHeight() + layoutParams2.bottomMargin;
        } else {
            i9 = width;
        }
        if (a || a2) {
            if (a) {
                textView = this.f1402g;
            } else {
                textView = this.f1403h;
            }
            if (a2) {
                textView2 = this.f1403h;
            } else {
                textView2 = this.f1402g;
            }
            LayoutParams layoutParams3 = (LayoutParams) textView.getLayoutParams();
            LayoutParams layoutParams4 = (LayoutParams) textView2.getLayoutParams();
            if ((!a || this.f1402g.getMeasuredWidth() <= 0) && (!a2 || this.f1403h.getMeasuredWidth() <= 0)) {
                i11 = paddingLeft;
                z2 = false;
            } else {
                i11 = paddingLeft;
                z2 = true;
            }
            int i21 = this.f1420y & 112;
            i10 = min;
            if (i21 == 48) {
                i13 = max;
                i14 = getPaddingTop() + layoutParams3.topMargin + this.f1415t;
            } else if (i21 != 80) {
                int i22 = (((height - paddingTop) - paddingBottom) - i8) / 2;
                i13 = max;
                if (i22 < layoutParams3.topMargin + this.f1415t) {
                    i22 = layoutParams3.topMargin + this.f1415t;
                } else {
                    int i23 = (((height - paddingBottom) - i8) - i22) - paddingTop;
                    if (i23 < layoutParams3.bottomMargin + this.f1416u) {
                        i22 = Math.max(0, i22 - ((layoutParams4.bottomMargin + this.f1416u) - i23));
                    }
                }
                i14 = paddingTop + i22;
            } else {
                i13 = max;
                i14 = (((height - paddingBottom) - layoutParams4.bottomMargin) - this.f1416u) - i8;
            }
            if (z3) {
                if (z2) {
                    i17 = this.f1413r;
                    c = 1;
                } else {
                    c = 1;
                    i17 = 0;
                }
                int i24 = i17 - iArr[c];
                min2 -= Math.max(0, i24);
                iArr[c] = Math.max(0, -i24);
                if (a) {
                    int measuredWidth = min2 - this.f1402g.getMeasuredWidth();
                    int measuredHeight = this.f1402g.getMeasuredHeight() + i14;
                    this.f1402g.layout(measuredWidth, i14, min2, measuredHeight);
                    i18 = measuredWidth - this.f1414s;
                    i14 = measuredHeight + ((LayoutParams) this.f1402g.getLayoutParams()).bottomMargin;
                } else {
                    i18 = min2;
                }
                if (a2) {
                    LayoutParams layoutParams5 = (LayoutParams) this.f1403h.getLayoutParams();
                    int i25 = i14 + layoutParams5.topMargin;
                    this.f1403h.layout(min2 - this.f1403h.getMeasuredWidth(), i25, min2, this.f1403h.getMeasuredHeight() + i25);
                    i19 = min2 - this.f1414s;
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
                int i27 = (z2 ? this.f1413r : 0) - iArr[0];
                max = i13 + Math.max(0, i27);
                iArr[0] = Math.max(0, -i27);
                if (a) {
                    int measuredWidth2 = this.f1402g.getMeasuredWidth() + max;
                    int measuredHeight2 = this.f1402g.getMeasuredHeight() + i14;
                    this.f1402g.layout(max, i14, measuredWidth2, measuredHeight2);
                    i15 = measuredWidth2 + this.f1414s;
                    i14 = measuredHeight2 + ((LayoutParams) this.f1402g.getLayoutParams()).bottomMargin;
                } else {
                    i15 = max;
                }
                if (a2) {
                    LayoutParams layoutParams6 = (LayoutParams) this.f1403h.getLayoutParams();
                    int i28 = i14 + layoutParams6.topMargin;
                    int measuredWidth3 = this.f1403h.getMeasuredWidth() + max;
                    this.f1403h.layout(max, i28, measuredWidth3, this.f1403h.getMeasuredHeight() + i28);
                    i16 = measuredWidth3 + this.f1414s;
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
        m37866a(this.f1386F, 3);
        int size = this.f1386F.size();
        for (int i30 = 0; i30 < size; i30++) {
            max = m37871a(this.f1386F.get(i30), max, iArr, i10);
        }
        m37866a(this.f1386F, 5);
        int size2 = this.f1386F.size();
        for (int i31 = 0; i31 < size2; i31++) {
            min2 = m37859b(this.f1386F.get(i31), min2, iArr, i10);
        }
        m37866a(this.f1386F, 1);
        int a3 = m37865a(this.f1386F, iArr);
        int i32 = (i11 + (((i9 - i11) - i7) / 2)) - (a3 / 2);
        int i33 = a3 + i32;
        if (i32 >= max) {
            max = i33 > min2 ? i32 - (i33 - min2) : i32;
        }
        int size3 = this.f1386F.size();
        while (i12 < size3) {
            max = m37871a(this.f1386F.get(i12), max, iArr, i10);
            i12++;
        }
        this.f1386F.clear();
    }

    /* renamed from: a */
    private int m37865a(List<View> list, int[] iArr) {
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
    private int m37871a(View view, int i, int[] iArr, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = layoutParams.leftMargin - iArr[0];
        int max = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int a = m37874a(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, a, max + measuredWidth, view.getMeasuredHeight() + a);
        return max + measuredWidth + layoutParams.rightMargin;
    }

    /* renamed from: b */
    private int m37859b(View view, int i, int[] iArr, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = layoutParams.rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int a = m37874a(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, a, max, view.getMeasuredHeight() + a);
        return max - (measuredWidth + layoutParams.leftMargin);
    }

    /* renamed from: a */
    private int m37874a(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int b = m37863b(layoutParams.f78a);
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
    private int m37863b(int i) {
        int i2 = i & 112;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.f1420y & 112;
    }

    /* renamed from: a */
    private void m37866a(List<View> list, int i) {
        boolean z = ViewCompat.m35191p(this) == 1;
        int childCount = getChildCount();
        int a = GravityCompat.m34702a(i, ViewCompat.m35191p(this));
        list.clear();
        if (z) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f1428e == 0 && m37875a(childAt) && m37857c(layoutParams.f78a) == a) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.f1428e == 0 && m37875a(childAt2) && m37857c(layoutParams2.f78a) == a) {
                list.add(childAt2);
            }
        }
    }

    /* renamed from: c */
    private int m37857c(int i) {
        int p = ViewCompat.m35191p(this);
        int a = GravityCompat.m34702a(i, p) & 7;
        return (a == 1 || a == 3 || a == 5) ? a : p == 1 ? 5 : 3;
    }

    /* renamed from: a */
    private boolean m37875a(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: b */
    private int m37860b(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return MarginLayoutParamsCompat.m34687a(marginLayoutParams) + MarginLayoutParamsCompat.m34685b(marginLayoutParams);
    }

    /* renamed from: c */
    private int m37856c(View view) {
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

    /* renamed from: d */
    private static boolean m37854d(View view) {
        return ((LayoutParams) view.getLayoutParams()).f1428e == 0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DecorToolbar getWrapper() {
        if (this.f1390J == null) {
            this.f1390J = new ToolbarWidgetWrapper(this, true);
        }
        return this.f1390J;
    }

    /* renamed from: l */
    void m37845l() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (!(((LayoutParams) childAt.getLayoutParams()).f1428e == 2 || childAt == this.f1401f)) {
                removeViewAt(childCount);
                this.f1387G.add(childAt);
            }
        }
    }

    /* renamed from: m */
    void m37844m() {
        for (int size = this.f1387G.size() - 1; size >= 0; size--) {
            addView(this.f1387G.get(size));
        }
        this.f1387G.clear();
    }

    /* renamed from: e */
    private boolean m37852e(View view) {
        return view.getParent() == this || this.f1387G.contains(view);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setCollapsible(boolean z) {
        this.f1395O = z;
        requestLayout();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m37867a(MenuPresenter.AbstractC0159a aVar, MenuBuilder.AbstractC0150a aVar2) {
        this.f1393M = aVar;
        this.f1394N = aVar2;
        ActionMenuView actionMenuView = this.f1401f;
        if (actionMenuView != null) {
            actionMenuView.m38121a(aVar, aVar2);
        }
    }

    /* renamed from: t */
    private void m37837t() {
        if (this.f1417v == null) {
            this.f1417v = new RtlSpacingHelper();
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.TESTS})
    final TextView getTitleTextView() {
        return this.f1402g;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.TESTS})
    final TextView getSubtitleTextView() {
        return this.f1403h;
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.f1391K;
    }

    Context getPopupContext() {
        return this.f1408m;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ActionBar.LayoutParams {

        /* renamed from: b */
        static final int f1425b = 0;

        /* renamed from: c */
        static final int f1426c = 1;

        /* renamed from: d */
        static final int f1427d = 2;

        /* renamed from: e */
        int f1428e;

        public LayoutParams(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1428e = 0;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f1428e = 0;
            this.f78a = 8388627;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2);
            this.f1428e = 0;
            this.f78a = i3;
        }

        public LayoutParams(int i) {
            this(-2, -1, i);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ActionBar.LayoutParams) layoutParams);
            this.f1428e = 0;
            this.f1428e = layoutParams.f1428e;
        }

        public LayoutParams(ActionBar.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1428e = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1428e = 0;
            m37835a(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1428e = 0;
        }

        /* renamed from: a */
        void m37835a(ViewGroup.MarginLayoutParams marginLayoutParams) {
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
        int f1429a;

        /* renamed from: b */
        boolean f1430b;

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1429a = parcel.readInt();
            this.f1430b = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f1429a);
            parcel.writeInt(this.f1430b ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.Toolbar$a */
    /* loaded from: classes.dex */
    public class C0233a implements MenuPresenter {

        /* renamed from: a */
        MenuBuilder f1431a;

        /* renamed from: b */
        MenuItemImpl f1432b;

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public MenuView mo14687a(ViewGroup viewGroup) {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo14689a(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo14685a(MenuBuilder fVar, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo14683a(MenuPresenter.AbstractC0159a aVar) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public boolean mo14682a(SubMenuBuilder rVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: b */
        public boolean mo14679b() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: c */
        public int mo14673c() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: f */
        public Parcelable mo14667f() {
            return null;
        }

        C0233a() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo14692a(Context context, MenuBuilder fVar) {
            MenuItemImpl iVar;
            MenuBuilder fVar2 = this.f1431a;
            if (!(fVar2 == null || (iVar = this.f1432b) == null)) {
                fVar2.mo38188d(iVar);
            }
            this.f1431a = fVar;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo14680a(boolean z) {
            if (this.f1432b != null) {
                MenuBuilder fVar = this.f1431a;
                boolean z2 = false;
                if (fVar != null) {
                    int size = fVar.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        } else if (this.f1431a.getItem(i) == this.f1432b) {
                            z2 = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                if (!z2) {
                    mo14675b(this.f1431a, this.f1432b);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: a */
        public boolean mo14686a(MenuBuilder fVar, MenuItemImpl iVar) {
            Toolbar.this.m37847j();
            ViewParent parent = Toolbar.this.f1397a.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1397a);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1397a);
            }
            Toolbar.this.f1398b = iVar.getActionView();
            this.f1432b = iVar;
            ViewParent parent2 = Toolbar.this.f1398b.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1398b);
                }
                LayoutParams k = Toolbar.this.generateDefaultLayoutParams();
                k.f78a = 8388611 | (Toolbar.this.f1399c & 112);
                k.f1428e = 2;
                Toolbar.this.f1398b.setLayoutParams(k);
                Toolbar toolbar4 = Toolbar.this;
                toolbar4.addView(toolbar4.f1398b);
            }
            Toolbar.this.m37845l();
            Toolbar.this.requestLayout();
            iVar.m38240e(true);
            if (Toolbar.this.f1398b instanceof CollapsibleActionView) {
                ((CollapsibleActionView) Toolbar.this.f1398b).mo37951a();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* renamed from: b */
        public boolean mo14675b(MenuBuilder fVar, MenuItemImpl iVar) {
            if (Toolbar.this.f1398b instanceof CollapsibleActionView) {
                ((CollapsibleActionView) Toolbar.this.f1398b).mo37937b();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1398b);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1397a);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1398b = null;
            toolbar3.m37844m();
            this.f1432b = null;
            Toolbar.this.requestLayout();
            iVar.m38240e(false);
            return true;
        }
    }
}
