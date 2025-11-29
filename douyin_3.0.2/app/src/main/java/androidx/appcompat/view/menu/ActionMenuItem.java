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
import androidx.core.p023d.p024a.SupportMenuItem;
import androidx.core.view.ActionProvider;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.a */
/* loaded from: classes.dex */
public class ActionMenuItem implements SupportMenuItem {

    /* renamed from: A */
    private static final int f714A = 0;

    /* renamed from: C */
    private static final int f715C = 1;

    /* renamed from: D */
    private static final int f716D = 2;

    /* renamed from: E */
    private static final int f717E = 4;

    /* renamed from: F */
    private static final int f718F = 8;

    /* renamed from: G */
    private static final int f719G = 16;

    /* renamed from: a */
    private final int f721a;

    /* renamed from: b */
    private final int f722b;

    /* renamed from: h */
    private final int f723h;

    /* renamed from: i */
    private final int f724i;

    /* renamed from: j */
    private CharSequence f725j;

    /* renamed from: k */
    private CharSequence f726k;

    /* renamed from: l */
    private Intent f727l;

    /* renamed from: m */
    private char f728m;

    /* renamed from: o */
    private char f730o;

    /* renamed from: q */
    private Drawable f732q;

    /* renamed from: s */
    private Context f734s;

    /* renamed from: t */
    private MenuItem.OnMenuItemClickListener f735t;

    /* renamed from: u */
    private CharSequence f736u;

    /* renamed from: v */
    private CharSequence f737v;

    /* renamed from: n */
    private int f729n = 4096;

    /* renamed from: p */
    private int f731p = 4096;

    /* renamed from: r */
    private int f733r = 0;

    /* renamed from: w */
    private ColorStateList f738w = null;

    /* renamed from: x */
    private PorterDuff.Mode f739x = null;

    /* renamed from: y */
    private boolean f740y = false;

    /* renamed from: z */
    private boolean f741z = false;

    /* renamed from: B */
    private int f720B = 16;

    @Override // androidx.core.p023d.p024a.SupportMenuItem
    /* renamed from: b */
    public boolean mo35781b() {
        return true;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem
    /* renamed from: c */
    public boolean mo35779c() {
        return false;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem
    /* renamed from: d */
    public ActionProvider mo35778d() {
        return null;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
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

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
    }

    public ActionMenuItem(Context context, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.f734s = context;
        this.f721a = i2;
        this.f722b = i;
        this.f723h = i3;
        this.f724i = i4;
        this.f725j = charSequence;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f730o;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f731p;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f722b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f732q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f727l;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f721a;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f728m;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f729n;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f724i;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f725j;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f726k;
        return charSequence != null ? charSequence : this.f725j;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f720B & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f720B & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f720B & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f720B & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f730o = Character.toLowerCase(c);
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f730o = Character.toLowerCase(c);
        this.f731p = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.f720B = (z ? 1 : 0) | (this.f720B & (-2));
        return this;
    }

    /* renamed from: a */
    public ActionMenuItem m38336a(boolean z) {
        this.f720B = (z ? 4 : 0) | (this.f720B & (-5));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.f720B = (z ? 2 : 0) | (this.f720B & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f720B = (z ? 16 : 0) | (this.f720B & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f732q = drawable;
        this.f733r = 0;
        m38334e();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f733r = i;
        this.f732q = ContextCompat.m35941a(this.f734s, i);
        m38334e();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f727l = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f728m = c;
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f728m = c;
        this.f729n = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f735t = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f728m = c;
        this.f730o = Character.toLowerCase(c2);
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f728m = c;
        this.f729n = KeyEvent.normalizeMetaState(i);
        this.f730o = Character.toLowerCase(c2);
        this.f731p = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f725j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f725j = this.f734s.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f726k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        int i = 8;
        int i2 = this.f720B & 8;
        if (z) {
            i = 0;
        }
        this.f720B = i2 | i;
        return this;
    }

    /* renamed from: a */
    public boolean m38339a() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f735t;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        Intent intent = this.f727l;
        if (intent == null) {
            return false;
        }
        this.f734s.startActivity(intent);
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

    @Override // androidx.core.p023d.p024a.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem mo35783a(ActionProvider bVar) {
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

    @Override // androidx.core.p023d.p024a.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f736u = charSequence;
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f736u;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem
    /* renamed from: b */
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f737v = charSequence;
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f737v;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f738w = colorStateList;
        this.f740y = true;
        m38334e();
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f738w;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f739x = mode;
        this.f741z = true;
        m38334e();
        return this;
    }

    @Override // androidx.core.p023d.p024a.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f739x;
    }

    /* renamed from: e */
    private void m38334e() {
        if (this.f732q == null) {
            return;
        }
        if (this.f740y || this.f741z) {
            this.f732q = DrawableCompat.m35677g(this.f732q);
            this.f732q = this.f732q.mutate();
            if (this.f740y) {
                DrawableCompat.m35688a(this.f732q, this.f738w);
            }
            if (this.f741z) {
                DrawableCompat.m35685a(this.f732q, this.f739x);
            }
        }
    }
}
