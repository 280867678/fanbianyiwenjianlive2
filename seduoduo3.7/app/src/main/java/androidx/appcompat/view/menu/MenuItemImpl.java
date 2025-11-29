package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;

/* loaded from: classes.dex */
public final class MenuItemImpl implements SupportMenuItem {

    /* renamed from: A */
    public View f711A;

    /* renamed from: B */
    public ActionProvider f712B;

    /* renamed from: C */
    public MenuItem.OnActionExpandListener f713C;

    /* renamed from: E */
    public ContextMenu.ContextMenuInfo f715E;

    /* renamed from: a */
    public final int f716a;

    /* renamed from: b */
    public final int f717b;

    /* renamed from: c */
    public final int f718c;

    /* renamed from: d */
    public final int f719d;

    /* renamed from: e */
    public CharSequence f720e;

    /* renamed from: f */
    public CharSequence f721f;

    /* renamed from: g */
    public Intent f722g;

    /* renamed from: h */
    public char f723h;

    /* renamed from: j */
    public char f725j;

    /* renamed from: l */
    public Drawable f727l;

    /* renamed from: n */
    public MenuBuilder f729n;

    /* renamed from: o */
    public SubMenuBuilder f730o;

    /* renamed from: p */
    public Runnable f731p;

    /* renamed from: q */
    public MenuItem.OnMenuItemClickListener f732q;

    /* renamed from: r */
    public CharSequence f733r;

    /* renamed from: s */
    public CharSequence f734s;

    /* renamed from: z */
    public int f741z;

    /* renamed from: i */
    public int f724i = 4096;

    /* renamed from: k */
    public int f726k = 4096;

    /* renamed from: m */
    public int f728m = 0;

    /* renamed from: t */
    public ColorStateList f735t = null;

    /* renamed from: u */
    public PorterDuff.Mode f736u = null;

    /* renamed from: v */
    public boolean f737v = false;

    /* renamed from: w */
    public boolean f738w = false;

    /* renamed from: x */
    public boolean f739x = false;

    /* renamed from: y */
    public int f740y = 16;

    /* renamed from: D */
    public boolean f714D = false;

    public MenuItemImpl(MenuBuilder menuBuilder, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f741z = 0;
        this.f729n = menuBuilder;
        this.f716a = i2;
        this.f717b = i;
        this.f718c = i3;
        this.f719d = i4;
        this.f720e = charSequence;
        this.f741z = i5;
    }

    /* renamed from: a */
    public static void m42254a(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    /* renamed from: b */
    public void m42251b(boolean z) {
        int i = this.f740y;
        this.f740y = (z ? 2 : 0) | (i & (-3));
        if (i != this.f740y) {
            this.f729n.mo20531c(false);
        }
    }

    /* renamed from: c */
    public int m42250c() {
        return this.f719d;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f741z & 8) == 0) {
            return false;
        }
        if (this.f711A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f713C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f729n.mo42202a(this);
        }
        return false;
    }

    /* renamed from: d */
    public char m42248d() {
        return this.f729n.mo42197p() ? this.f725j : this.f723h;
    }

    /* renamed from: e */
    public String m42246e() {
        char d = m42248d();
        if (d == 0) {
            return "";
        }
        Resources resources = this.f729n.m42276e().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f729n.m42276e()).hasPermanentMenuKey()) {
            sb.append(resources.getString(C0072R.string.abc_prepend_shortcut_label));
        }
        int i = this.f729n.mo42197p() ? this.f726k : this.f724i;
        m42254a(sb, i, 65536, resources.getString(C0072R.string.abc_menu_meta_shortcut_label));
        m42254a(sb, i, 4096, resources.getString(C0072R.string.abc_menu_ctrl_shortcut_label));
        m42254a(sb, i, 2, resources.getString(C0072R.string.abc_menu_alt_shortcut_label));
        m42254a(sb, i, 1, resources.getString(C0072R.string.abc_menu_shift_shortcut_label));
        m42254a(sb, i, 4, resources.getString(C0072R.string.abc_menu_sym_shortcut_label));
        m42254a(sb, i, 8, resources.getString(C0072R.string.abc_menu_function_shortcut_label));
        if (d == '\b') {
            sb.append(resources.getString(C0072R.string.abc_menu_delete_shortcut_label));
        } else if (d == '\n') {
            sb.append(resources.getString(C0072R.string.abc_menu_enter_shortcut_label));
        } else if (d != ' ') {
            sb.append(d);
        } else {
            sb.append(resources.getString(C0072R.string.abc_menu_space_shortcut_label));
        }
        return sb.toString();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        if (!m42244f()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f713C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f729n.mo42201b(this);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m42244f() {
        ActionProvider actionProvider;
        if ((this.f741z & 8) == 0) {
            return false;
        }
        if (this.f711A == null && (actionProvider = this.f712B) != null) {
            this.f711A = actionProvider.mo39769a(this);
        }
        return this.f711A != null;
    }

    /* renamed from: g */
    public boolean m42243g() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f732q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        MenuBuilder menuBuilder = this.f729n;
        if (menuBuilder.mo42203a(menuBuilder, this)) {
            return true;
        }
        Runnable runnable = this.f731p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f722g != null) {
            try {
                this.f729n.m42276e().startActivity(this.f722g);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
            }
        }
        ActionProvider actionProvider = this.f712B;
        return actionProvider != null && actionProvider.mo39762d();
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        View view = this.f711A;
        if (view != null) {
            return view;
        }
        ActionProvider actionProvider = this.f712B;
        if (actionProvider == null) {
            return null;
        }
        this.f711A = actionProvider.mo39769a(this);
        return this.f711A;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f726k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f725j;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f733r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f717b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f727l;
        if (drawable != null) {
            return m42258a(drawable);
        }
        if (this.f728m == 0) {
            return null;
        }
        Drawable c = AppCompatResources.m42475c(this.f729n.m42276e(), this.f728m);
        this.f728m = 0;
        this.f727l = c;
        return m42258a(c);
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f735t;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f736u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f722g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f716a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f715E;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f724i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f723h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f718c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f730o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f720e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f721f;
        if (charSequence == null) {
            charSequence = this.f720e;
        }
        return (Build.VERSION.SDK_INT >= 18 || charSequence == null || (charSequence instanceof String)) ? charSequence : charSequence.toString();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f734s;
    }

    /* renamed from: h */
    public boolean m42242h() {
        return (this.f740y & 32) == 32;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f730o != null;
    }

    /* renamed from: i */
    public boolean m42241i() {
        return (this.f740y & 4) != 0;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f714D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f740y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f740y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f740y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        ActionProvider actionProvider = this.f712B;
        return (actionProvider == null || !actionProvider.mo39761e()) ? (this.f740y & 8) == 0 : (this.f740y & 8) == 0 && this.f712B.mo39764b();
    }

    /* renamed from: j */
    public boolean m42240j() {
        return (this.f741z & 1) == 1;
    }

    /* renamed from: k */
    public boolean m42239k() {
        return (this.f741z & 2) == 2;
    }

    /* renamed from: l */
    public boolean m42238l() {
        return this.f729n.m42265k();
    }

    /* renamed from: m */
    public boolean m42237m() {
        return this.f729n.mo42196q() && m42248d() != 0;
    }

    /* renamed from: n */
    public boolean m42236n() {
        return (this.f741z & 4) == 4;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.f725j == c) {
            return this;
        }
        this.f725j = Character.toLowerCase(c);
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.f740y;
        this.f740y = (z ? 1 : 0) | (i & (-2));
        if (i != this.f740y) {
            this.f729n.mo20531c(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        if ((this.f740y & 4) != 0) {
            this.f729n.m42300a((MenuItem) this);
        } else {
            m42251b(z);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        if (z) {
            this.f740y |= 16;
        } else {
            this.f740y &= -17;
        }
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f728m = 0;
        this.f727l = drawable;
        this.f739x = true;
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f735t = colorStateList;
        this.f737v = true;
        this.f739x = true;
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f736u = mode;
        this.f738w = true;
        this.f739x = true;
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f722g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.f723h == c) {
            return this;
        }
        this.f723h = c;
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f713C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f732q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f723h = c;
        this.f725j = Character.toLowerCase(c2);
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 == 0 || i2 == 1 || i2 == 2) {
            this.f741z = i;
            this.f729n.m42281c(this);
            return;
        }
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f720e = charSequence;
        this.f729n.mo20531c(false);
        SubMenuBuilder subMenuBuilder = this.f730o;
        if (subMenuBuilder != null) {
            subMenuBuilder.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f721f = charSequence;
        if (charSequence == null) {
            CharSequence charSequence2 = this.f720e;
        }
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        if (m42245e(z)) {
            this.f729n.m42278d(this);
        }
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.f720e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* renamed from: a */
    public void m42255a(SubMenuBuilder subMenuBuilder) {
        this.f730o = subMenuBuilder;
        subMenuBuilder.setHeaderTitle(getTitle());
    }

    /* renamed from: c */
    public void m42249c(boolean z) {
        this.f740y = (z ? 4 : 0) | (this.f740y & (-5));
    }

    /* renamed from: d */
    public void m42247d(boolean z) {
        if (z) {
            this.f740y |= 32;
        } else {
            this.f740y &= -33;
        }
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f733r = charSequence;
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public SupportMenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f734s = charSequence;
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public SupportMenuItem setActionView(View view) {
        int i;
        this.f711A = view;
        this.f712B = null;
        if (view != null && view.getId() == -1 && (i = this.f716a) > 0) {
            view.setId(i);
        }
        this.f729n.m42281c(this);
        return this;
    }

    /* renamed from: a */
    public CharSequence m42256a(MenuView.ItemView itemView) {
        if (itemView == null || !itemView.mo20464a()) {
            return getTitle();
        }
        return getTitleCondensed();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f725j == c && this.f726k == i) {
            return this;
        }
        this.f725j = Character.toLowerCase(c);
        this.f726k = KeyEvent.normalizeMetaState(i);
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.f723h == c && this.f724i == i) {
            return this;
        }
        this.f723h = c;
        this.f724i = KeyEvent.normalizeMetaState(i);
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f723h = c;
        this.f724i = KeyEvent.normalizeMetaState(i);
        this.f725j = Character.toLowerCase(c2);
        this.f726k = KeyEvent.normalizeMetaState(i2);
        this.f729n.mo20531c(false);
        return this;
    }

    /* renamed from: b */
    public void m42252b() {
        this.f729n.m42281c(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f727l = null;
        this.f728m = i;
        this.f739x = true;
        this.f729n.mo20531c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        return setTitle(this.f729n.m42276e().getString(i));
    }

    /* renamed from: a */
    public final Drawable m42258a(Drawable drawable) {
        if (drawable != null && this.f739x && (this.f737v || this.f738w)) {
            drawable = DrawableCompat.m39953i(drawable).mutate();
            if (this.f737v) {
                DrawableCompat.m39966a(drawable, this.f735t);
            }
            if (this.f738w) {
                DrawableCompat.m39963a(drawable, this.f736u);
            }
            this.f739x = false;
        }
        return drawable;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public SupportMenuItem setActionView(int i) {
        Context e = this.f729n.m42276e();
        setActionView(LayoutInflater.from(e).inflate(i, (ViewGroup) new LinearLayout(e), false));
        return this;
    }

    /* renamed from: a */
    public void m42257a(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f715E = contextMenuInfo;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    /* renamed from: a */
    public ActionProvider mo39911a() {
        return this.f712B;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem mo39910a(ActionProvider actionProvider) {
        ActionProvider actionProvider2 = this.f712B;
        if (actionProvider2 != null) {
            actionProvider2.m39760f();
        }
        this.f711A = null;
        this.f712B = actionProvider;
        this.f729n.mo20531c(true);
        ActionProvider actionProvider3 = this.f712B;
        if (actionProvider3 != null) {
            actionProvider3.mo39766a(new ActionProvider.VisibilityListener() { // from class: androidx.appcompat.view.menu.MenuItemImpl.1
                @Override // androidx.core.view.ActionProvider.VisibilityListener
                public void onActionProviderVisibilityChanged(boolean z) {
                    MenuItemImpl menuItemImpl = MenuItemImpl.this;
                    menuItemImpl.f729n.m42278d(menuItemImpl);
                }
            });
        }
        return this;
    }

    /* renamed from: a */
    public void m42253a(boolean z) {
        this.f714D = z;
        this.f729n.mo20531c(false);
    }

    /* renamed from: e */
    public boolean m42245e(boolean z) {
        int i = this.f740y;
        this.f740y = (z ? 0 : 8) | (i & (-9));
        return i != this.f740y;
    }
}
