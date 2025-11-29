package cd;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.support.p019v4.internal.view.SupportMenu;
import android.support.p019v4.view.ActionProvider;
import android.support.p019v4.view.MenuItemCompat;
import android.support.p022v7.view.menu.MenuItemWrapperICS;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.reflect.Constructor;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̗̗̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22862 {

    /* renamed from: ̗̖̖̖̗̙̙  reason: not valid java name and contains not printable characters */
    private static final boolean f69360 = false;

    /* renamed from: ̗̖̙̖̙̗̗  reason: not valid java name and contains not printable characters */
    private static final boolean f69361 = true;

    /* renamed from: ̗̙̖̙̗̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69362 = 0;

    /* renamed from: ̗̙̖̙̙̗̖  reason: not valid java name and contains not printable characters */
    private static final int f69363 = 0;

    /* renamed from: ̗̙̙̖̗̖̖  reason: not valid java name and contains not printable characters */
    private static final int f69364 = 0;

    /* renamed from: ̗̙̙̖̗̖̗  reason: not valid java name and contains not printable characters */
    private static final int f69365 = 0;

    /* renamed from: ̗̙̙̗̖̙̙  reason: not valid java name and contains not printable characters */
    private static final boolean f69366 = true;

    /* renamed from: ̗̙̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69367 = 0;

    /* renamed from: ̗̖̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    private boolean f69369;

    /* renamed from: ̗̖̖̖̗̖̗  reason: not valid java name and contains not printable characters */
    private int f69370;

    /* renamed from: ̗̖̖̙̖̗̗  reason: not valid java name and contains not printable characters */
    private char f69371;

    /* renamed from: ̗̖̖̙̙̗̙  reason: not valid java name and contains not printable characters */
    private char f69372;

    /* renamed from: ̗̖̖̙̙̙̖  reason: not valid java name and contains not printable characters */
    private Menu f69373;

    /* renamed from: ̗̖̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    private CharSequence f69374;

    /* renamed from: ̗̖̙̖̖̗̗  reason: not valid java name and contains not printable characters */
    private int f69375;

    /* renamed from: ̗̖̙̖̗̙̙  reason: not valid java name and contains not printable characters */
    private CharSequence f69376;

    /* renamed from: ̗̖̙̖̙̖̖  reason: not valid java name and contains not printable characters */
    private boolean f69377;

    /* renamed from: ̗̖̙̖̙̗̙  reason: not valid java name and contains not printable characters */
    ActionProvider f69378;

    /* renamed from: ̗̖̙̖̙̙̗  reason: not valid java name and contains not printable characters */
    private boolean f69379;

    /* renamed from: ̗̖̙̙̖̗̖  reason: not valid java name and contains not printable characters */
    private String f69380;

    /* renamed from: ̗̖̙̙̙̖̖  reason: not valid java name and contains not printable characters */
    private CharSequence f69381;

    /* renamed from: ̗̙̖̖̖̖̖  reason: not valid java name and contains not printable characters */
    private CharSequence f69382;

    /* renamed from: ̗̙̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    private String f69383;

    /* renamed from: ̗̙̖̖̗̖̗  reason: not valid java name and contains not printable characters */
    private int f69384;

    /* renamed from: ̗̙̖̖̗̖̙  reason: not valid java name and contains not printable characters */
    private int f69385;

    /* renamed from: ̗̙̖̖̗̙̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22857 f69386;

    /* renamed from: ̗̙̖̙̖̙̖  reason: not valid java name and contains not printable characters */
    private int f69387;

    /* renamed from: ̗̙̖̙̗̖̙  reason: not valid java name and contains not printable characters */
    private boolean f69389;

    /* renamed from: ̗̙̖̙̗̙̙  reason: not valid java name and contains not printable characters */
    private int f69390;

    /* renamed from: ̗̙̙̖̗̖̙  reason: not valid java name and contains not printable characters */
    private String f69391;

    /* renamed from: ̗̙̙̖̗̗̖  reason: not valid java name and contains not printable characters */
    private int f69392;

    /* renamed from: ̗̙̙̖̗̗̗  reason: not valid java name and contains not printable characters */
    private int f69393;

    /* renamed from: ̗̙̙̖̗̗̙  reason: not valid java name and contains not printable characters */
    private int f69394;

    /* renamed from: ̗̙̙̖̗̙̖  reason: not valid java name and contains not printable characters */
    private int f69395;

    /* renamed from: ̗̙̙̙̖̙̖  reason: not valid java name and contains not printable characters */
    private boolean f69396;

    /* renamed from: ̗̙̙̙̗̖̙  reason: not valid java name and contains not printable characters */
    private boolean f69397;

    /* renamed from: ̗̙̙̙̗̙̙  reason: not valid java name and contains not printable characters */
    private int f69398;

    /* renamed from: ̗̙̙̙̙̙̖  reason: not valid java name and contains not printable characters */
    private int f69399;

    /* renamed from: ̗̖̖̖̖̙̖  reason: not valid java name and contains not printable characters */
    private ColorStateList f69368 = null;

    /* renamed from: ̗̙̖̙̗̖̗  reason: not valid java name and contains not printable characters */
    private PorterDuff.Mode f69388 = null;

    public C22862(C22857 r1, Menu menu) {
        this.f69386 = r1;
        this.f69373 = menu;
        m73307();
    }

    /* renamed from: ̙̗̖̖̙  reason: not valid java name and contains not printable characters */
    public void m73307() {
        this.f69387 = 0;
        this.f69395 = 0;
        this.f69375 = 0;
        this.f69399 = 0;
        this.f69389 = true;
        this.f69397 = true;
    }

    /* renamed from: ̗̖ */
    public void m68899(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = this.f69386.mContext.obtainStyledAttributes(attributeSet, C22830.MenuGroup);
        this.f69387 = obtainStyledAttributes.getResourceId(C22830.MenuGroup_android_id, 0);
        this.f69395 = obtainStyledAttributes.getInt(C22830.MenuGroup_android_menuCategory, 0);
        this.f69375 = obtainStyledAttributes.getInt(C22830.MenuGroup_android_orderInCategory, 0);
        this.f69399 = obtainStyledAttributes.getInt(C22830.MenuGroup_android_checkableBehavior, 0);
        this.f69389 = obtainStyledAttributes.getBoolean(C22830.MenuGroup_android_visible, true);
        this.f69397 = obtainStyledAttributes.getBoolean(C22830.MenuGroup_android_enabled, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ̙̙ */
    public void m68898(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = this.f69386.mContext.obtainStyledAttributes(attributeSet, C22830.MenuItem);
        this.f69385 = obtainStyledAttributes.getResourceId(C22830.MenuItem_android_id, 0);
        this.f69370 = (obtainStyledAttributes.getInt(C22830.MenuItem_android_menuCategory, this.f69395) & SupportMenu.CATEGORY_MASK) | (obtainStyledAttributes.getInt(C22830.MenuItem_android_orderInCategory, this.f69375) & 65535);
        this.f69374 = obtainStyledAttributes.getText(C22830.MenuItem_android_title);
        this.f69381 = obtainStyledAttributes.getText(C22830.MenuItem_android_titleCondensed);
        this.f69394 = obtainStyledAttributes.getResourceId(C22830.MenuItem_android_icon, 0);
        this.f69371 = m68902(obtainStyledAttributes.getString(C22830.MenuItem_android_alphabeticShortcut));
        this.f69393 = obtainStyledAttributes.getInt(C22830.MenuItem_alphabeticModifiers, 4096);
        this.f69372 = m68902(obtainStyledAttributes.getString(C22830.MenuItem_android_numericShortcut));
        this.f69390 = obtainStyledAttributes.getInt(C22830.MenuItem_numericModifiers, 4096);
        if (obtainStyledAttributes.hasValue(C22830.MenuItem_android_checkable)) {
            this.f69392 = obtainStyledAttributes.getBoolean(C22830.MenuItem_android_checkable, false) ? 1 : 0;
        } else {
            this.f69392 = this.f69399;
        }
        this.f69377 = obtainStyledAttributes.getBoolean(C22830.MenuItem_android_checked, false);
        this.f69396 = obtainStyledAttributes.getBoolean(C22830.MenuItem_android_visible, this.f69389);
        this.f69369 = obtainStyledAttributes.getBoolean(C22830.MenuItem_android_enabled, this.f69397);
        this.f69398 = obtainStyledAttributes.getInt(C22830.MenuItem_showAsAction, -1);
        this.f69380 = obtainStyledAttributes.getString(C22830.MenuItem_android_onClick);
        this.f69384 = obtainStyledAttributes.getResourceId(C22830.MenuItem_actionLayout, 0);
        this.f69391 = obtainStyledAttributes.getString(C22830.MenuItem_actionViewClass);
        this.f69383 = obtainStyledAttributes.getString(C22830.MenuItem_actionProviderClass);
        boolean z = this.f69383 != null;
        if (z && this.f69384 == 0 && this.f69391 == null) {
            this.f69378 = (ActionProvider) m68900(this.f69383, C22857.f69339, this.f69386.f69341);
        } else {
            if (z) {
                Log.w(CryptoBox.decrypt("F5F233DA24495143815CD434A467D0B50529308F666A3591"), "Ignoring attribute 'actionProviderClass'. Action view already specified.");
            }
            this.f69378 = null;
        }
        this.f69382 = obtainStyledAttributes.getText(C22830.MenuItem_contentDescription);
        this.f69376 = obtainStyledAttributes.getText(C22830.MenuItem_tooltipText);
        if (obtainStyledAttributes.hasValue(C22830.MenuItem_iconTintMode)) {
            this.f69388 = C22702.m69174(obtainStyledAttributes.getInt(C22830.MenuItem_iconTintMode, -1), this.f69388);
        } else {
            this.f69388 = null;
        }
        if (obtainStyledAttributes.hasValue(C22830.MenuItem_iconTint)) {
            this.f69368 = obtainStyledAttributes.getColorStateList(C22830.MenuItem_iconTint);
        } else {
            this.f69368 = null;
        }
        obtainStyledAttributes.recycle();
        this.f69379 = false;
    }

    /* renamed from: ̖̗ */
    private char m68902(String str) {
        if (str == null) {
            return (char) 0;
        }
        return str.charAt(0);
    }

    /* renamed from: ̗ */
    private void m68901(MenuItem menuItem) {
        boolean z = false;
        menuItem.setChecked(this.f69377).setVisible(this.f69396).setEnabled(this.f69369).setCheckable(this.f69392 >= 1).setTitleCondensed(this.f69381).setIcon(this.f69394);
        int i = this.f69398;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.f69380 != null) {
            if (!this.f69386.mContext.isRestricted()) {
                menuItem.setOnMenuItemClickListener(new MenuItem$OnMenuItemClickListenerC22856(this.f69386.m73297(), this.f69380));
            } else {
                throw new IllegalStateException(CryptoBox.decrypt("20ABCCAAC64C5A4F25A3FD2C87B6C7F578D574E032B57C42515C7097EB2A023CC2A3F339355BA68E6E4A24C561AC5D2945CB6E2BABAD361538ABEBEA9D5F328C2EBC27A7E14366F54DA99EF49643908B"));
            }
        }
        boolean z2 = menuItem instanceof C22817;
        if (z2) {
            C22817 r1 = (C22817) menuItem;
        }
        if (this.f69392 >= 2) {
            if (z2) {
                ((C22817) menuItem).m73255(true);
            } else if (menuItem instanceof MenuItemWrapperICS) {
                ((MenuItemWrapperICS) menuItem).̗̖̖̗(true);
            }
        }
        String str = this.f69391;
        if (str != null) {
            menuItem.setActionView((View) m68900(str, C22857.f69336, this.f69386.f69340));
            z = true;
        }
        int i2 = this.f69384;
        if (i2 > 0) {
            if (!z) {
                menuItem.setActionView(i2);
            } else {
                Log.w(CryptoBox.decrypt("F5F233DA24495143815CD434A467D0B50529308F666A3591"), "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            }
        }
        ActionProvider actionProvider = this.f69378;
        if (actionProvider != null) {
            MenuItemCompat.setActionProvider(menuItem, actionProvider);
        }
        MenuItemCompat.setContentDescription(menuItem, this.f69382);
        MenuItemCompat.setTooltipText(menuItem, this.f69376);
        MenuItemCompat.setAlphabeticShortcut(menuItem, this.f69371, this.f69393);
        MenuItemCompat.setNumericShortcut(menuItem, this.f69372, this.f69390);
        PorterDuff.Mode mode = this.f69388;
        if (mode != null) {
            MenuItemCompat.setIconTintMode(menuItem, mode);
        }
        ColorStateList colorStateList = this.f69368;
        if (colorStateList != null) {
            MenuItemCompat.setIconTintList(menuItem, colorStateList);
        }
    }

    /* renamed from: ̙̗̙̖̗  reason: not valid java name and contains not printable characters */
    public void m73308() {
        this.f69379 = true;
        m68901(this.f69373.add(this.f69387, this.f69385, this.f69370, this.f69374));
    }

    /* renamed from: ̖̗̖̗̖  reason: not valid java name and contains not printable characters */
    public SubMenu m73305() {
        this.f69379 = true;
        SubMenu addSubMenu = this.f69373.addSubMenu(this.f69387, this.f69385, this.f69370, this.f69374);
        m68901(addSubMenu.getItem());
        return addSubMenu;
    }

    /* renamed from: ̖̗̙̗̖  reason: not valid java name and contains not printable characters */
    public boolean m73306() {
        return this.f69379;
    }

    /* renamed from: ̗ */
    private <T> T m68900(String str, Class<?>[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = this.f69386.mContext.getClassLoader().loadClass(str).getConstructor(clsArr);
            constructor.setAccessible(true);
            return (T) constructor.newInstance(objArr);
        } catch (Exception e) {
            String decrypt = CryptoBox.decrypt("F5F233DA24495143815CD434A467D0B50529308F666A3591");
            Log.w(decrypt, CryptoBox.decrypt("B0101128849E99D86D855DF7536CC4FF0E6415063AC53A4518B9DC1B159A89C2") + str, e);
            return null;
        }
    }
}
