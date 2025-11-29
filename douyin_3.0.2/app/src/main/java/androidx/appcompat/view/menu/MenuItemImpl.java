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
import androidx.core.p023d.p024a.SupportMenuItem;
import androidx.core.view.ActionProvider;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.i */
/* loaded from: classes.dex */
public final class MenuItemImpl implements SupportMenuItem {

    /* renamed from: H */
    private static final int f811H = 1;

    /* renamed from: I */
    private static final int f812I = 2;

    /* renamed from: J */
    private static final int f813J = 4;

    /* renamed from: K */
    private static final int f814K = 8;

    /* renamed from: L */
    private static final int f815L = 16;

    /* renamed from: M */
    private static final int f816M = 32;

    /* renamed from: b */
    static final int f817b = 0;

    /* renamed from: h */
    private static final String f818h = "MenuItemImpl";

    /* renamed from: i */
    private static final int f819i = 3;

    /* renamed from: A */
    private CharSequence f820A;

    /* renamed from: N */
    private int f827N;

    /* renamed from: O */
    private View f828O;

    /* renamed from: P */
    private ActionProvider f829P;

    /* renamed from: Q */
    private MenuItem.OnActionExpandListener f830Q;

    /* renamed from: S */
    private ContextMenu.ContextMenuInfo f832S;

    /* renamed from: a */
    MenuBuilder f833a;

    /* renamed from: j */
    private final int f834j;

    /* renamed from: k */
    private final int f835k;

    /* renamed from: l */
    private final int f836l;

    /* renamed from: m */
    private final int f837m;

    /* renamed from: n */
    private CharSequence f838n;

    /* renamed from: o */
    private CharSequence f839o;

    /* renamed from: p */
    private Intent f840p;

    /* renamed from: q */
    private char f841q;

    /* renamed from: s */
    private char f843s;

    /* renamed from: u */
    private Drawable f845u;

    /* renamed from: w */
    private SubMenuBuilder f847w;

    /* renamed from: x */
    private Runnable f848x;

    /* renamed from: y */
    private MenuItem.OnMenuItemClickListener f849y;

    /* renamed from: z */
    private CharSequence f850z;

    /* renamed from: r */
    private int f842r = 4096;

    /* renamed from: t */
    private int f844t = 4096;

    /* renamed from: v */
    private int f846v = 0;

    /* renamed from: B */
    private ColorStateList f821B = null;

    /* renamed from: C */
    private PorterDuff.Mode f822C = null;

    /* renamed from: D */
    private boolean f823D = false;

    /* renamed from: E */
    private boolean f824E = false;

    /* renamed from: F */
    private boolean f825F = false;

    /* renamed from: G */
    private int f826G = 16;

    /* renamed from: R */
    private boolean f831R = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MenuItemImpl(MenuBuilder fVar, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f827N = 0;
        this.f833a = fVar;
        this.f834j = i2;
        this.f835k = i;
        this.f836l = i3;
        this.f837m = i4;
        this.f838n = charSequence;
        this.f827N = i5;
    }

    /* renamed from: a */
    public boolean m38255a() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f849y;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        MenuBuilder fVar = this.f833a;
        if (fVar.mo38193a(fVar, this)) {
            return true;
        }
        Runnable runnable = this.f848x;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f840p != null) {
            try {
                this.f833a.m38273g().startActivity(this.f840p);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e(f818h, "Can't find activity to handle intent; ignoring", e);
            }
        }
        ActionProvider bVar = this.f829P;
        return bVar != null && bVar.mo34763b();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f826G & 16) != 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        if (z) {
            this.f826G |= 16;
        } else {
            this.f826G &= -17;
        }
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f835k;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f834j;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f836l;
    }

    /* renamed from: e */
    public int m38241e() {
        return this.f837m;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f840p;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f840p = intent;
        return this;
    }

    /* renamed from: f */
    Runnable m38239f() {
        return this.f848x;
    }

    /* renamed from: a */
    public MenuItem m38248a(Runnable runnable) {
        this.f848x = runnable;
        return this;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f843s;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.f843s == c) {
            return this;
        }
        this.f843s = Character.toLowerCase(c);
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f843s == c && this.f844t == i) {
            return this;
        }
        this.f843s = Character.toLowerCase(c);
        this.f844t = KeyEvent.normalizeMetaState(i);
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f844t;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f841q;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f842r;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.f841q == c) {
            return this;
        }
        this.f841q = c;
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.f841q == c && this.f842r == i) {
            return this;
        }
        this.f841q = c;
        this.f842r = KeyEvent.normalizeMetaState(i);
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f841q = c;
        this.f843s = Character.toLowerCase(c2);
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f841q = c;
        this.f842r = KeyEvent.normalizeMetaState(i);
        this.f843s = Character.toLowerCase(c2);
        this.f844t = KeyEvent.normalizeMetaState(i2);
        this.f833a.mo14647c(false);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public char m38238g() {
        return this.f833a.mo38189d() ? this.f843s : this.f841q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public String m38237h() {
        char g = m38238g();
        if (g == 0) {
            return "";
        }
        Resources resources = this.f833a.m38273g().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f833a.m38273g()).hasPermanentMenuKey()) {
            sb.append(resources.getString(C0060R.string.abc_prepend_shortcut_label));
        }
        int i = this.f833a.mo38189d() ? this.f844t : this.f842r;
        m38247a(sb, i, 65536, resources.getString(C0060R.string.abc_menu_meta_shortcut_label));
        m38247a(sb, i, 4096, resources.getString(C0060R.string.abc_menu_ctrl_shortcut_label));
        m38247a(sb, i, 2, resources.getString(C0060R.string.abc_menu_alt_shortcut_label));
        m38247a(sb, i, 1, resources.getString(C0060R.string.abc_menu_shift_shortcut_label));
        m38247a(sb, i, 4, resources.getString(C0060R.string.abc_menu_sym_shortcut_label));
        m38247a(sb, i, 8, resources.getString(C0060R.string.abc_menu_function_shortcut_label));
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
    private static void m38247a(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public boolean m38236i() {
        return this.f833a.mo38187e() && m38238g() != 0;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f847w;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f847w != null;
    }

    /* renamed from: a */
    public void m38249a(SubMenuBuilder rVar) {
        this.f847w = rVar;
        rVar.setHeaderTitle(getTitle());
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f838n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public CharSequence m38250a(MenuView.AbstractC0160a aVar) {
        if (aVar == null || !aVar.mo14769a()) {
            return getTitle();
        }
        return getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f838n = charSequence;
        this.f833a.mo14647c(false);
        SubMenuBuilder rVar = this.f847w;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        return setTitle(this.f833a.m38273g().getString(i));
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f839o;
        if (charSequence == null) {
            charSequence = this.f838n;
        }
        return (Build.VERSION.SDK_INT >= 18 || charSequence == null || (charSequence instanceof String)) ? charSequence : charSequence.toString();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f839o = charSequence;
        if (charSequence == null) {
            CharSequence charSequence2 = this.f838n;
        }
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f845u;
        if (drawable != null) {
            return m38253a(drawable);
        }
        if (this.f846v == 0) {
            return null;
        }
        Drawable b = AppCompatResources.m38901b(this.f833a.m38273g(), this.f846v);
        this.f846v = 0;
        this.f845u = b;
        return m38253a(b);
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f846v = 0;
        this.f845u = drawable;
        this.f825F = true;
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f845u = null;
        this.f846v = i;
        this.f825F = true;
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f821B = colorStateList;
        this.f823D = true;
        this.f825F = true;
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f821B;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f822C = mode;
        this.f824E = true;
        this.f825F = true;
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f822C;
    }

    /* renamed from: a */
    private Drawable m38253a(Drawable drawable) {
        if (drawable != null && this.f825F && (this.f823D || this.f824E)) {
            drawable = DrawableCompat.m35677g(drawable).mutate();
            if (this.f823D) {
                DrawableCompat.m35688a(drawable, this.f821B);
            }
            if (this.f824E) {
                DrawableCompat.m35685a(drawable, this.f822C);
            }
            this.f825F = false;
        }
        return drawable;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f826G & 1) == 1;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.f826G;
        this.f826G = (z ? 1 : 0) | (i & (-2));
        if (i != this.f826G) {
            this.f833a.mo14647c(false);
        }
        return this;
    }

    /* renamed from: a */
    public void m38246a(boolean z) {
        this.f826G = (z ? 4 : 0) | (this.f826G & (-5));
    }

    /* renamed from: j */
    public boolean m38235j() {
        return (this.f826G & 4) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f826G & 2) == 2;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        if ((this.f826G & 4) != 0) {
            this.f833a.m38302a((MenuItem) this);
        } else {
            m38244b(z);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m38244b(boolean z) {
        int i = this.f826G;
        this.f826G = (z ? 2 : 0) | (i & (-3));
        if (i != this.f826G) {
            this.f833a.mo14647c(false);
        }
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        ActionProvider bVar = this.f829P;
        return (bVar == null || !bVar.mo34761d()) ? (this.f826G & 8) == 0 : (this.f826G & 8) == 0 && this.f829P.mo34760e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m38243c(boolean z) {
        int i = this.f826G;
        this.f826G = (z ? 0 : 8) | (i & (-9));
        return i != this.f826G;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        if (m38243c(z)) {
            this.f833a.m38298a(this);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f849y = onMenuItemClickListener;
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.f838n;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m38252a(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f832S = contextMenuInfo;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f832S;
    }

    /* renamed from: k */
    public void m38234k() {
        this.f833a.m38289b(this);
    }

    /* renamed from: l */
    public boolean m38233l() {
        return this.f833a.m38260s();
    }

    /* renamed from: m */
    public boolean m38232m() {
        return (this.f826G & 32) == 32;
    }

    /* renamed from: n */
    public boolean m38231n() {
        return (this.f827N & 1) == 1;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem
    /* renamed from: b */
    public boolean mo35781b() {
        return (this.f827N & 2) == 2;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem
    /* renamed from: c */
    public boolean mo35779c() {
        return !mo35781b() && !m38231n();
    }

    /* renamed from: d */
    public void m38242d(boolean z) {
        if (z) {
            this.f826G |= 32;
        } else {
            this.f826G &= -33;
        }
    }

    /* renamed from: o */
    public boolean m38230o() {
        return (this.f827N & 4) == 4;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
        switch (i & 3) {
            case 0:
            case 1:
            case 2:
                this.f827N = i;
                this.f833a.m38289b(this);
                return;
            default:
                throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
    }

    /* renamed from: a */
    public SupportMenuItem setActionView(View view) {
        int i;
        this.f828O = view;
        this.f829P = null;
        if (view != null && view.getId() == -1 && (i = this.f834j) > 0) {
            view.setId(i);
        }
        this.f833a.m38289b(this);
        return this;
    }

    /* renamed from: a */
    public SupportMenuItem setActionView(int i) {
        Context g = this.f833a.m38273g();
        setActionView(LayoutInflater.from(g).inflate(i, (ViewGroup) new LinearLayout(g), false));
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        View view = this.f828O;
        if (view != null) {
            return view;
        }
        ActionProvider bVar = this.f829P;
        if (bVar == null) {
            return null;
        }
        this.f828O = bVar.mo34768a(this);
        return this.f828O;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem
    /* renamed from: d */
    public ActionProvider mo35778d() {
        return this.f829P;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem mo35783a(ActionProvider bVar) {
        ActionProvider bVar2 = this.f829P;
        if (bVar2 != null) {
            bVar2.m34757h();
        }
        this.f828O = null;
        this.f829P = bVar;
        this.f833a.mo14647c(true);
        ActionProvider bVar3 = this.f829P;
        if (bVar3 != null) {
            bVar3.mo34765a(new ActionProvider.AbstractC0492b() { // from class: androidx.appcompat.view.menu.i.1
                @Override // androidx.core.view.ActionProvider.AbstractC0492b
                /* renamed from: a */
                public void mo34750a(boolean z) {
                    MenuItemImpl.this.f833a.m38298a(MenuItemImpl.this);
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

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        if (!m38229p()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f830Q;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f833a.mo38190c(this);
        }
        return false;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f827N & 8) == 0) {
            return false;
        }
        if (this.f828O == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f830Q;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f833a.mo38188d(this);
        }
        return false;
    }

    /* renamed from: p */
    public boolean m38229p() {
        ActionProvider bVar;
        if ((this.f827N & 8) == 0) {
            return false;
        }
        if (this.f828O == null && (bVar = this.f829P) != null) {
            this.f828O = bVar.mo34768a(this);
        }
        return this.f828O != null;
    }

    /* renamed from: e */
    public void m38240e(boolean z) {
        this.f831R = z;
        this.f833a.mo14647c(false);
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f831R;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f830Q = onActionExpandListener;
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f850z = charSequence;
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f850z;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem
    /* renamed from: b */
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f820A = charSequence;
        this.f833a.mo14647c(false);
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f820A;
    }
}
