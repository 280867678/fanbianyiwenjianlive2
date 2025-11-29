package tencent.p457o;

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
import androidx.recyclerview.widget.RecyclerView;
import tencent.p179f0.ContextCompat;
import tencent.p303j0.SupportMenuItem;
import tencent.p458o0.ActionProvider;

/* renamed from: tencent.o.a */
/* loaded from: classes.dex */
public class ActionMenuItem implements SupportMenuItem {

    /* renamed from: a */
    public CharSequence f15052a;

    /* renamed from: b */
    public CharSequence f15053b;

    /* renamed from: c */
    public Intent f15054c;

    /* renamed from: d */
    public char f15055d;

    /* renamed from: f */
    public char f15057f;

    /* renamed from: h */
    public Drawable f15059h;

    /* renamed from: i */
    public Context f15060i;

    /* renamed from: j */
    public CharSequence f15061j;

    /* renamed from: k */
    public CharSequence f15062k;

    /* renamed from: e */
    public int f15056e = RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT;

    /* renamed from: g */
    public int f15058g = RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT;

    /* renamed from: l */
    public ColorStateList f15063l = null;

    /* renamed from: m */
    public PorterDuff.Mode f15064m = null;

    /* renamed from: n */
    public boolean f15065n = false;

    /* renamed from: o */
    public boolean f15066o = false;

    /* renamed from: p */
    public int f15067p = 16;

    public ActionMenuItem(Context context, int i, int i2, int i3, CharSequence charSequence) {
        this.f15060i = context;
        this.f15052a = charSequence;
    }

    @Override // tencent.p303j0.SupportMenuItem
    /* renamed from: a */
    public SupportMenuItem mo6651a(ActionProvider bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // tencent.p303j0.SupportMenuItem
    /* renamed from: b */
    public ActionProvider mo6650b() {
        return null;
    }

    /* renamed from: c */
    public final void m6683c() {
        Drawable drawable = this.f15059h;
        if (drawable == null) {
            return;
        }
        if (this.f15065n || this.f15066o) {
            this.f15059h = drawable;
            Drawable mutate = drawable.mutate();
            this.f15059h = mutate;
            if (this.f15065n) {
                mutate.setTintList(this.f15063l);
            }
            if (this.f15066o) {
                this.f15059h.setTintMode(this.f15064m);
            }
        }
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f15058g;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f15057f;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f15061j;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f15059h;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f15063l;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f15064m;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f15054c;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return 16908332;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f15056e;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f15055d;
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
        return this.f15052a;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f15053b;
        return charSequence != null ? charSequence : this.f15052a;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f15062k;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f15067p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f15067p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f15067p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f15067p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f15057f = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.f15067p = (z ? 1 : 0) | (this.f15067p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.f15067p = (z ? 2 : 0) | (this.f15067p & (-3));
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    /* renamed from: setContentDescription */
    public MenuItem mo12773setContentDescription(CharSequence charSequence) {
        this.f15061j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.f15067p = (z ? 16 : 0) | (this.f15067p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f15059h = drawable;
        m6683c();
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f15063l = colorStateList;
        this.f15065n = true;
        m6683c();
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f15064m = mode;
        this.f15066o = true;
        m6683c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f15054c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f15055d = c;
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
    public MenuItem setShortcut(char c, char c2) {
        this.f15055d = c;
        this.f15057f = Character.toLowerCase(c2);
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f15052a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f15053b = charSequence;
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    /* renamed from: setTooltipText */
    public MenuItem mo12774setTooltipText(CharSequence charSequence) {
        this.f15062k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        int i = 8;
        int i2 = this.f15067p & 8;
        if (z) {
            i = 0;
        }
        this.f15067p = i2 | i;
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f15057f = Character.toLowerCase(c);
        this.f15058g = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    /* renamed from: setContentDescription  reason: collision with other method in class */
    public SupportMenuItem mo12773setContentDescription(CharSequence charSequence) {
        this.f15061j = charSequence;
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f15055d = c;
        this.f15056e = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.f15052a = this.f15060i.getResources().getString(i);
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    /* renamed from: setTooltipText  reason: collision with other method in class */
    public SupportMenuItem mo12774setTooltipText(CharSequence charSequence) {
        this.f15062k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        Context context = this.f15060i;
        Object obj = ContextCompat.f8603a;
        this.f15059h = context.getDrawable(i);
        m6683c();
        return this;
    }

    @Override // tencent.p303j0.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f15055d = c;
        this.f15056e = KeyEvent.normalizeMetaState(i);
        this.f15057f = Character.toLowerCase(c2);
        this.f15058g = KeyEvent.normalizeMetaState(i2);
        return this;
    }
}
