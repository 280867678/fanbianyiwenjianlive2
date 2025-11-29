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
import androidx.core.content.C0453b;
import p006b.p028g.p038l.C1132w;

/* loaded from: classes.dex */
public class PinEntryEditText extends AppCompatEditText {

    /* renamed from: A */
    protected boolean f13435A;

    /* renamed from: B */
    protected ColorStateList f13436B;

    /* renamed from: C */
    protected int[][] f13437C;

    /* renamed from: D */
    protected int[] f13438D;

    /* renamed from: G */
    protected ColorStateList f13439G;

    /* renamed from: d */
    protected String f13440d;

    /* renamed from: e */
    protected StringBuilder f13441e;

    /* renamed from: f */
    protected String f13442f;

    /* renamed from: g */
    protected int f13443g;

    /* renamed from: h */
    protected float f13444h;

    /* renamed from: i */
    protected float f13445i;

    /* renamed from: j */
    protected float f13446j;

    /* renamed from: k */
    protected float f13447k;

    /* renamed from: l */
    protected int f13448l;

    /* renamed from: m */
    protected RectF[] f13449m;

    /* renamed from: n */
    protected float[] f13450n;

    /* renamed from: o */
    protected Paint f13451o;

    /* renamed from: p */
    protected Paint f13452p;

    /* renamed from: q */
    protected Paint f13453q;

    /* renamed from: r */
    protected Drawable f13454r;

    /* renamed from: s */
    protected Rect f13455s;

    /* renamed from: t */
    protected boolean f13456t;

    /* renamed from: u */
    protected View.OnClickListener f13457u;

    /* renamed from: v */
    protected AbstractC3249i f13458v;

    /* renamed from: w */
    protected float f13459w;

    /* renamed from: x */
    protected float f13460x;

    /* renamed from: y */
    protected Paint f13461y;

    /* renamed from: z */
    protected boolean f13462z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$a */
    /* loaded from: classes.dex */
    public class ActionMode$CallbackC3241a implements ActionMode.Callback {
        ActionMode$CallbackC3241a() {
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
    public class View$OnClickListenerC3242b implements View.OnClickListener {
        View$OnClickListenerC3242b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PinEntryEditText pinEntryEditText = PinEntryEditText.this;
            pinEntryEditText.setSelection(pinEntryEditText.mo33031getText().length());
            View.OnClickListener onClickListener = PinEntryEditText.this.f13457u;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$c */
    /* loaded from: classes.dex */
    public class View$OnLongClickListenerC3243c implements View.OnLongClickListener {
        View$OnLongClickListenerC3243c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            PinEntryEditText pinEntryEditText = PinEntryEditText.this;
            pinEntryEditText.setSelection(pinEntryEditText.mo33031getText().length());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$d */
    /* loaded from: classes.dex */
    public class C3244d implements ValueAnimator.AnimatorUpdateListener {
        C3244d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PinEntryEditText.this.f13452p.setTextSize(((Float) valueAnimator.getAnimatedValue()).floatValue());
            PinEntryEditText.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$e */
    /* loaded from: classes.dex */
    public class C3245e implements Animator.AnimatorListener {
        C3245e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PinEntryEditText pinEntryEditText = PinEntryEditText.this;
            pinEntryEditText.f13458v.mo11002a(pinEntryEditText.mo33031getText());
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
    public class C3246f implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ int f13468a;

        C3246f(int i) {
            this.f13468a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PinEntryEditText.this.f13450n[this.f13468a] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            PinEntryEditText.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$g */
    /* loaded from: classes.dex */
    public class C3247g implements ValueAnimator.AnimatorUpdateListener {
        C3247g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PinEntryEditText.this.f13452p.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$h */
    /* loaded from: classes.dex */
    public class C3248h implements Animator.AnimatorListener {
        C3248h() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PinEntryEditText pinEntryEditText = PinEntryEditText.this;
            pinEntryEditText.f13458v.mo11002a(pinEntryEditText.mo33031getText());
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
    public interface AbstractC3249i {
        /* renamed from: a */
        void mo11002a(CharSequence charSequence);
    }

    public PinEntryEditText(Context context) {
        super(context);
        this.f13440d = null;
        this.f13441e = null;
        this.f13442f = null;
        this.f13443g = 0;
        this.f13444h = 24.0f;
        this.f13446j = 4.0f;
        this.f13447k = 8.0f;
        this.f13448l = 4;
        this.f13455s = new Rect();
        this.f13456t = false;
        this.f13458v = null;
        this.f13459w = 1.0f;
        this.f13460x = 2.0f;
        this.f13462z = false;
        this.f13435A = false;
        this.f13437C = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f13438D = new int[]{-16711936, -65536, -16777216, -7829368};
        this.f13439G = new ColorStateList(this.f13437C, this.f13438D);
    }

    public PinEntryEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13440d = null;
        this.f13441e = null;
        this.f13442f = null;
        this.f13443g = 0;
        this.f13444h = 24.0f;
        this.f13446j = 4.0f;
        this.f13447k = 8.0f;
        this.f13448l = 4;
        this.f13455s = new Rect();
        this.f13456t = false;
        this.f13458v = null;
        this.f13459w = 1.0f;
        this.f13460x = 2.0f;
        this.f13462z = false;
        this.f13435A = false;
        this.f13437C = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f13438D = new int[]{-16711936, -65536, -16777216, -7829368};
        this.f13439G = new ColorStateList(this.f13437C, this.f13438D);
        m15156d(context, attributeSet);
    }

    public PinEntryEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13440d = null;
        this.f13441e = null;
        this.f13442f = null;
        this.f13443g = 0;
        this.f13444h = 24.0f;
        this.f13446j = 4.0f;
        this.f13447k = 8.0f;
        this.f13448l = 4;
        this.f13455s = new Rect();
        this.f13456t = false;
        this.f13458v = null;
        this.f13459w = 1.0f;
        this.f13460x = 2.0f;
        this.f13462z = false;
        this.f13435A = false;
        this.f13437C = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f13438D = new int[]{-16711936, -65536, -16777216, -7829368};
        this.f13439G = new ColorStateList(this.f13437C, this.f13438D);
        m15156d(context, attributeSet);
    }

    /* renamed from: a */
    private void m15153a(CharSequence charSequence, int i) {
        float[] fArr = this.f13450n;
        fArr[i] = this.f13449m[i].bottom - this.f13447k;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr[i] + getPaint().getTextSize(), this.f13450n[i]);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(new OvershootInterpolator());
        ofFloat.addUpdateListener(new C3246f(i));
        this.f13452p.setAlpha(255);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(new C3247g());
        AnimatorSet animatorSet = new AnimatorSet();
        if (charSequence.length() == this.f13448l && this.f13458v != null) {
            animatorSet.addListener(new C3248h());
        }
        animatorSet.playTogether(ofFloat, ofInt);
        animatorSet.start();
    }

    /* renamed from: b */
    private void m15154b() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, getPaint().getTextSize());
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator(new OvershootInterpolator());
        ofFloat.addUpdateListener(new C3244d());
        if (mo33031getText().length() == this.f13448l && this.f13458v != null) {
            ofFloat.addListener(new C3245e());
        }
        ofFloat.start();
    }

    /* renamed from: c */
    private int m15155c(int... iArr) {
        return this.f13439G.getColorForState(iArr, -7829368);
    }

    /* renamed from: d */
    private void m15156d(Context context, AttributeSet attributeSet) {
        float f = context.getResources().getDisplayMetrics().density;
        this.f13459w *= f;
        this.f13460x *= f;
        this.f13444h *= f;
        this.f13447k = f * this.f13447k;
        boolean z = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3252c.f13479F, 0, 0);
        try {
            TypedValue typedValue = new TypedValue();
            obtainStyledAttributes.getValue(C3252c.f13480G, typedValue);
            this.f13443g = typedValue.data;
            this.f13440d = obtainStyledAttributes.getString(C3252c.f13483J);
            this.f13442f = obtainStyledAttributes.getString(C3252c.f13488O);
            this.f13459w = obtainStyledAttributes.getDimension(C3252c.f13486M, this.f13459w);
            this.f13460x = obtainStyledAttributes.getDimension(C3252c.f13487N, this.f13460x);
            this.f13444h = obtainStyledAttributes.getDimension(C3252c.f13484K, this.f13444h);
            this.f13447k = obtainStyledAttributes.getDimension(C3252c.f13489P, this.f13447k);
            this.f13456t = obtainStyledAttributes.getBoolean(C3252c.f13482I, this.f13456t);
            this.f13454r = obtainStyledAttributes.getDrawable(C3252c.f13481H);
            ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(C3252c.f13485L);
            if (colorStateList != null) {
                this.f13439G = colorStateList;
            }
            obtainStyledAttributes.recycle();
            this.f13451o = new Paint(getPaint());
            this.f13452p = new Paint(getPaint());
            this.f13453q = new Paint(getPaint());
            Paint paint = new Paint(getPaint());
            this.f13461y = paint;
            paint.setStrokeWidth(this.f13459w);
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(C3250a.f13472a, typedValue2, true);
            this.f13438D[0] = typedValue2.data;
            int i = -7829368;
            this.f13438D[1] = isInEditMode() ? -7829368 : C0453b.m2466b(context, C3251b.f13473a);
            if (!isInEditMode()) {
                i = C0453b.m2466b(context, C3251b.f13473a);
            }
            this.f13438D[2] = i;
            setBackgroundResource(0);
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLength", 4);
            this.f13448l = attributeIntValue;
            this.f13446j = attributeIntValue;
            super.setCustomSelectionActionModeCallback(new ActionMode$CallbackC3241a());
            super.setOnClickListener(new View$OnClickListenerC3242b());
            super.setOnLongClickListener(new View$OnLongClickListenerC3243c());
            if (((getInputType() & 128) == 128 && TextUtils.isEmpty(this.f13440d)) || ((getInputType() & 16) == 16 && TextUtils.isEmpty(this.f13440d))) {
                this.f13440d = "●";
            }
            if (!TextUtils.isEmpty(this.f13440d)) {
                this.f13441e = getMaskChars();
            }
            getPaint().getTextBounds("|", 0, 1, this.f13455s);
            if (this.f13443g > -1) {
                z = true;
            }
            this.f13462z = z;
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    private CharSequence getFullText() {
        return TextUtils.isEmpty(this.f13440d) ? mo33031getText() : getMaskChars();
    }

    private StringBuilder getMaskChars() {
        if (this.f13441e == null) {
            this.f13441e = new StringBuilder();
        }
        int length = mo33031getText().length();
        while (this.f13441e.length() != length) {
            if (this.f13441e.length() < length) {
                this.f13441e.append(this.f13440d);
            } else {
                StringBuilder sb = this.f13441e;
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        return this.f13441e;
    }

    private void setCustomTypeface(Typeface typeface) {
        Paint paint = this.f13451o;
        if (paint != null) {
            paint.setTypeface(typeface);
            this.f13452p.setTypeface(typeface);
            this.f13453q.setTypeface(typeface);
            this.f13461y.setTypeface(typeface);
        }
    }

    /* renamed from: e */
    protected void mo10967e(boolean z) {
        Paint paint;
        int m15155c;
        if (this.f13435A) {
            paint = this.f13461y;
            m15155c = m15155c(16842914);
        } else if (isFocused()) {
            this.f13461y.setStrokeWidth(this.f13460x);
            this.f13461y.setColor(m15155c(16842908));
            if (!z) {
                return;
            }
            paint = this.f13461y;
            m15155c = m15155c(16842913);
        } else {
            this.f13461y.setStrokeWidth(this.f13459w);
            paint = this.f13461y;
            m15155c = m15155c(-16842908);
        }
        paint.setColor(m15155c);
    }

    /* renamed from: f */
    protected void mo10968f(boolean z, boolean z2) {
        if (this.f13435A) {
            this.f13454r.setState(new int[]{16842914});
        } else if (!isFocused()) {
            if (z) {
                this.f13454r.setState(new int[]{-16842908, 16842912});
            } else {
                this.f13454r.setState(new int[]{-16842908});
            }
        } else {
            this.f13454r.setState(new int[]{16842908});
            if (z2) {
                this.f13454r.setState(new int[]{16842908, 16842913});
            } else if (!z) {
            } else {
                this.f13454r.setState(new int[]{16842908, 16842912});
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
        String str = this.f13442f;
        float f4 = 0.0f;
        if (str != null) {
            int length2 = str.length();
            float[] fArr2 = new float[length2];
            getPaint().getTextWidths(this.f13442f, fArr2);
            for (int i2 = 0; i2 < length2; i2++) {
                f4 += fArr2[i2];
            }
            f = f4;
        } else {
            f = 0.0f;
        }
        int i3 = 0;
        while (i3 < this.f13446j) {
            boolean z = true;
            if (this.f13454r != null) {
                mo10968f(i3 < length, i3 == length);
                Drawable drawable = this.f13454r;
                RectF[] rectFArr = this.f13449m;
                drawable.setBounds((int) rectFArr[i3].left, (int) rectFArr[i3].top, (int) rectFArr[i3].right, (int) rectFArr[i3].bottom);
                this.f13454r.draw(canvas);
            }
            float f5 = this.f13449m[i3].left + (this.f13445i / 2.0f);
            if (length > i3) {
                if (!this.f13462z || i3 != length - 1) {
                    i = i3 + 1;
                    f2 = f5 - (fArr[i3] / 2.0f);
                    f3 = this.f13450n[i3];
                    paint = this.f13451o;
                } else {
                    i = i3 + 1;
                    f2 = f5 - (fArr[i3] / 2.0f);
                    f3 = this.f13450n[i3];
                    paint = this.f13452p;
                }
                canvas.drawText(fullText, i3, i, f2, f3, paint);
            } else {
                String str2 = this.f13442f;
                if (str2 != null) {
                    canvas.drawText(str2, f5 - (f / 2.0f), this.f13450n[i3], this.f13453q);
                }
            }
            if (this.f13454r == null) {
                if (i3 > length) {
                    z = false;
                }
                mo10967e(z);
                RectF[] rectFArr2 = this.f13449m;
                canvas.drawLine(rectFArr2[i3].left, rectFArr2[i3].top, rectFArr2[i3].right, rectFArr2[i3].bottom, this.f13461y);
            }
            i3++;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        int paddingLeft;
        int size;
        if (!this.f13456t) {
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
                        float f = this.f13446j;
                        size = (int) ((paddingLeft - (f - (this.f13444h * 1.0f))) / f);
                        setMeasuredDimension(EditText.resolveSizeAndState(paddingLeft, i, 1), EditText.resolveSizeAndState(size, i2, 0));
                    }
                }
            }
            size = View.MeasureSpec.getSize(i2);
            float f2 = this.f13446j;
            paddingLeft = (int) ((size * f2) + ((this.f13444h * f2) - 1.0f));
            setMeasuredDimension(EditText.resolveSizeAndState(paddingLeft, i, 1), EditText.resolveSizeAndState(size, i2, 0));
        }
        paddingLeft = View.MeasureSpec.getSize(i);
        float f3 = this.f13446j;
        size = (int) ((paddingLeft - (f3 - (this.f13444h * 1.0f))) / f3);
        setMeasuredDimension(EditText.resolveSizeAndState(paddingLeft, i, 1), EditText.resolveSizeAndState(size, i2, 0));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        float f;
        int m6259G;
        super.onSizeChanged(i, i2, i3, i4);
        ColorStateList textColors = getTextColors();
        this.f13436B = textColors;
        if (textColors != null) {
            this.f13452p.setColor(textColors.getDefaultColor());
            this.f13451o.setColor(this.f13436B.getDefaultColor());
            this.f13453q.setColor(getCurrentHintTextColor());
        }
        int width = (getWidth() - C1132w.m6257F(this)) - C1132w.m6259G(this);
        float f2 = this.f13444h;
        float f3 = width;
        if (f2 < 0.0f) {
            f = f3 / ((this.f13446j * 2.0f) - 1.0f);
        } else {
            float f4 = this.f13446j;
            f = (f3 - (f2 * (f4 - 1.0f))) / f4;
        }
        this.f13445i = f;
        float f5 = this.f13446j;
        this.f13449m = new RectF[(int) f5];
        this.f13450n = new float[(int) f5];
        int height = getHeight() - getPaddingBottom();
        int i5 = 1;
        if (C1132w.m6249B(this) == 1) {
            i5 = -1;
            m6259G = (int) ((getWidth() - C1132w.m6259G(this)) - this.f13445i);
        } else {
            m6259G = C1132w.m6259G(this);
        }
        for (int i6 = 0; i6 < this.f13446j; i6++) {
            float f6 = m6259G;
            float f7 = height;
            this.f13449m[i6] = new RectF(f6, f7, this.f13445i + f6, f7);
            if (this.f13454r != null) {
                if (this.f13456t) {
                    this.f13449m[i6].top = getPaddingTop();
                    RectF[] rectFArr = this.f13449m;
                    rectFArr[i6].right = rectFArr[i6].width() + f6;
                } else {
                    this.f13449m[i6].top -= this.f13455s.height() + (this.f13447k * 2.0f);
                }
            }
            float f8 = this.f13444h;
            m6259G = (int) (f8 < 0.0f ? f6 + (i5 * this.f13445i * 2.0f) : f6 + (i5 * (this.f13445i + f8)));
            this.f13450n[i6] = this.f13449m[i6].bottom - this.f13447k;
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        setError(false);
        if (this.f13449m == null || !this.f13462z) {
            if (this.f13458v == null || charSequence.length() != this.f13448l) {
                return;
            }
            this.f13458v.mo11002a(charSequence);
            return;
        }
        int i4 = this.f13443g;
        if (i4 == -1) {
            invalidate();
        } else if (i3 <= i2) {
        } else {
            if (i4 == 0) {
                m15154b();
            } else {
                m15153a(charSequence, i);
            }
        }
    }

    public void setAnimateText(boolean z) {
        this.f13462z = z;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        throw new RuntimeException("setCustomSelectionActionModeCallback() not supported.");
    }

    public void setError(boolean z) {
        this.f13435A = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setInputType(int i) {
        String str;
        super.setInputType(i);
        if ((i & 128) != 128 && (i & 16) != 16) {
            str = null;
        } else if (!TextUtils.isEmpty(this.f13440d)) {
            return;
        } else {
            str = "●";
        }
        setMask(str);
    }

    public void setMask(String str) {
        this.f13440d = str;
        this.f13441e = null;
        invalidate();
    }

    public void setMaxLength(int i) {
        this.f13448l = i;
        this.f13446j = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setText((CharSequence) null);
        invalidate();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f13457u = onClickListener;
    }

    public void setOnPinEnteredListener(AbstractC3249i abstractC3249i) {
        this.f13458v = abstractC3249i;
    }

    public void setPinBackground(Drawable drawable) {
        this.f13454r = drawable;
        invalidate();
    }

    public void setPinLineColors(ColorStateList colorStateList) {
        this.f13439G = colorStateList;
        invalidate();
    }

    public void setSingleCharHint(String str) {
        this.f13442f = str;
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
