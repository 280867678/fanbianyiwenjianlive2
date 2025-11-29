package cd;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.support.design.widget.CoordinatorLayout;
import android.support.p019v4.view.GravityCompat;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̙̙̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22642 extends ViewGroup.MarginLayoutParams {
    public int gravity;

    /* renamed from: ̖̖̖̖̗̖  reason: not valid java name and contains not printable characters */
    private boolean f68533;

    /* renamed from: ̖̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    public View f68534;

    /* renamed from: ̖̖̙̖̙̖  reason: not valid java name and contains not printable characters */
    private boolean f68535;

    /* renamed from: ̖̖̙̖̙̗  reason: not valid java name and contains not printable characters */
    int f68536;

    /* renamed from: ̖̖̙̙̖̖  reason: not valid java name and contains not printable characters */
    final Rect f68537;

    /* renamed from: ̖̙̖̖̗̗  reason: not valid java name and contains not printable characters */
    public boolean f68538;

    /* renamed from: ̖̙̙̖̖̖  reason: not valid java name and contains not printable characters */
    public int f68539;

    /* renamed from: ̖̙̙̖̖̗  reason: not valid java name and contains not printable characters */
    public CoordinatorLayout.Behavior f68540;

    /* renamed from: ̙̖̖̙̖̖  reason: not valid java name and contains not printable characters */
    private boolean f68541;

    /* renamed from: ̙̖̖̙̖̗  reason: not valid java name and contains not printable characters */
    public int f68542;

    /* renamed from: ̙̖̙̖̙̙  reason: not valid java name and contains not printable characters */
    public View f68543;

    /* renamed from: ̙̖̙̙̖̗  reason: not valid java name and contains not printable characters */
    private boolean f68544;

    /* renamed from: ̙̖̙̙̖̙  reason: not valid java name and contains not printable characters */
    public int f68545;

    /* renamed from: ̙̙̖̖̙̖  reason: not valid java name and contains not printable characters */
    public Object f68546;

    /* renamed from: ̙̙̖̙̗̖  reason: not valid java name and contains not printable characters */
    public int f68547;

    /* renamed from: ̙̙̙̖̖̙  reason: not valid java name and contains not printable characters */
    public int f68548;

    /* renamed from: ̙̙̙̙̙̗  reason: not valid java name and contains not printable characters */
    public int f68549;

    public C22642(int i, int i2) {
        super(i, i2);
        this.f68538 = false;
        this.gravity = 0;
        this.f68549 = 0;
        this.f68539 = -1;
        this.f68536 = -1;
        this.f68547 = 0;
        this.f68548 = 0;
        this.f68537 = new Rect();
    }

    public C22642(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68538 = false;
        this.gravity = 0;
        this.f68549 = 0;
        this.f68539 = -1;
        this.f68536 = -1;
        this.f68547 = 0;
        this.f68548 = 0;
        this.f68537 = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C22564.CoordinatorLayout_Layout);
        this.gravity = obtainStyledAttributes.getInteger(C22564.CoordinatorLayout_Layout_android_layout_gravity, 0);
        this.f68536 = obtainStyledAttributes.getResourceId(C22564.CoordinatorLayout_Layout_layout_anchor, -1);
        this.f68549 = obtainStyledAttributes.getInteger(C22564.CoordinatorLayout_Layout_layout_anchorGravity, 0);
        this.f68539 = obtainStyledAttributes.getInteger(C22564.CoordinatorLayout_Layout_layout_keyline, -1);
        this.f68547 = obtainStyledAttributes.getInt(C22564.CoordinatorLayout_Layout_layout_insetEdge, 0);
        this.f68548 = obtainStyledAttributes.getInt(C22564.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
        this.f68538 = obtainStyledAttributes.hasValue(C22564.CoordinatorLayout_Layout_layout_behavior);
        if (this.f68538) {
            this.f68540 = CoordinatorLayout.̗(context, attributeSet, obtainStyledAttributes.getString(C22564.CoordinatorLayout_Layout_layout_behavior));
        }
        obtainStyledAttributes.recycle();
        CoordinatorLayout.Behavior behavior = this.f68540;
        if (behavior != null) {
            behavior.̗(this);
        }
    }

    public C22642(C22642 r2) {
        super((ViewGroup.MarginLayoutParams) r2);
        this.f68538 = false;
        this.gravity = 0;
        this.f68549 = 0;
        this.f68539 = -1;
        this.f68536 = -1;
        this.f68547 = 0;
        this.f68548 = 0;
        this.f68537 = new Rect();
    }

    public C22642(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f68538 = false;
        this.gravity = 0;
        this.f68549 = 0;
        this.f68539 = -1;
        this.f68536 = -1;
        this.f68547 = 0;
        this.f68548 = 0;
        this.f68537 = new Rect();
    }

    public C22642(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f68538 = false;
        this.gravity = 0;
        this.f68549 = 0;
        this.f68539 = -1;
        this.f68536 = -1;
        this.f68547 = 0;
        this.f68548 = 0;
        this.f68537 = new Rect();
    }

    @AbstractC22559
    /* renamed from: ̖̖̙̙̗  reason: not valid java name and contains not printable characters */
    public int m72986() {
        return this.f68536;
    }

    /* renamed from: ̗̙̗̖  reason: not valid java name and contains not printable characters */
    public void m72993(@AbstractC22559 int i) {
        m72989();
        this.f68536 = i;
    }

    @AbstractC22926
    /* renamed from: ̖̖̙̙̙  reason: not valid java name and contains not printable characters */
    public CoordinatorLayout.Behavior m72987() {
        return this.f68540;
    }

    /* renamed from: ̗ */
    public void m69269(@AbstractC22926 CoordinatorLayout.Behavior behavior) {
        CoordinatorLayout.Behavior behavior2 = this.f68540;
        if (behavior2 != behavior) {
            if (behavior2 != null) {
                behavior2.̙̙̖̙̙();
            }
            this.f68540 = behavior;
            this.f68546 = null;
            this.f68538 = true;
            if (behavior != null) {
                behavior.̗(this);
            }
        }
    }

    /* renamed from: ̖ */
    public void m69272(Rect rect) {
        this.f68537.set(rect);
    }

    /* renamed from: ̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    public Rect m72985() {
        return this.f68537;
    }

    /* renamed from: ̖̙̙̙̖  reason: not valid java name and contains not printable characters */
    public boolean m72990() {
        return this.f68534 == null && this.f68536 != -1;
    }

    /* renamed from: ̖̙̖̖̖  reason: not valid java name and contains not printable characters */
    public boolean m72988() {
        if (this.f68540 == null) {
            this.f68541 = false;
        }
        return this.f68541;
    }

    /* renamed from: ̗̖ */
    public boolean m69267(CoordinatorLayout coordinatorLayout, View view) {
        boolean z = this.f68541;
        if (z) {
            return true;
        }
        CoordinatorLayout.Behavior behavior = this.f68540;
        boolean z2 = (behavior != null ? behavior.̗̙(coordinatorLayout, view) : false) | z;
        this.f68541 = z2;
        return z2;
    }

    /* renamed from: ̖̖̙̖̗  reason: not valid java name and contains not printable characters */
    public void m72984() {
        this.f68541 = false;
    }

    /* renamed from: ̗̗̖̙  reason: not valid java name and contains not printable characters */
    public void m72992(int i) {
        m69273(i, false);
    }

    /* renamed from: ̖ */
    public void m69273(int i, boolean z) {
        switch (i) {
            case 0:
                this.f68535 = z;
                return;
            case 1:
                this.f68533 = z;
                return;
            default:
                return;
        }
    }

    /* renamed from: ̗̖̗̖  reason: not valid java name and contains not printable characters */
    public boolean m72991(int i) {
        switch (i) {
            case 0:
                return this.f68535;
            case 1:
                return this.f68533;
            default:
                return false;
        }
    }

    /* renamed from: ̙̙̙̖̗  reason: not valid java name and contains not printable characters */
    public boolean m72994() {
        return this.f68544;
    }

    /* renamed from: ̙̗ */
    public void m69265(boolean z) {
        this.f68544 = z;
    }

    /* renamed from: ̖̖̖̙̙  reason: not valid java name and contains not printable characters */
    public void m72983() {
        this.f68544 = false;
    }

    /* renamed from: ̗̖ */
    public boolean m69266(CoordinatorLayout coordinatorLayout, View view, View view2) {
        CoordinatorLayout.Behavior behavior;
        return view2 == this.f68543 || m69264(view2, ViewCompat.getLayoutDirection(coordinatorLayout)) || ((behavior = this.f68540) != null && behavior.̗(coordinatorLayout, view, view2));
    }

    /* renamed from: ̖̙̙̗̙  reason: not valid java name and contains not printable characters */
    void m72989() {
        this.f68543 = null;
        this.f68534 = null;
    }

    /* renamed from: ̖̙ */
    public View m69270(CoordinatorLayout coordinatorLayout, View view) {
        if (this.f68536 == -1) {
            this.f68543 = null;
            this.f68534 = null;
            return null;
        }
        if (this.f68534 == null || !m69271(view, coordinatorLayout)) {
            m69268(view, coordinatorLayout);
        }
        return this.f68534;
    }

    /* renamed from: ̗ */
    private void m69268(View view, CoordinatorLayout coordinatorLayout) {
        this.f68534 = coordinatorLayout.findViewById(this.f68536);
        View view2 = this.f68534;
        if (view2 != null) {
            if (view2 != coordinatorLayout) {
                for (ViewParent parent = view2.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                    if (parent != view) {
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        }
                    } else if (coordinatorLayout.isInEditMode()) {
                        this.f68543 = null;
                        this.f68534 = null;
                        return;
                    } else {
                        throw new IllegalStateException(CryptoBox.decrypt("B8C5C0D4A540DBEDD10144061A90BB57974AA81FBE4ADD218E8D9CF1B0957B13332A243062976EC256AC759161903E86383C83A3F18B893A"));
                    }
                }
                this.f68543 = view2;
            } else if (coordinatorLayout.isInEditMode()) {
                this.f68543 = null;
                this.f68534 = null;
            } else {
                throw new IllegalStateException(CryptoBox.decrypt("B14015E34C73B2AB227A6E86605A2250B2450E48D6D23DF6AA3E5DF3316AB55AFDE4243A2D1E7AF24CDAD54A64104BAE4E828ACA9A5A8030A36472D076DF41DE"));
            }
        } else if (coordinatorLayout.isInEditMode()) {
            this.f68543 = null;
            this.f68534 = null;
        } else {
            throw new IllegalStateException(CryptoBox.decrypt("20E1F00375A66CF3AC276BB705600EACE951CBDB4B7D0D01558155F50FD375D7023A1038FA3221A3B8BA4B0002A0A92455D0E398889CBE25AF532230024DB586") + coordinatorLayout.getResources().getResourceName(this.f68536) + CryptoBox.decrypt("53AEA1DA00639FFF3734BE8879C77E1CB4944BD8B8E2206C") + view);
        }
    }

    /* renamed from: ̖ */
    private boolean m69271(View view, CoordinatorLayout coordinatorLayout) {
        if (this.f68534.getId() != this.f68536) {
            return false;
        }
        View view2 = this.f68534;
        for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
            if (parent == null || parent == view) {
                this.f68543 = null;
                this.f68534 = null;
                return false;
            }
            if (parent instanceof View) {
                view2 = (View) parent;
            }
        }
        this.f68543 = view2;
        return true;
    }

    /* renamed from: ̙̙ */
    private boolean m69264(View view, int i) {
        int absoluteGravity = GravityCompat.getAbsoluteGravity(((C22642) view.getLayoutParams()).f68547, i);
        return absoluteGravity != 0 && (GravityCompat.getAbsoluteGravity(this.f68548, i) & absoluteGravity) == absoluteGravity;
    }
}
