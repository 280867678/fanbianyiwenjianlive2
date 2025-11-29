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
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.p026d.p027a.SupportMenuItem;
import androidx.core.view.ActionProvider;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.i */
/* loaded from: classes.dex */
public final class MenuItemImpl implements SupportMenuItem {

    /* renamed from: H */
    private static final int f804H = 1;

    /* renamed from: I */
    private static final int f805I = 2;

    /* renamed from: J */
    private static final int f806J = 4;

    /* renamed from: K */
    private static final int f807K = 8;

    /* renamed from: L */
    private static final int f808L = 16;

    /* renamed from: M */
    private static final int f809M = 32;

    /* renamed from: b */
    static final int f810b = 0;

    /* renamed from: h */
    private static final String f811h = "MenuItemImpl";

    /* renamed from: i */
    private static final int f812i = 3;

    /* renamed from: A */
    private CharSequence f813A;

    /* renamed from: N */
    private int f820N;

    /* renamed from: O */
    private View f821O;

    /* renamed from: P */
    private ActionProvider f822P;

    /* renamed from: Q */
    private MenuItem.OnActionExpandListener f823Q;

    /* renamed from: S */
    private ContextMenu.ContextMenuInfo f825S;

    /* renamed from: a */
    MenuBuilder f826a;

    /* renamed from: j */
    private final int f827j;

    /* renamed from: k */
    private final int f828k;

    /* renamed from: l */
    private final int f829l;

    /* renamed from: m */
    private final int f830m;

    /* renamed from: n */
    private CharSequence f831n;

    /* renamed from: o */
    private CharSequence f832o;

    /* renamed from: p */
    private Intent f833p;

    /* renamed from: q */
    private char f834q;

    /* renamed from: s */
    private char f836s;

    /* renamed from: u */
    private Drawable f838u;

    /* renamed from: w */
    private SubMenuBuilder f840w;

    /* renamed from: x */
    private Runnable f841x;

    /* renamed from: y */
    private MenuItem.OnMenuItemClickListener f842y;

    /* renamed from: z */
    private CharSequence f843z;

    /* renamed from: r */
    private int f835r = 4096;

    /* renamed from: t */
    private int f837t = 4096;

    /* renamed from: v */
    private int f839v = 0;

    /* renamed from: B */
    private ColorStateList f814B = null;

    /* renamed from: C */
    private PorterDuff.Mode f815C = null;

    /* renamed from: D */
    private boolean f816D = false;

    /* renamed from: E */
    private boolean f817E = false;

    /* renamed from: F */
    private boolean f818F = false;

    /* renamed from: G */
    private int f819G = 16;

    /* renamed from: R */
    private boolean f824R = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MenuItemImpl(MenuBuilder fVar, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f820N = 0;
        this.f826a = fVar;
        this.f827j = i2;
        this.f828k = i;
        this.f829l = i3;
        this.f830m = i4;
        this.f831n = charSequence;
        this.f820N = i5;
    }

    /* renamed from: a */
    public boolean m43179a() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f842y;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        MenuBuilder fVar = this.f826a;
        if (fVar.mo43117a(fVar, this)) {
            return true;
        }
        Runnable runnable = this.f841x;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f833p != null) {
            try {
                this.f826a.m43197g().startActivity(this.f833p);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e(f811h, "Can't find activity to handle intent; ignoring", e);
            }
        }
        ActionProvider bVar = this.f822P;
        return bVar != null && bVar.mo38480b();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f819G & 16) != 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        if (z) {
            this.f819G |= 16;
        } else {
            this.f819G &= -17;
        }
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f828k;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f827j;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f829l;
    }

    /* renamed from: e */
    public int m43165e() {
        return this.f830m;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f833p;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f833p = intent;
        return this;
    }

    /* renamed from: f */
    Runnable m43163f() {
        return this.f841x;
    }

    /* renamed from: a */
    public MenuItem m43172a(Runnable runnable) {
        this.f841x = runnable;
        return this;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f836s;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.f836s == c) {
            return this;
        }
        this.f836s = Character.toLowerCase(c);
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f836s == c && this.f837t == i) {
            return this;
        }
        this.f836s = Character.toLowerCase(c);
        this.f837t = KeyEvent.normalizeMetaState(i);
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f837t;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f834q;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f835r;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.f834q == c) {
            return this;
        }
        this.f834q = c;
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.f834q == c && this.f835r == i) {
            return this;
        }
        this.f834q = c;
        this.f835r = KeyEvent.normalizeMetaState(i);
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f834q = c;
        this.f836s = Character.toLowerCase(c2);
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f834q = c;
        this.f835r = KeyEvent.normalizeMetaState(i);
        this.f836s = Character.toLowerCase(c2);
        this.f837t = KeyEvent.normalizeMetaState(i2);
        this.f826a.mo17232c(false);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public char m43162g() {
        return this.f826a.mo43113d() ? this.f836s : this.f834q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public String m43161h() {
        char g = m43162g();
        if (g == 0) {
            return "";
        }
        Resources resources = this.f826a.m43197g().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f826a.m43197g()).hasPermanentMenuKey()) {
            sb.append(resources.getString(C0060R.string.abc_prepend_shortcut_label));
        }
        int i = this.f826a.mo43113d() ? this.f837t : this.f835r;
        m43171a(sb, i, 65536, resources.getString(C0060R.string.abc_menu_meta_shortcut_label));
        m43171a(sb, i, 4096, resources.getString(C0060R.string.abc_menu_ctrl_shortcut_label));
        m43171a(sb, i, 2, resources.getString(C0060R.string.abc_menu_alt_shortcut_label));
        m43171a(sb, i, 1, resources.getString(C0060R.string.abc_menu_shift_shortcut_label));
        m43171a(sb, i, 4, resources.getString(C0060R.string.abc_menu_sym_shortcut_label));
        m43171a(sb, i, 8, resources.getString(C0060R.string.abc_menu_function_shortcut_label));
        if (g == '\b') {
            sb.append(resources.getString(C0060R.string.abc_menu_delete_shortcut_label));
        } else if (g == '\n') {
            sb.append(resources.getString(C0060R.string.abc_menu_enter_shortcut_label));
        } else if (g != ' ') {
            sb.append(g);
        } else {
            sb.append(resources.getString(C0060R.string.abc_menu_space_shortcut_label));
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static void m43171a(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public boolean m43160i() {
        return this.f826a.mo43111e() && m43162g() != 0;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f840w;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f840w != null;
    }

    /* renamed from: a */
    public void m43173a(SubMenuBuilder rVar) {
        this.f840w = rVar;
        rVar.setHeaderTitle(getTitle());
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f831n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public CharSequence m43174a(MenuView.AbstractC0164a aVar) {
        if (aVar == null || !aVar.mo17354a()) {
            return getTitle();
        }
        return getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f831n = charSequence;
        this.f826a.mo17232c(false);
        SubMenuBuilder rVar = this.f840w;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        return setTitle(this.f826a.m43197g().getString(i));
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f832o;
        if (charSequence == null) {
            charSequence = this.f831n;
        }
        return (Build.VERSION.SDK_INT >= 18 || charSequence == null || (charSequence instanceof String)) ? charSequence : charSequence.toString();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f832o = charSequence;
        if (charSequence == null) {
            CharSequence charSequence2 = this.f831n;
        }
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f838u;
        if (drawable != null) {
            return m43177a(drawable);
        }
        if (this.f839v == 0) {
            return null;
        }
        Drawable b = AppCompatResources.m43834b(this.f826a.m43197g(), this.f839v);
        this.f839v = 0;
        this.f838u = b;
        return m43177a(b);
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f839v = 0;
        this.f838u = drawable;
        this.f818F = true;
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f838u = null;
        this.f839v = i;
        this.f818F = true;
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f814B = colorStateList;
        this.f816D = true;
        this.f818F = true;
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f814B;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f815C = mode;
        this.f817E = true;
        this.f818F = true;
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f815C;
    }

    /* renamed from: a */
    private Drawable m43177a(Drawable drawable) {
        if (drawable != null && this.f818F && (this.f816D || this.f817E)) {
            drawable = DrawableCompat.m39476g(drawable).mutate();
            if (this.f816D) {
                DrawableCompat.m39487a(drawable, this.f814B);
            }
            if (this.f817E) {
                DrawableCompat.m39484a(drawable, this.f815C);
            }
            this.f818F = false;
        }
        return drawable;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f819G & 1) == 1;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.f819G;
        this.f819G = (z ? 1 : 0) | (i & (-2));
        if (i != this.f819G) {
            this.f826a.mo17232c(false);
        }
        return this;
    }

    /* renamed from: a */
    public void m43170a(boolean z) {
        this.f819G = (z ? 4 : 0) | (this.f819G & (-5));
    }

    /* renamed from: j */
    public boolean m43159j() {
        return (this.f819G & 4) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f819G & 2) == 2;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        if ((this.f819G & 4) != 0) {
            this.f826a.m43226a((MenuItem) this);
        } else {
            m43168b(z);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m43168b(boolean z) {
        int i = this.f819G;
        this.f819G = (z ? 2 : 0) | (i & (-3));
        if (i != this.f819G) {
            this.f826a.mo17232c(false);
        }
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        ActionProvider bVar = this.f822P;
        return (bVar == null || !bVar.mo38478d()) ? (this.f819G & 8) == 0 : (this.f819G & 8) == 0 && this.f822P.mo38477e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m43167c(boolean z) {
        int i = this.f819G;
        this.f819G = (z ? 0 : 8) | (i & (-9));
        return i != this.f819G;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        if (m43167c(z)) {
            this.f826a.m43222a(this);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f842y = onMenuItemClickListener;
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.f831n;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m43176a(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f825S = contextMenuInfo;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f825S;
    }

    /* renamed from: k */
    public void m43158k() {
        this.f826a.m43213b(this);
    }

    /* renamed from: l */
    public boolean m43157l() {
        return this.f826a.m43184s();
    }

    /* renamed from: m */
    public boolean m43156m() {
        return (this.f819G & 32) == 32;
    }

    /* renamed from: n */
    public boolean m43155n() {
        return (this.f820N & 1) == 1;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem
    /* renamed from: b */
    public boolean mo39571b() {
        return (this.f820N & 2) == 2;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem
    /* renamed from: c */
    public boolean mo39569c() {
        return !mo39571b() && !m43155n();
    }

    /* renamed from: d */
    public void m43166d(boolean z) {
        if (z) {
            this.f819G |= 32;
        } else {
            this.f819G &= -33;
        }
    }

    /* renamed from: o */
    public boolean m43154o() {
        return (this.f820N & 4) == 4;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
        switch (i & 3) {
            case 0:
            case 1:
            case 2:
                this.f820N = i;
                this.f826a.m43213b(this);
                return;
            default:
                throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
    }

    /* renamed from: a */
    public SupportMenuItem setActionView(View view) {
        int i;
        this.f821O = view;
        this.f822P = null;
        if (view != null && view.getId() == -1 && (i = this.f827j) > 0) {
            view.setId(i);
        }
        this.f826a.m43213b(this);
        return this;
    }

    /* renamed from: a */
    public SupportMenuItem setActionView(int i) {
        Context g = this.f826a.m43197g();
        setActionView(LayoutInflater.from(g).inflate(i, (ViewGroup) new LinearLayout(g), false));
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        View view = this.f821O;
        if (view != null) {
            return view;
        }
        ActionProvider bVar = this.f822P;
        if (bVar == null) {
            return null;
        }
        this.f821O = bVar.mo38485a(this);
        return this.f821O;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem
    /* renamed from: d */
    public ActionProvider mo39568d() {
        return this.f822P;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem mo39573a(ActionProvider bVar) {
        ActionProvider bVar2 = this.f822P;
        if (bVar2 != null) {
            bVar2.m38474h();
        }
        this.f821O = null;
        this.f822P = bVar;
        this.f826a.mo17232c(true);
        ActionProvider bVar3 = this.f822P;
        if (bVar3 != null) {
            bVar3.mo38482a(new ActionProvider.AbstractC0625b() { // from class: androidx.appcompat.view.menu.i.1
                @Override // androidx.core.view.ActionProvider.AbstractC0625b
                /* renamed from: a */
                public void mo38467a(boolean z) {
                    MenuItemImpl.this.f826a.m43222a(MenuItemImpl.this);
                }
            });
        }
        return this;
    }

    /* renamed from: b */
    public SupportMenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        if (!m43153p()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f823Q;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f826a.mo43114c(this);
        }
        return false;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f820N & 8) == 0) {
            return false;
        }
        if (this.f821O == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f823Q;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f826a.mo43112d(this);
        }
        return false;
    }

    /* renamed from: p */
    public boolean m43153p() {
        ActionProvider bVar;
        if ((this.f820N & 8) == 0) {
            return false;
        }
        if (this.f821O == null && (bVar = this.f822P) != null) {
            this.f821O = bVar.mo38485a(this);
        }
        return this.f821O != null;
    }

    /* renamed from: e */
    public void m43164e(boolean z) {
        this.f824R = z;
        this.f826a.mo17232c(false);
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f824R;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f823Q = onActionExpandListener;
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f843z = charSequence;
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f843z;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem
    /* renamed from: b */
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f813A = charSequence;
        this.f826a.mo17232c(false);
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f813A;
    }
}
