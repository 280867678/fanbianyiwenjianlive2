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
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.c;
import androidx.core.d.b.b;

/* compiled from: ActionMenuItem.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class a implements b {
    private static final int F = 1;
    private static final int G = 2;
    private static final int H = 4;
    private static final int I = 8;
    private static final int J = 16;
    private final int l;
    private final int m;
    private final int n;
    private CharSequence o;
    private CharSequence p;
    private Intent q;
    private char r;
    private char t;
    private Drawable v;
    private Context w;
    private MenuItem.OnMenuItemClickListener x;
    private CharSequence y;
    private CharSequence z;
    private int s = 4096;
    private int u = 4096;
    private ColorStateList A = null;
    private PorterDuff.Mode B = null;
    private boolean C = false;
    private boolean D = false;
    private int E = 16;

    public a(Context context, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.w = context;
        this.l = i2;
        this.m = i;
        this.n = i4;
        this.o = charSequence;
    }

    private void e() {
        if (this.v == null) {
            return;
        }
        if (this.C || this.D) {
            this.v = androidx.core.graphics.drawable.a.i(this.v);
            this.v = this.v.mutate();
            if (this.C) {
                androidx.core.graphics.drawable.a.a(this.v, this.A);
            }
            if (this.D) {
                androidx.core.graphics.drawable.a.a(this.v, this.B);
            }
        }
    }

    public a a(boolean z) {
        this.E = (z ? 4 : 0) | (this.E & (-5));
        return this;
    }

    @Override // androidx.core.d.b.b
    public androidx.core.view.b a() {
        return null;
    }

    @Override // androidx.core.d.b.b
    public boolean b() {
        return false;
    }

    @Override // androidx.core.d.b.b
    public boolean c() {
        return true;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    public boolean d() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.x;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        Intent intent = this.q;
        if (intent == null) {
            return false;
        }
        this.w.startActivity(intent);
        return true;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.u;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.t;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.y;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.m;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.v;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.A;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.B;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.q;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.l;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.s;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.r;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.n;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.p;
        return charSequence != null ? charSequence : this.o;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.z;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.E & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.E & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.E & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.E & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2) {
        this.t = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.E = (z ? 1 : 0) | (this.E & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.E = (z ? 2 : 0) | (this.E & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.E = (z ? 16 : 0) | (this.E & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.v = drawable;
        e();
        return this;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public MenuItem setIconTintList(@Nullable ColorStateList colorStateList) {
        this.A = colorStateList;
        this.C = true;
        e();
        return this;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.B = mode;
        this.D = true;
        e();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.q = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c2) {
        this.r = c2;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.x = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c2, char c3) {
        this.r = c2;
        this.t = Character.toLowerCase(c3);
        return this;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public void setShowAsAction(int i) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.p = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        int i = 8;
        int i2 = this.E & 8;
        if (z) {
            i = 0;
        }
        this.E = i2 | i;
        return this;
    }

    @Override // androidx.core.d.b.b
    public b a(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c2, int i) {
        this.t = Character.toLowerCase(c2);
        this.u = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public b setContentDescription(CharSequence charSequence) {
        this.y = charSequence;
        return this;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c2, int i) {
        this.r = c2;
        this.s = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public b setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.o = this.w.getResources().getString(i);
        return this;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public b setTooltipText(CharSequence charSequence) {
        this.z = charSequence;
        return this;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.v = c.c(this.w, i);
        e();
        return this;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public MenuItem setShortcut(char c2, char c3, int i, int i2) {
        this.r = c2;
        this.s = KeyEvent.normalizeMetaState(i);
        this.t = Character.toLowerCase(c3);
        this.u = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // androidx.core.d.b.b, android.view.MenuItem
    public b setActionView(int i) {
        throw new UnsupportedOperationException();
    }
}
