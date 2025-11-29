package com.google.android.material.chip;

import a.b.i.g;
import a.h.j.m;
import a.h.j.w.b;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import b.b.a.a.l.b;
import b.b.a.a.u.d;
import b.b.a.a.x.g;
import b.b.a.a.x.j;
import b.b.a.a.x.n;
import com.junge.algorithmAide.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class Chip extends g implements b.a, n {
    public static final Rect u = new Rect();
    public static final int[] v = {16842913};
    public static final int[] w = {16842911};

    /* renamed from: e  reason: collision with root package name */
    public b.b.a.a.l.b f2750e;

    /* renamed from: f  reason: collision with root package name */
    public InsetDrawable f2751f;

    /* renamed from: g  reason: collision with root package name */
    public RippleDrawable f2752g;
    public View.OnClickListener h;
    public CompoundButton.OnCheckedChangeListener i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public final b q;
    public final Rect r = new Rect();
    public final RectF s = new RectF();
    public final d t = new a();

    /* loaded from: classes.dex */
    public class a extends d {
        public a() {
        }

        @Override // b.b.a.a.u.d
        public void a(int i) {
        }

        @Override // b.b.a.a.u.d
        public void b(Typeface typeface, boolean z) {
            CharSequence charSequence;
            Chip chip = Chip.this;
            b.b.a.a.l.b bVar = chip.f2750e;
            if (bVar.F0) {
                charSequence = bVar.G;
            } else {
                charSequence = chip.getText();
            }
            chip.setText(charSequence);
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    /* loaded from: classes.dex */
    public class b extends a.j.b.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // a.j.b.a
        public int n(float f2, float f3) {
            Chip chip = Chip.this;
            Rect rect = Chip.u;
            return (!chip.e() || !Chip.this.getCloseIconTouchBounds().contains(f2, f3)) ? 0 : 1;
        }

        @Override // a.j.b.a
        public void o(List<Integer> list) {
            boolean z = false;
            list.add(0);
            Chip chip = Chip.this;
            Rect rect = Chip.u;
            if (chip.e()) {
                Chip chip2 = Chip.this;
                b.b.a.a.l.b bVar = chip2.f2750e;
                if (bVar != null && bVar.M) {
                    z = true;
                }
                if (z && chip2.h != null) {
                    list.add(1);
                }
            }
        }

        @Override // a.j.b.a
        public boolean r(int i, int i2, Bundle bundle) {
            boolean z = false;
            if (i2 == 16) {
                if (i == 0) {
                    return Chip.this.performClick();
                }
                if (i == 1) {
                    Chip chip = Chip.this;
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.h;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z = true;
                    }
                    chip.q.w(1, 1);
                }
            }
            return z;
        }

        @Override // a.j.b.a
        public void s(a.h.j.w.b bVar) {
            bVar.f935a.setCheckable(Chip.this.f());
            bVar.f935a.setClickable(Chip.this.isClickable());
            if (Chip.this.f() || Chip.this.isClickable()) {
                bVar.f935a.setClassName(Chip.this.f() ? "android.widget.CompoundButton" : "android.widget.Button");
            } else {
                bVar.f935a.setClassName("android.view.View");
            }
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                bVar.f935a.setText(text);
            } else {
                bVar.f935a.setContentDescription(text);
            }
        }

        @Override // a.j.b.a
        public void t(int i, a.h.j.w.b bVar) {
            String str = "";
            if (i == 1) {
                CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
                if (closeIconContentDescription == null) {
                    CharSequence text = Chip.this.getText();
                    Context context = Chip.this.getContext();
                    Object[] objArr = new Object[1];
                    if (!TextUtils.isEmpty(text)) {
                        str = text;
                    }
                    objArr[0] = str;
                    closeIconContentDescription = context.getString(R.string.mtrl_chip_close_icon_content_description, objArr).trim();
                }
                bVar.f935a.setContentDescription(closeIconContentDescription);
                bVar.f935a.setBoundsInParent(Chip.this.getCloseIconTouchBoundsInt());
                bVar.a(b.a.f940g);
                bVar.f935a.setEnabled(Chip.this.isEnabled());
                return;
            }
            bVar.f935a.setContentDescription(str);
            bVar.f935a.setBoundsInParent(Chip.u);
        }

        @Override // a.j.b.a
        public void u(int i, boolean z) {
            if (i == 1) {
                Chip chip = Chip.this;
                chip.m = z;
                chip.refreshDrawableState();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0333  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Chip(android.content.Context r17, android.util.AttributeSet r18) {
        /*
            Method dump skipped, instructions count: 867
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.s.setEmpty();
        if (e()) {
            b.b.a.a.l.b bVar = this.f2750e;
            bVar.B(bVar.getBounds(), this.s);
        }
        return this.s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.r.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.r;
    }

    private b.b.a.a.u.b getTextAppearance() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.m0.f2291f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.l != z) {
            this.l = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.k != z) {
            this.k = z;
            refreshDrawableState();
        }
    }

    @Override // b.b.a.a.l.b.a
    public void a() {
        d(this.p);
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public boolean d(int i) {
        this.p = i;
        if (!this.n) {
            if (this.f2751f != null) {
                g();
            } else {
                i();
            }
            return false;
        }
        int max = Math.max(0, i - ((int) this.f2750e.B));
        int max2 = Math.max(0, i - this.f2750e.getIntrinsicWidth());
        if (max2 > 0 || max > 0) {
            int i2 = max2 > 0 ? max2 / 2 : 0;
            int i3 = max > 0 ? max / 2 : 0;
            if (this.f2751f != null) {
                Rect rect = new Rect();
                this.f2751f.getPadding(rect);
                if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                    i();
                    return true;
                }
            }
            if (getMinHeight() != i) {
                setMinHeight(i);
            }
            if (getMinWidth() != i) {
                setMinWidth(i);
            }
            this.f2751f = new InsetDrawable((Drawable) this.f2750e, i2, i3, i2, i3);
            i();
            return true;
        }
        if (this.f2751f != null) {
            g();
        } else {
            i();
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        Field declaredField;
        boolean z;
        if (motionEvent.getAction() == 10) {
            try {
                declaredField = a.j.b.a.class.getDeclaredField("m");
                declaredField.setAccessible(true);
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e2) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e2);
            }
            if (((Integer) declaredField.get(this.q)).intValue() != Integer.MIN_VALUE) {
                Method declaredMethod = a.j.b.a.class.getDeclaredMethod("x", Integer.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this.q, Integer.MIN_VALUE);
                z = true;
                return !z ? true : true;
            }
        }
        z = false;
        return !z ? true : true;
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        b bVar = this.q;
        bVar.getClass();
        boolean z = false;
        int i = 0;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i2 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i2 = 33;
                                } else if (keyCode == 21) {
                                    i2 = 17;
                                } else if (keyCode != 22) {
                                    i2 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                z = false;
                                while (i < repeatCount && bVar.p(i2, null)) {
                                    i++;
                                    z = true;
                                }
                                break;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i3 = bVar.l;
                    if (i3 != Integer.MIN_VALUE) {
                        bVar.r(i3, 16, null);
                    }
                    z = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                z = bVar.p(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                z = bVar.p(1, null);
            }
        }
        if (!z || this.q.l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // a.b.i.g, android.widget.CompoundButton, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void drawableStateChanged() {
        /*
            r4 = this;
            super.drawableStateChanged()
            b.b.a.a.l.b r0 = r4.f2750e
            r1 = 0
            if (r0 == 0) goto L_0x006e
            android.graphics.drawable.Drawable r0 = r0.N
            boolean r0 = b.b.a.a.l.b.G(r0)
            if (r0 == 0) goto L_0x006e
            b.b.a.a.l.b r0 = r4.f2750e
            boolean r2 = r4.isEnabled()
            boolean r3 = r4.m
            if (r3 == 0) goto L_0x001c
            int r2 = r2 + 1
        L_0x001c:
            boolean r3 = r4.l
            if (r3 == 0) goto L_0x0022
            int r2 = r2 + 1
        L_0x0022:
            boolean r3 = r4.k
            if (r3 == 0) goto L_0x0028
            int r2 = r2 + 1
        L_0x0028:
            boolean r3 = r4.isChecked()
            if (r3 == 0) goto L_0x0030
            int r2 = r2 + 1
        L_0x0030:
            int[] r2 = new int[r2]
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L_0x003e
            r3 = 16842910(0x101009e, float:2.3694E-38)
            r2[r1] = r3
            r1 = 1
        L_0x003e:
            boolean r3 = r4.m
            if (r3 == 0) goto L_0x0049
            r3 = 16842908(0x101009c, float:2.3693995E-38)
            r2[r1] = r3
            int r1 = r1 + 1
        L_0x0049:
            boolean r3 = r4.l
            if (r3 == 0) goto L_0x0054
            r3 = 16843623(0x1010367, float:2.3696E-38)
            r2[r1] = r3
            int r1 = r1 + 1
        L_0x0054:
            boolean r3 = r4.k
            if (r3 == 0) goto L_0x005f
            r3 = 16842919(0x10100a7, float:2.3694026E-38)
            r2[r1] = r3
            int r1 = r1 + 1
        L_0x005f:
            boolean r3 = r4.isChecked()
            if (r3 == 0) goto L_0x006a
            r3 = 16842913(0x10100a1, float:2.369401E-38)
            r2[r1] = r3
        L_0x006a:
            boolean r1 = r0.c0(r2)
        L_0x006e:
            if (r1 == 0) goto L_0x0073
            r4.invalidate()
        L_0x0073:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.drawableStateChanged():void");
    }

    public final boolean e() {
        b.b.a.a.l.b bVar = this.f2750e;
        return (bVar == null || bVar.E() == null) ? false : true;
    }

    public boolean f() {
        b.b.a.a.l.b bVar = this.f2750e;
        return bVar != null && bVar.S;
    }

    public final void g() {
        if (this.f2751f != null) {
            this.f2751f = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            i();
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f2751f;
        return insetDrawable == null ? this.f2750e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.U;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.V;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.A;
        }
        return null;
    }

    public float getChipCornerRadius() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return Math.max(0.0f, bVar.D());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f2750e;
    }

    public float getChipEndPadding() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.f0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar == null || (drawable = bVar.I) == null) {
            return null;
        }
        return a.h.b.g.e0(drawable);
    }

    public float getChipIconSize() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.K;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.J;
        }
        return null;
    }

    public float getChipMinHeight() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.B;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.Y;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.D;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.E;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.E();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.R;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.e0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.Q;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.d0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.P;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.E0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        b bVar = this.q;
        if (bVar.l == 1 || bVar.k == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public b.b.a.a.c.g getHideMotionSpec() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.X;
        }
        return null;
    }

    public float getIconEndPadding() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.a0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.Z;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.F;
        }
        return null;
    }

    public j getShapeAppearanceModel() {
        return this.f2750e.f2342b.f2349a;
    }

    public b.b.a.a.c.g getShowMotionSpec() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.W;
        }
        return null;
    }

    public float getTextEndPadding() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.c0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            return bVar.b0;
        }
        return 0.0f;
    }

    public final void h() {
        b bVar;
        if (e()) {
            b.b.a.a.l.b bVar2 = this.f2750e;
            if ((bVar2 != null && bVar2.M) && this.h != null) {
                bVar = this.q;
                m.v(this, bVar);
            }
        }
        bVar = null;
        m.v(this, bVar);
    }

    public final void i() {
        if (b.b.a.a.v.b.f2325a) {
            j();
            return;
        }
        this.f2750e.m0(true);
        Drawable backgroundDrawable = getBackgroundDrawable();
        WeakHashMap<View, String> weakHashMap = m.f910a;
        setBackground(backgroundDrawable);
        k();
        if (getBackgroundDrawable() == this.f2751f && this.f2750e.getCallback() == null) {
            this.f2750e.setCallback(this.f2751f);
        }
    }

    public final void j() {
        this.f2752g = new RippleDrawable(b.b.a.a.v.b.b(this.f2750e.F), getBackgroundDrawable(), null);
        this.f2750e.m0(false);
        RippleDrawable rippleDrawable = this.f2752g;
        WeakHashMap<View, String> weakHashMap = m.f910a;
        setBackground(rippleDrawable);
        k();
    }

    public final void k() {
        b.b.a.a.l.b bVar;
        if (!TextUtils.isEmpty(getText()) && (bVar = this.f2750e) != null) {
            int C = (int) (bVar.C() + bVar.f0 + bVar.c0);
            b.b.a.a.l.b bVar2 = this.f2750e;
            int z = (int) (bVar2.z() + bVar2.Y + bVar2.b0);
            if (this.f2751f != null) {
                Rect rect = new Rect();
                this.f2751f.getPadding(rect);
                z += rect.left;
                C += rect.right;
            }
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            WeakHashMap<View, String> weakHashMap = m.f910a;
            setPaddingRelative(z, paddingTop, C, paddingBottom);
        }
    }

    public final void l() {
        TextPaint paint = getPaint();
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            paint.drawableState = bVar.getState();
        }
        b.b.a.a.u.b textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.c(getContext(), paint, this.t);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b.b.a.a.a.P(this, this.f2750e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, v);
        }
        if (f()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, w);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        b bVar = this.q;
        int i2 = bVar.l;
        if (i2 != Integer.MIN_VALUE) {
            bVar.k(i2);
        }
        if (z) {
            bVar.p(i, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                z = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        z = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(z);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName((f() || isClickable()) ? f() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (chipGroup.f2248d) {
                int i2 = 0;
                i = 0;
                while (true) {
                    if (i2 >= chipGroup.getChildCount()) {
                        i = -1;
                        break;
                    }
                    if (chipGroup.getChildAt(i2) instanceof Chip) {
                        if (((Chip) chipGroup.getChildAt(i2)) == this) {
                            break;
                        }
                        i++;
                    }
                    i2++;
                }
            } else {
                i = -1;
            }
            Object tag = getTag(R.id.row_index_key);
            b.c a2 = b.c.a(!(tag instanceof Integer) ? -1 : ((Integer) tag).intValue(), 1, i, 1, false, isChecked());
            if (Build.VERSION.SDK_INT >= 19) {
                accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) a2.f946a);
            }
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return null;
        }
        return PointerIcon.getSystemIcon(getContext(), 1002);
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.o != i) {
            this.o = i;
            k();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
        if (r0 != 3) goto L_0x004c;
     */
    @Override // android.widget.TextView, android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x0045
            if (r0 == r3) goto L_0x002b
            r4 = 2
            if (r0 == r4) goto L_0x0021
            r1 = 3
            if (r0 == r1) goto L_0x0040
            goto L_0x004c
        L_0x0021:
            boolean r0 = r5.k
            if (r0 == 0) goto L_0x004c
            if (r1 != 0) goto L_0x004a
            r5.setCloseIconPressed(r2)
            goto L_0x004a
        L_0x002b:
            boolean r0 = r5.k
            if (r0 == 0) goto L_0x0040
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r0 = r5.h
            if (r0 == 0) goto L_0x0039
            r0.onClick(r5)
        L_0x0039:
            com.google.android.material.chip.Chip$b r0 = r5.q
            r0.w(r3, r3)
            r0 = 1
            goto L_0x0041
        L_0x0040:
            r0 = 0
        L_0x0041:
            r5.setCloseIconPressed(r2)
            goto L_0x004d
        L_0x0045:
            if (r1 == 0) goto L_0x004c
            r5.setCloseIconPressed(r3)
        L_0x004a:
            r0 = 1
            goto L_0x004d
        L_0x004c:
            r0 = 0
        L_0x004d:
            if (r0 != 0) goto L_0x0055
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L_0x0056
        L_0x0055:
            r2 = 1
        L_0x0056:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f2752g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // a.b.i.g, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f2752g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // a.b.i.g, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.J(z);
        }
    }

    public void setCheckableResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.J(bVar.g0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar == null) {
            this.j = z;
        } else if (bVar.S) {
            boolean isChecked = isChecked();
            super.setChecked(z);
            if (isChecked != z && (onCheckedChangeListener = this.i) != null) {
                onCheckedChangeListener.onCheckedChanged(this, z);
            }
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.K(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.K(a.b.d.a.a.b(bVar.g0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.L(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.L(a.b.d.a.a.a(bVar.g0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.M(bVar.g0.getResources().getBoolean(i));
        }
    }

    public void setCheckedIconVisible(boolean z) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.M(z);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null && bVar.A != colorStateList) {
            bVar.A = colorStateList;
            bVar.onStateChange(bVar.getState());
        }
    }

    public void setChipBackgroundColorResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.N(a.b.d.a.a.a(bVar.g0, i));
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.O(f2);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.O(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(b.b.a.a.l.b bVar) {
        b.b.a.a.l.b bVar2 = this.f2750e;
        if (bVar2 != bVar) {
            if (bVar2 != null) {
                bVar2.D0 = new WeakReference<>(null);
            }
            this.f2750e = bVar;
            bVar.F0 = false;
            bVar.getClass();
            bVar.D0 = new WeakReference<>(this);
            d(this.p);
        }
    }

    public void setChipEndPadding(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null && bVar.f0 != f2) {
            bVar.f0 = f2;
            bVar.invalidateSelf();
            bVar.H();
        }
    }

    public void setChipEndPaddingResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.P(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setChipIcon(Drawable drawable) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.Q(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.Q(a.b.d.a.a.b(bVar.g0, i));
        }
    }

    public void setChipIconSize(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.R(f2);
        }
    }

    public void setChipIconSizeResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.R(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.S(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.S(a.b.d.a.a.a(bVar.g0, i));
        }
    }

    public void setChipIconVisible(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.T(bVar.g0.getResources().getBoolean(i));
        }
    }

    public void setChipIconVisible(boolean z) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.T(z);
        }
    }

    public void setChipMinHeight(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null && bVar.B != f2) {
            bVar.B = f2;
            bVar.invalidateSelf();
            bVar.H();
        }
    }

    public void setChipMinHeightResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.U(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setChipStartPadding(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null && bVar.Y != f2) {
            bVar.Y = f2;
            bVar.invalidateSelf();
            bVar.H();
        }
    }

    public void setChipStartPaddingResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.V(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.W(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.W(a.b.d.a.a.a(bVar.g0, i));
        }
    }

    public void setChipStrokeWidth(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.X(f2);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.X(bVar.g0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.Y(drawable);
        }
        h();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null && bVar.R != charSequence) {
            a.h.h.a c2 = a.h.h.a.c();
            bVar.R = c2.d(charSequence, c2.f868c, true);
            bVar.invalidateSelf();
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.Z(f2);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.Z(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.Y(a.b.d.a.a.b(bVar.g0, i));
        }
        h();
    }

    public void setCloseIconSize(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.a0(f2);
        }
    }

    public void setCloseIconSizeResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.a0(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.b0(f2);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.b0(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.d0(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.d0(a.b.d.a.a.a(bVar.g0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    public void setCloseIconVisible(boolean z) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.e0(z);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            g.b bVar2 = bVar.f2342b;
            if (bVar2.o != f2) {
                bVar2.o = f2;
                bVar.w();
            }
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f2750e != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                b.b.a.a.l.b bVar = this.f2750e;
                if (bVar != null) {
                    bVar.E0 = truncateAt;
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.n = z;
        d(this.p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(b.b.a.a.c.g gVar) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.X = gVar;
        }
    }

    public void setHideMotionSpecResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.X = b.b.a.a.c.g.b(bVar.g0, i);
        }
    }

    public void setIconEndPadding(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.f0(f2);
        }
    }

    public void setIconEndPaddingResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.f0(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.g0(f2);
        }
    }

    public void setIconStartPaddingResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.g0(bVar.g0.getResources().getDimension(i));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f2750e != null) {
            super.setLayoutDirection(i);
        }
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i <= 1) {
            super.setLines(i);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i <= 1) {
            super.setMaxLines(i);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.G0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i <= 1) {
            super.setMinLines(i);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.h = onClickListener;
        h();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.h0(colorStateList);
        }
        if (!this.f2750e.B0) {
            j();
        }
    }

    public void setRippleColorResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.h0(a.b.d.a.a.a(bVar.g0, i));
            if (!this.f2750e.B0) {
                j();
            }
        }
    }

    @Override // b.b.a.a.x.n
    public void setShapeAppearanceModel(j jVar) {
        b.b.a.a.l.b bVar = this.f2750e;
        bVar.f2342b.f2349a = jVar;
        bVar.invalidateSelf();
    }

    public void setShowMotionSpec(b.b.a.a.c.g gVar) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.W = gVar;
        }
    }

    public void setShowMotionSpecResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.W = b.b.a.a.c.g.b(bVar.g0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (z) {
            super.setSingleLine(z);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            super.setText(bVar.F0 ? null : charSequence, bufferType);
            b.b.a.a.l.b bVar2 = this.f2750e;
            if (bVar2 != null) {
                bVar2.i0(charSequence);
            }
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.m0.b(new b.b.a.a.u.b(bVar.g0, i), bVar.g0);
        }
        l();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null && bVar.c0 != f2) {
            bVar.c0 = f2;
            bVar.invalidateSelf();
            bVar.H();
        }
    }

    public void setTextEndPaddingResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.k0(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setTextStartPadding(float f2) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null && bVar.b0 != f2) {
            bVar.b0 = f2;
            bVar.invalidateSelf();
            bVar.H();
        }
    }

    public void setTextStartPaddingResource(int i) {
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.l0(bVar.g0.getResources().getDimension(i));
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        b.b.a.a.l.b bVar = this.f2750e;
        if (bVar != null) {
            bVar.m0.b(new b.b.a.a.u.b(bVar.g0, i), bVar.g0);
        }
        l();
    }

    public void setTextAppearance(b.b.a.a.u.b bVar) {
        b.b.a.a.l.b bVar2 = this.f2750e;
        if (bVar2 != null) {
            bVar2.m0.b(bVar, bVar2.g0);
        }
        l();
    }
}
