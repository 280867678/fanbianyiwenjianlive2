package android.support.p036v7.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.p026a.p027a.SupportMenuItem;
import android.support.p025v4.view.ActionProvider;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.support.p036v7.view.menu.MenuView;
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

/* renamed from: android.support.v7.view.menu.j */
/* loaded from: classes.dex */
public final class MenuItemImpl implements SupportMenuItem {

    /* renamed from: A */
    private View f3261A;

    /* renamed from: B */
    private ActionProvider f3262B;

    /* renamed from: C */
    private MenuItem.OnActionExpandListener f3263C;

    /* renamed from: E */
    private ContextMenu.ContextMenuInfo f3265E;

    /* renamed from: a */
    MenuBuilder f3266a;

    /* renamed from: b */
    private final int f3267b;

    /* renamed from: c */
    private final int f3268c;

    /* renamed from: d */
    private final int f3269d;

    /* renamed from: e */
    private final int f3270e;

    /* renamed from: f */
    private CharSequence f3271f;

    /* renamed from: g */
    private CharSequence f3272g;

    /* renamed from: h */
    private Intent f3273h;

    /* renamed from: i */
    private char f3274i;

    /* renamed from: k */
    private char f3276k;

    /* renamed from: m */
    private Drawable f3278m;

    /* renamed from: o */
    private SubMenuBuilder f3280o;

    /* renamed from: p */
    private Runnable f3281p;

    /* renamed from: q */
    private MenuItem.OnMenuItemClickListener f3282q;

    /* renamed from: r */
    private CharSequence f3283r;

    /* renamed from: s */
    private CharSequence f3284s;

    /* renamed from: z */
    private int f3291z;

    /* renamed from: j */
    private int f3275j = 4096;

    /* renamed from: l */
    private int f3277l = 4096;

    /* renamed from: n */
    private int f3279n = 0;

    /* renamed from: t */
    private ColorStateList f3285t = null;

    /* renamed from: u */
    private PorterDuff.Mode f3286u = null;

    /* renamed from: v */
    private boolean f3287v = false;

    /* renamed from: w */
    private boolean f3288w = false;

    /* renamed from: x */
    private boolean f3289x = false;

    /* renamed from: y */
    private int f3290y = 16;

    /* renamed from: D */
    private boolean f3264D = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MenuItemImpl(MenuBuilder hVar, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f3291z = 0;
        this.f3266a = hVar;
        this.f3267b = i2;
        this.f3268c = i;
        this.f3269d = i3;
        this.f3270e = i4;
        this.f3271f = charSequence;
        this.f3291z = i5;
    }

    /* renamed from: b */
    public boolean m22958b() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f3282q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        MenuBuilder hVar = this.f3266a;
        if (hVar.mo22892a(hVar, this)) {
            return true;
        }
        Runnable runnable = this.f3281p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f3273h != null) {
            try {
                this.f3266a.m22985f().startActivity(this.f3273h);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
            }
        }
        ActionProvider cVar = this.f3262B;
        return cVar != null && cVar.mo22935d();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f3290y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        if (z) {
            this.f3290y |= 16;
        } else {
            this.f3290y &= -17;
        }
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f3268c;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f3267b;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f3269d;
    }

    /* renamed from: c */
    public int m22954c() {
        return this.f3270e;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f3273h;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f3273h = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f3276k;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.f3276k == c) {
            return this;
        }
        this.f3276k = Character.toLowerCase(c);
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f3276k == c && this.f3277l == i) {
            return this;
        }
        this.f3276k = Character.toLowerCase(c);
        this.f3277l = KeyEvent.normalizeMetaState(i);
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f3277l;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f3274i;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f3275j;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.f3274i == c) {
            return this;
        }
        this.f3274i = c;
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.f3274i == c && this.f3275j == i) {
            return this;
        }
        this.f3274i = c;
        this.f3275j = KeyEvent.normalizeMetaState(i);
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f3274i = c;
        this.f3276k = Character.toLowerCase(c2);
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f3274i = c;
        this.f3275j = KeyEvent.normalizeMetaState(i);
        this.f3276k = Character.toLowerCase(c2);
        this.f3277l = KeyEvent.normalizeMetaState(i2);
        this.f3266a.m22993b(false);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public char m22952d() {
        return this.f3266a.mo22890c() ? this.f3276k : this.f3274i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public String m22950e() {
        char d = m22952d();
        if (d == 0) {
            return "";
        }
        Resources resources = this.f3266a.m22985f().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f3266a.m22985f()).hasPermanentMenuKey()) {
            sb.append(resources.getString(C0512a.C0520h.abc_prepend_shortcut_label));
        }
        int i = this.f3266a.mo22890c() ? this.f3277l : this.f3275j;
        m22960a(sb, i, 65536, resources.getString(C0512a.C0520h.abc_menu_meta_shortcut_label));
        m22960a(sb, i, 4096, resources.getString(C0512a.C0520h.abc_menu_ctrl_shortcut_label));
        m22960a(sb, i, 2, resources.getString(C0512a.C0520h.abc_menu_alt_shortcut_label));
        m22960a(sb, i, 1, resources.getString(C0512a.C0520h.abc_menu_shift_shortcut_label));
        m22960a(sb, i, 4, resources.getString(C0512a.C0520h.abc_menu_sym_shortcut_label));
        m22960a(sb, i, 8, resources.getString(C0512a.C0520h.abc_menu_function_shortcut_label));
        if (d == '\b') {
            sb.append(resources.getString(C0512a.C0520h.abc_menu_delete_shortcut_label));
        } else if (d == '\n') {
            sb.append(resources.getString(C0512a.C0520h.abc_menu_enter_shortcut_label));
        } else if (d != ' ') {
            sb.append(d);
        } else {
            sb.append(resources.getString(C0512a.C0520h.abc_menu_space_shortcut_label));
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static void m22960a(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m22948f() {
        return this.f3266a.mo22888d() && m22952d() != 0;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f3280o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f3280o != null;
    }

    /* renamed from: a */
    public void m22964a(SubMenuBuilder uVar) {
        this.f3280o = uVar;
        uVar.setHeaderTitle(getTitle());
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f3271f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public CharSequence m22965a(MenuView.AbstractC0615a aVar) {
        if (aVar == null || !aVar.mo22908a()) {
            return getTitle();
        }
        return getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f3271f = charSequence;
        this.f3266a.m22993b(false);
        SubMenuBuilder uVar = this.f3280o;
        if (uVar != null) {
            uVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        return setTitle(this.f3266a.m22985f().getString(i));
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f3272g;
        if (charSequence == null) {
            charSequence = this.f3271f;
        }
        return (Build.VERSION.SDK_INT >= 18 || charSequence == null || (charSequence instanceof String)) ? charSequence : charSequence.toString();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f3272g = charSequence;
        if (charSequence == null) {
            CharSequence charSequence2 = this.f3271f;
        }
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f3278m;
        if (drawable != null) {
            return m22967a(drawable);
        }
        if (this.f3279n == 0) {
            return null;
        }
        Drawable b = AppCompatResources.m23187b(this.f3266a.m22985f(), this.f3279n);
        this.f3279n = 0;
        this.f3278m = b;
        return m22967a(b);
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f3279n = 0;
        this.f3278m = drawable;
        this.f3289x = true;
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f3278m = null;
        this.f3279n = i;
        this.f3289x = true;
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f3285t = colorStateList;
        this.f3287v = true;
        this.f3289x = true;
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f3285t;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f3286u = mode;
        this.f3288w = true;
        this.f3289x = true;
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f3286u;
    }

    /* renamed from: a */
    private Drawable m22967a(Drawable drawable) {
        if (drawable != null && this.f3289x && (this.f3287v || this.f3288w)) {
            drawable = DrawableCompat.m24188g(drawable).mutate();
            if (this.f3287v) {
                DrawableCompat.m24199a(drawable, this.f3285t);
            }
            if (this.f3288w) {
                DrawableCompat.m24196a(drawable, this.f3286u);
            }
            this.f3289x = false;
        }
        return drawable;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f3290y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.f3290y;
        this.f3290y = (z ? 1 : 0) | (i & (-2));
        if (i != this.f3290y) {
            this.f3266a.m22993b(false);
        }
        return this;
    }

    /* renamed from: a */
    public void m22959a(boolean z) {
        this.f3290y = (z ? 4 : 0) | (this.f3290y & (-5));
    }

    /* renamed from: g */
    public boolean m22947g() {
        return (this.f3290y & 4) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f3290y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        if ((this.f3290y & 4) != 0) {
            this.f3266a.m23005a((MenuItem) this);
        } else {
            m22955b(z);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m22955b(boolean z) {
        int i = this.f3290y;
        this.f3290y = (z ? 2 : 0) | (i & (-3));
        if (i != this.f3290y) {
            this.f3266a.m22993b(false);
        }
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        ActionProvider cVar = this.f3262B;
        return (cVar == null || !cVar.mo22929b()) ? (this.f3290y & 8) == 0 : (this.f3290y & 8) == 0 && this.f3262B.mo22928c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m22953c(boolean z) {
        int i = this.f3290y;
        this.f3290y = (z ? 0 : 8) | (i & (-9));
        return i != this.f3290y;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        if (m22953c(z)) {
            this.f3266a.m23009a(this);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f3282q = onMenuItemClickListener;
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.f3271f;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22963a(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f3265E = contextMenuInfo;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f3265E;
    }

    /* renamed from: h */
    public void m22946h() {
        this.f3266a.m22995b(this);
    }

    /* renamed from: i */
    public boolean m22945i() {
        return this.f3266a.m22973r();
    }

    /* renamed from: j */
    public boolean m22944j() {
        return (this.f3290y & 32) == 32;
    }

    /* renamed from: k */
    public boolean m22943k() {
        return (this.f3291z & 1) == 1;
    }

    /* renamed from: l */
    public boolean m22942l() {
        return (this.f3291z & 2) == 2;
    }

    /* renamed from: d */
    public void m22951d(boolean z) {
        if (z) {
            this.f3290y |= 32;
        } else {
            this.f3290y &= -33;
        }
    }

    /* renamed from: m */
    public boolean m22941m() {
        return (this.f3291z & 4) == 4;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
        switch (i & 3) {
            case 0:
            case 1:
            case 2:
                this.f3291z = i;
                this.f3266a.m22995b(this);
                return;
            default:
                throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
    }

    /* renamed from: a */
    public SupportMenuItem setActionView(View view) {
        int i;
        this.f3261A = view;
        this.f3262B = null;
        if (view != null && view.getId() == -1 && (i = this.f3267b) > 0) {
            view.setId(i);
        }
        this.f3266a.m22995b(this);
        return this;
    }

    /* renamed from: a */
    public SupportMenuItem setActionView(int i) {
        Context f = this.f3266a.m22985f();
        setActionView(LayoutInflater.from(f).inflate(i, (ViewGroup) new LinearLayout(f), false));
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        View view = this.f3261A;
        if (view != null) {
            return view;
        }
        ActionProvider cVar = this.f3262B;
        if (cVar == null) {
            return null;
        }
        this.f3261A = cVar.mo22930a(this);
        return this.f3261A;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem
    /* renamed from: a */
    public ActionProvider mo22969a() {
        return this.f3262B;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem mo22966a(ActionProvider cVar) {
        ActionProvider cVar2 = this.f3262B;
        if (cVar2 != null) {
            cVar2.m23754f();
        }
        this.f3261A = null;
        this.f3262B = cVar;
        this.f3266a.m22993b(true);
        ActionProvider cVar3 = this.f3262B;
        if (cVar3 != null) {
            cVar3.mo22931a(new ActionProvider.AbstractC0484b() { // from class: android.support.v7.view.menu.j.1
                @Override // android.support.p025v4.view.ActionProvider.AbstractC0484b
                /* renamed from: a */
                public void mo22939a(boolean z) {
                    MenuItemImpl.this.f3266a.m23009a(MenuItemImpl.this);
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

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        if (!m22940n()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f3263C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f3266a.mo22889c(this);
        }
        return false;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f3291z & 8) == 0) {
            return false;
        }
        if (this.f3261A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f3263C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f3266a.mo22887d(this);
        }
        return false;
    }

    /* renamed from: n */
    public boolean m22940n() {
        ActionProvider cVar;
        if ((this.f3291z & 8) == 0) {
            return false;
        }
        if (this.f3261A == null && (cVar = this.f3262B) != null) {
            this.f3261A = cVar.mo22930a(this);
        }
        return this.f3261A != null;
    }

    /* renamed from: e */
    public void m22949e(boolean z) {
        this.f3264D = z;
        this.f3266a.m22993b(false);
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f3264D;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f3263C = onActionExpandListener;
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f3283r = charSequence;
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f3283r;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem
    /* renamed from: b */
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f3284s = charSequence;
        this.f3266a.m22993b(false);
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f3284s;
    }
}
