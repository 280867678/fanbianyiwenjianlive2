package androidx.core.p023d.p024a;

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
    public static final int f3366c = 0;

    /* renamed from: d */
    public static final int f3367d = 1;

    /* renamed from: e */
    public static final int f3368e = 2;

    /* renamed from: f */
    public static final int f3369f = 4;

    /* renamed from: g */
    public static final int f3370g = 8;

    /* renamed from: a */
    SupportMenuItem mo35783a(ActionProvider bVar);

    /* renamed from: a */
    SupportMenuItem mo35782a(CharSequence charSequence);

    /* renamed from: b */
    SupportMenuItem mo35780b(CharSequence charSequence);

    /* renamed from: b */
    boolean mo35781b();

    /* renamed from: c */
    boolean mo35779c();

    @Override // android.view.MenuItem
    boolean collapseActionView();

    /* renamed from: d */
    ActionProvider mo35778d();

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
