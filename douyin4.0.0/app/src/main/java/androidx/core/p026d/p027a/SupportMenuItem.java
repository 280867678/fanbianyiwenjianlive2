package androidx.core.p026d.p027a;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.view.ActionProvider;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.d.a.b */
/* loaded from: classes.dex */
public interface SupportMenuItem extends MenuItem {

    /* renamed from: c */
    public static final int f4727c = 0;

    /* renamed from: d */
    public static final int f4728d = 1;

    /* renamed from: e */
    public static final int f4729e = 2;

    /* renamed from: f */
    public static final int f4730f = 4;

    /* renamed from: g */
    public static final int f4731g = 8;

    /* renamed from: a */
    SupportMenuItem mo39573a(ActionProvider bVar);

    /* renamed from: a */
    SupportMenuItem mo39572a(CharSequence charSequence);

    /* renamed from: b */
    SupportMenuItem mo39570b(CharSequence charSequence);

    /* renamed from: b */
    boolean mo39571b();

    /* renamed from: c */
    boolean mo39569c();

    @Override // android.view.MenuItem
    boolean collapseActionView();

    /* renamed from: d */
    ActionProvider mo39568d();

    @Override // android.view.MenuItem
    boolean expandActionView();

    @Override // android.view.MenuItem
    View getActionView();

    @Override // android.view.MenuItem
    int getAlphabeticModifiers();

    @Override // android.view.MenuItem
    CharSequence getContentDescription();

    @Override // android.view.MenuItem
    ColorStateList getIconTintList();

    @Override // android.view.MenuItem
    PorterDuff.Mode getIconTintMode();

    @Override // android.view.MenuItem
    int getNumericModifiers();

    @Override // android.view.MenuItem
    CharSequence getTooltipText();

    @Override // android.view.MenuItem
    boolean isActionViewExpanded();

    @Override // android.view.MenuItem
    MenuItem setActionView(int i);

    @Override // android.view.MenuItem
    MenuItem setActionView(View view);

    @Override // android.view.MenuItem
    MenuItem setAlphabeticShortcut(char c, int i);

    @Override // android.view.MenuItem
    MenuItem setIconTintList(ColorStateList colorStateList);

    @Override // android.view.MenuItem
    MenuItem setIconTintMode(PorterDuff.Mode mode);

    @Override // android.view.MenuItem
    MenuItem setNumericShortcut(char c, int i);

    @Override // android.view.MenuItem
    MenuItem setShortcut(char c, char c2, int i, int i2);

    @Override // android.view.MenuItem
    void setShowAsAction(int i);

    @Override // android.view.MenuItem
    MenuItem setShowAsActionFlags(int i);
}
