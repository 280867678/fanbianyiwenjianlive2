package com.google.android.material.chip;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p123d8.ChipDrawable;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p333k.AppCompatResources;
import tencent.p342k8.ThemeEnforcement;
import tencent.p396m0.BidiFormatter;
import tencent.p458o0.ViewCompat;
import tencent.p466o8.TextAppearance;
import tencent.p466o8.TextAppearanceFontCallback;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p497p8.RippleUtils;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p559r8.Shapeable;
import tencent.p644u0.ExploreByTouchHelper;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p682v7.MotionSpec;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements ChipDrawable.AbstractC1508a, Shapeable {

    /* renamed from: t */
    public static final Rect f2152t = new Rect();

    /* renamed from: u */
    public static final int[] f2153u = {16842913};

    /* renamed from: v */
    public static final int[] f2154v = {16842911};

    /* renamed from: d */
    public ChipDrawable f2155d;

    /* renamed from: e */
    public InsetDrawable f2156e;

    /* renamed from: f */
    public RippleDrawable f2157f;

    /* renamed from: g */
    public View.OnClickListener f2158g;

    /* renamed from: h */
    public CompoundButton.OnCheckedChangeListener f2159h;

    /* renamed from: i */
    public boolean f2160i;

    /* renamed from: j */
    public boolean f2161j;

    /* renamed from: k */
    public boolean f2162k;

    /* renamed from: l */
    public boolean f2163l;

    /* renamed from: m */
    public boolean f2164m;

    /* renamed from: n */
    public int f2165n;

    /* renamed from: o */
    public int f2166o;

    /* renamed from: p */
    public final C0378b f2167p;

    /* renamed from: q */
    public final Rect f2168q;

    /* renamed from: r */
    public final RectF f2169r;

    /* renamed from: s */
    public final TextAppearanceFontCallback f2170s;

    /* renamed from: com.google.android.material.chip.Chip$a */
    /* loaded from: classes.dex */
    public class C0377a extends TextAppearanceFontCallback {
        public C0377a() {
        }

        @Override // tencent.p466o8.TextAppearanceFontCallback
        /* renamed from: a */
        public void mo5434a(int i) {
        }

        @Override // tencent.p466o8.TextAppearanceFontCallback
        /* renamed from: b */
        public void mo5433b(Typeface typeface, boolean z) {
            CharSequence charSequence;
            Chip chip = Chip.this;
            ChipDrawable bVar = chip.f2155d;
            if (bVar.f7429O0) {
                charSequence = bVar.f7430P;
            } else {
                charSequence = chip.getText();
            }
            chip.setText(charSequence);
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    /* renamed from: com.google.android.material.chip.Chip$b */
    /* loaded from: classes.dex */
    public class C0378b extends ExploreByTouchHelper {
        public C0378b(Chip chip) {
            super(chip);
        }

        @Override // tencent.p644u0.ExploreByTouchHelper
        /* renamed from: o */
        public int mo3210o(float f, float f2) {
            Chip chip = Chip.this;
            Rect rect = Chip.f2152t;
            return (!chip.m11799e() || !Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 0 : 1;
        }

        @Override // tencent.p644u0.ExploreByTouchHelper
        /* renamed from: p */
        public void mo3209p(List<Integer> list) {
            boolean z = false;
            list.add(0);
            Chip chip = Chip.this;
            Rect rect = Chip.f2152t;
            if (chip.m11799e()) {
                Chip chip2 = Chip.this;
                ChipDrawable bVar = chip2.f2155d;
                if (bVar != null && bVar.f7438V) {
                    z = true;
                }
                if (z && chip2.f2158g != null) {
                    list.add(1);
                }
            }
        }

        @Override // tencent.p644u0.ExploreByTouchHelper
        /* renamed from: t */
        public boolean mo3205t(int i, int i2, Bundle bundle) {
            boolean z = false;
            if (i2 == 16) {
                if (i == 0) {
                    return Chip.this.performClick();
                }
                if (i == 1) {
                    Chip chip = Chip.this;
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.f2158g;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z = true;
                    }
                    chip.f2167p.m3200y(1, 1);
                }
            }
            return z;
        }

        @Override // tencent.p644u0.ExploreByTouchHelper
        /* renamed from: u */
        public void mo3204u(AccessibilityNodeInfoCompat bVar) {
            bVar.f16854a.setCheckable(Chip.this.m11798f());
            bVar.f16854a.setClickable(Chip.this.isClickable());
            if (Chip.this.m11798f() || Chip.this.isClickable()) {
                bVar.f16854a.setClassName(Chip.this.m11798f() ? "android.widget.CompoundButton" : "android.widget.Button");
            } else {
                bVar.f16854a.setClassName("android.view.View");
            }
            bVar.f16854a.setText(Chip.this.getText());
        }

        @Override // tencent.p644u0.ExploreByTouchHelper
        /* renamed from: v */
        public void mo3203v(int i, AccessibilityNodeInfoCompat bVar) {
            String str = "";
            if (i == 1) {
                CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
                if (closeIconContentDescription != null) {
                    bVar.f16854a.setContentDescription(closeIconContentDescription);
                } else {
                    CharSequence text = Chip.this.getText();
                    Context context = Chip.this.getContext();
                    Object[] objArr = new Object[1];
                    if (!TextUtils.isEmpty(text)) {
                        str = text;
                    }
                    objArr[0] = str;
                    bVar.f16854a.setContentDescription(context.getString(R.string.mtrl_chip_close_icon_content_description, objArr).trim());
                }
                bVar.f16854a.setBoundsInParent(Chip.this.getCloseIconTouchBoundsInt());
                bVar.m5059a(AccessibilityNodeInfoCompat.C4257a.f16859g);
                bVar.f16854a.setEnabled(Chip.this.isEnabled());
                return;
            }
            bVar.f16854a.setContentDescription(str);
            bVar.f16854a.setBoundsInParent(Chip.f2152t);
        }

        @Override // tencent.p644u0.ExploreByTouchHelper
        /* renamed from: w */
        public void mo3202w(int i, boolean z) {
            if (i == 1) {
                Chip chip = Chip.this;
                chip.f2163l = z;
                chip.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.f2169r.setEmpty();
        if (m11799e() && this.f2158g != null) {
            ChipDrawable bVar = this.f2155d;
            bVar.m9149G(bVar.getBounds(), this.f2169r);
        }
        return this.f2169r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f2168q.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f2168q;
    }

    private TextAppearance getTextAppearance() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7464v0.f12719f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.f2162k != z) {
            this.f2162k = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.f2161j != z) {
            this.f2161j = z;
            refreshDrawableState();
        }
    }

    @Override // tencent.p123d8.ChipDrawable.AbstractC1508a
    /* renamed from: a */
    public void mo9107a() {
        m11800d(this.f2166o);
        requestLayout();
        invalidateOutline();
    }

    /* renamed from: d */
    public boolean m11800d(int i) {
        this.f2166o = i;
        int i2 = 0;
        if (!this.f2164m) {
            if (this.f2156e != null) {
                m11797g();
            } else {
                int[] iArr = RippleUtils.f17140a;
                m11795i();
            }
            return false;
        }
        int max = Math.max(0, i - ((int) this.f2155d.f7410A));
        int max2 = Math.max(0, i - this.f2155d.getIntrinsicWidth());
        if (max2 > 0 || max > 0) {
            int i3 = max2 > 0 ? max2 / 2 : 0;
            if (max > 0) {
                i2 = max / 2;
            }
            int i4 = i2;
            if (this.f2156e != null) {
                Rect rect = new Rect();
                this.f2156e.getPadding(rect);
                if (rect.top == i4 && rect.bottom == i4 && rect.left == i3 && rect.right == i3) {
                    int[] iArr2 = RippleUtils.f17140a;
                    m11795i();
                    return true;
                }
            }
            if (getMinHeight() != i) {
                setMinHeight(i);
            }
            if (getMinWidth() != i) {
                setMinWidth(i);
            }
            this.f2156e = new InsetDrawable((Drawable) this.f2155d, i3, i4, i3, i4);
            int[] iArr3 = RippleUtils.f17140a;
            m11795i();
            return true;
        }
        if (this.f2156e != null) {
            m11797g();
        } else {
            int[] iArr4 = RippleUtils.f17140a;
            m11795i();
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        Field declaredField;
        boolean z;
        if (motionEvent.getAction() == 10) {
            try {
                declaredField = ExploreByTouchHelper.class.getDeclaredField("m");
                declaredField.setAccessible(true);
            } catch (IllegalAccessException e) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e);
            } catch (NoSuchFieldException e2) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e2);
            } catch (NoSuchMethodException e3) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e3);
            } catch (InvocationTargetException e4) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e4);
            }
            if (((Integer) declaredField.get(this.f2167p)).intValue() != Integer.MIN_VALUE) {
                Method declaredMethod = ExploreByTouchHelper.class.getDeclaredMethod("z", Integer.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this.f2167p, Integer.MIN_VALUE);
                z = true;
                return !z ? true : true;
            }
        }
        z = false;
        return !z ? true : true;
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C0378b bVar = this.f2167p;
        Objects.requireNonNull(bVar);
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
                                boolean z2 = false;
                                while (i < repeatCount && bVar.m3207r(i2, null)) {
                                    i++;
                                    z2 = true;
                                }
                                z = z2;
                                break;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i3 = bVar.f20949l;
                    if (i3 != Integer.MIN_VALUE) {
                        bVar.mo3205t(i3, 16, null);
                    }
                    z = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                z = bVar.m3207r(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                z = bVar.m3207r(1, null);
            }
        }
        if (!z || this.f2167p.f20949l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        ChipDrawable bVar = this.f2155d;
        boolean z = false;
        int i = 0;
        z = false;
        if (bVar != null && ChipDrawable.m9143M(bVar.f7439W)) {
            ChipDrawable bVar2 = this.f2155d;
            ?? isEnabled = isEnabled();
            int i2 = isEnabled;
            if (this.f2163l) {
                i2 = isEnabled + 1;
            }
            int i3 = i2;
            if (this.f2162k) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.f2161j) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            }
            if (this.f2163l) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.f2162k) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.f2161j) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            z = bVar2.m9121i0(iArr);
        }
        if (z) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final boolean m11799e() {
        ChipDrawable bVar = this.f2155d;
        return (bVar == null || bVar.m9146J() == null) ? false : true;
    }

    /* renamed from: f */
    public boolean m11798f() {
        ChipDrawable bVar = this.f2155d;
        return bVar != null && bVar.f7444b0;
    }

    /* renamed from: g */
    public final void m11797g() {
        if (this.f2156e != null) {
            this.f2156e = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            int[] iArr = RippleUtils.f17140a;
            m11795i();
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f2156e;
        return insetDrawable == null ? this.f2155d : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7446d0;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7447e0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7469z;
        }
        return null;
    }

    public float getChipCornerRadius() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return Math.max(0.0f, bVar.m9147I());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f2155d;
    }

    public float getChipEndPadding() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7457o0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        ChipDrawable bVar = this.f2155d;
        if (bVar == null || (drawable = bVar.f7434R) == null) {
            return null;
        }
        return AppOpsManagerCompat.m9009I(drawable);
    }

    public float getChipIconSize() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7436T;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7435S;
        }
        return null;
    }

    public float getChipMinHeight() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7410A;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7450h0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7414C;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7416D;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.m9146J();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7443a0;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7456n0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7442Z;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7455m0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7441Y;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7427N0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        C0378b bVar = this.f2167p;
        if (bVar.f20949l == 1 || bVar.f20948k == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public MotionSpec getHideMotionSpec() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7449g0;
        }
        return null;
    }

    public float getIconEndPadding() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7452j0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7451i0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7428O;
        }
        return null;
    }

    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f2155d.f19615a.f19637a;
    }

    public MotionSpec getShowMotionSpec() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7448f0;
        }
        return null;
    }

    public float getTextEndPadding() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7454l0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            return bVar.f7453k0;
        }
        return 0.0f;
    }

    /* renamed from: h */
    public final void m11796h() {
        if (m11799e()) {
            ChipDrawable bVar = this.f2155d;
            if ((bVar != null && bVar.f7438V) && this.f2158g != null) {
                ViewCompat.m6522q(this, this.f2167p);
                return;
            }
        }
        ViewCompat.m6522q(this, null);
    }

    /* renamed from: i */
    public final void m11795i() {
        this.f2157f = new RippleDrawable(RippleUtils.m4939c(this.f2155d.f7428O), getBackgroundDrawable(), null);
        this.f2155d.m9112r0(false);
        RippleDrawable rippleDrawable = this.f2157f;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        setBackground(rippleDrawable);
        m11794j();
    }

    /* renamed from: j */
    public final void m11794j() {
        ChipDrawable bVar;
        if (!TextUtils.isEmpty(getText()) && (bVar = this.f2155d) != null) {
            int H = (int) (bVar.m9148H() + bVar.f7457o0 + bVar.f7454l0);
            ChipDrawable bVar2 = this.f2155d;
            int E = (int) (bVar2.m9151E() + bVar2.f7450h0 + bVar2.f7453k0);
            if (this.f2156e != null) {
                Rect rect = new Rect();
                this.f2156e.getPadding(rect);
                E += rect.left;
                H += rect.right;
            }
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            setPaddingRelative(E, paddingTop, H, paddingBottom);
        }
    }

    /* renamed from: k */
    public final void m11793k() {
        TextPaint paint = getPaint();
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            paint.drawableState = bVar.getState();
        }
        TextAppearance textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m5437e(getContext(), paint, this.f2170s);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AnimatorSetCompat.m2321q0(this, this.f2155d);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, f2153u);
        }
        if (m11798f()) {
            CheckBox.mergeDrawableStates(onCreateDrawableState, f2154v);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        C0378b bVar = this.f2167p;
        int i2 = bVar.f20949l;
        if (i2 != Integer.MIN_VALUE) {
            bVar.m3214k(i2);
        }
        if (z) {
            bVar.m3207r(i, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (m11798f() || isClickable()) {
            accessibilityNodeInfo.setClassName(m11798f() ? "android.widget.CompoundButton" : "android.widget.Button");
        } else {
            accessibilityNodeInfo.setClassName("android.view.View");
        }
        accessibilityNodeInfo.setCheckable(m11798f());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            int i2 = -1;
            if (chipGroup.f2259c) {
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i3 >= chipGroup.getChildCount()) {
                        i4 = -1;
                        break;
                    }
                    if (chipGroup.getChildAt(i3) instanceof Chip) {
                        if (((Chip) chipGroup.getChildAt(i3)) == this) {
                            break;
                        }
                        i4++;
                    }
                    i3++;
                }
                i = i4;
            } else {
                i = -1;
            }
            Object tag = getTag(R.id.row_index_key);
            if (tag instanceof Integer) {
                i2 = ((Integer) tag).intValue();
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) AccessibilityNodeInfoCompat.C4259c.m5035a(i2, 1, i, 1, false, isChecked()).f16873a);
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
        if (this.f2165n != i) {
            this.f2165n = i;
            m11794j();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
        if (r0 != 3) goto L24;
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
            if (r0 == 0) goto L45
            if (r0 == r3) goto L2b
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L40
            goto L4c
        L21:
            boolean r0 = r5.f2161j
            if (r0 == 0) goto L4c
            if (r1 != 0) goto L4a
            r5.setCloseIconPressed(r2)
            goto L4a
        L2b:
            boolean r0 = r5.f2161j
            if (r0 == 0) goto L40
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r0 = r5.f2158g
            if (r0 == 0) goto L39
            r0.onClick(r5)
        L39:
            com.google.android.material.chip.Chip$b r0 = r5.f2167p
            r0.m3200y(r3, r3)
            r0 = r3
            goto L41
        L40:
            r0 = r2
        L41:
            r5.setCloseIconPressed(r2)
            goto L4d
        L45:
            if (r1 == 0) goto L4c
            r5.setCloseIconPressed(r3)
        L4a:
            r0 = r3
            goto L4d
        L4c:
            r0 = r2
        L4d:
            if (r0 != 0) goto L55
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L56
        L55:
            r2 = r3
        L56:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f2157f) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f2157f) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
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
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9140P(z);
        }
    }

    public void setCheckableResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9140P(bVar.f7458p0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        ChipDrawable bVar = this.f2155d;
        if (bVar == null) {
            this.f2160i = z;
        } else if (bVar.f7444b0) {
            boolean isChecked = isChecked();
            super.setChecked(z);
            if (isChecked != z && (onCheckedChangeListener = this.f2159h) != null) {
                onCheckedChangeListener.onCheckedChanged(this, z);
            }
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9139Q(drawable);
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
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9139Q(AppCompatResources.m7561a(bVar.f7458p0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9138R(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            Context context = bVar.f7458p0;
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            bVar.m9138R(context.getColorStateList(i));
        }
    }

    public void setCheckedIconVisible(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9137S(bVar.f7458p0.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null && bVar.f7469z != colorStateList) {
            bVar.f7469z = colorStateList;
            bVar.onStateChange(bVar.getState());
        }
    }

    public void setChipBackgroundColorResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            Context context = bVar.f7458p0;
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            bVar.m9136T(context.getColorStateList(i));
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9135U(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9135U(bVar.f7458p0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(ChipDrawable bVar) {
        ChipDrawable bVar2 = this.f2155d;
        if (bVar2 != bVar) {
            if (bVar2 != null) {
                bVar2.f7426M0 = new WeakReference<>(null);
            }
            this.f2155d = bVar;
            bVar.f7429O0 = false;
            Objects.requireNonNull(bVar);
            bVar.f7426M0 = new WeakReference<>(this);
            m11800d(this.f2166o);
        }
    }

    public void setChipEndPadding(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null && bVar.f7457o0 != f) {
            bVar.f7457o0 = f;
            bVar.invalidateSelf();
            bVar.m9142N();
        }
    }

    public void setChipEndPaddingResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9134V(bVar.f7458p0.getResources().getDimension(i));
        }
    }

    public void setChipIcon(Drawable drawable) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9133W(drawable);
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
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9133W(AppCompatResources.m7561a(bVar.f7458p0, i));
        }
    }

    public void setChipIconSize(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9132X(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9132X(bVar.f7458p0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9131Y(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            Context context = bVar.f7458p0;
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            bVar.m9131Y(context.getColorStateList(i));
        }
    }

    public void setChipIconVisible(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9130Z(bVar.f7458p0.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null && bVar.f7410A != f) {
            bVar.f7410A = f;
            bVar.invalidateSelf();
            bVar.m9142N();
        }
    }

    public void setChipMinHeightResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9129a0(bVar.f7458p0.getResources().getDimension(i));
        }
    }

    public void setChipStartPadding(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null && bVar.f7450h0 != f) {
            bVar.f7450h0 = f;
            bVar.invalidateSelf();
            bVar.m9142N();
        }
    }

    public void setChipStartPaddingResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9128b0(bVar.f7458p0.getResources().getDimension(i));
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9127c0(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            Context context = bVar.f7458p0;
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            bVar.m9127c0(context.getColorStateList(i));
        }
    }

    public void setChipStrokeWidth(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9126d0(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9126d0(bVar.f7458p0.getResources().getDimension(i));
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
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9125e0(drawable);
        }
        m11796h();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null && bVar.f7443a0 != charSequence) {
            BidiFormatter c = BidiFormatter.m7084c();
            bVar.f7443a0 = c.m7083d(charSequence, c.f13616c, true);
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

    public void setCloseIconEndPadding(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9124f0(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9124f0(bVar.f7458p0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9125e0(AppCompatResources.m7561a(bVar.f7458p0, i));
        }
        m11796h();
    }

    public void setCloseIconSize(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9123g0(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9123g0(bVar.f7458p0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9122h0(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9122h0(bVar.f7458p0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9120j0(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            Context context = bVar.f7458p0;
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            bVar.m9120j0(context.getColorStateList(i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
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
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            MaterialShapeDrawable.C5077b bVar2 = bVar.f19615a;
            if (bVar2.f19651o != f) {
                bVar2.f19651o = f;
                bVar.m3878B();
            }
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f2155d != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                ChipDrawable bVar = this.f2155d;
                if (bVar != null) {
                    bVar.f7427N0 = truncateAt;
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.f2164m = z;
        m11800d(this.f2166o);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(MotionSpec hVar) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.f7449g0 = hVar;
        }
    }

    public void setHideMotionSpecResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.f7449g0 = MotionSpec.m2301b(bVar.f7458p0, i);
        }
    }

    public void setIconEndPadding(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9118l0(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9118l0(bVar.f7458p0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9117m0(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9117m0(bVar.f7458p0.getResources().getDimension(i));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f2155d != null) {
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
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.f7431P0 = i;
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
        this.f2159h = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f2158g = onClickListener;
        m11796h();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9116n0(colorStateList);
        }
        if (!this.f2155d.f7424K0) {
            m11795i();
        }
    }

    public void setRippleColorResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            Context context = bVar.f7458p0;
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            bVar.m9116n0(context.getColorStateList(i));
            if (!this.f2155d.f7424K0) {
                m11795i();
            }
        }
    }

    @Override // tencent.p559r8.Shapeable
    public void setShapeAppearanceModel(ShapeAppearanceModel lVar) {
        ChipDrawable bVar = this.f2155d;
        bVar.f19615a.f19637a = lVar;
        bVar.invalidateSelf();
    }

    public void setShowMotionSpec(MotionSpec hVar) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.f7448f0 = hVar;
        }
    }

    public void setShowMotionSpecResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.f7448f0 = MotionSpec.m2301b(bVar.f7458p0, i);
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
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            super.setText(bVar.f7429O0 ? null : charSequence, bufferType);
            ChipDrawable bVar2 = this.f2155d;
            if (bVar2 != null) {
                bVar2.m9115o0(charSequence);
            }
        }
    }

    public void setTextAppearance(TextAppearance bVar) {
        ChipDrawable bVar2 = this.f2155d;
        if (bVar2 != null) {
            bVar2.f7464v0.m7406b(bVar, bVar2.f7458p0);
        }
        m11793k();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null && bVar.f7454l0 != f) {
            bVar.f7454l0 = f;
            bVar.invalidateSelf();
            bVar.m9142N();
        }
    }

    public void setTextEndPaddingResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9114p0(bVar.f7458p0.getResources().getDimension(i));
        }
    }

    public void setTextStartPadding(float f) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null && bVar.f7453k0 != f) {
            bVar.f7453k0 = f;
            bVar.invalidateSelf();
            bVar.m9142N();
        }
    }

    public void setTextStartPaddingResource(int i) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9113q0(bVar.f7458p0.getResources().getDimension(i));
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.chipStyle);
    }

    public void setCloseIconVisible(boolean z) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9119k0(z);
        }
        m11796h();
    }

    public Chip(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755759), attributeSet, i);
        this.f2168q = new Rect();
        this.f2169r = new RectF();
        this.f2170s = new C0377a();
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            } else if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        ChipDrawable bVar = new ChipDrawable(context2, attributeSet, i, 2131755759);
        Context context3 = bVar.f7458p0;
        int[] iArr = C5582a.f21247i;
        TypedArray d = ThemeEnforcement.m7401d(context3, attributeSet, iArr, i, 2131755759, new int[0]);
        bVar.f7433Q0 = d.hasValue(37);
        ColorStateList M = AnimatorSetCompat.m2368M(bVar.f7458p0, d, 24);
        if (bVar.f7467y != M) {
            bVar.f7467y = M;
            bVar.onStateChange(bVar.getState());
        }
        bVar.m9136T(AnimatorSetCompat.m2368M(bVar.f7458p0, d, 11));
        bVar.m9129a0(d.getDimension(19, 0.0f));
        if (d.hasValue(12)) {
            bVar.m9135U(d.getDimension(12, 0.0f));
        }
        bVar.m9127c0(AnimatorSetCompat.m2368M(bVar.f7458p0, d, 22));
        bVar.m9126d0(d.getDimension(23, 0.0f));
        bVar.m9116n0(AnimatorSetCompat.m2368M(bVar.f7458p0, d, 36));
        bVar.m9115o0(d.getText(5));
        TextAppearance V = AnimatorSetCompat.m2359V(bVar.f7458p0, d, 0);
        V.f16199k = d.getDimension(1, V.f16199k);
        bVar.f7464v0.m7406b(V, bVar.f7458p0);
        int i2 = d.getInt(3, 0);
        if (i2 == 1) {
            bVar.f7427N0 = TextUtils.TruncateAt.START;
        } else if (i2 == 2) {
            bVar.f7427N0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i2 == 3) {
            bVar.f7427N0 = TextUtils.TruncateAt.END;
        }
        bVar.m9130Z(d.getBoolean(18, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") == null || attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") != null)) {
            bVar.m9130Z(d.getBoolean(15, false));
        }
        bVar.m9133W(AnimatorSetCompat.m2363R(bVar.f7458p0, d, 14));
        if (d.hasValue(17)) {
            bVar.m9131Y(AnimatorSetCompat.m2368M(bVar.f7458p0, d, 17));
        }
        bVar.m9132X(d.getDimension(16, -1.0f));
        bVar.m9119k0(d.getBoolean(31, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") == null || attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") != null)) {
            bVar.m9119k0(d.getBoolean(26, false));
        }
        bVar.m9125e0(AnimatorSetCompat.m2363R(bVar.f7458p0, d, 25));
        bVar.m9120j0(AnimatorSetCompat.m2368M(bVar.f7458p0, d, 30));
        bVar.m9123g0(d.getDimension(28, 0.0f));
        bVar.m9140P(d.getBoolean(6, false));
        bVar.m9137S(d.getBoolean(10, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") == null || attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") != null)) {
            bVar.m9137S(d.getBoolean(8, false));
        }
        bVar.m9139Q(AnimatorSetCompat.m2363R(bVar.f7458p0, d, 7));
        if (d.hasValue(9)) {
            bVar.m9138R(AnimatorSetCompat.m2368M(bVar.f7458p0, d, 9));
        }
        bVar.f7448f0 = MotionSpec.m2302a(bVar.f7458p0, d, 39);
        bVar.f7449g0 = MotionSpec.m2302a(bVar.f7458p0, d, 33);
        bVar.m9128b0(d.getDimension(21, 0.0f));
        bVar.m9117m0(d.getDimension(35, 0.0f));
        bVar.m9118l0(d.getDimension(34, 0.0f));
        bVar.m9113q0(d.getDimension(41, 0.0f));
        bVar.m9114p0(d.getDimension(40, 0.0f));
        bVar.m9122h0(d.getDimension(29, 0.0f));
        bVar.m9124f0(d.getDimension(27, 0.0f));
        bVar.m9134V(d.getDimension(13, 0.0f));
        bVar.f7431P0 = d.getDimensionPixelSize(4, Integer.MAX_VALUE);
        d.recycle();
        ThemeEnforcement.m7404a(context2, attributeSet, i, 2131755759);
        ThemeEnforcement.m7403b(context2, attributeSet, iArr, i, 2131755759, new int[0]);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, 2131755759);
        this.f2164m = obtainStyledAttributes.getBoolean(32, false);
        this.f2166o = (int) Math.ceil(obtainStyledAttributes.getDimension(20, (float) Math.ceil(AnimatorSetCompat.m2380A(getContext(), 48))));
        obtainStyledAttributes.recycle();
        setChipDrawable(bVar);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        bVar.m3863p(getElevation());
        ThemeEnforcement.m7404a(context2, attributeSet, i, 2131755759);
        ThemeEnforcement.m7403b(context2, attributeSet, iArr, i, 2131755759, new int[0]);
        TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, i, 2131755759);
        boolean hasValue = obtainStyledAttributes2.hasValue(37);
        obtainStyledAttributes2.recycle();
        this.f2167p = new C0378b(this);
        m11796h();
        if (!hasValue) {
            setOutlineProvider(new tencent.p123d8.Chip(this));
        }
        setChecked(this.f2160i);
        setText(bVar.f7430P);
        setEllipsize(bVar.f7427N0);
        m11793k();
        if (!this.f2155d.f7429O0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m11794j();
        if (this.f2164m) {
            setMinHeight(this.f2166o);
        }
        this.f2165n = getLayoutDirection();
    }

    public void setCheckedIconVisible(boolean z) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9137S(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.m9130Z(z);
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
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.f7464v0.m7406b(new TextAppearance(bVar.f7458p0, i), bVar.f7458p0);
        }
        m11793k();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        ChipDrawable bVar = this.f2155d;
        if (bVar != null) {
            bVar.f7464v0.m7406b(new TextAppearance(bVar.f7458p0, i), bVar.f7458p0);
        }
        m11793k();
    }
}
