package androidx.appcompat.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.text.AllCapsTransformationMethod;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: a */
    public static final Property<SwitchCompat, Float> f1293a = new Property<SwitchCompat, Float>(Float.class, "thumbPos") { // from class: androidx.appcompat.widget.SwitchCompat.1
        /* renamed from: a */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f1333z);
        }

        /* renamed from: a */
        public void set(SwitchCompat switchCompat, Float f) {
            switchCompat.setThumbPosition(f.floatValue());
        }
    };

    /* renamed from: b */
    public static final int[] f1294b = {16842912};

    /* renamed from: A */
    public int f1295A;

    /* renamed from: B */
    public int f1296B;

    /* renamed from: C */
    public int f1297C;

    /* renamed from: D */
    public int f1298D;

    /* renamed from: E */
    public int f1299E;

    /* renamed from: F */
    public int f1300F;

    /* renamed from: G */
    public int f1301G;

    /* renamed from: H */
    public final TextPaint f1302H;

    /* renamed from: I */
    public ColorStateList f1303I;

    /* renamed from: J */
    public Layout f1304J;

    /* renamed from: K */
    public Layout f1305K;

    /* renamed from: L */
    public TransformationMethod f1306L;

    /* renamed from: M */
    public ObjectAnimator f1307M;

    /* renamed from: N */
    public final AppCompatTextHelper f1308N;

    /* renamed from: O */
    public final Rect f1309O;

    /* renamed from: c */
    public Drawable f1310c;

    /* renamed from: d */
    public ColorStateList f1311d;

    /* renamed from: e */
    public PorterDuff.Mode f1312e;

    /* renamed from: f */
    public boolean f1313f;

    /* renamed from: g */
    public boolean f1314g;

    /* renamed from: h */
    public Drawable f1315h;

    /* renamed from: i */
    public ColorStateList f1316i;

    /* renamed from: j */
    public PorterDuff.Mode f1317j;

    /* renamed from: k */
    public boolean f1318k;

    /* renamed from: l */
    public boolean f1319l;

    /* renamed from: m */
    public int f1320m;

    /* renamed from: n */
    public int f1321n;

    /* renamed from: o */
    public int f1322o;

    /* renamed from: p */
    public boolean f1323p;

    /* renamed from: q */
    public CharSequence f1324q;

    /* renamed from: r */
    public CharSequence f1325r;

    /* renamed from: s */
    public boolean f1326s;

    /* renamed from: t */
    public int f1327t;

    /* renamed from: u */
    public int f1328u;

    /* renamed from: v */
    public float f1329v;

    /* renamed from: w */
    public float f1330w;

    /* renamed from: x */
    public VelocityTracker f1331x;

    /* renamed from: y */
    public int f1332y;

    /* renamed from: z */
    public float f1333z;

    public SwitchCompat(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static float m41710a(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    private boolean getTargetCheckedState() {
        return this.f1333z > 0.5f;
    }

    private int getThumbOffset() {
        float f;
        if (ViewUtils.m41570a(this)) {
            f = 1.0f - this.f1333z;
        } else {
            f = this.f1333z;
        }
        return (int) ((f * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Rect rect;
        Drawable drawable = this.f1315h;
        if (drawable == null) {
            return 0;
        }
        Rect rect2 = this.f1309O;
        drawable.getPadding(rect2);
        Drawable drawable2 = this.f1310c;
        if (drawable2 != null) {
            rect = DrawableUtils.m41916d(drawable2);
        } else {
            rect = DrawableUtils.f1078c;
        }
        return ((((this.f1295A - this.f1297C) - rect2.left) - rect2.right) - rect.left) - rect.right;
    }

    /* renamed from: a */
    public void m41708a(Context context, int i) {
        TintTypedArray a = TintTypedArray.m41681a(context, i, C0072R.styleable.TextAppearance);
        ColorStateList a2 = a.m41686a(C0072R.styleable.TextAppearance_android_textColor);
        if (a2 != null) {
            this.f1303I = a2;
        } else {
            this.f1303I = getTextColors();
        }
        int c = a.m41673c(C0072R.styleable.TextAppearance_android_textSize, 0);
        if (c != 0) {
            float f = c;
            if (f != this.f1302H.getTextSize()) {
                this.f1302H.setTextSize(f);
                requestLayout();
            }
        }
        m41709a(a.m41671d(C0072R.styleable.TextAppearance_android_typeface, -1), a.m41671d(C0072R.styleable.TextAppearance_android_textStyle, -1));
        if (a.m41682a(C0072R.styleable.TextAppearance_textAllCaps, false)) {
            this.f1306L = new AllCapsTransformationMethod(getContext());
        } else {
            this.f1306L = null;
        }
        a.m41678b();
    }

    /* renamed from: b */
    public final void m41703b() {
        if (this.f1315h == null) {
            return;
        }
        if (this.f1318k || this.f1319l) {
            this.f1315h = DrawableCompat.m39953i(this.f1315h).mutate();
            if (this.f1318k) {
                DrawableCompat.m39966a(this.f1315h, this.f1316i);
            }
            if (this.f1319l) {
                DrawableCompat.m39963a(this.f1315h, this.f1317j);
            }
            if (this.f1315h.isStateful()) {
                this.f1315h.setState(getDrawableState());
            }
        }
    }

    /* renamed from: c */
    public final void m41701c() {
        ObjectAnimator objectAnimator = this.f1307M;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* renamed from: d */
    public final void m41700d() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence = this.f1325r;
            if (charSequence == null) {
                charSequence = getResources().getString(C0072R.string.abc_capital_off);
            }
            ViewCompat.m39633a(this, charSequence);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Rect rect;
        int i;
        int i2;
        Rect rect2 = this.f1309O;
        int i3 = this.f1298D;
        int i4 = this.f1299E;
        int i5 = this.f1300F;
        int i6 = this.f1301G;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.f1310c;
        if (drawable != null) {
            rect = DrawableUtils.m41916d(drawable);
        } else {
            rect = DrawableUtils.f1078c;
        }
        Drawable drawable2 = this.f1315h;
        if (drawable2 != null) {
            drawable2.getPadding(rect2);
            int i7 = rect2.left;
            thumbOffset += i7;
            if (rect != null) {
                int i8 = rect.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = rect.top;
                int i10 = rect2.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = rect.right;
                int i12 = rect2.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = rect.bottom;
                int i14 = rect2.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                    this.f1315h.setBounds(i3, i, i5, i2);
                }
            } else {
                i = i4;
            }
            i2 = i6;
            this.f1315h.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.f1310c;
        if (drawable3 != null) {
            drawable3.getPadding(rect2);
            int i15 = thumbOffset - rect2.left;
            int i16 = thumbOffset + this.f1297C + rect2.right;
            this.f1310c.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                DrawableCompat.m39967a(background, i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        if (Build.VERSION.SDK_INT >= 21) {
            super.drawableHotspotChanged(f, f2);
        }
        Drawable drawable = this.f1310c;
        if (drawable != null) {
            DrawableCompat.m39969a(drawable, f, f2);
        }
        Drawable drawable2 = this.f1315h;
        if (drawable2 != null) {
            DrawableCompat.m39969a(drawable2, f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1310c;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f1315h;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m41699e() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence = this.f1324q;
            if (charSequence == null) {
                charSequence = getResources().getString(C0072R.string.abc_capital_on);
            }
            ViewCompat.m39633a(this, charSequence);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!ViewUtils.m41570a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f1295A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f1322o : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (ViewUtils.m41570a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f1295A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f1322o : compoundPaddingRight;
    }

    public boolean getShowText() {
        return this.f1326s;
    }

    public boolean getSplitTrack() {
        return this.f1323p;
    }

    public int getSwitchMinWidth() {
        return this.f1321n;
    }

    public int getSwitchPadding() {
        return this.f1322o;
    }

    public CharSequence getTextOff() {
        return this.f1325r;
    }

    public CharSequence getTextOn() {
        return this.f1324q;
    }

    public Drawable getThumbDrawable() {
        return this.f1310c;
    }

    public int getThumbTextPadding() {
        return this.f1320m;
    }

    @Nullable
    public ColorStateList getThumbTintList() {
        return this.f1311d;
    }

    @Nullable
    public PorterDuff.Mode getThumbTintMode() {
        return this.f1312e;
    }

    public Drawable getTrackDrawable() {
        return this.f1315h;
    }

    @Nullable
    public ColorStateList getTrackTintList() {
        return this.f1316i;
    }

    @Nullable
    public PorterDuff.Mode getTrackTintMode() {
        return this.f1317j;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1310c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1315h;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f1307M;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.f1307M.end();
            this.f1307M = null;
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            CompoundButton.mergeDrawableStates(onCreateDrawableState, f1294b);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        Rect rect = this.f1309O;
        Drawable drawable = this.f1315h;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i2 = this.f1299E;
        int i3 = this.f1301G;
        int i4 = i2 + rect.top;
        int i5 = i3 - rect.bottom;
        Drawable drawable2 = this.f1310c;
        if (drawable != null) {
            if (!this.f1323p || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect d = DrawableUtils.m41916d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += d.left;
                rect.right -= d.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.f1304J : this.f1305K;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f1303I;
            if (colorStateList != null) {
                this.f1302H.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f1302H.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                i = bounds.left + bounds.right;
            } else {
                i = getWidth();
            }
            canvas.translate((i / 2) - (layout.getWidth() / 2), ((i4 + i5) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f1324q : this.f1325r;
            if (!TextUtils.isEmpty(charSequence)) {
                CharSequence text = accessibilityNodeInfo.getText();
                if (TextUtils.isEmpty(text)) {
                    accessibilityNodeInfo.setText(charSequence);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(text);
                sb.append(' ');
                sb.append(charSequence);
                accessibilityNodeInfo.setText(sb);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        super.onLayout(z, i, i2, i3, i4);
        int i11 = 0;
        if (this.f1310c != null) {
            Rect rect = this.f1309O;
            Drawable drawable = this.f1315h;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect d = DrawableUtils.m41916d(this.f1310c);
            i5 = Math.max(0, d.left - rect.left);
            i11 = Math.max(0, d.right - rect.right);
        } else {
            i5 = 0;
        }
        if (ViewUtils.m41570a(this)) {
            i7 = getPaddingLeft() + i5;
            i6 = ((this.f1295A + i7) - i5) - i11;
        } else {
            i6 = (getWidth() - getPaddingRight()) - i11;
            i7 = (i6 - this.f1295A) + i5 + i11;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            i10 = this.f1296B;
            i9 = (((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2) - (i10 / 2);
        } else if (gravity != 80) {
            i9 = getPaddingTop();
            i10 = this.f1296B;
        } else {
            i8 = getHeight() - getPaddingBottom();
            i9 = i8 - this.f1296B;
            this.f1298D = i7;
            this.f1299E = i9;
            this.f1301G = i8;
            this.f1300F = i6;
        }
        i8 = i10 + i9;
        this.f1298D = i7;
        this.f1299E = i9;
        this.f1301G = i8;
        this.f1300F = i6;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        if (this.f1326s) {
            if (this.f1304J == null) {
                this.f1304J = m41705a(this.f1324q);
            }
            if (this.f1305K == null) {
                this.f1305K = m41705a(this.f1325r);
            }
        }
        Rect rect = this.f1309O;
        Drawable drawable = this.f1310c;
        int i5 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i4 = (this.f1310c.getIntrinsicWidth() - rect.left) - rect.right;
            i3 = this.f1310c.getIntrinsicHeight();
        } else {
            i4 = 0;
            i3 = 0;
        }
        this.f1297C = Math.max(this.f1326s ? Math.max(this.f1304J.getWidth(), this.f1305K.getWidth()) + (this.f1320m * 2) : 0, i4);
        Drawable drawable2 = this.f1315h;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i5 = this.f1315h.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i6 = rect.left;
        int i7 = rect.right;
        Drawable drawable3 = this.f1310c;
        if (drawable3 != null) {
            Rect d = DrawableUtils.m41916d(drawable3);
            i6 = Math.max(i6, d.left);
            i7 = Math.max(i7, d.right);
        }
        int max = Math.max(this.f1321n, (this.f1297C * 2) + i6 + i7);
        int max2 = Math.max(i5, i3);
        this.f1295A = max;
        this.f1296B = max2;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f1324q : this.f1325r;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
        if (r0 != 3) goto L43;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            android.view.VelocityTracker r0 = r6.f1331x
            r0.addMovement(r7)
            int r0 = r7.getActionMasked()
            r1 = 1
            if (r0 == 0) goto La1
            r2 = 2
            if (r0 == r1) goto L8d
            if (r0 == r2) goto L16
            r3 = 3
            if (r0 == r3) goto L8d
            goto Lbb
        L16:
            int r0 = r6.f1327t
            if (r0 == 0) goto Lbb
            if (r0 == r1) goto L59
            if (r0 == r2) goto L20
            goto Lbb
        L20:
            float r7 = r7.getX()
            int r0 = r6.getThumbScrollRange()
            float r2 = r6.f1329v
            float r2 = r7 - r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            if (r0 == 0) goto L34
            float r0 = (float) r0
            float r2 = r2 / r0
            goto L3f
        L34:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L3b
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L3f
        L3b:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
        L3f:
            boolean r0 = androidx.appcompat.widget.ViewUtils.m41570a(r6)
            if (r0 == 0) goto L46
            float r2 = -r2
        L46:
            float r0 = r6.f1333z
            float r0 = r0 + r2
            float r0 = m41710a(r0, r4, r3)
            float r2 = r6.f1333z
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L58
            r6.f1329v = r7
            r6.setThumbPosition(r0)
        L58:
            return r1
        L59:
            float r0 = r7.getX()
            float r3 = r7.getY()
            float r4 = r6.f1329v
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f1328u
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L7f
            float r4 = r6.f1330w
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f1328u
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto Lbb
        L7f:
            r6.f1327t = r2
            android.view.ViewParent r7 = r6.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
            r6.f1329v = r0
            r6.f1330w = r3
            return r1
        L8d:
            int r0 = r6.f1327t
            if (r0 != r2) goto L98
            r6.m41702b(r7)
            super.onTouchEvent(r7)
            return r1
        L98:
            r0 = 0
            r6.f1327t = r0
            android.view.VelocityTracker r0 = r6.f1331x
            r0.clear()
            goto Lbb
        La1:
            float r0 = r7.getX()
            float r2 = r7.getY()
            boolean r3 = r6.isEnabled()
            if (r3 == 0) goto Lbb
            boolean r3 = r6.m41711a(r0, r2)
            if (r3 == 0) goto Lbb
            r6.f1327t = r1
            r6.f1329v = r0
            r6.f1330w = r2
        Lbb:
            boolean r7 = super.onTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean isChecked = isChecked();
        if (isChecked) {
            m41699e();
        } else {
            m41700d();
        }
        if (getWindowToken() == null || !ViewCompat.m39666K(this)) {
            m41701c();
            setThumbPosition(isChecked ? 1.0f : 0.0f);
            return;
        }
        m41704a(isChecked);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m39188a(this, callback));
    }

    public void setShowText(boolean z) {
        if (this.f1326s != z) {
            this.f1326s = z;
            requestLayout();
        }
    }

    public void setSplitTrack(boolean z) {
        this.f1323p = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.f1321n = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.f1322o = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f1302H.getTypeface() != null && !this.f1302H.getTypeface().equals(typeface)) || (this.f1302H.getTypeface() == null && typeface != null)) {
            this.f1302H.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    public void setTextOff(CharSequence charSequence) {
        this.f1325r = charSequence;
        requestLayout();
        if (!isChecked()) {
            m41700d();
        }
    }

    public void setTextOn(CharSequence charSequence) {
        this.f1324q = charSequence;
        requestLayout();
        if (isChecked()) {
            m41699e();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1310c;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1310c = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.f1333z = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(AppCompatResources.m42475c(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.f1320m = i;
        requestLayout();
    }

    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        this.f1311d = colorStateList;
        this.f1313f = true;
        m41712a();
    }

    public void setThumbTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1312e = mode;
        this.f1314g = true;
        m41712a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1315h;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1315h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(AppCompatResources.m42475c(getContext(), i));
    }

    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        this.f1316i = colorStateList;
        this.f1318k = true;
        m41703b();
    }

    public void setTrackTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1317j = mode;
        this.f1319l = true;
        m41703b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1310c || drawable == this.f1315h;
    }

    public SwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0072R.attr.switchStyle);
    }

    public SwitchCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1311d = null;
        this.f1312e = null;
        this.f1313f = false;
        this.f1314g = false;
        this.f1316i = null;
        this.f1317j = null;
        this.f1318k = false;
        this.f1319l = false;
        this.f1331x = VelocityTracker.obtain();
        this.f1309O = new Rect();
        ThemeUtils.m41693a(this, getContext());
        this.f1302H = new TextPaint(1);
        Resources resources = getResources();
        this.f1302H.density = resources.getDisplayMetrics().density;
        TintTypedArray a = TintTypedArray.m41679a(context, attributeSet, C0072R.styleable.SwitchCompat, i, 0);
        ViewCompat.m39649a(this, context, C0072R.styleable.SwitchCompat, attributeSet, a.m41687a(), i, 0);
        this.f1310c = a.m41677b(C0072R.styleable.SwitchCompat_android_thumb);
        Drawable drawable = this.f1310c;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        this.f1315h = a.m41677b(C0072R.styleable.SwitchCompat_track);
        Drawable drawable2 = this.f1315h;
        if (drawable2 != null) {
            drawable2.setCallback(this);
        }
        this.f1324q = a.m41670e(C0072R.styleable.SwitchCompat_android_textOn);
        this.f1325r = a.m41670e(C0072R.styleable.SwitchCompat_android_textOff);
        this.f1326s = a.m41682a(C0072R.styleable.SwitchCompat_showText, true);
        this.f1320m = a.m41673c(C0072R.styleable.SwitchCompat_thumbTextPadding, 0);
        this.f1321n = a.m41673c(C0072R.styleable.SwitchCompat_switchMinWidth, 0);
        this.f1322o = a.m41673c(C0072R.styleable.SwitchCompat_switchPadding, 0);
        this.f1323p = a.m41682a(C0072R.styleable.SwitchCompat_splitTrack, false);
        ColorStateList a2 = a.m41686a(C0072R.styleable.SwitchCompat_thumbTint);
        if (a2 != null) {
            this.f1311d = a2;
            this.f1313f = true;
        }
        PorterDuff.Mode a3 = DrawableUtils.m41920a(a.m41671d(C0072R.styleable.SwitchCompat_thumbTintMode, -1), null);
        if (this.f1312e != a3) {
            this.f1312e = a3;
            this.f1314g = true;
        }
        if (this.f1313f || this.f1314g) {
            m41712a();
        }
        ColorStateList a4 = a.m41686a(C0072R.styleable.SwitchCompat_trackTint);
        if (a4 != null) {
            this.f1316i = a4;
            this.f1318k = true;
        }
        PorterDuff.Mode a5 = DrawableUtils.m41920a(a.m41671d(C0072R.styleable.SwitchCompat_trackTintMode, -1), null);
        if (this.f1317j != a5) {
            this.f1317j = a5;
            this.f1319l = true;
        }
        if (this.f1318k || this.f1319l) {
            m41703b();
        }
        int g = a.m41665g(C0072R.styleable.SwitchCompat_switchTextAppearance, 0);
        if (g != 0) {
            m41708a(context, g);
        }
        this.f1308N = new AppCompatTextHelper(this);
        this.f1308N.m41986a(attributeSet, i);
        a.m41678b();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f1328u = viewConfiguration.getScaledTouchSlop();
        this.f1332y = viewConfiguration.getScaledMinimumFlingVelocity();
        refreshDrawableState();
        setChecked(isChecked());
    }

    /* renamed from: b */
    public final void m41702b(MotionEvent motionEvent) {
        boolean z;
        this.f1327t = 0;
        boolean z2 = true;
        boolean z3 = motionEvent.getAction() == 1 && isEnabled();
        boolean isChecked = isChecked();
        if (z3) {
            this.f1331x.computeCurrentVelocity(1000);
            float xVelocity = this.f1331x.getXVelocity();
            if (Math.abs(xVelocity) > this.f1332y) {
                if (!ViewUtils.m41570a(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                    z2 = false;
                }
                z = z2;
            } else {
                z = getTargetCheckedState();
            }
        } else {
            z = isChecked;
        }
        if (z != isChecked) {
            playSoundEffect(0);
        }
        setChecked(z);
        m41706a(motionEvent);
    }

    /* renamed from: a */
    public final void m41709a(int i, int i2) {
        Typeface typeface;
        if (i == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i != 2) {
            typeface = i != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        m41707a(typeface, i2);
    }

    /* renamed from: a */
    public void m41707a(Typeface typeface, int i) {
        Typeface typeface2;
        float f = 0.0f;
        boolean z = false;
        if (i > 0) {
            if (typeface == null) {
                typeface2 = Typeface.defaultFromStyle(i);
            } else {
                typeface2 = Typeface.create(typeface, i);
            }
            setSwitchTypeface(typeface2);
            int i2 = (~(typeface2 != null ? typeface2.getStyle() : 0)) & i;
            TextPaint textPaint = this.f1302H;
            if ((i2 & 1) != 0) {
                z = true;
            }
            textPaint.setFakeBoldText(z);
            TextPaint textPaint2 = this.f1302H;
            if ((i2 & 2) != 0) {
                f = -0.25f;
            }
            textPaint2.setTextSkewX(f);
            return;
        }
        this.f1302H.setFakeBoldText(false);
        this.f1302H.setTextSkewX(0.0f);
        setSwitchTypeface(typeface);
    }

    /* renamed from: a */
    public final void m41712a() {
        if (this.f1310c == null) {
            return;
        }
        if (this.f1313f || this.f1314g) {
            this.f1310c = DrawableCompat.m39953i(this.f1310c).mutate();
            if (this.f1313f) {
                DrawableCompat.m39966a(this.f1310c, this.f1311d);
            }
            if (this.f1314g) {
                DrawableCompat.m39963a(this.f1310c, this.f1312e);
            }
            if (this.f1310c.isStateful()) {
                this.f1310c.setState(getDrawableState());
            }
        }
    }

    /* renamed from: a */
    public final Layout m41705a(CharSequence charSequence) {
        TransformationMethod transformationMethod = this.f1306L;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, this);
        }
        CharSequence charSequence2 = charSequence;
        TextPaint textPaint = this.f1302H;
        return new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* renamed from: a */
    public final boolean m41711a(float f, float f2) {
        if (this.f1310c == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f1310c.getPadding(this.f1309O);
        int i = this.f1299E;
        int i2 = this.f1328u;
        int i3 = i - i2;
        int i4 = (this.f1298D + thumbOffset) - i2;
        Rect rect = this.f1309O;
        return f > ((float) i4) && f < ((float) ((((this.f1297C + i4) + rect.left) + rect.right) + i2)) && f2 > ((float) i3) && f2 < ((float) (this.f1301G + i2));
    }

    /* renamed from: a */
    public final void m41706a(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.onTouchEvent(obtain);
        obtain.recycle();
    }

    /* renamed from: a */
    public final void m41704a(boolean z) {
        this.f1307M = ObjectAnimator.ofFloat(this, f1293a, z ? 1.0f : 0.0f);
        this.f1307M.setDuration(250L);
        if (Build.VERSION.SDK_INT >= 18) {
            this.f1307M.setAutoCancel(true);
        }
        this.f1307M.start();
    }
}
