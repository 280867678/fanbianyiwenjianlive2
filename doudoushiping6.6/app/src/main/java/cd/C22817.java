package cd;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.internal.view.SupportMenuItem;
import android.support.p019v4.view.ActionProvider;
import android.util.Log;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̖̙̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22817 implements SupportMenuItem {
    private static final int ENABLED = 16;
    private static final String TAG = "MenuItemImpl";

    /* renamed from: ̗̖̖̖̖̗̗  reason: not valid java name and contains not printable characters */
    static final int f69119 = 0;

    /* renamed from: ̗̖̖̗̙̗̗  reason: not valid java name and contains not printable characters */
    private static final int f69120 = 32;

    /* renamed from: ̗̖̖̙̗̙̙  reason: not valid java name and contains not printable characters */
    private static final int f69121 = 2;

    /* renamed from: ̗̖̙̖̗̖̙  reason: not valid java name and contains not printable characters */
    private static final int f69122 = 1;

    /* renamed from: ̗̖̙̗̙̙̗  reason: not valid java name and contains not printable characters */
    private static String f69123 = null;

    /* renamed from: ̗̙̖̗̗̙̗  reason: not valid java name and contains not printable characters */
    private static String f69124 = null;

    /* renamed from: ̗̙̖̗̗̙̙  reason: not valid java name and contains not printable characters */
    private static String f69125 = null;

    /* renamed from: ̗̙̙̗̖̖̗  reason: not valid java name and contains not printable characters */
    private static final int f69126 = 4;

    /* renamed from: ̗̙̙̗̗̖̖  reason: not valid java name and contains not printable characters */
    private static String f69127 = null;

    /* renamed from: ̗̙̙̗̗̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69128 = 3;

    /* renamed from: ̗̙̙̗̙̙̙  reason: not valid java name and contains not printable characters */
    private static final int f69129 = 8;
    private final int mId;
    private Intent mIntent;
    private CharSequence mTitle;

    /* renamed from: ̗̖̖̗̖̗̖  reason: not valid java name and contains not printable characters */
    private View f69131;

    /* renamed from: ̗̖̖̗̗̖̙  reason: not valid java name and contains not printable characters */
    private MenuItem.OnActionExpandListener f69133;

    /* renamed from: ̗̖̖̗̙̗̖  reason: not valid java name and contains not printable characters */
    private ActionProvider f69134;

    /* renamed from: ̗̖̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    private CharSequence f69135;

    /* renamed from: ̗̖̖̙̗̗̖  reason: not valid java name and contains not printable characters */
    private int f69136;

    /* renamed from: ̗̖̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    private SubMenuC22769 f69137;

    /* renamed from: ̗̖̖̙̙̗̖  reason: not valid java name and contains not printable characters */
    private CharSequence f69138;

    /* renamed from: ̗̖̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    C22807 f69139;

    /* renamed from: ̗̖̙̙̖̖̖  reason: not valid java name and contains not printable characters */
    private Drawable f69141;

    /* renamed from: ̗̖̙̙̖̖̗  reason: not valid java name and contains not printable characters */
    private final int f69142;

    /* renamed from: ̗̙̖̗̗̖̙  reason: not valid java name and contains not printable characters */
    private Runnable f69147;

    /* renamed from: ̗̙̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    private char f69148;

    /* renamed from: ̗̙̖̙̗̗̖  reason: not valid java name and contains not printable characters */
    private MenuItem.OnMenuItemClickListener f69149;

    /* renamed from: ̗̙̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    private char f69150;

    /* renamed from: ̗̙̙̗̖̖̙  reason: not valid java name and contains not printable characters */
    private final int f69151;

    /* renamed from: ̗̙̙̗̗̙̖  reason: not valid java name and contains not printable characters */
    private ContextMenu.ContextMenuInfo f69152;

    /* renamed from: ̗̙̙̙̖̗̙  reason: not valid java name and contains not printable characters */
    private CharSequence f69155;

    /* renamed from: ̗̙̙̙̗̖̗  reason: not valid java name and contains not printable characters */
    private final int f69156;

    /* renamed from: ̗̖̙̙̙̗̙  reason: not valid java name and contains not printable characters */
    private int f69144 = 4096;

    /* renamed from: ̗̙̖̖̗̗̙  reason: not valid java name and contains not printable characters */
    private int f69146 = 4096;

    /* renamed from: ̗̙̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    private int f69154 = 0;

    /* renamed from: ̗̙̖̖̖̗̙  reason: not valid java name and contains not printable characters */
    private ColorStateList f69145 = null;

    /* renamed from: ̗̙̙̙̖̗̖  reason: not valid java name and contains not printable characters */
    private PorterDuff.Mode f69153 = null;

    /* renamed from: ̗̖̖̖̗̙̗  reason: not valid java name and contains not printable characters */
    private boolean f69130 = false;

    /* renamed from: ̗̖̙̙̙̗̗  reason: not valid java name and contains not printable characters */
    private boolean f69143 = false;

    /* renamed from: ̗̖̖̗̖̗̗  reason: not valid java name and contains not printable characters */
    private boolean f69132 = false;
    private int mFlags = 16;

    /* renamed from: ̗̖̙̗̙̗̗  reason: not valid java name and contains not printable characters */
    private boolean f69140 = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22817(C22807 r3, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f69136 = 0;
        this.f69139 = r3;
        this.mId = i2;
        this.f69156 = i;
        this.f69142 = i3;
        this.f69151 = i4;
        this.mTitle = charSequence;
        this.f69136 = i5;
    }

    /* renamed from: ̖̗̖̙̖  reason: not valid java name and contains not printable characters */
    public boolean m73251() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f69149;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        C22807 r0 = this.f69139;
        if (r0.mo69052(r0, this)) {
            return true;
        }
        Runnable runnable = this.f69147;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.mIntent != null) {
            try {
                this.f69139.getContext().startActivity(this.mIntent);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e(CryptoBox.decrypt("D9535B70B9443D69FA65F9F8B53F5FD6"), "Can't find activity to handle intent; ignoring", e);
            }
        }
        ActionProvider actionProvider = this.f69134;
        return actionProvider != null && actionProvider.onPerformDefaultAction();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.mFlags & 16) != 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        if (z) {
            this.mFlags |= 16;
        } else {
            this.mFlags &= -17;
        }
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f69156;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.mId;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f69142;
    }

    public int getOrdering() {
        return this.f69151;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.mIntent;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.mIntent = intent;
        return this;
    }

    Runnable getCallback() {
        return this.f69147;
    }

    /* renamed from: ̗̗ */
    public MenuItem m68983(Runnable runnable) {
        this.f69147 = runnable;
        return this;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f69150;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.f69150 == c) {
            return this;
        }
        this.f69150 = Character.toLowerCase(c);
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f69150 == c && this.f69146 == i) {
            return this;
        }
        this.f69150 = Character.toLowerCase(c);
        this.f69146 = KeyEvent.normalizeMetaState(i);
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f69146;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f69148;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f69144;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.f69148 == c) {
            return this;
        }
        this.f69148 = c;
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.f69148 == c && this.f69144 == i) {
            return this;
        }
        this.f69148 = c;
        this.f69144 = KeyEvent.normalizeMetaState(i);
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.f69148 = c;
        this.f69150 = Character.toLowerCase(c2);
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f69148 = c;
        this.f69144 = KeyEvent.normalizeMetaState(i);
        this.f69150 = Character.toLowerCase(c2);
        this.f69146 = KeyEvent.normalizeMetaState(i2);
        this.f69139.m73208(false);
        return this;
    }

    /* renamed from: ̙̗̗̗̖  reason: not valid java name and contains not printable characters */
    public char m73268() {
        return this.f69139.mo73170() ? this.f69150 : this.f69148;
    }

    /* renamed from: ̗̖̖̖̙̙  reason: not valid java name and contains not printable characters */
    public String m73254() {
        char c = m73268();
        if (c == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(f69125);
        if (c == '\b') {
            sb.append(f69123);
        } else if (c == '\n') {
            sb.append(f69127);
        } else if (c != ' ') {
            sb.append(c);
        } else {
            sb.append(f69124);
        }
        return sb.toString();
    }

    /* renamed from: ̗̖̖̖̙̗  reason: not valid java name and contains not printable characters */
    public boolean m73253() {
        return this.f69139.mo73174() && m73268() != 0;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f69137;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f69137 != null;
    }

    /* renamed from: ̗̙ */
    public void m68982(SubMenuC22769 r2) {
        this.f69137 = r2;
        r2.setHeaderTitle(getTitle());
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.mTitle;
    }

    /* renamed from: ̗ */
    public CharSequence m68984(AbstractC22754 r1) {
        if (r1 == null || !r1.m73165()) {
            return getTitle();
        }
        return getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        this.f69139.m73208(false);
        SubMenuC22769 r0 = this.f69137;
        if (r0 != null) {
            r0.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        return setTitle(this.f69139.getContext().getString(i));
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f69155;
        if (charSequence == null) {
            charSequence = this.mTitle;
        }
        return (Build.VERSION.SDK_INT >= 18 || charSequence == null || (charSequence instanceof String)) ? charSequence : charSequence.toString();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f69155 = charSequence;
        if (charSequence == null) {
            CharSequence charSequence2 = this.mTitle;
        }
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f69141;
        if (drawable != null) {
            return m68985(drawable);
        }
        if (this.f69154 == 0) {
            return null;
        }
        Drawable drawable2 = C22835.getDrawable(this.f69139.getContext(), this.f69154);
        this.f69154 = 0;
        this.f69141 = drawable2;
        return m68985(drawable2);
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f69154 = 0;
        this.f69141 = drawable;
        this.f69132 = true;
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.f69141 = null;
        this.f69154 = i;
        this.f69132 = true;
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(@AbstractC22926 ColorStateList colorStateList) {
        this.f69145 = colorStateList;
        this.f69130 = true;
        this.f69132 = true;
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f69145;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f69153 = mode;
        this.f69143 = true;
        this.f69132 = true;
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f69153;
    }

    /* renamed from: ̖̖ */
    private Drawable m68985(Drawable drawable) {
        if (drawable != null && this.f69132 && (this.f69130 || this.f69143)) {
            drawable = DrawableCompat.wrap(drawable).mutate();
            if (this.f69130) {
                DrawableCompat.setTintList(drawable, this.f69145);
            }
            if (this.f69143) {
                DrawableCompat.setTintMode(drawable, this.f69153);
            }
            this.f69132 = false;
        }
        return drawable;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.mFlags & 1) == 1;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.mFlags;
        this.mFlags = (z ? 1 : 0) | (i & (-2));
        if (i != this.mFlags) {
            this.f69139.m73208(false);
        }
        return this;
    }

    /* renamed from: ̗̖̖̗  reason: not valid java name and contains not printable characters */
    public void m73255(boolean z) {
        this.mFlags = (z ? 4 : 0) | (this.mFlags & (-5));
    }

    /* renamed from: ̗̙̙̙̖̗  reason: not valid java name and contains not printable characters */
    public boolean m73265() {
        return (this.mFlags & 4) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.mFlags & 2) == 2;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        if ((this.mFlags & 4) != 0) {
            this.f69139.m69049((MenuItem) this);
        } else {
            m73252(z);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̖̖̖  reason: not valid java name and contains not printable characters */
    public void m73252(boolean z) {
        int i = this.mFlags;
        this.mFlags = (z ? 2 : 0) | (i & (-3));
        if (i != this.mFlags) {
            this.f69139.m73208(false);
        }
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        ActionProvider actionProvider = this.f69134;
        return (actionProvider == null || !actionProvider.overridesItemVisibility()) ? (this.mFlags & 8) == 0 : (this.mFlags & 8) == 0 && this.f69134.isVisible();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖̗̖  reason: not valid java name and contains not printable characters */
    public boolean m73250(boolean z) {
        int i = this.mFlags;
        this.mFlags = (z ? 0 : 8) | (i & (-9));
        return i != this.mFlags;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        if (m73250(z)) {
            this.f69139.m69072(this);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f69149 = onMenuItemClickListener;
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.mTitle;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖ */
    public void m68986(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f69152 = contextMenuInfo;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f69152;
    }

    /* renamed from: ̗̖̙̖̖̙  reason: not valid java name and contains not printable characters */
    public void m73259() {
        this.f69139.m69048(this);
    }

    /* renamed from: ̗̙̙̙̙̗  reason: not valid java name and contains not printable characters */
    public boolean m73266() {
        return this.f69139.m73221();
    }

    /* renamed from: ̗̖̙̙̖̙  reason: not valid java name and contains not printable characters */
    public boolean m73261() {
        return (this.mFlags & 32) == 32;
    }

    /* renamed from: ̗̖̖̙̙̙  reason: not valid java name and contains not printable characters */
    public boolean m73258() {
        return (this.f69136 & 1) == 1;
    }

    /* renamed from: ̗̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    public boolean m73257() {
        return (this.f69136 & 2) == 2;
    }

    /* renamed from: ̗̖̙̗  reason: not valid java name and contains not printable characters */
    public void m73260(boolean z) {
        if (z) {
            this.mFlags |= 32;
        } else {
            this.mFlags &= -33;
        }
    }

    /* renamed from: ̗̖̖̙̖̗  reason: not valid java name and contains not printable characters */
    public boolean m73256() {
        return (this.f69136 & 4) == 4;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i) {
        switch (i & 3) {
            case 0:
            case 1:
            case 2:
                this.f69136 = i;
                this.f69139.m69048(this);
                return;
            default:
                throw new IllegalArgumentException(CryptoBox.decrypt("E9B621249B95BF06E2F121AEF90D4B3244E1A63984CAAD4CE7F6D05B664B266E0FE7072EA0D4162D30BF8DE76A295B11E729F9AEAB8976A67D0AFA3D6459998EFE9CD19580A02805E93D596E81D81EE829B14FBCAB9FD1DF9DD4D64F50A4E773"));
        }
    }

    /* renamed from: ̗̗̙  reason: not valid java name and contains not printable characters */
    public SupportMenuItem setActionView(View view) {
        int i;
        this.f69131 = view;
        this.f69134 = null;
        if (view != null && view.getId() == -1 && (i = this.mId) > 0) {
            view.setId(i);
        }
        this.f69139.m69048(this);
        return this;
    }

    /* renamed from: ̖̖̗̙  reason: not valid java name and contains not printable characters */
    public SupportMenuItem setActionView(int i) {
        Context context = this.f69139.getContext();
        setActionView(LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false));
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        View view = this.f69131;
        if (view != null) {
            return view;
        }
        ActionProvider actionProvider = this.f69134;
        if (actionProvider == null) {
            return null;
        }
        this.f69131 = actionProvider.onCreateActionView(this);
        return this.f69131;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException(CryptoBox.decrypt("25BDF43EBED24ADF93D3D51373B26B26D8719A1FD8187F8BC76F844B4D6EF2BD43BC5ECFB21CA9C75BB0FC22817D0DF07A29EC642FCC58B4433D18897019383D"));
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException(CryptoBox.decrypt("25BDF43EBED24ADF93D3D51373B26B26D8719A1FD8187F8BC76F844B4D6EF2BD43BC5ECFB21CA9C7A7C4112018FD2A86719CDE0830AE5C29A2B3729F077B7929"));
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem
    public ActionProvider getSupportActionProvider() {
        return this.f69134;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem
    public SupportMenuItem setSupportActionProvider(ActionProvider actionProvider) {
        ActionProvider actionProvider2 = this.f69134;
        if (actionProvider2 != null) {
            actionProvider2.reset();
        }
        this.f69131 = null;
        this.f69134 = actionProvider;
        this.f69139.m73208(true);
        ActionProvider actionProvider3 = this.f69134;
        if (actionProvider3 != null) {
            actionProvider3.setVisibilityListener(new C22816(this));
        }
        return this;
    }

    /* renamed from: ̙̖̗̖  reason: not valid java name and contains not printable characters */
    public SupportMenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        if (!m73263()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f69133;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f69139.mo69051(this);
        }
        return false;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f69136 & 8) == 0) {
            return false;
        }
        if (this.f69131 == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f69133;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f69139.mo69056(this);
        }
        return false;
    }

    /* renamed from: ̗̙̖̙̖̖  reason: not valid java name and contains not printable characters */
    public boolean m73263() {
        ActionProvider actionProvider;
        if ((this.f69136 & 8) == 0) {
            return false;
        }
        if (this.f69131 == null && (actionProvider = this.f69134) != null) {
            this.f69131 = actionProvider.onCreateActionView(this);
        }
        return this.f69131 != null;
    }

    /* renamed from: ̗̙̙̙  reason: not valid java name and contains not printable characters */
    public void m73264(boolean z) {
        this.f69140 = z;
        this.f69139.m73208(false);
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f69140;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f69133 = onActionExpandListener;
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f69138 = charSequence;
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f69138;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f69135 = charSequence;
        this.f69139.m73208(false);
        return this;
    }

    @Override // android.support.p019v4.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f69135;
    }
}
