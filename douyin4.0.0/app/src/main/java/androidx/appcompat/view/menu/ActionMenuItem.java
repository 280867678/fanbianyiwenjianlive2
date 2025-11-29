package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.p026d.p027a.SupportMenuItem;
import androidx.core.view.ActionProvider;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.a */
/* loaded from: classes.dex */
public class ActionMenuItem implements SupportMenuItem {

    /* renamed from: A */
    private static final int f711A = 2;

    /* renamed from: B */
    private static final int f712B = 4;

    /* renamed from: C */
    private static final int f713C = 8;

    /* renamed from: D */
    private static final int f714D = 16;

    /* renamed from: z */
    private static final int f715z = 1;

    /* renamed from: a */
    private final int f716a;

    /* renamed from: b */
    private final int f717b;

    /* renamed from: h */
    private final int f718h;

    /* renamed from: i */
    private CharSequence f719i;

    /* renamed from: j */
    private CharSequence f720j;

    /* renamed from: k */
    private Intent f721k;

    /* renamed from: l */
    private char f722l;

    /* renamed from: n */
    private char f724n;

    /* renamed from: p */
    private Drawable f726p;

    /* renamed from: q */
    private Context f727q;

    /* renamed from: r */
    private MenuItem.OnMenuItemClickListener f728r;

    /* renamed from: s */
    private CharSequence f729s;

    /* renamed from: t */
    private CharSequence f730t;

    /* renamed from: m */
    private int f723m = 4096;

    /* renamed from: o */
    private int f725o = 4096;

    /* renamed from: u */
    private ColorStateList f731u = null;

    /* renamed from: v */
    private PorterDuff.Mode f732v = null;

    /* renamed from: w */
    private boolean f733w = false;

    /* renamed from: x */
    private boolean f734x = false;

    /* renamed from: y */
    private int f735y = 16;

    @Override // androidx.core.p026d.p027a.SupportMenuItem
    /* renamed from: b */
    public boolean mo39571b() {
        return true;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem
    /* renamed from: c */
    public boolean mo39569c() {
        return false;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem
    /* renamed from: d */
    public ActionProvider mo39568d() {
        return null;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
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

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
    }

    public ActionMenuItem(Context context, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.f727q = context;
        this.f716a = i2;
        this.f717b = i;
        this.f718h = i4;
        this.f719i = charSequence;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f724n;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f725o;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f717b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f726p;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f721k;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f716a;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f722l;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f723m;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f718h;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f719i;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f720j;
        return charSequence != null ? charSequence : this.f719i;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f735y & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f735y & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f735y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f735y & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f724n = Character.toLowerCase(c);
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f724n = Character.toLowerCase(c);
        this.f725o = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.f735y = (z ? 1 : 0) | (this.f735y & (-2));
        return this;
    }

    /* renamed from: a */
    public ActionMenuItem m43260a(boolean z) {
        this.f735y = (z ? 4 : 0) | (this.f735y & (-5));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.f735y = (z ? 2 : 0) | (this.f735y & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f735y = (z ? 16 : 0) | (this.f735y & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f726p = drawable;
        m43258e();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f726p = ContextCompat.m39737a(this.f727q, i);
        m43258e();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f721k = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f722l = c;
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f722l = c;
        this.f723m = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f728r = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f722l = c;
        this.f724n = Character.toLowerCase(c2);
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f722l = c;
        this.f723m = KeyEvent.normalizeMetaState(i);
        this.f724n = Character.toLowerCase(c2);
        this.f725o = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f719i = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f719i = this.f727q.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f720j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        int i = 8;
        int i2 = this.f735y & 8;
        if (z) {
            i = 0;
        }
        this.f735y = i2 | i;
        return this;
    }

    /* renamed from: a */
    public boolean m43263a() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f728r;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        Intent intent = this.f721k;
        if (intent == null) {
            return false;
        }
        this.f727q.startActivity(intent);
        return true;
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

    @Override // androidx.core.p026d.p027a.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem mo39573a(ActionProvider bVar) {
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

    @Override // androidx.core.p026d.p027a.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f729s = charSequence;
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f729s;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem
    /* renamed from: b */
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f730t = charSequence;
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f730t;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f731u = colorStateList;
        this.f733w = true;
        m43258e();
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f731u;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f732v = mode;
        this.f734x = true;
        m43258e();
        return this;
    }

    @Override // androidx.core.p026d.p027a.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f732v;
    }

    /* renamed from: e */
    private void m43258e() {
        if (this.f726p == null) {
            return;
        }
        if (this.f733w || this.f734x) {
            this.f726p = DrawableCompat.m39476g(this.f726p);
            this.f726p = this.f726p.mutate();
            if (this.f733w) {
                DrawableCompat.m39487a(this.f726p, this.f731u);
            }
            if (this.f734x) {
                DrawableCompat.m39484a(this.f726p, this.f732v);
            }
        }
    }
}
