package a.b.h.i;

import a.h.b.g;
import a.h.e.a.b;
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

/* loaded from: classes.dex */
public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    public CharSequence f198a;

    /* renamed from: b  reason: collision with root package name */
    public CharSequence f199b;

    /* renamed from: c  reason: collision with root package name */
    public Intent f200c;

    /* renamed from: d  reason: collision with root package name */
    public char f201d;

    /* renamed from: f  reason: collision with root package name */
    public char f203f;
    public Drawable h;
    public Context i;
    public CharSequence j;
    public CharSequence k;

    /* renamed from: e  reason: collision with root package name */
    public int f202e = 4096;

    /* renamed from: g  reason: collision with root package name */
    public int f204g = 4096;
    public ColorStateList l = null;
    public PorterDuff.Mode m = null;
    public boolean n = false;
    public boolean o = false;
    public int p = 16;

    public a(Context context, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.i = context;
        this.f198a = charSequence;
    }

    @Override // a.h.e.a.b
    public b a(a.h.j.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // a.h.e.a.b
    public a.h.j.b b() {
        return null;
    }

    public final void c() {
        Drawable drawable = this.h;
        if (drawable == null) {
            return;
        }
        if (this.n || this.o) {
            Drawable f0 = g.f0(drawable);
            this.h = f0;
            Drawable mutate = f0.mutate();
            this.h = mutate;
            if (this.n) {
                g.Z(mutate, this.l);
            }
            if (this.o) {
                g.a0(this.h, this.m);
            }
        }
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f204g;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f203f;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.j;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.h;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.l;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.m;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f200c;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return 16908332;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f202e;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f201d;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f198a;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f199b;
        return charSequence != null ? charSequence : this.f198a;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.k;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public MenuItem setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2) {
        this.f203f = Character.toLowerCase(c2);
        return this;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2, int i) {
        this.f203f = Character.toLowerCase(c2);
        this.f204g = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.p = (z ? 1 : 0) | (this.p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.p = (z ? 2 : 0) | (this.p & (-3));
        return this;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    /* renamed from: setContentDescription */
    public b mo2setContentDescription(CharSequence charSequence) {
        this.j = charSequence;
        return this;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    /* renamed from: setContentDescription  reason: collision with other method in class */
    public MenuItem mo2setContentDescription(CharSequence charSequence) {
        this.j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.p = (z ? 16 : 0) | (this.p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.h = a.h.c.a.b(this.i, i);
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.h = drawable;
        c();
        return this;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.l = colorStateList;
        this.n = true;
        c();
        return this;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.m = mode;
        this.o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f200c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c2) {
        this.f201d = c2;
        return this;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c2, int i) {
        this.f201d = c2;
        this.f202e = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c2, char c3) {
        this.f201d = c2;
        this.f203f = Character.toLowerCase(c3);
        return this;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public MenuItem setShortcut(char c2, char c3, int i, int i2) {
        this.f201d = c2;
        this.f202e = KeyEvent.normalizeMetaState(i);
        this.f203f = Character.toLowerCase(c3);
        this.f204g = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public void setShowAsAction(int i) {
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f198a = this.i.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f198a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f199b = charSequence;
        return this;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    /* renamed from: setTooltipText */
    public b mo3setTooltipText(CharSequence charSequence) {
        this.k = charSequence;
        return this;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    /* renamed from: setTooltipText  reason: collision with other method in class */
    public MenuItem mo3setTooltipText(CharSequence charSequence) {
        this.k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        int i = 8;
        int i2 = this.p & 8;
        if (z) {
            i = 0;
        }
        this.p = i2 | i;
        return this;
    }

    @Override // a.h.e.a.b, android.view.MenuItem
    public MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }
}
