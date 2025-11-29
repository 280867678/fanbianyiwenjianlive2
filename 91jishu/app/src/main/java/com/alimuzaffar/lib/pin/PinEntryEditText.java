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
import p006b.p028g.p038l.C1150w;

/* loaded from: classes.dex */
public class PinEntryEditText extends AppCompatEditText {

    /* renamed from: A */
    protected boolean f13441A;

    /* renamed from: B */
    protected ColorStateList f13442B;

    /* renamed from: C */
    protected int[][] f13443C;

    /* renamed from: D */
    protected int[] f13444D;

    /* renamed from: G */
    protected ColorStateList f13445G;

    /* renamed from: d */
    protected String f13446d;

    /* renamed from: e */
    protected StringBuilder f13447e;

    /* renamed from: f */
    protected String f13448f;

    /* renamed from: g */
    protected int f13449g;

    /* renamed from: h */
    protected float f13450h;

    /* renamed from: i */
    protected float f13451i;

    /* renamed from: j */
    protected float f13452j;

    /* renamed from: k */
    protected float f13453k;

    /* renamed from: l */
    protected int f13454l;

    /* renamed from: m */
    protected RectF[] f13455m;

    /* renamed from: n */
    protected float[] f13456n;

    /* renamed from: o */
    protected Paint f13457o;

    /* renamed from: p */
    protected Paint f13458p;

    /* renamed from: q */
    protected Paint f13459q;

    /* renamed from: r */
    protected Drawable f13460r;

    /* renamed from: s */
    protected Rect f13461s;

    /* renamed from: t */
    protected boolean f13462t;

    /* renamed from: u */
    protected View.OnClickListener f13463u;

    /* renamed from: v */
    protected AbstractC3267i f13464v;

    /* renamed from: w */
    protected float f13465w;

    /* renamed from: x */
    protected float f13466x;

    /* renamed from: y */
    protected Paint f13467y;

    /* renamed from: z */
    protected boolean f13468z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$a */
    /* loaded from: classes.dex */
    public class ActionMode$CallbackC3259a implements ActionMode.Callback {
        ActionMode$CallbackC3259a() {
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
    public class View$OnClickListenerC3260b implements View.OnClickListener {
        View$OnClickListenerC3260b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PinEntryEditText pinEntryEditText = PinEntryEditText.this;
            pinEntryEditText.setSelection(pinEntryEditText.mo26566getText().length());
            View.OnClickListener onClickListener = PinEntryEditText.this.f13463u;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$c */
    /* loaded from: classes.dex */
    public class View$OnLongClickListenerC3261c implements View.OnLongClickListener {
        View$OnLongClickListenerC3261c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            PinEntryEditText pinEntryEditText = PinEntryEditText.this;
            pinEntryEditText.setSelection(pinEntryEditText.mo26566getText().length());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$d */
    /* loaded from: classes.dex */
    public class C3262d implements ValueAnimator.AnimatorUpdateListener {
        C3262d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PinEntryEditText.this.f13458p.setTextSize(((Float) valueAnimator.getAnimatedValue()).floatValue());
            PinEntryEditText.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$e */
    /* loaded from: classes.dex */
    public class C3263e implements Animator.AnimatorListener {
        C3263e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PinEntryEditText pinEntryEditText = PinEntryEditText.this;
            pinEntryEditText.f13464v.m14635a(pinEntryEditText.mo26566getText());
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
    public class C3264f implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ int f13474a;

        C3264f(int i) {
            this.f13474a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PinEntryEditText.this.f13456n[this.f13474a] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            PinEntryEditText.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$g */
    /* loaded from: classes.dex */
    public class C3265g implements ValueAnimator.AnimatorUpdateListener {
        C3265g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PinEntryEditText.this.f13458p.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alimuzaffar.lib.pin.PinEntryEditText$h */
    /* loaded from: classes.dex */
    public class C3266h implements Animator.AnimatorListener {
        C3266h() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PinEntryEditText pinEntryEditText = PinEntryEditText.this;
            pinEntryEditText.f13464v.m14635a(pinEntryEditText.mo26566getText());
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
    public interface AbstractC3267i {
        /* renamed from: a */
        void m14635a(CharSequence charSequence);
    }

    public PinEntryEditText(Context context) {
        super(context);
        this.f13446d = null;
        this.f13447e = null;
        this.f13448f = null;
        this.f13449g = 0;
        this.f13450h = 24.0f;
        this.f13452j = 4.0f;
        this.f13453k = 8.0f;
        this.f13454l = 4;
        this.f13461s = new Rect();
        this.f13462t = false;
        this.f13464v = null;
        this.f13465w = 1.0f;
        this.f13466x = 2.0f;
        this.f13468z = false;
        this.f13441A = false;
        this.f13443C = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f13444D = new int[]{-16711936, -65536, -16777216, -7829368};
        this.f13445G = new ColorStateList(this.f13443C, this.f13444D);
    }

    public PinEntryEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13446d = null;
        this.f13447e = null;
        this.f13448f = null;
        this.f13449g = 0;
        this.f13450h = 24.0f;
        this.f13452j = 4.0f;
        this.f13453k = 8.0f;
        this.f13454l = 4;
        this.f13461s = new Rect();
        this.f13462t = false;
        this.f13464v = null;
        this.f13465w = 1.0f;
        this.f13466x = 2.0f;
        this.f13468z = false;
        this.f13441A = false;
        this.f13443C = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f13444D = new int[]{-16711936, -65536, -16777216, -7829368};
        this.f13445G = new ColorStateList(this.f13443C, this.f13444D);
        m14638d(context, attributeSet);
    }

    public PinEntryEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13446d = null;
        this.f13447e = null;
        this.f13448f = null;
        this.f13449g = 0;
        this.f13450h = 24.0f;
        this.f13452j = 4.0f;
        this.f13453k = 8.0f;
        this.f13454l = 4;
        this.f13461s = new Rect();
        this.f13462t = false;
        this.f13464v = null;
        this.f13465w = 1.0f;
        this.f13466x = 2.0f;
        this.f13468z = false;
        this.f13441A = false;
        this.f13443C = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f13444D = new int[]{-16711936, -65536, -16777216, -7829368};
        this.f13445G = new ColorStateList(this.f13443C, this.f13444D);
        m14638d(context, attributeSet);
    }

    /* renamed from: a */
    private void m14641a(CharSequence charSequence, int i) {
        float[] fArr = this.f13456n;
        fArr[i] = this.f13455m[i].bottom - this.f13453k;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr[i] + getPaint().getTextSize(), this.f13456n[i]);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(new OvershootInterpolator());
        ofFloat.addUpdateListener(new C3264f(i));
        this.f13458p.setAlpha(255);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(new C3265g());
        AnimatorSet animatorSet = new AnimatorSet();
        if (charSequence.length() == this.f13454l && this.f13464v != null) {
            animatorSet.addListener(new C3266h());
        }
        animatorSet.playTogether(ofFloat, ofInt);
        animatorSet.start();
    }

    /* renamed from: b */
    private void m14640b() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, getPaint().getTextSize());
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator(new OvershootInterpolator());
        ofFloat.addUpdateListener(new C3262d());
        if (mo26566getText().length() == this.f13454l && this.f13464v != null) {
            ofFloat.addListener(new C3263e());
        }
        ofFloat.start();
    }

    /* renamed from: c */
    private int m14639c(int... iArr) {
        return this.f13445G.getColorForState(iArr, -7829368);
    }

    /* renamed from: d */
    private void m14638d(Context context, AttributeSet attributeSet) {
        float f = context.getResources().getDisplayMetrics().density;
        this.f13465w *= f;
        this.f13466x *= f;
        this.f13450h *= f;
        this.f13453k = f * this.f13453k;
        boolean z = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3270c.f13485F, 0, 0);
        try {
            TypedValue typedValue = new TypedValue();
            obtainStyledAttributes.getValue(C3270c.f13486G, typedValue);
            this.f13449g = typedValue.data;
            this.f13446d = obtainStyledAttributes.getString(C3270c.f13489J);
            this.f13448f = obtainStyledAttributes.getString(C3270c.f13494O);
            this.f13465w = obtainStyledAttributes.getDimension(C3270c.f13492M, this.f13465w);
            this.f13466x = obtainStyledAttributes.getDimension(C3270c.f13493N, this.f13466x);
            this.f13450h = obtainStyledAttributes.getDimension(C3270c.f13490K, this.f13450h);
            this.f13453k = obtainStyledAttributes.getDimension(C3270c.f13495P, this.f13453k);
            this.f13462t = obtainStyledAttributes.getBoolean(C3270c.f13488I, this.f13462t);
            this.f13460r = obtainStyledAttributes.getDrawable(C3270c.f13487H);
            ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(C3270c.f13491L);
            if (colorStateList != null) {
                this.f13445G = colorStateList;
            }
            obtainStyledAttributes.recycle();
            this.f13457o = new Paint(getPaint());
            this.f13458p = new Paint(getPaint());
            this.f13459q = new Paint(getPaint());
            Paint paint = new Paint(getPaint());
            this.f13467y = paint;
            paint.setStrokeWidth(this.f13465w);
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(C3268a.f13478a, typedValue2, true);
            this.f13444D[0] = typedValue2.data;
            int i = -7829368;
            this.f13444D[1] = isInEditMode() ? -7829368 : C0464b.m24647b(context, C3269b.f13479a);
            if (!isInEditMode()) {
                i = C0464b.m24647b(context, C3269b.f13479a);
            }
            this.f13444D[2] = i;
            setBackgroundResource(0);
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLength", 4);
            this.f13454l = attributeIntValue;
            this.f13452j = attributeIntValue;
            super.setCustomSelectionActionModeCallback(new ActionMode$CallbackC3259a());
            super.setOnClickListener(new View$OnClickListenerC3260b());
            super.setOnLongClickListener(new View$OnLongClickListenerC3261c());
            if (((getInputType() & 128) == 128 && TextUtils.isEmpty(this.f13446d)) || ((getInputType() & 16) == 16 && TextUtils.isEmpty(this.f13446d))) {
                this.f13446d = "●";
            }
            if (!TextUtils.isEmpty(this.f13446d)) {
                this.f13447e = getMaskChars();
            }
            getPaint().getTextBounds("|", 0, 1, this.f13461s);
            if (this.f13449g > -1) {
                z = true;
            }
            this.f13468z = z;
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    private CharSequence getFullText() {
        return TextUtils.isEmpty(this.f13446d) ? mo26566getText() : getMaskChars();
    }

    private StringBuilder getMaskChars() {
        if (this.f13447e == null) {
            this.f13447e = new StringBuilder();
        }
        int length = mo26566getText().length();
        while (this.f13447e.length() != length) {
            if (this.f13447e.length() < length) {
                this.f13447e.append(this.f13446d);
            } else {
                StringBuilder sb = this.f13447e;
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        return this.f13447e;
    }

    private void setCustomTypeface(Typeface typeface) {
        Paint paint = this.f13457o;
        if (paint != null) {
            paint.setTypeface(typeface);
            this.f13458p.setTypeface(typeface);
            this.f13459q.setTypeface(typeface);
            this.f13467y.setTypeface(typeface);
        }
    }

    /* renamed from: e */
    protected void m14637e(boolean z) {
        Paint paint;
        int m14639c;
        if (this.f13441A) {
            paint = this.f13467y;
            m14639c = m14639c(16842914);
        } else if (isFocused()) {
            this.f13467y.setStrokeWidth(this.f13466x);
            this.f13467y.setColor(m14639c(16842908));
            if (!z) {
                return;
            }
            paint = this.f13467y;
            m14639c = m14639c(16842913);
        } else {
            this.f13467y.setStrokeWidth(this.f13465w);
            paint = this.f13467y;
            m14639c = m14639c(-16842908);
        }
        paint.setColor(m14639c);
    }

    /* renamed from: f */
    protected void m14636f(boolean z, boolean z2) {
        if (this.f13441A) {
            this.f13460r.setState(new int[]{16842914});
        } else if (!isFocused()) {
            if (z) {
                this.f13460r.setState(new int[]{-16842908, 16842912});
            } else {
                this.f13460r.setState(new int[]{-16842908});
            }
        } else {
            this.f13460r.setState(new int[]{16842908});
            if (z2) {
                this.f13460r.setState(new int[]{16842908, 16842913});
            } else if (!z) {
            } else {
                this.f13460r.setState(new int[]{16842908, 16842912});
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
        String str = this.f13448f;
        float f4 = 0.0f;
        if (str != null) {
            int length2 = str.length();
            float[] fArr2 = new float[length2];
            getPaint().getTextWidths(this.f13448f, fArr2);
            for (int i2 = 0; i2 < length2; i2++) {
                f4 += fArr2[i2];
            }
            f = f4;
        } else {
            f = 0.0f;
        }
        int i3 = 0;
        while (i3 < this.f13452j) {
            boolean z = true;
            if (this.f13460r != null) {
                m14636f(i3 < length, i3 == length);
                Drawable drawable = this.f13460r;
                RectF[] rectFArr = this.f13455m;
                drawable.setBounds((int) rectFArr[i3].left, (int) rectFArr[i3].top, (int) rectFArr[i3].right, (int) rectFArr[i3].bottom);
                this.f13460r.draw(canvas);
            }
            float f5 = this.f13455m[i3].left + (this.f13451i / 2.0f);
            if (length > i3) {
                if (!this.f13468z || i3 != length - 1) {
                    i = i3 + 1;
                    f2 = f5 - (fArr[i3] / 2.0f);
                    f3 = this.f13456n[i3];
                    paint = this.f13457o;
                } else {
                    i = i3 + 1;
                    f2 = f5 - (fArr[i3] / 2.0f);
                    f3 = this.f13456n[i3];
                    paint = this.f13458p;
                }
                canvas.drawText(fullText, i3, i, f2, f3, paint);
            } else {
                String str2 = this.f13448f;
                if (str2 != null) {
                    canvas.drawText(str2, f5 - (f / 2.0f), this.f13456n[i3], this.f13459q);
                }
            }
            if (this.f13460r == null) {
                if (i3 > length) {
                    z = false;
                }
                m14637e(z);
                RectF[] rectFArr2 = this.f13455m;
                canvas.drawLine(rectFArr2[i3].left, rectFArr2[i3].top, rectFArr2[i3].right, rectFArr2[i3].bottom, this.f13467y);
            }
            i3++;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        int paddingLeft;
        int size;
        if (!this.f13462t) {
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
                        float f = this.f13452j;
                        size = (int) ((paddingLeft - (f - (this.f13450h * 1.0f))) / f);
                        setMeasuredDimension(EditText.resolveSizeAndState(paddingLeft, i, 1), EditText.resolveSizeAndState(size, i2, 0));
                    }
                }
            }
            size = View.MeasureSpec.getSize(i2);
            float f2 = this.f13452j;
            paddingLeft = (int) ((size * f2) + ((this.f13450h * f2) - 1.0f));
            setMeasuredDimension(EditText.resolveSizeAndState(paddingLeft, i, 1), EditText.resolveSizeAndState(size, i2, 0));
        }
        paddingLeft = View.MeasureSpec.getSize(i);
        float f3 = this.f13452j;
        size = (int) ((paddingLeft - (f3 - (this.f13450h * 1.0f))) / f3);
        setMeasuredDimension(EditText.resolveSizeAndState(paddingLeft, i, 1), EditText.resolveSizeAndState(size, i2, 0));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        float f;
        int m21589G;
        super.onSizeChanged(i, i2, i3, i4);
        ColorStateList textColors = getTextColors();
        this.f13442B = textColors;
        if (textColors != null) {
            this.f13458p.setColor(textColors.getDefaultColor());
            this.f13457o.setColor(this.f13442B.getDefaultColor());
            this.f13459q.setColor(getCurrentHintTextColor());
        }
        int width = (getWidth() - C1150w.m21591F(this)) - C1150w.m21589G(this);
        float f2 = this.f13450h;
        float f3 = width;
        if (f2 < 0.0f) {
            f = f3 / ((this.f13452j * 2.0f) - 1.0f);
        } else {
            float f4 = this.f13452j;
            f = (f3 - (f2 * (f4 - 1.0f))) / f4;
        }
        this.f13451i = f;
        float f5 = this.f13452j;
        this.f13455m = new RectF[(int) f5];
        this.f13456n = new float[(int) f5];
        int height = getHeight() - getPaddingBottom();
        int i5 = 1;
        if (C1150w.m21599B(this) == 1) {
            i5 = -1;
            m21589G = (int) ((getWidth() - C1150w.m21589G(this)) - this.f13451i);
        } else {
            m21589G = C1150w.m21589G(this);
        }
        for (int i6 = 0; i6 < this.f13452j; i6++) {
            float f6 = m21589G;
            float f7 = height;
            this.f13455m[i6] = new RectF(f6, f7, this.f13451i + f6, f7);
            if (this.f13460r != null) {
                if (this.f13462t) {
                    this.f13455m[i6].top = getPaddingTop();
                    RectF[] rectFArr = this.f13455m;
                    rectFArr[i6].right = rectFArr[i6].width() + f6;
                } else {
                    this.f13455m[i6].top -= this.f13461s.height() + (this.f13453k * 2.0f);
                }
            }
            float f8 = this.f13450h;
            m21589G = (int) (f8 < 0.0f ? f6 + (i5 * this.f13451i * 2.0f) : f6 + (i5 * (this.f13451i + f8)));
            this.f13456n[i6] = this.f13455m[i6].bottom - this.f13453k;
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        setError(false);
        if (this.f13455m == null || !this.f13468z) {
            if (this.f13464v == null || charSequence.length() != this.f13454l) {
                return;
            }
            this.f13464v.m14635a(charSequence);
            return;
        }
        int i4 = this.f13449g;
        if (i4 == -1) {
            invalidate();
        } else if (i3 <= i2) {
        } else {
            if (i4 == 0) {
                m14640b();
            } else {
                m14641a(charSequence, i);
            }
        }
    }

    public void setAnimateText(boolean z) {
        this.f13468z = z;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        throw new RuntimeException("setCustomSelectionActionModeCallback() not supported.");
    }

    public void setError(boolean z) {
        this.f13441A = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setInputType(int i) {
        String str;
        super.setInputType(i);
        if ((i & 128) != 128 && (i & 16) != 16) {
            str = null;
        } else if (!TextUtils.isEmpty(this.f13446d)) {
            return;
        } else {
            str = "●";
        }
        setMask(str);
    }

    public void setMask(String str) {
        this.f13446d = str;
        this.f13447e = null;
        invalidate();
    }

    public void setMaxLength(int i) {
        this.f13454l = i;
        this.f13452j = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setText((CharSequence) null);
        invalidate();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f13463u = onClickListener;
    }

    public void setOnPinEnteredListener(AbstractC3267i abstractC3267i) {
        this.f13464v = abstractC3267i;
    }

    public void setPinBackground(Drawable drawable) {
        this.f13460r = drawable;
        invalidate();
    }

    public void setPinLineColors(ColorStateList colorStateList) {
        this.f13445G = colorStateList;
        invalidate();
    }

    public void setSingleCharHint(String str) {
        this.f13448f = str;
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
