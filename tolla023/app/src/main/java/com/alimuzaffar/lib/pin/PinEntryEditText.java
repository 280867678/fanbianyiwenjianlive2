package com.alimuzaffar.lib.pin;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.C0464b;
import p006b.p028g.p038l.C1158w;

/* loaded from: classes.dex */
public class PinEntryEditText extends AppCompatEditText {

    /* renamed from: A */
    protected boolean f13583A;

    /* renamed from: B */
    protected ColorStateList f13584B;

    /* renamed from: C */
    protected int[][] f13585C;

    /* renamed from: D */
    protected int[] f13586D;

    /* renamed from: G */
    protected ColorStateList f13587G;

    /* renamed from: d */
    protected String f13588d;

    /* renamed from: e */
    protected StringBuilder f13589e;

    /* renamed from: f */
    protected String f13590f;

    /* renamed from: g */
    protected int f13591g;

    /* renamed from: h */
    protected float f13592h;

    /* renamed from: i */
    protected float f13593i;

    /* renamed from: j */
    protected float f13594j;

    /* renamed from: k */
    protected float f13595k;

    /* renamed from: l */
    protected int f13596l;

    /* renamed from: m */
    protected RectF[] f13597m;

    /* renamed from: n */
    protected float[] f13598n;

    /* renamed from: o */
    protected Paint f13599o;

    /* renamed from: p */
    protected Paint f13600p;

    /* renamed from: q */
    protected Paint f13601q;

    /* renamed from: r */
    protected Drawable f13602r;

    /* renamed from: s */
    protected Rect f13603s;

    /* renamed from: t */
    protected boolean f13604t;

    /* renamed from: u */
    protected View.OnClickListener f13605u;

    /* renamed from: v */
    protected AbstractC3328i f13606v;

    /* renamed from: w */
    protected float f13607w;

    /* renamed from: x */
    protected float f13608x;

    /* renamed from: y */
    protected Paint f13609y;

    /* renamed from: z */
    protected boolean f13610z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$a */
    /* loaded from: classes.dex */
    public class ActionMode$CallbackC3320a implements ActionMode.Callback {
        ActionMode$CallbackC3320a() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC3321b implements View.OnClickListener {
        View$OnClickListenerC3321b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PinEntryEditText pinEntryEditText = PinEntryEditText.this;
            pinEntryEditText.setSelection(pinEntryEditText.mo27601getText().length());
            View.OnClickListener onClickListener = PinEntryEditText.this.f13605u;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$c */
    /* loaded from: classes.dex */
    public class View$OnLongClickListenerC3322c implements View.OnLongClickListener {
        View$OnLongClickListenerC3322c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            PinEntryEditText pinEntryEditText = PinEntryEditText.this;
            pinEntryEditText.setSelection(pinEntryEditText.mo27601getText().length());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$d */
    /* loaded from: classes.dex */
    public class C3323d implements ValueAnimator.AnimatorUpdateListener {
        C3323d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PinEntryEditText.this.f13600p.setTextSize(((Float) valueAnimator.getAnimatedValue()).floatValue());
            PinEntryEditText.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$e */
    /* loaded from: classes.dex */
    public class C3324e implements Animator.AnimatorListener {
        C3324e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PinEntryEditText pinEntryEditText = PinEntryEditText.this;
            pinEntryEditText.f13606v.m15572a(pinEntryEditText.mo27601getText());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$f */
    /* loaded from: classes.dex */
    public class C3325f implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ int f13616a;

        C3325f(int i) {
            this.f13616a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PinEntryEditText.this.f13598n[this.f13616a] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            PinEntryEditText.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$g */
    /* loaded from: classes.dex */
    public class C3326g implements ValueAnimator.AnimatorUpdateListener {
        C3326g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PinEntryEditText.this.f13600p.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$h */
    /* loaded from: classes.dex */
    public class C3327h implements Animator.AnimatorListener {
        C3327h() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PinEntryEditText pinEntryEditText = PinEntryEditText.this;
            pinEntryEditText.f13606v.m15572a(pinEntryEditText.mo27601getText());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$i */
    /* loaded from: classes.dex */
    public interface AbstractC3328i {
        /* renamed from: a */
        void m15572a(CharSequence charSequence);
    }

    public PinEntryEditText(Context context) {
        super(context);
        this.f13588d = null;
        this.f13589e = null;
        this.f13590f = null;
        this.f13591g = 0;
        this.f13592h = 24.0f;
        this.f13594j = 4.0f;
        this.f13595k = 8.0f;
        this.f13596l = 4;
        this.f13603s = new Rect();
        this.f13604t = false;
        this.f13606v = null;
        this.f13607w = 1.0f;
        this.f13608x = 2.0f;
        this.f13610z = false;
        this.f13583A = false;
        this.f13585C = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f13586D = new int[]{-16711936, -65536, -16777216, -7829368};
        this.f13587G = new ColorStateList(this.f13585C, this.f13586D);
    }

    public PinEntryEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13588d = null;
        this.f13589e = null;
        this.f13590f = null;
        this.f13591g = 0;
        this.f13592h = 24.0f;
        this.f13594j = 4.0f;
        this.f13595k = 8.0f;
        this.f13596l = 4;
        this.f13603s = new Rect();
        this.f13604t = false;
        this.f13606v = null;
        this.f13607w = 1.0f;
        this.f13608x = 2.0f;
        this.f13610z = false;
        this.f13583A = false;
        this.f13585C = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f13586D = new int[]{-16711936, -65536, -16777216, -7829368};
        this.f13587G = new ColorStateList(this.f13585C, this.f13586D);
        m15575d(context, attributeSet);
    }

    public PinEntryEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13588d = null;
        this.f13589e = null;
        this.f13590f = null;
        this.f13591g = 0;
        this.f13592h = 24.0f;
        this.f13594j = 4.0f;
        this.f13595k = 8.0f;
        this.f13596l = 4;
        this.f13603s = new Rect();
        this.f13604t = false;
        this.f13606v = null;
        this.f13607w = 1.0f;
        this.f13608x = 2.0f;
        this.f13610z = false;
        this.f13583A = false;
        this.f13585C = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f13586D = new int[]{-16711936, -65536, -16777216, -7829368};
        this.f13587G = new ColorStateList(this.f13585C, this.f13586D);
        m15575d(context, attributeSet);
    }

    /* renamed from: a */
    private void m15578a(CharSequence charSequence, int i) {
        float[] fArr = this.f13598n;
        fArr[i] = this.f13597m[i].bottom - this.f13595k;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr[i] + getPaint().getTextSize(), this.f13598n[i]);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(new OvershootInterpolator());
        ofFloat.addUpdateListener(new C3325f(i));
        this.f13600p.setAlpha(255);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(new C3326g());
        AnimatorSet animatorSet = new AnimatorSet();
        if (charSequence.length() == this.f13596l && this.f13606v != null) {
            animatorSet.addListener(new C3327h());
        }
        animatorSet.playTogether(ofFloat, ofInt);
        animatorSet.start();
    }

    /* renamed from: b */
    private void m15577b() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, getPaint().getTextSize());
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator(new OvershootInterpolator());
        ofFloat.addUpdateListener(new C3323d());
        if (mo27601getText().length() == this.f13596l && this.f13606v != null) {
            ofFloat.addListener(new C3324e());
        }
        ofFloat.start();
    }

    /* renamed from: c */
    private int m15576c(int... iArr) {
        return this.f13587G.getColorForState(iArr, -7829368);
    }

    /* renamed from: d */
    private void m15575d(Context context, AttributeSet attributeSet) {
        float f = context.getResources().getDisplayMetrics().density;
        this.f13607w *= f;
        this.f13608x *= f;
        this.f13592h *= f;
        this.f13595k = f * this.f13595k;
        boolean z = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3331c.f13627F, 0, 0);
        try {
            TypedValue typedValue = new TypedValue();
            obtainStyledAttributes.getValue(C3331c.f13628G, typedValue);
            this.f13591g = typedValue.data;
            this.f13588d = obtainStyledAttributes.getString(C3331c.f13631J);
            this.f13590f = obtainStyledAttributes.getString(C3331c.f13636O);
            this.f13607w = obtainStyledAttributes.getDimension(C3331c.f13634M, this.f13607w);
            this.f13608x = obtainStyledAttributes.getDimension(C3331c.f13635N, this.f13608x);
            this.f13592h = obtainStyledAttributes.getDimension(C3331c.f13632K, this.f13592h);
            this.f13595k = obtainStyledAttributes.getDimension(C3331c.f13637P, this.f13595k);
            this.f13604t = obtainStyledAttributes.getBoolean(C3331c.f13630I, this.f13604t);
            this.f13602r = obtainStyledAttributes.getDrawable(C3331c.f13629H);
            ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(C3331c.f13633L);
            if (colorStateList != null) {
                this.f13587G = colorStateList;
            }
            obtainStyledAttributes.recycle();
            this.f13599o = new Paint(getPaint());
            this.f13600p = new Paint(getPaint());
            this.f13601q = new Paint(getPaint());
            Paint paint = new Paint(getPaint());
            this.f13609y = paint;
            paint.setStrokeWidth(this.f13607w);
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(C3329a.f13620a, typedValue2, true);
            this.f13586D[0] = typedValue2.data;
            int i = -7829368;
            this.f13586D[1] = isInEditMode() ? -7829368 : C0464b.m25682b(context, C3330b.f13621a);
            if (!isInEditMode()) {
                i = C0464b.m25682b(context, C3330b.f13621a);
            }
            this.f13586D[2] = i;
            setBackgroundResource(0);
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLength", 4);
            this.f13596l = attributeIntValue;
            this.f13594j = attributeIntValue;
            super.setCustomSelectionActionModeCallback(new ActionMode$CallbackC3320a());
            super.setOnClickListener(new View$OnClickListenerC3321b());
            super.setOnLongClickListener(new View$OnLongClickListenerC3322c());
            if (((getInputType() & 128) == 128 && TextUtils.isEmpty(this.f13588d)) || ((getInputType() & 16) == 16 && TextUtils.isEmpty(this.f13588d))) {
                this.f13588d = "●";
            }
            if (!TextUtils.isEmpty(this.f13588d)) {
                this.f13589e = getMaskChars();
            }
            getPaint().getTextBounds("|", 0, 1, this.f13603s);
            if (this.f13591g > -1) {
                z = true;
            }
            this.f13610z = z;
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    private CharSequence getFullText() {
        return TextUtils.isEmpty(this.f13588d) ? mo27601getText() : getMaskChars();
    }

    private StringBuilder getMaskChars() {
        if (this.f13589e == null) {
            this.f13589e = new StringBuilder();
        }
        int length = mo27601getText().length();
        while (this.f13589e.length() != length) {
            if (this.f13589e.length() < length) {
                this.f13589e.append(this.f13588d);
            } else {
                StringBuilder sb = this.f13589e;
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        return this.f13589e;
    }

    private void setCustomTypeface(Typeface typeface) {
        Paint paint = this.f13599o;
        if (paint != null) {
            paint.setTypeface(typeface);
            this.f13600p.setTypeface(typeface);
            this.f13601q.setTypeface(typeface);
            this.f13609y.setTypeface(typeface);
        }
    }

    /* renamed from: e */
    protected void m15574e(boolean z) {
        Paint paint;
        int m15576c;
        if (this.f13583A) {
            paint = this.f13609y;
            m15576c = m15576c(16842914);
        } else if (isFocused()) {
            this.f13609y.setStrokeWidth(this.f13608x);
            this.f13609y.setColor(m15576c(16842908));
            if (!z) {
                return;
            }
            paint = this.f13609y;
            m15576c = m15576c(16842913);
        } else {
            this.f13609y.setStrokeWidth(this.f13607w);
            paint = this.f13609y;
            m15576c = m15576c(-16842908);
        }
        paint.setColor(m15576c);
    }

    /* renamed from: f */
    protected void m15573f(boolean z, boolean z2) {
        if (this.f13583A) {
            this.f13602r.setState(new int[]{16842914});
        } else if (!isFocused()) {
            if (z) {
                this.f13602r.setState(new int[]{-16842908, 16842912});
            } else {
                this.f13602r.setState(new int[]{-16842908});
            }
        } else {
            this.f13602r.setState(new int[]{16842908});
            if (z2) {
                this.f13602r.setState(new int[]{16842908, 16842913});
            } else if (!z) {
            } else {
                this.f13602r.setState(new int[]{16842908, 16842912});
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        int i;
        float f2;
        float f3;
        Paint paint;
        CharSequence fullText = getFullText();
        int length = fullText.length();
        float[] fArr = new float[length];
        getPaint().getTextWidths(fullText, 0, length, fArr);
        String str = this.f13590f;
        float f4 = 0.0f;
        if (str != null) {
            int length2 = str.length();
            float[] fArr2 = new float[length2];
            getPaint().getTextWidths(this.f13590f, fArr2);
            for (int i2 = 0; i2 < length2; i2++) {
                f4 += fArr2[i2];
            }
            f = f4;
        } else {
            f = 0.0f;
        }
        int i3 = 0;
        while (i3 < this.f13594j) {
            boolean z = true;
            if (this.f13602r != null) {
                m15573f(i3 < length, i3 == length);
                Drawable drawable = this.f13602r;
                RectF[] rectFArr = this.f13597m;
                drawable.setBounds((int) rectFArr[i3].left, (int) rectFArr[i3].top, (int) rectFArr[i3].right, (int) rectFArr[i3].bottom);
                this.f13602r.draw(canvas);
            }
            float f5 = this.f13597m[i3].left + (this.f13593i / 2.0f);
            if (length > i3) {
                if (!this.f13610z || i3 != length - 1) {
                    i = i3 + 1;
                    f2 = f5 - (fArr[i3] / 2.0f);
                    f3 = this.f13598n[i3];
                    paint = this.f13599o;
                } else {
                    i = i3 + 1;
                    f2 = f5 - (fArr[i3] / 2.0f);
                    f3 = this.f13598n[i3];
                    paint = this.f13600p;
                }
                canvas.drawText(fullText, i3, i, f2, f3, paint);
            } else {
                String str2 = this.f13590f;
                if (str2 != null) {
                    canvas.drawText(str2, f5 - (f / 2.0f), this.f13598n[i3], this.f13601q);
                }
            }
            if (this.f13602r == null) {
                if (i3 > length) {
                    z = false;
                }
                m15574e(z);
                RectF[] rectFArr2 = this.f13597m;
                canvas.drawLine(rectFArr2[i3].left, rectFArr2[i3].top, rectFArr2[i3].right, rectFArr2[i3].bottom, this.f13609y);
            }
            i3++;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        int paddingLeft;
        int size;
        if (!this.f13604t) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            if (mode2 != 1073741824) {
                if (mode != Integer.MIN_VALUE) {
                    if (mode2 != Integer.MIN_VALUE) {
                        paddingLeft = getPaddingLeft() + getPaddingRight() + getSuggestedMinimumWidth();
                        float f = this.f13594j;
                        size = (int) ((paddingLeft - (f - (this.f13592h * 1.0f))) / f);
                        setMeasuredDimension(EditText.resolveSizeAndState(paddingLeft, i, 1), EditText.resolveSizeAndState(size, i2, 0));
                    }
                }
            }
            size = View.MeasureSpec.getSize(i2);
            float f2 = this.f13594j;
            paddingLeft = (int) ((size * f2) + ((this.f13592h * f2) - 1.0f));
            setMeasuredDimension(EditText.resolveSizeAndState(paddingLeft, i, 1), EditText.resolveSizeAndState(size, i2, 0));
        }
        paddingLeft = View.MeasureSpec.getSize(i);
        float f3 = this.f13594j;
        size = (int) ((paddingLeft - (f3 - (this.f13592h * 1.0f))) / f3);
        setMeasuredDimension(EditText.resolveSizeAndState(paddingLeft, i, 1), EditText.resolveSizeAndState(size, i2, 0));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        float f;
        int m22634G;
        super.onSizeChanged(i, i2, i3, i4);
        ColorStateList textColors = getTextColors();
        this.f13584B = textColors;
        if (textColors != null) {
            this.f13600p.setColor(textColors.getDefaultColor());
            this.f13599o.setColor(this.f13584B.getDefaultColor());
            this.f13601q.setColor(getCurrentHintTextColor());
        }
        int width = (getWidth() - C1158w.m22636F(this)) - C1158w.m22634G(this);
        float f2 = this.f13592h;
        float f3 = width;
        if (f2 < 0.0f) {
            f = f3 / ((this.f13594j * 2.0f) - 1.0f);
        } else {
            float f4 = this.f13594j;
            f = (f3 - (f2 * (f4 - 1.0f))) / f4;
        }
        this.f13593i = f;
        float f5 = this.f13594j;
        this.f13597m = new RectF[(int) f5];
        this.f13598n = new float[(int) f5];
        int height = getHeight() - getPaddingBottom();
        int i5 = 1;
        if (C1158w.m22644B(this) == 1) {
            i5 = -1;
            m22634G = (int) ((getWidth() - C1158w.m22634G(this)) - this.f13593i);
        } else {
            m22634G = C1158w.m22634G(this);
        }
        for (int i6 = 0; i6 < this.f13594j; i6++) {
            float f6 = m22634G;
            float f7 = height;
            this.f13597m[i6] = new RectF(f6, f7, this.f13593i + f6, f7);
            if (this.f13602r != null) {
                if (this.f13604t) {
                    this.f13597m[i6].top = getPaddingTop();
                    RectF[] rectFArr = this.f13597m;
                    rectFArr[i6].right = rectFArr[i6].width() + f6;
                } else {
                    this.f13597m[i6].top -= this.f13603s.height() + (this.f13595k * 2.0f);
                }
            }
            float f8 = this.f13592h;
            m22634G = (int) (f8 < 0.0f ? f6 + (i5 * this.f13593i * 2.0f) : f6 + (i5 * (this.f13593i + f8)));
            this.f13598n[i6] = this.f13597m[i6].bottom - this.f13595k;
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        setError(false);
        if (this.f13597m == null || !this.f13610z) {
            if (this.f13606v == null || charSequence.length() != this.f13596l) {
                return;
            }
            this.f13606v.m15572a(charSequence);
            return;
        }
        int i4 = this.f13591g;
        if (i4 == -1) {
            invalidate();
        } else if (i3 <= i2) {
        } else {
            if (i4 == 0) {
                m15577b();
            } else {
                m15578a(charSequence, i);
            }
        }
    }

    public void setAnimateText(boolean z) {
        this.f13610z = z;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        throw new RuntimeException("setCustomSelectionActionModeCallback() not supported.");
    }

    public void setError(boolean z) {
        this.f13583A = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setInputType(int i) {
        String str;
        super.setInputType(i);
        if ((i & 128) != 128 && (i & 16) != 16) {
            str = null;
        } else if (!TextUtils.isEmpty(this.f13588d)) {
            return;
        } else {
            str = "●";
        }
        setMask(str);
    }

    public void setMask(String str) {
        this.f13588d = str;
        this.f13589e = null;
        invalidate();
    }

    public void setMaxLength(int i) {
        this.f13596l = i;
        this.f13594j = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setText((CharSequence) null);
        invalidate();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f13605u = onClickListener;
    }

    public void setOnPinEnteredListener(AbstractC3328i abstractC3328i) {
        this.f13606v = abstractC3328i;
    }

    public void setPinBackground(Drawable drawable) {
        this.f13602r = drawable;
        invalidate();
    }

    public void setPinLineColors(ColorStateList colorStateList) {
        this.f13587G = colorStateList;
        invalidate();
    }

    public void setSingleCharHint(String str) {
        this.f13590f = str;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        super.setTypeface(typeface);
        setCustomTypeface(typeface);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        super.setTypeface(typeface, i);
        setCustomTypeface(typeface);
    }
}
