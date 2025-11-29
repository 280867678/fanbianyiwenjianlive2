package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.content.C0464b;
import androidx.core.graphics.drawable.C0485a;
import p006b.p028g.p030e.p031a.AbstractMenuItemC1042b;
import p006b.p028g.p038l.AbstractC1097b;

/* renamed from: androidx.appcompat.view.menu.a */
/* loaded from: classes.dex */
public class C0114a implements AbstractMenuItemC1042b {

    /* renamed from: a */
    private final int f449a;

    /* renamed from: b */
    private final int f450b;

    /* renamed from: c */
    private final int f451c;

    /* renamed from: d */
    private CharSequence f452d;

    /* renamed from: e */
    private CharSequence f453e;

    /* renamed from: f */
    private Intent f454f;

    /* renamed from: g */
    private char f455g;

    /* renamed from: i */
    private char f457i;

    /* renamed from: k */
    private Drawable f459k;

    /* renamed from: l */
    private Context f460l;

    /* renamed from: m */
    private MenuItem.OnMenuItemClickListener f461m;

    /* renamed from: n */
    private CharSequence f462n;

    /* renamed from: o */
    private CharSequence f463o;

    /* renamed from: h */
    private int f456h = 4096;

    /* renamed from: j */
    private int f458j = 4096;

    /* renamed from: p */
    private ColorStateList f464p = null;

    /* renamed from: q */
    private PorterDuff.Mode f465q = null;

    /* renamed from: r */
    private boolean f466r = false;

    /* renamed from: s */
    private boolean f467s = false;

    /* renamed from: t */
    private int f468t = 16;

    public C0114a(Context context, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.f460l = context;
        this.f449a = i2;
        this.f450b = i;
        this.f451c = i4;
        this.f452d = charSequence;
    }

    /* renamed from: c */
    private void m27259c() {
        Drawable drawable = this.f459k;
        if (drawable != null) {
            if (!this.f466r && !this.f467s) {
                return;
            }
            Drawable m25572r = C0485a.m25572r(drawable);
            this.f459k = m25572r;
            Drawable mutate = m25572r.mutate();
            this.f459k = mutate;
            if (this.f466r) {
                C0485a.m25575o(mutate, this.f464p);
            }
            if (!this.f467s) {
                return;
            }
            C0485a.m25574p(this.f459k, this.f465q);
        }
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b
    /* renamed from: a */
    public AbstractMenuItemC1042b mo22995a(AbstractC1097b abstractC1097b) {
        throw new UnsupportedOperationException();
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b
    /* renamed from: b */
    public AbstractC1097b mo22994b() {
        return null;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    /* renamed from: d */
    public AbstractMenuItemC1042b setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    /* renamed from: e */
    public AbstractMenuItemC1042b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    /* renamed from: f */
    public AbstractMenuItemC1042b setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f458j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f457i;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f462n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f450b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f459k;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f464p;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f465q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f454f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f449a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f456h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f455g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f451c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f452d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f453e;
        return charSequence != null ? charSequence : this.f452d;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f463o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f468t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f468t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f468t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f468t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f457i = Character.toLowerCase(c);
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f457i = Character.toLowerCase(c);
        this.f458j = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.f468t = (z ? 1 : 0) | (this.f468t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.f468t = (z ? 2 : 0) | (this.f468t & (-3));
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    /* renamed from: setContentDescription  reason: collision with other method in class */
    public AbstractMenuItemC1042b mo27599setContentDescription(CharSequence charSequence) {
        this.f462n = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f468t = (z ? 16 : 0) | (this.f468t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f459k = C0464b.m25680d(this.f460l, i);
        m27259c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f459k = drawable;
        m27259c();
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f464p = colorStateList;
        this.f466r = true;
        m27259c();
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f465q = mode;
        this.f467s = true;
        m27259c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f454f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f455g = c;
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f455g = c;
        this.f456h = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f461m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f455g = c;
        this.f457i = Character.toLowerCase(c2);
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f455g = c;
        this.f456h = KeyEvent.normalizeMetaState(i);
        this.f457i = Character.toLowerCase(c2);
        this.f458j = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    public void setShowAsAction(int i) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f452d = this.f460l.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f452d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f453e = charSequence;
        return this;
    }

    @Override // p006b.p028g.p030e.p031a.AbstractMenuItemC1042b, android.view.MenuItem
    /* renamed from: setTooltipText  reason: collision with other method in class */
    public AbstractMenuItemC1042b mo27600setTooltipText(CharSequence charSequence) {
        this.f463o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        int i = 8;
        int i2 = this.f468t & 8;
        if (z) {
            i = 0;
        }
        this.f468t = i2 | i;
        return this;
    }
}
