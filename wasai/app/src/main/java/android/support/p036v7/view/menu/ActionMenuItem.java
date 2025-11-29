package android.support.p036v7.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.p025v4.content.ContextCompat;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.p026a.p027a.SupportMenuItem;
import android.support.p025v4.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: android.support.v7.view.menu.a */
/* loaded from: classes.dex */
public class ActionMenuItem implements SupportMenuItem {

    /* renamed from: a */
    private final int f3140a;

    /* renamed from: b */
    private final int f3141b;

    /* renamed from: c */
    private final int f3142c;

    /* renamed from: d */
    private final int f3143d;

    /* renamed from: e */
    private CharSequence f3144e;

    /* renamed from: f */
    private CharSequence f3145f;

    /* renamed from: g */
    private Intent f3146g;

    /* renamed from: h */
    private char f3147h;

    /* renamed from: j */
    private char f3149j;

    /* renamed from: l */
    private Drawable f3151l;

    /* renamed from: n */
    private Context f3153n;

    /* renamed from: o */
    private MenuItem.OnMenuItemClickListener f3154o;

    /* renamed from: p */
    private CharSequence f3155p;

    /* renamed from: q */
    private CharSequence f3156q;

    /* renamed from: i */
    private int f3148i = 4096;

    /* renamed from: k */
    private int f3150k = 4096;

    /* renamed from: m */
    private int f3152m = 0;

    /* renamed from: r */
    private ColorStateList f3157r = null;

    /* renamed from: s */
    private PorterDuff.Mode f3158s = null;

    /* renamed from: t */
    private boolean f3159t = false;

    /* renamed from: u */
    private boolean f3160u = false;

    /* renamed from: v */
    private int f3161v = 16;

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem
    /* renamed from: a */
    public ActionProvider mo22969a() {
        return null;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
    }

    public ActionMenuItem(Context context, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.f3153n = context;
        this.f3140a = i2;
        this.f3141b = i;
        this.f3142c = i3;
        this.f3143d = i4;
        this.f3144e = charSequence;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f3149j;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f3150k;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f3141b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f3151l;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f3146g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f3140a;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f3147h;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f3148i;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f3143d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f3144e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f3145f;
        return charSequence != null ? charSequence : this.f3144e;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f3161v & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f3161v & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f3161v & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f3161v & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f3149j = Character.toLowerCase(c);
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f3149j = Character.toLowerCase(c);
        this.f3150k = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.f3161v = (z ? 1 : 0) | (this.f3161v & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.f3161v = (z ? 2 : 0) | (this.f3161v & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f3161v = (z ? 16 : 0) | (this.f3161v & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f3151l = drawable;
        this.f3152m = 0;
        m23045b();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f3152m = i;
        this.f3151l = ContextCompat.m24404a(this.f3153n, i);
        m23045b();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f3146g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f3147h = c;
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f3147h = c;
        this.f3148i = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f3154o = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f3147h = c;
        this.f3149j = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f3147h = c;
        this.f3148i = KeyEvent.normalizeMetaState(i);
        this.f3149j = Character.toLowerCase(c2);
        this.f3150k = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f3144e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f3144e = this.f3153n.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f3145f = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        int i = 8;
        int i2 = this.f3161v & 8;
        if (z) {
            i = 0;
        }
        this.f3161v = i2 | i;
        return this;
    }

    /* renamed from: a */
    public SupportMenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public SupportMenuItem setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem mo22966a(ActionProvider cVar) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public SupportMenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f3155p = charSequence;
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f3155p;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem
    /* renamed from: b */
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f3156q = charSequence;
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f3156q;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f3157r = colorStateList;
        this.f3159t = true;
        m23045b();
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f3157r;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f3158s = mode;
        this.f3160u = true;
        m23045b();
        return this;
    }

    @Override // android.support.p025v4.p026a.p027a.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f3158s;
    }

    /* renamed from: b */
    private void m23045b() {
        if (this.f3151l == null) {
            return;
        }
        if (this.f3159t || this.f3160u) {
            this.f3151l = DrawableCompat.m24188g(this.f3151l);
            this.f3151l = this.f3151l.mutate();
            if (this.f3159t) {
                DrawableCompat.m24199a(this.f3151l, this.f3157r);
            }
            if (this.f3160u) {
                DrawableCompat.m24196a(this.f3151l, this.f3158s);
            }
        }
    }
}
