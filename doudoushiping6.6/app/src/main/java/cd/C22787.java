package cd;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.annotation.RestrictTo;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.internal.view.SupportMenuItem;
import android.support.p019v4.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̖̖̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22787 implements SupportMenuItem {
    private static final int ENABLED = 16;

    /* renamed from: ̗̖̖̖̖̗̗  reason: not valid java name and contains not printable characters */
    private static final int f68922 = 0;

    /* renamed from: ̗̖̖̙̗̙̙  reason: not valid java name and contains not printable characters */
    private static final int f68923 = 2;

    /* renamed from: ̗̖̙̖̗̖̙  reason: not valid java name and contains not printable characters */
    private static final int f68924 = 1;

    /* renamed from: ̗̙̙̗̖̖̗  reason: not valid java name and contains not printable characters */
    private static final int f68925 = 4;

    /* renamed from: ̗̙̙̗̙̙̙  reason: not valid java name and contains not printable characters */
    private static final int f68926 = 8;
    private Context mContext;
    private final int mId;
    private Intent mIntent;
    private CharSequence mTitle;

    /* renamed from: ̗̖̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    private CharSequence f68928;

    /* renamed from: ̗̖̖̙̙̗̖  reason: not valid java name and contains not printable characters */
    private CharSequence f68929;

    /* renamed from: ̗̖̙̙̖̖̖  reason: not valid java name and contains not printable characters */
    private Drawable f68930;

    /* renamed from: ̗̖̙̙̖̖̗  reason: not valid java name and contains not printable characters */
    private final int f68931;

    /* renamed from: ̗̙̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    private char f68936;

    /* renamed from: ̗̙̖̙̗̗̖  reason: not valid java name and contains not printable characters */
    private MenuItem.OnMenuItemClickListener f68937;

    /* renamed from: ̗̙̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    private char f68938;

    /* renamed from: ̗̙̙̗̖̖̙  reason: not valid java name and contains not printable characters */
    private final int f68939;

    /* renamed from: ̗̙̙̙̖̗̙  reason: not valid java name and contains not printable characters */
    private CharSequence f68942;

    /* renamed from: ̗̙̙̙̗̖̗  reason: not valid java name and contains not printable characters */
    private final int f68943;

    /* renamed from: ̗̖̙̙̙̗̙  reason: not valid java name and contains not printable characters */
    private int f68933 = 4096;

    /* renamed from: ̗̙̖̖̗̗̙  reason: not valid java name and contains not printable characters */
    private int f68935 = 4096;

    /* renamed from: ̗̙̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    private int f68941 = 0;

    /* renamed from: ̗̙̖̖̖̗̙  reason: not valid java name and contains not printable characters */
    private ColorStateList f68934 = null;

    /* renamed from: ̗̙̙̙̖̗̖  reason: not valid java name and contains not printable characters */
    private PorterDuff.Mode f68940 = null;

    /* renamed from: ̗̖̖̖̗̙̗  reason: not valid java name and contains not printable characters */
    private boolean f68927 = false;

    /* renamed from: ̗̖̙̙̙̗̗  reason: not valid java name and contains not printable characters */
    private boolean f68932 = false;
    private int mFlags = 16;

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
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

    @Override // android.support.p019v4.internal.view.SupportMenuItem
    public ActionProvider getSupportActionProvider() {
        return null;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
    }

    public C22787(Context context, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.mContext = context;
        this.mId = i2;
        this.f68943 = i;
        this.f68931 = i3;
        this.f68939 = i4;
        this.mTitle = charSequence;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f68938;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f68935;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f68943;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f68930;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.mIntent;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.mId;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f68936;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f68933;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f68939;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.mTitle;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f68942;
        return charSequence != null ? charSequence : this.mTitle;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.mFlags & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.mFlags & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.mFlags & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.mFlags & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f68938 = Character.toLowerCase(c);
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.f68938 = Character.toLowerCase(c);
        this.f68935 = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.mFlags = (z ? 1 : 0) | (this.mFlags & (-2));
        return this;
    }

    /* renamed from: ̙̗̙  reason: not valid java name and contains not printable characters */
    public C22787 m73188(boolean z) {
        this.mFlags = (z ? 4 : 0) | (this.mFlags & (-5));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.mFlags = (z ? 2 : 0) | (this.mFlags & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.mFlags = (z ? 16 : 0) | (this.mFlags & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f68930 = drawable;
        this.f68941 = 0;
        m73183();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f68941 = i;
        this.f68930 = ContextCompat.getDrawable(this.mContext, i);
        m73183();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.mIntent = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f68936 = c;
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.f68936 = c;
        this.f68933 = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f68937 = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f68936 = c;
        this.f68938 = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f68936 = c;
        this.f68933 = KeyEvent.normalizeMetaState(i);
        this.f68938 = Character.toLowerCase(c2);
        this.f68935 = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.mTitle = this.mContext.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f68942 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        int i = 8;
        int i2 = this.mFlags & 8;
        if (z) {
            i = 0;
        }
        this.mFlags = i2 | i;
        return this;
    }

    /* renamed from: ̖̗̖̙̖  reason: not valid java name and contains not printable characters */
    public boolean m73185() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f68937;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        Intent intent = this.mIntent;
        if (intent == null) {
            return false;
        }
        this.mContext.startActivity(intent);
        return true;
    }

    /* renamed from: ̗̗̙  reason: not valid java name and contains not printable characters */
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

    /* renamed from: ̖̖̗̙  reason: not valid java name and contains not printable characters */
    public SupportMenuItem setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem
    public SupportMenuItem setSupportActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: ̙̖̗̖  reason: not valid java name and contains not printable characters */
    public SupportMenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f68929 = charSequence;
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f68929;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f68928 = charSequence;
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f68928;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(@AbstractC22926 ColorStateList colorStateList) {
        this.f68934 = colorStateList;
        this.f68927 = true;
        m73183();
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f68934;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f68940 = mode;
        this.f68932 = true;
        m73183();
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f68940;
    }

    /* renamed from: ̖̗̗̙̙  reason: not valid java name and contains not printable characters */
    private void m73183() {
        if (this.f68930 == null) {
            return;
        }
        if (this.f68927 || this.f68932) {
            this.f68930 = DrawableCompat.wrap(this.f68930);
            this.f68930 = this.f68930.mutate();
            if (this.f68927) {
                DrawableCompat.setTintList(this.f68930, this.f68934);
            }
            if (this.f68932) {
                DrawableCompat.setTintMode(this.f68930, this.f68940);
            }
        }
    }
}
