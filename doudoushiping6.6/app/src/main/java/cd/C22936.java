package cd;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: cd.̗̙̖̙̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22936 {
    public int background;
    public int gravity;
    public boolean isOpen;
    public int windowAnimations;

    /* renamed from: x */
    public int f3448x;

    /* renamed from: y */
    public int f3449y;

    /* renamed from: ̖̗̗̖̗̖  reason: not valid java name and contains not printable characters */
    public boolean f69602;

    /* renamed from: ̖̗̗̖̗̗  reason: not valid java name and contains not printable characters */
    public int f69603;

    /* renamed from: ̖̗̗̗̖̗  reason: not valid java name and contains not printable characters */
    public boolean f69604;

    /* renamed from: ̖̗̗̗̖̙  reason: not valid java name and contains not printable characters */
    public View f69605;

    /* renamed from: ̖̗̗̗̗̙  reason: not valid java name and contains not printable characters */
    public Bundle f69606;

    /* renamed from: ̖̗̗̗̙̖  reason: not valid java name and contains not printable characters */
    Bundle f69607;

    /* renamed from: ̖̗̗̗̙̗  reason: not valid java name and contains not printable characters */
    public Context f69608;

    /* renamed from: ̖̗̗̗̙̙  reason: not valid java name and contains not printable characters */
    public C22807 f69609;

    /* renamed from: ̖̗̗̙̗̖  reason: not valid java name and contains not printable characters */
    public ViewGroup f69610;

    /* renamed from: ̙̗̗̖̖̗  reason: not valid java name and contains not printable characters */
    public View f69611;

    /* renamed from: ̙̗̗̖̙̖  reason: not valid java name and contains not printable characters */
    public boolean f69612;

    /* renamed from: ̙̗̗̖̙̗  reason: not valid java name and contains not printable characters */
    public boolean f69613;

    /* renamed from: ̙̗̗̙̖̗  reason: not valid java name and contains not printable characters */
    boolean f69614;

    /* renamed from: ̙̗̗̙̖̙  reason: not valid java name and contains not printable characters */
    C22803 f69615;

    /* renamed from: ̙̗̗̙̙̖  reason: not valid java name and contains not printable characters */
    public boolean f69616 = false;

    public C22936(int i) {
        this.f69603 = i;
    }

    /* renamed from: ̖̖̗̙̙  reason: not valid java name and contains not printable characters */
    public boolean m73410() {
        if (this.f69605 == null) {
            return false;
        }
        return this.f69611 != null || this.f69615.getAdapter().getCount() > 0;
    }

    /* renamed from: ̙̙̗̙̙  reason: not valid java name and contains not printable characters */
    public void m73411() {
        C22807 r0 = this.f69609;
        if (r0 != null) {
            r0.m69073(this.f69615);
        }
        this.f69615 = null;
    }

    /* renamed from: ̖ */
    public void m68785(Context context) {
        TypedValue typedValue = new TypedValue();
        Resources.Theme newTheme = context.getResources().newTheme();
        newTheme.setTo(context.getTheme());
        newTheme.resolveAttribute(C22897.actionBarPopupTheme, typedValue, true);
        if (typedValue.resourceId != 0) {
            newTheme.applyStyle(typedValue.resourceId, true);
        }
        newTheme.resolveAttribute(C22897.panelMenuListTheme, typedValue, true);
        if (typedValue.resourceId != 0) {
            newTheme.applyStyle(typedValue.resourceId, true);
        } else {
            newTheme.applyStyle(C22831.Theme_AppCompat_CompactMenu, true);
        }
        C22854 r0 = new C22854(context, 0);
        r0.getTheme().setTo(newTheme);
        this.f69608 = r0;
        TypedArray obtainStyledAttributes = r0.obtainStyledAttributes(C22830.AppCompatTheme);
        this.background = obtainStyledAttributes.getResourceId(C22830.AppCompatTheme_panelBackground, 0);
        this.windowAnimations = obtainStyledAttributes.getResourceId(C22830.AppCompatTheme_android_windowAnimationStyle, 0);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ̗̗ */
    public void m68783(C22807 r3) {
        C22803 r0;
        C22807 r02 = this.f69609;
        if (r3 != r02) {
            if (r02 != null) {
                r02.m69073(this.f69615);
            }
            this.f69609 = r3;
            if (r3 != null && (r0 = this.f69615) != null) {
                r3.m69062(r0);
            }
        }
    }

    /* renamed from: ̗ */
    public AbstractC22755 m68784(AbstractC22756 r4) {
        if (this.f69609 == null) {
            return null;
        }
        if (this.f69615 == null) {
            this.f69615 = new C22803(this.f69608, C22826.abc_list_menu_item_layout);
            this.f69615.mo69081(r4);
            this.f69609.m69062(this.f69615);
        }
        return this.f69615.mo69078(this.f69610);
    }

    Parcelable onSaveInstanceState() {
        C22942 r0 = new C22942();
        r0.f69621 = this.f69603;
        r0.isOpen = this.isOpen;
        if (this.f69609 != null) {
            r0.f69622 = new Bundle();
            this.f69609.m69066(r0.f69622);
        }
        return r0;
    }

    void onRestoreInstanceState(Parcelable parcelable) {
        C22942 r2 = (C22942) parcelable;
        this.f69603 = r2.f69621;
        this.f69614 = r2.isOpen;
        this.f69607 = r2.f69622;
        this.f69605 = null;
        this.f69610 = null;
    }

    /* renamed from: ̖̖̗̖̗  reason: not valid java name and contains not printable characters */
    void m73409() {
        Bundle bundle;
        C22807 r0 = this.f69609;
        if (r0 != null && (bundle = this.f69607) != null) {
            r0.m69074(bundle);
            this.f69607 = null;
        }
    }
}
