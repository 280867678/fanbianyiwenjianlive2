package android.support.p036v7.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p025v4.view.AbsSavedState;
import android.support.p025v4.view.GravityCompat;
import android.support.p025v4.view.MarginLayoutParamsCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.app.ActionBar;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.support.p036v7.view.CollapsibleActionView;
import android.support.p036v7.view.SupportMenuInflater;
import android.support.p036v7.view.menu.MenuBuilder;
import android.support.p036v7.view.menu.MenuItemImpl;
import android.support.p036v7.view.menu.MenuPresenter;
import android.support.p036v7.view.menu.SubMenuBuilder;
import android.support.p036v7.widget.ActionMenuView;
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
import java.util.ArrayList;
import java.util.List;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v7.widget.Toolbar */
/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* renamed from: A */
    private int f3711A;

    /* renamed from: B */
    private int f3712B;

    /* renamed from: C */
    private boolean f3713C;

    /* renamed from: D */
    private boolean f3714D;

    /* renamed from: E */
    private final ArrayList<View> f3715E;

    /* renamed from: F */
    private final ArrayList<View> f3716F;

    /* renamed from: G */
    private final int[] f3717G;

    /* renamed from: H */
    private final ActionMenuView.AbstractC0628e f3718H;

    /* renamed from: I */
    private ToolbarWidgetWrapper f3719I;

    /* renamed from: J */
    private ActionMenuPresenter f3720J;

    /* renamed from: K */
    private C0712a f3721K;

    /* renamed from: L */
    private MenuPresenter.AbstractC0614a f3722L;

    /* renamed from: M */
    private MenuBuilder.AbstractC0605a f3723M;

    /* renamed from: N */
    private boolean f3724N;

    /* renamed from: O */
    private final Runnable f3725O;

    /* renamed from: a */
    private ActionMenuView f3726a;

    /* renamed from: b */
    ImageButton f3727b;

    /* renamed from: c */
    View f3728c;

    /* renamed from: d */
    int f3729d;

    /* renamed from: e */
    AbstractC0714c f3730e;

    /* renamed from: f */
    private TextView f3731f;

    /* renamed from: g */
    private TextView f3732g;

    /* renamed from: h */
    private ImageButton f3733h;

    /* renamed from: i */
    private ImageView f3734i;

    /* renamed from: j */
    private Drawable f3735j;

    /* renamed from: k */
    private CharSequence f3736k;

    /* renamed from: l */
    private Context f3737l;

    /* renamed from: m */
    private int f3738m;

    /* renamed from: n */
    private int f3739n;

    /* renamed from: o */
    private int f3740o;

    /* renamed from: p */
    private int f3741p;

    /* renamed from: q */
    private int f3742q;

    /* renamed from: r */
    private int f3743r;

    /* renamed from: s */
    private int f3744s;

    /* renamed from: t */
    private int f3745t;

    /* renamed from: u */
    private RtlSpacingHelper f3746u;

    /* renamed from: v */
    private int f3747v;

    /* renamed from: w */
    private int f3748w;

    /* renamed from: x */
    private int f3749x;

    /* renamed from: y */
    private CharSequence f3750y;

    /* renamed from: z */
    private CharSequence f3751z;

    /* renamed from: android.support.v7.widget.Toolbar$c */
    /* loaded from: classes.dex */
    public interface AbstractC0714c {
        /* renamed from: a */
        boolean mo22432a(MenuItem menuItem);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0512a.C0513a.toolbarStyle);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3749x = 8388627;
        this.f3715E = new ArrayList<>();
        this.f3716F = new ArrayList<>();
        this.f3717G = new int[2];
        this.f3718H = new ActionMenuView.AbstractC0628e() { // from class: android.support.v7.widget.Toolbar.1
            @Override // android.support.p036v7.widget.ActionMenuView.AbstractC0628e
            /* renamed from: a */
            public boolean mo22437a(MenuItem menuItem) {
                if (Toolbar.this.f3730e != null) {
                    return Toolbar.this.f3730e.mo22432a(menuItem);
                }
                return false;
            }
        };
        this.f3725O = new Runnable() { // from class: android.support.v7.widget.Toolbar.2
            @Override // java.lang.Runnable
            public void run() {
                Toolbar.this.m22454d();
            }
        };
        TintTypedArray a = TintTypedArray.m22005a(getContext(), attributeSet, C0512a.C0522j.Toolbar, i, 0);
        this.f3739n = a.m21993g(C0512a.C0522j.Toolbar_titleTextAppearance, 0);
        this.f3740o = a.m21993g(C0512a.C0522j.Toolbar_subtitleTextAppearance, 0);
        this.f3749x = a.m22001c(C0512a.C0522j.Toolbar_android_gravity, this.f3749x);
        this.f3729d = a.m22001c(C0512a.C0522j.Toolbar_buttonGravity, 48);
        int d = a.m21999d(C0512a.C0522j.Toolbar_titleMargin, 0);
        d = a.m21994g(C0512a.C0522j.Toolbar_titleMargins) ? a.m21999d(C0512a.C0522j.Toolbar_titleMargins, d) : d;
        this.f3745t = d;
        this.f3744s = d;
        this.f3743r = d;
        this.f3742q = d;
        int d2 = a.m21999d(C0512a.C0522j.Toolbar_titleMarginStart, -1);
        if (d2 >= 0) {
            this.f3742q = d2;
        }
        int d3 = a.m21999d(C0512a.C0522j.Toolbar_titleMarginEnd, -1);
        if (d3 >= 0) {
            this.f3743r = d3;
        }
        int d4 = a.m21999d(C0512a.C0522j.Toolbar_titleMarginTop, -1);
        if (d4 >= 0) {
            this.f3744s = d4;
        }
        int d5 = a.m21999d(C0512a.C0522j.Toolbar_titleMarginBottom, -1);
        if (d5 >= 0) {
            this.f3745t = d5;
        }
        this.f3741p = a.m21997e(C0512a.C0522j.Toolbar_maxButtonHeight, -1);
        int d6 = a.m21999d(C0512a.C0522j.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int d7 = a.m21999d(C0512a.C0522j.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int e = a.m21997e(C0512a.C0522j.Toolbar_contentInsetLeft, 0);
        int e2 = a.m21997e(C0512a.C0522j.Toolbar_contentInsetRight, 0);
        m22438s();
        this.f3746u.m22093b(e, e2);
        if (!(d6 == Integer.MIN_VALUE && d7 == Integer.MIN_VALUE)) {
            this.f3746u.m22096a(d6, d7);
        }
        this.f3747v = a.m21999d(C0512a.C0522j.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.f3748w = a.m21999d(C0512a.C0522j.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f3735j = a.m22012a(C0512a.C0522j.Toolbar_collapseIcon);
        this.f3736k = a.m22002c(C0512a.C0522j.Toolbar_collapseContentDescription);
        CharSequence c = a.m22002c(C0512a.C0522j.Toolbar_title);
        if (!TextUtils.isEmpty(c)) {
            setTitle(c);
        }
        CharSequence c2 = a.m22002c(C0512a.C0522j.Toolbar_subtitle);
        if (!TextUtils.isEmpty(c2)) {
            setSubtitle(c2);
        }
        this.f3737l = getContext();
        setPopupTheme(a.m21993g(C0512a.C0522j.Toolbar_popupTheme, 0));
        Drawable a2 = a.m22012a(C0512a.C0522j.Toolbar_navigationIcon);
        if (a2 != null) {
            setNavigationIcon(a2);
        }
        CharSequence c3 = a.m22002c(C0512a.C0522j.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(c3)) {
            setNavigationContentDescription(c3);
        }
        Drawable a3 = a.m22012a(C0512a.C0522j.Toolbar_logo);
        if (a3 != null) {
            setLogo(a3);
        }
        CharSequence c4 = a.m22002c(C0512a.C0522j.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(c4)) {
            setLogoDescription(c4);
        }
        if (a.m21994g(C0512a.C0522j.Toolbar_titleTextColor)) {
            setTitleTextColor(a.m22003b(C0512a.C0522j.Toolbar_titleTextColor, -1));
        }
        if (a.m21994g(C0512a.C0522j.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(a.m22003b(C0512a.C0522j.Toolbar_subtitleTextColor, -1));
        }
        a.m22013a();
    }

    public void setPopupTheme(int i) {
        if (this.f3738m != i) {
            this.f3738m = i;
            if (i == 0) {
                this.f3737l = getContext();
            } else {
                this.f3737l = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public int getPopupTheme() {
        return this.f3738m;
    }

    public int getTitleMarginStart() {
        return this.f3742q;
    }

    public void setTitleMarginStart(int i) {
        this.f3742q = i;
        requestLayout();
    }

    public int getTitleMarginTop() {
        return this.f3744s;
    }

    public void setTitleMarginTop(int i) {
        this.f3744s = i;
        requestLayout();
    }

    public int getTitleMarginEnd() {
        return this.f3743r;
    }

    public void setTitleMarginEnd(int i) {
        this.f3743r = i;
        requestLayout();
    }

    public int getTitleMarginBottom() {
        return this.f3745t;
    }

    public void setTitleMarginBottom(int i) {
        this.f3745t = i;
        requestLayout();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(i);
        }
        m22438s();
        RtlSpacingHelper bfVar = this.f3746u;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        bfVar.m22095a(z);
    }

    public void setLogo(int i) {
        setLogo(AppCompatResources.m23187b(getContext(), i));
    }

    /* renamed from: a */
    public boolean m22477a() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f3726a) != null && actionMenuView.m22857a();
    }

    /* renamed from: b */
    public boolean m22461b() {
        ActionMenuView actionMenuView = this.f3726a;
        return actionMenuView != null && actionMenuView.m22843g();
    }

    /* renamed from: c */
    public boolean m22456c() {
        ActionMenuView actionMenuView = this.f3726a;
        return actionMenuView != null && actionMenuView.m22842h();
    }

    /* renamed from: d */
    public boolean m22454d() {
        ActionMenuView actionMenuView = this.f3726a;
        return actionMenuView != null && actionMenuView.m22845e();
    }

    /* renamed from: e */
    public boolean m22452e() {
        ActionMenuView actionMenuView = this.f3726a;
        return actionMenuView != null && actionMenuView.m22844f();
    }

    /* renamed from: a */
    public void m22473a(MenuBuilder hVar, ActionMenuPresenter cVar) {
        if (hVar != null || this.f3726a != null) {
            m22442o();
            MenuBuilder d = this.f3726a.m22846d();
            if (d != hVar) {
                if (d != null) {
                    d.m22994b(this.f3720J);
                    d.m22994b(this.f3721K);
                }
                if (this.f3721K == null) {
                    this.f3721K = new C0712a();
                }
                cVar.m21867d(true);
                if (hVar != null) {
                    hVar.m23007a(cVar, this.f3737l);
                    hVar.m23007a(this.f3721K, this.f3737l);
                } else {
                    cVar.mo21888a(this.f3737l, (MenuBuilder) null);
                    this.f3721K.mo21888a(this.f3737l, (MenuBuilder) null);
                    cVar.mo21873b(true);
                    this.f3721K.mo21873b(true);
                }
                this.f3726a.setPopupTheme(this.f3738m);
                this.f3726a.setPresenter(cVar);
                this.f3720J = cVar;
            }
        }
    }

    /* renamed from: f */
    public void m22451f() {
        ActionMenuView actionMenuView = this.f3726a;
        if (actionMenuView != null) {
            actionMenuView.m22841i();
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m22444m();
            if (!m22453d(this.f3734i)) {
                m22465a((View) this.f3734i, true);
            }
        } else {
            ImageView imageView = this.f3734i;
            if (imageView != null && m22453d(imageView)) {
                removeView(this.f3734i);
                this.f3716F.remove(this.f3734i);
            }
        }
        ImageView imageView2 = this.f3734i;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public Drawable getLogo() {
        ImageView imageView = this.f3734i;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m22444m();
        }
        ImageView imageView = this.f3734i;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f3734i;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    /* renamed from: m */
    private void m22444m() {
        if (this.f3734i == null) {
            this.f3734i = new AppCompatImageView(getContext());
        }
    }

    /* renamed from: g */
    public boolean m22450g() {
        C0712a aVar = this.f3721K;
        return (aVar == null || aVar.f3756b == null) ? false : true;
    }

    /* renamed from: h */
    public void m22449h() {
        C0712a aVar = this.f3721K;
        MenuItemImpl jVar = aVar == null ? null : aVar.f3756b;
        if (jVar != null) {
            jVar.collapseActionView();
        }
    }

    public CharSequence getTitle() {
        return this.f3750y;
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f3731f == null) {
                Context context = getContext();
                this.f3731f = new AppCompatTextView(context);
                this.f3731f.setSingleLine();
                this.f3731f.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f3739n;
                if (i != 0) {
                    this.f3731f.setTextAppearance(context, i);
                }
                int i2 = this.f3711A;
                if (i2 != 0) {
                    this.f3731f.setTextColor(i2);
                }
            }
            if (!m22453d(this.f3731f)) {
                m22465a((View) this.f3731f, true);
            }
        } else {
            TextView textView = this.f3731f;
            if (textView != null && m22453d(textView)) {
                removeView(this.f3731f);
                this.f3716F.remove(this.f3731f);
            }
        }
        TextView textView2 = this.f3731f;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f3750y = charSequence;
    }

    public CharSequence getSubtitle() {
        return this.f3751z;
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f3732g == null) {
                Context context = getContext();
                this.f3732g = new AppCompatTextView(context);
                this.f3732g.setSingleLine();
                this.f3732g.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f3740o;
                if (i != 0) {
                    this.f3732g.setTextAppearance(context, i);
                }
                int i2 = this.f3712B;
                if (i2 != 0) {
                    this.f3732g.setTextColor(i2);
                }
            }
            if (!m22453d(this.f3732g)) {
                m22465a((View) this.f3732g, true);
            }
        } else {
            TextView textView = this.f3732g;
            if (textView != null && m22453d(textView)) {
                removeView(this.f3732g);
                this.f3716F.remove(this.f3732g);
            }
        }
        TextView textView2 = this.f3732g;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f3751z = charSequence;
    }

    /* renamed from: a */
    public void m22474a(Context context, int i) {
        this.f3739n = i;
        TextView textView = this.f3731f;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    /* renamed from: b */
    public void m22459b(Context context, int i) {
        this.f3740o = i;
        TextView textView = this.f3732g;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    public void setTitleTextColor(int i) {
        this.f3711A = i;
        TextView textView = this.f3731f;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public void setSubtitleTextColor(int i) {
        this.f3712B = i;
        TextView textView = this.f3732g;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f3733h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m22441p();
        }
        ImageButton imageButton = this.f3733h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(AppCompatResources.m23187b(getContext(), i));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m22441p();
            if (!m22453d(this.f3733h)) {
                m22465a((View) this.f3733h, true);
            }
        } else {
            ImageButton imageButton = this.f3733h;
            if (imageButton != null && m22453d(imageButton)) {
                removeView(this.f3733h);
                this.f3716F.remove(this.f3733h);
            }
        }
        ImageButton imageButton2 = this.f3733h;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f3733h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m22441p();
        this.f3733h.setOnClickListener(onClickListener);
    }

    public Menu getMenu() {
        m22443n();
        return this.f3726a.getMenu();
    }

    public void setOverflowIcon(Drawable drawable) {
        m22443n();
        this.f3726a.setOverflowIcon(drawable);
    }

    public Drawable getOverflowIcon() {
        m22443n();
        return this.f3726a.getOverflowIcon();
    }

    /* renamed from: n */
    private void m22443n() {
        m22442o();
        if (this.f3726a.m22846d() == null) {
            MenuBuilder hVar = (MenuBuilder) this.f3726a.getMenu();
            if (this.f3721K == null) {
                this.f3721K = new C0712a();
            }
            this.f3726a.setExpandedActionViewsExclusive(true);
            hVar.m23007a(this.f3721K, this.f3737l);
        }
    }

    /* renamed from: o */
    private void m22442o() {
        if (this.f3726a == null) {
            this.f3726a = new ActionMenuView(getContext());
            this.f3726a.setPopupTheme(this.f3738m);
            this.f3726a.setOnMenuItemClickListener(this.f3718H);
            this.f3726a.m22853a(this.f3722L, this.f3723M);
            C0713b j = generateDefaultLayoutParams();
            j.f2769a = 8388613 | (this.f3729d & 112);
            this.f3726a.setLayoutParams(j);
            m22465a((View) this.f3726a, false);
        }
    }

    private MenuInflater getMenuInflater() {
        return new SupportMenuInflater(getContext());
    }

    public void setOnMenuItemClickListener(AbstractC0714c cVar) {
        this.f3730e = cVar;
    }

    /* renamed from: a */
    public void m22475a(int i, int i2) {
        m22438s();
        this.f3746u.m22096a(i, i2);
    }

    public int getContentInsetStart() {
        RtlSpacingHelper bfVar = this.f3746u;
        if (bfVar != null) {
            return bfVar.m22092c();
        }
        return 0;
    }

    public int getContentInsetEnd() {
        RtlSpacingHelper bfVar = this.f3746u;
        if (bfVar != null) {
            return bfVar.m22091d();
        }
        return 0;
    }

    public int getContentInsetLeft() {
        RtlSpacingHelper bfVar = this.f3746u;
        if (bfVar != null) {
            return bfVar.m22097a();
        }
        return 0;
    }

    public int getContentInsetRight() {
        RtlSpacingHelper bfVar = this.f3746u;
        if (bfVar != null) {
            return bfVar.m22094b();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.f3747v;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f3747v) {
            this.f3747v = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public int getContentInsetEndWithActions() {
        int i = this.f3748w;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f3748w) {
            this.f3748w = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f3747v, 0));
        }
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        boolean z;
        ActionMenuView actionMenuView = this.f3726a;
        if (actionMenuView != null) {
            MenuBuilder d = actionMenuView.m22846d();
            z = d != null && d.hasVisibleItems();
        } else {
            z = false;
        }
        if (z) {
            return Math.max(getContentInsetEnd(), Math.max(this.f3748w, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        if (ViewCompat.m23671f(this) == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (ViewCompat.m23671f(this) == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    /* renamed from: p */
    private void m22441p() {
        if (this.f3733h == null) {
            this.f3733h = new AppCompatImageButton(getContext(), null, C0512a.C0513a.toolbarNavigationButtonStyle);
            C0713b j = generateDefaultLayoutParams();
            j.f2769a = 8388611 | (this.f3729d & 112);
            this.f3733h.setLayoutParams(j);
        }
    }

    /* renamed from: i */
    void m22448i() {
        if (this.f3727b == null) {
            this.f3727b = new AppCompatImageButton(getContext(), null, C0512a.C0513a.toolbarNavigationButtonStyle);
            this.f3727b.setImageDrawable(this.f3735j);
            this.f3727b.setContentDescription(this.f3736k);
            C0713b j = generateDefaultLayoutParams();
            j.f2769a = 8388611 | (this.f3729d & 112);
            j.f3758b = 2;
            this.f3727b.setLayoutParams(j);
            this.f3727b.setOnClickListener(new View.OnClickListener() { // from class: android.support.v7.widget.Toolbar.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Toolbar.this.m22449h();
                }
            });
        }
    }

    /* renamed from: a */
    private void m22465a(View view, boolean z) {
        C0713b bVar;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            bVar = generateDefaultLayoutParams();
        } else if (!checkLayoutParams(layoutParams)) {
            bVar = generateLayoutParams(layoutParams);
        } else {
            bVar = (C0713b) layoutParams;
        }
        bVar.f3758b = 1;
        if (!z || this.f3728c == null) {
            addView(view, bVar);
            return;
        }
        view.setLayoutParams(bVar);
        this.f3716F.add(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0715d dVar = new C0715d(super.onSaveInstanceState());
        C0712a aVar = this.f3721K;
        if (!(aVar == null || aVar.f3756b == null)) {
            dVar.f3759a = this.f3721K.f3756b.getItemId();
        }
        dVar.f3760b = m22461b();
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof C0715d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0715d dVar = (C0715d) parcelable;
        super.onRestoreInstanceState(dVar.m23825a());
        ActionMenuView actionMenuView = this.f3726a;
        MenuBuilder d = actionMenuView != null ? actionMenuView.m22846d() : null;
        if (!(dVar.f3759a == 0 || this.f3721K == null || d == null || (findItem = d.findItem(dVar.f3759a)) == null)) {
            findItem.expandActionView();
        }
        if (dVar.f3760b) {
            m22440q();
        }
    }

    /* renamed from: q */
    private void m22440q() {
        removeCallbacks(this.f3725O);
        post(this.f3725O);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f3725O);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3713C = false;
        }
        if (!this.f3713C) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f3713C = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f3713C = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f3714D = false;
        }
        if (!this.f3714D) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f3714D = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f3714D = false;
        }
        return true;
    }

    /* renamed from: a */
    private void m22468a(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* renamed from: a */
    private int m22467a(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + max + i2, marginLayoutParams.width), getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    /* renamed from: r */
    private boolean m22439r() {
        if (!this.f3724N) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m22470a(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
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
        int[] iArr = this.f3717G;
        if (C0776by.m21893a(this)) {
            c2 = 1;
            c = 0;
        } else {
            c2 = 0;
            c = 1;
        }
        if (m22470a(this.f3733h)) {
            m22468a(this.f3733h, i, 0, i2, 0, this.f3741p);
            i5 = this.f3733h.getMeasuredWidth() + m22458b(this.f3733h);
            i4 = Math.max(0, this.f3733h.getMeasuredHeight() + m22455c(this.f3733h));
            i3 = View.combineMeasuredStates(0, this.f3733h.getMeasuredState());
        } else {
            i5 = 0;
            i4 = 0;
            i3 = 0;
        }
        if (m22470a(this.f3727b)) {
            m22468a(this.f3727b, i, 0, i2, 0, this.f3741p);
            i5 = this.f3727b.getMeasuredWidth() + m22458b(this.f3727b);
            i4 = Math.max(i4, this.f3727b.getMeasuredHeight() + m22455c(this.f3727b));
            i3 = View.combineMeasuredStates(i3, this.f3727b.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = 0 + Math.max(currentContentInsetStart, i5);
        iArr[c2] = Math.max(0, currentContentInsetStart - i5);
        if (m22470a(this.f3726a)) {
            m22468a(this.f3726a, i, max, i2, 0, this.f3741p);
            i6 = this.f3726a.getMeasuredWidth() + m22458b(this.f3726a);
            i4 = Math.max(i4, this.f3726a.getMeasuredHeight() + m22455c(this.f3726a));
            i3 = View.combineMeasuredStates(i3, this.f3726a.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i6);
        iArr[c] = Math.max(0, currentContentInsetEnd - i6);
        if (m22470a(this.f3728c)) {
            max2 += m22467a(this.f3728c, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.f3728c.getMeasuredHeight() + m22455c(this.f3728c));
            i3 = View.combineMeasuredStates(i3, this.f3728c.getMeasuredState());
        }
        if (m22470a(this.f3734i)) {
            max2 += m22467a(this.f3734i, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.f3734i.getMeasuredHeight() + m22455c(this.f3734i));
            i3 = View.combineMeasuredStates(i3, this.f3734i.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (((C0713b) childAt.getLayoutParams()).f3758b == 0 && m22470a(childAt)) {
                max2 += m22467a(childAt, i, max2, i2, 0, iArr);
                i4 = Math.max(i4, childAt.getMeasuredHeight() + m22455c(childAt));
                i3 = View.combineMeasuredStates(i3, childAt.getMeasuredState());
            }
        }
        int i11 = this.f3744s + this.f3745t;
        int i12 = this.f3742q + this.f3743r;
        if (m22470a(this.f3731f)) {
            m22467a(this.f3731f, i, max2 + i12, i2, i11, iArr);
            i8 = this.f3731f.getMeasuredWidth() + m22458b(this.f3731f);
            i7 = this.f3731f.getMeasuredHeight() + m22455c(this.f3731f);
            i9 = View.combineMeasuredStates(i3, this.f3731f.getMeasuredState());
        } else {
            i9 = i3;
            i8 = 0;
            i7 = 0;
        }
        if (m22470a(this.f3732g)) {
            i8 = Math.max(i8, m22467a(this.f3732g, i, max2 + i12, i2, i7 + i11, iArr));
            i7 += this.f3732g.getMeasuredHeight() + m22455c(this.f3732g);
            i9 = View.combineMeasuredStates(i9, this.f3732g.getMeasuredState());
        }
        int max3 = Math.max(i4, i7);
        int paddingLeft = max2 + i8 + getPaddingLeft() + getPaddingRight();
        int paddingTop = max3 + getPaddingTop() + getPaddingBottom();
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, (-16777216) & i9);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, i9 << 16);
        if (m22439r()) {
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
        boolean z3 = ViewCompat.m23671f(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i20 = width - paddingRight;
        int[] iArr = this.f3717G;
        iArr[1] = 0;
        iArr[0] = 0;
        int j = ViewCompat.m23664j(this);
        int min = j >= 0 ? Math.min(j, i4 - i2) : 0;
        if (!m22470a(this.f3733h)) {
            i6 = paddingLeft;
            i5 = i20;
        } else if (z3) {
            i5 = m22457b(this.f3733h, i20, iArr, min);
            i6 = paddingLeft;
        } else {
            i6 = m22466a(this.f3733h, paddingLeft, iArr, min);
            i5 = i20;
        }
        if (m22470a(this.f3727b)) {
            if (z3) {
                i5 = m22457b(this.f3727b, i5, iArr, min);
            } else {
                i6 = m22466a(this.f3727b, i6, iArr, min);
            }
        }
        if (m22470a(this.f3726a)) {
            if (z3) {
                i6 = m22466a(this.f3726a, i6, iArr, min);
            } else {
                i5 = m22457b(this.f3726a, i5, iArr, min);
            }
        }
        int currentContentInsetLeft = getCurrentContentInsetLeft();
        int currentContentInsetRight = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft - i6);
        iArr[1] = Math.max(0, currentContentInsetRight - (i20 - i5));
        int max = Math.max(i6, currentContentInsetLeft);
        int min2 = Math.min(i5, i20 - currentContentInsetRight);
        if (m22470a(this.f3728c)) {
            if (z3) {
                min2 = m22457b(this.f3728c, min2, iArr, min);
            } else {
                max = m22466a(this.f3728c, max, iArr, min);
            }
        }
        if (m22470a(this.f3734i)) {
            if (z3) {
                min2 = m22457b(this.f3734i, min2, iArr, min);
            } else {
                max = m22466a(this.f3734i, max, iArr, min);
            }
        }
        boolean a = m22470a(this.f3731f);
        boolean a2 = m22470a(this.f3732g);
        if (a) {
            C0713b bVar = (C0713b) this.f3731f.getLayoutParams();
            i7 = paddingRight;
            i8 = bVar.topMargin + this.f3731f.getMeasuredHeight() + bVar.bottomMargin + 0;
        } else {
            i7 = paddingRight;
            i8 = 0;
        }
        if (a2) {
            C0713b bVar2 = (C0713b) this.f3732g.getLayoutParams();
            i9 = width;
            i8 += bVar2.topMargin + this.f3732g.getMeasuredHeight() + bVar2.bottomMargin;
        } else {
            i9 = width;
        }
        if (a || a2) {
            if (a) {
                textView = this.f3731f;
            } else {
                textView = this.f3732g;
            }
            if (a2) {
                textView2 = this.f3732g;
            } else {
                textView2 = this.f3731f;
            }
            C0713b bVar3 = (C0713b) textView.getLayoutParams();
            C0713b bVar4 = (C0713b) textView2.getLayoutParams();
            if ((!a || this.f3731f.getMeasuredWidth() <= 0) && (!a2 || this.f3732g.getMeasuredWidth() <= 0)) {
                i11 = paddingLeft;
                z2 = false;
            } else {
                i11 = paddingLeft;
                z2 = true;
            }
            int i21 = this.f3749x & 112;
            i10 = min;
            if (i21 == 48) {
                i13 = max;
                i14 = getPaddingTop() + bVar3.topMargin + this.f3744s;
            } else if (i21 != 80) {
                int i22 = (((height - paddingTop) - paddingBottom) - i8) / 2;
                i13 = max;
                if (i22 < bVar3.topMargin + this.f3744s) {
                    i22 = bVar3.topMargin + this.f3744s;
                } else {
                    int i23 = (((height - paddingBottom) - i8) - i22) - paddingTop;
                    if (i23 < bVar3.bottomMargin + this.f3745t) {
                        i22 = Math.max(0, i22 - ((bVar4.bottomMargin + this.f3745t) - i23));
                    }
                }
                i14 = paddingTop + i22;
            } else {
                i13 = max;
                i14 = (((height - paddingBottom) - bVar4.bottomMargin) - this.f3745t) - i8;
            }
            if (z3) {
                if (z2) {
                    i17 = this.f3742q;
                    c = 1;
                } else {
                    c = 1;
                    i17 = 0;
                }
                int i24 = i17 - iArr[c];
                min2 -= Math.max(0, i24);
                iArr[c] = Math.max(0, -i24);
                if (a) {
                    int measuredWidth = min2 - this.f3731f.getMeasuredWidth();
                    int measuredHeight = this.f3731f.getMeasuredHeight() + i14;
                    this.f3731f.layout(measuredWidth, i14, min2, measuredHeight);
                    i18 = measuredWidth - this.f3743r;
                    i14 = measuredHeight + ((C0713b) this.f3731f.getLayoutParams()).bottomMargin;
                } else {
                    i18 = min2;
                }
                if (a2) {
                    C0713b bVar5 = (C0713b) this.f3732g.getLayoutParams();
                    int i25 = i14 + bVar5.topMargin;
                    this.f3732g.layout(min2 - this.f3732g.getMeasuredWidth(), i25, min2, this.f3732g.getMeasuredHeight() + i25);
                    i19 = min2 - this.f3743r;
                    int i26 = bVar5.bottomMargin;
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
                int i27 = (z2 ? this.f3742q : 0) - iArr[0];
                max = i13 + Math.max(0, i27);
                iArr[0] = Math.max(0, -i27);
                if (a) {
                    int measuredWidth2 = this.f3731f.getMeasuredWidth() + max;
                    int measuredHeight2 = this.f3731f.getMeasuredHeight() + i14;
                    this.f3731f.layout(max, i14, measuredWidth2, measuredHeight2);
                    i15 = measuredWidth2 + this.f3743r;
                    i14 = measuredHeight2 + ((C0713b) this.f3731f.getLayoutParams()).bottomMargin;
                } else {
                    i15 = max;
                }
                if (a2) {
                    C0713b bVar6 = (C0713b) this.f3732g.getLayoutParams();
                    int i28 = i14 + bVar6.topMargin;
                    int measuredWidth3 = this.f3732g.getMeasuredWidth() + max;
                    this.f3732g.layout(max, i28, measuredWidth3, this.f3732g.getMeasuredHeight() + i28);
                    i16 = measuredWidth3 + this.f3743r;
                    int i29 = bVar6.bottomMargin;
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
        m22463a(this.f3715E, 3);
        int size = this.f3715E.size();
        for (int i30 = 0; i30 < size; i30++) {
            max = m22466a(this.f3715E.get(i30), max, iArr, i10);
        }
        m22463a(this.f3715E, 5);
        int size2 = this.f3715E.size();
        for (int i31 = 0; i31 < size2; i31++) {
            min2 = m22457b(this.f3715E.get(i31), min2, iArr, i10);
        }
        m22463a(this.f3715E, 1);
        int a3 = m22462a(this.f3715E, iArr);
        int i32 = (i11 + (((i9 - i11) - i7) / 2)) - (a3 / 2);
        int i33 = a3 + i32;
        if (i32 >= max) {
            max = i33 > min2 ? i32 - (i33 - min2) : i32;
        }
        int size3 = this.f3715E.size();
        while (i12 < size3) {
            max = m22466a(this.f3715E.get(i12), max, iArr, i10);
            i12++;
        }
        this.f3715E.clear();
    }

    /* renamed from: a */
    private int m22462a(List<View> list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = i2;
        int i4 = i;
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            View view = list.get(i5);
            C0713b bVar = (C0713b) view.getLayoutParams();
            int i7 = bVar.leftMargin - i4;
            int i8 = bVar.rightMargin - i3;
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
    private int m22466a(View view, int i, int[] iArr, int i2) {
        C0713b bVar = (C0713b) view.getLayoutParams();
        int i3 = bVar.leftMargin - iArr[0];
        int max = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int a = m22469a(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, a, max + measuredWidth, view.getMeasuredHeight() + a);
        return max + measuredWidth + bVar.rightMargin;
    }

    /* renamed from: b */
    private int m22457b(View view, int i, int[] iArr, int i2) {
        C0713b bVar = (C0713b) view.getLayoutParams();
        int i3 = bVar.rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int a = m22469a(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, a, max, view.getMeasuredHeight() + a);
        return max - (measuredWidth + bVar.leftMargin);
    }

    /* renamed from: a */
    private int m22469a(View view, int i) {
        C0713b bVar = (C0713b) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int a = m22476a(bVar.f2769a);
        if (a == 48) {
            return getPaddingTop() - i2;
        }
        if (a == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - bVar.bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i3 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        if (i3 < bVar.topMargin) {
            i3 = bVar.topMargin;
        } else {
            int i4 = (((height - paddingBottom) - measuredHeight) - i3) - paddingTop;
            if (i4 < bVar.bottomMargin) {
                i3 = Math.max(0, i3 - (bVar.bottomMargin - i4));
            }
        }
        return paddingTop + i3;
    }

    /* renamed from: a */
    private int m22476a(int i) {
        int i2 = i & 112;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.f3749x & 112;
    }

    /* renamed from: a */
    private void m22463a(List<View> list, int i) {
        boolean z = ViewCompat.m23671f(this) == 1;
        int childCount = getChildCount();
        int a = GravityCompat.m23753a(i, ViewCompat.m23671f(this));
        list.clear();
        if (z) {
            for (int i2 = childCount - 1; i2 >= 0; i2--) {
                View childAt = getChildAt(i2);
                C0713b bVar = (C0713b) childAt.getLayoutParams();
                if (bVar.f3758b == 0 && m22470a(childAt) && m22460b(bVar.f2769a) == a) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            C0713b bVar2 = (C0713b) childAt2.getLayoutParams();
            if (bVar2.f3758b == 0 && m22470a(childAt2) && m22460b(bVar2.f2769a) == a) {
                list.add(childAt2);
            }
        }
    }

    /* renamed from: b */
    private int m22460b(int i) {
        int f = ViewCompat.m23671f(this);
        int a = GravityCompat.m23753a(i, f) & 7;
        return (a == 1 || a == 3 || a == 5) ? a : f == 1 ? 5 : 3;
    }

    /* renamed from: a */
    private boolean m22470a(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: b */
    private int m22458b(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return MarginLayoutParamsCompat.m23743a(marginLayoutParams) + MarginLayoutParamsCompat.m23741b(marginLayoutParams);
    }

    /* renamed from: c */
    private int m22455c(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: a */
    public C0713b generateLayoutParams(AttributeSet attributeSet) {
        return new C0713b(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C0713b generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0713b) {
            return new C0713b((C0713b) layoutParams);
        }
        if (layoutParams instanceof ActionBar.C0537a) {
            return new C0713b((ActionBar.C0537a) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0713b((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0713b(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public C0713b generateDefaultLayoutParams() {
        return new C0713b(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0713b);
    }

    public DecorToolbar getWrapper() {
        if (this.f3719I == null) {
            this.f3719I = new ToolbarWidgetWrapper(this, true);
        }
        return this.f3719I;
    }

    /* renamed from: k */
    void m22446k() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (!(((C0713b) childAt.getLayoutParams()).f3758b == 2 || childAt == this.f3726a)) {
                removeViewAt(childCount);
                this.f3716F.add(childAt);
            }
        }
    }

    /* renamed from: l */
    void m22445l() {
        for (int size = this.f3716F.size() - 1; size >= 0; size--) {
            addView(this.f3716F.get(size));
        }
        this.f3716F.clear();
    }

    /* renamed from: d */
    private boolean m22453d(View view) {
        return view.getParent() == this || this.f3716F.contains(view);
    }

    public void setCollapsible(boolean z) {
        this.f3724N = z;
        requestLayout();
    }

    /* renamed from: a */
    public void m22472a(MenuPresenter.AbstractC0614a aVar, MenuBuilder.AbstractC0605a aVar2) {
        this.f3722L = aVar;
        this.f3723M = aVar2;
        ActionMenuView actionMenuView = this.f3726a;
        if (actionMenuView != null) {
            actionMenuView.m22853a(aVar, aVar2);
        }
    }

    /* renamed from: s */
    private void m22438s() {
        if (this.f3746u == null) {
            this.f3746u = new RtlSpacingHelper();
        }
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.f3720J;
    }

    Context getPopupContext() {
        return this.f3737l;
    }

    /* renamed from: android.support.v7.widget.Toolbar$b */
    /* loaded from: classes.dex */
    public static class C0713b extends ActionBar.C0537a {

        /* renamed from: b */
        int f3758b;

        public C0713b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3758b = 0;
        }

        public C0713b(int i, int i2) {
            super(i, i2);
            this.f3758b = 0;
            this.f2769a = 8388627;
        }

        public C0713b(C0713b bVar) {
            super((ActionBar.C0537a) bVar);
            this.f3758b = 0;
            this.f3758b = bVar.f3758b;
        }

        public C0713b(ActionBar.C0537a aVar) {
            super(aVar);
            this.f3758b = 0;
        }

        public C0713b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3758b = 0;
            m22433a(marginLayoutParams);
        }

        public C0713b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3758b = 0;
        }

        /* renamed from: a */
        void m22433a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.leftMargin = marginLayoutParams.leftMargin;
            this.topMargin = marginLayoutParams.topMargin;
            this.rightMargin = marginLayoutParams.rightMargin;
            this.bottomMargin = marginLayoutParams.bottomMargin;
        }
    }

    /* renamed from: android.support.v7.widget.Toolbar$d */
    /* loaded from: classes.dex */
    public static class C0715d extends AbsSavedState {
        public static final Parcelable.Creator<C0715d> CREATOR = new Parcelable.ClassLoaderCreator<C0715d>() { // from class: android.support.v7.widget.Toolbar.d.1
            /* renamed from: a */
            public C0715d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0715d(parcel, classLoader);
            }

            /* renamed from: a */
            public C0715d createFromParcel(Parcel parcel) {
                return new C0715d(parcel, null);
            }

            /* renamed from: a */
            public C0715d[] newArray(int i) {
                return new C0715d[i];
            }
        };

        /* renamed from: a */
        int f3759a;

        /* renamed from: b */
        boolean f3760b;

        public C0715d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3759a = parcel.readInt();
            this.f3760b = parcel.readInt() != 0;
        }

        public C0715d(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.support.p025v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f3759a);
            parcel.writeInt(this.f3760b ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v7.widget.Toolbar$a */
    /* loaded from: classes.dex */
    public class C0712a implements MenuPresenter {

        /* renamed from: a */
        MenuBuilder f3755a;

        /* renamed from: b */
        MenuItemImpl f3756b;

        @Override // android.support.p036v7.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo21885a(MenuBuilder hVar, boolean z) {
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo22435a(MenuPresenter.AbstractC0614a aVar) {
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter
        /* renamed from: a */
        public boolean mo21882a(SubMenuBuilder uVar) {
            return false;
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter
        /* renamed from: b */
        public boolean mo21875b() {
            return false;
        }

        C0712a() {
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter
        /* renamed from: a */
        public void mo21888a(Context context, MenuBuilder hVar) {
            MenuItemImpl jVar;
            MenuBuilder hVar2 = this.f3755a;
            if (!(hVar2 == null || (jVar = this.f3756b) == null)) {
                hVar2.mo22887d(jVar);
            }
            this.f3755a = hVar;
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter
        /* renamed from: b */
        public void mo21873b(boolean z) {
            if (this.f3756b != null) {
                MenuBuilder hVar = this.f3755a;
                boolean z2 = false;
                if (hVar != null) {
                    int size = hVar.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        } else if (this.f3755a.getItem(i) == this.f3756b) {
                            z2 = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                if (!z2) {
                    mo22434b(this.f3755a, this.f3756b);
                }
            }
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter
        /* renamed from: a */
        public boolean mo22436a(MenuBuilder hVar, MenuItemImpl jVar) {
            Toolbar.this.m22448i();
            ViewParent parent = Toolbar.this.f3727b.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f3727b);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f3727b);
            }
            Toolbar.this.f3728c = jVar.getActionView();
            this.f3756b = jVar;
            ViewParent parent2 = Toolbar.this.f3728c.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f3728c);
                }
                C0713b j = Toolbar.this.generateDefaultLayoutParams();
                j.f2769a = 8388611 | (Toolbar.this.f3729d & 112);
                j.f3758b = 2;
                Toolbar.this.f3728c.setLayoutParams(j);
                Toolbar toolbar4 = Toolbar.this;
                toolbar4.addView(toolbar4.f3728c);
            }
            Toolbar.this.m22446k();
            Toolbar.this.requestLayout();
            jVar.m22949e(true);
            if (Toolbar.this.f3728c instanceof CollapsibleActionView) {
                ((CollapsibleActionView) Toolbar.this.f3728c).mo22638a();
            }
            return true;
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter
        /* renamed from: b */
        public boolean mo22434b(MenuBuilder hVar, MenuItemImpl jVar) {
            if (Toolbar.this.f3728c instanceof CollapsibleActionView) {
                ((CollapsibleActionView) Toolbar.this.f3728c).mo22624b();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f3728c);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f3727b);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f3728c = null;
            toolbar3.m22445l();
            this.f3756b = null;
            Toolbar.this.requestLayout();
            jVar.m22949e(false);
            return true;
        }
    }
}
