package com.one.cucumber.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.internal.view.SupportMenu;
import android.support.p019v4.text.TextUtilsCompat;
import android.support.p019v4.view.ViewCompat;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.one.cucumber.C8607R;
import java.util.Locale;

/* loaded from: classes4.dex */
public class PinEntryEditText extends EditText {

    /* renamed from: C */
    private static final String f37485C = "http://schemas.android.com/apk/res/android";

    /* renamed from: A */
    protected int[] f37486A;

    /* renamed from: B */
    protected ColorStateList f37487B;

    /* renamed from: a */
    protected String f37488a;

    /* renamed from: b */
    protected StringBuilder f37489b;

    /* renamed from: c */
    protected String f37490c;

    /* renamed from: d */
    protected int f37491d;

    /* renamed from: e */
    protected float f37492e;

    /* renamed from: f */
    protected float f37493f;

    /* renamed from: g */
    protected float f37494g;

    /* renamed from: h */
    protected float f37495h;

    /* renamed from: i */
    protected int f37496i;

    /* renamed from: j */
    protected RectF[] f37497j;

    /* renamed from: k */
    protected float[] f37498k;

    /* renamed from: l */
    protected Paint f37499l;

    /* renamed from: m */
    protected Paint f37500m;

    /* renamed from: n */
    protected Paint f37501n;

    /* renamed from: o */
    protected Drawable f37502o;

    /* renamed from: p */
    protected Rect f37503p;

    /* renamed from: q */
    protected boolean f37504q;

    /* renamed from: r */
    protected View.OnClickListener f37505r;

    /* renamed from: s */
    protected AbstractC10970a f37506s;

    /* renamed from: t */
    protected float f37507t;

    /* renamed from: u */
    protected float f37508u;

    /* renamed from: v */
    protected Paint f37509v;

    /* renamed from: w */
    protected boolean f37510w;

    /* renamed from: x */
    protected boolean f37511x;

    /* renamed from: y */
    protected ColorStateList f37512y;

    /* renamed from: z */
    protected int[][] f37513z;

    /* renamed from: com.one.cucumber.widget.PinEntryEditText$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10970a {
        /* renamed from: a */
        void m35213a(CharSequence charSequence);
    }

    public PinEntryEditText(Context context) {
        super(context);
        this.f37488a = null;
        this.f37489b = null;
        this.f37490c = null;
        this.f37491d = 0;
        this.f37492e = 24.0f;
        this.f37494g = 4.0f;
        this.f37495h = 8.0f;
        this.f37496i = 4;
        this.f37503p = new Rect();
        this.f37504q = false;
        this.f37506s = null;
        this.f37507t = 1.0f;
        this.f37508u = 2.0f;
        this.f37510w = false;
        this.f37511x = false;
        this.f37513z = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f37486A = new int[]{-16711936, SupportMenu.CATEGORY_MASK, -16777216, -7829368};
        this.f37487B = new ColorStateList(this.f37513z, this.f37486A);
    }

    public PinEntryEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f37488a = null;
        this.f37489b = null;
        this.f37490c = null;
        this.f37491d = 0;
        this.f37492e = 24.0f;
        this.f37494g = 4.0f;
        this.f37495h = 8.0f;
        this.f37496i = 4;
        this.f37503p = new Rect();
        this.f37504q = false;
        this.f37506s = null;
        this.f37507t = 1.0f;
        this.f37508u = 2.0f;
        this.f37510w = false;
        this.f37511x = false;
        this.f37513z = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f37486A = new int[]{-16711936, SupportMenu.CATEGORY_MASK, -16777216, -7829368};
        this.f37487B = new ColorStateList(this.f37513z, this.f37486A);
        m35220a(context, attributeSet);
    }

    public PinEntryEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f37488a = null;
        this.f37489b = null;
        this.f37490c = null;
        this.f37491d = 0;
        this.f37492e = 24.0f;
        this.f37494g = 4.0f;
        this.f37495h = 8.0f;
        this.f37496i = 4;
        this.f37503p = new Rect();
        this.f37504q = false;
        this.f37506s = null;
        this.f37507t = 1.0f;
        this.f37508u = 2.0f;
        this.f37510w = false;
        this.f37511x = false;
        this.f37513z = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f37486A = new int[]{-16711936, SupportMenu.CATEGORY_MASK, -16777216, -7829368};
        this.f37487B = new ColorStateList(this.f37513z, this.f37486A);
        m35220a(context, attributeSet);
    }

    @TargetApi(21)
    public PinEntryEditText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f37488a = null;
        this.f37489b = null;
        this.f37490c = null;
        this.f37491d = 0;
        this.f37492e = 24.0f;
        this.f37494g = 4.0f;
        this.f37495h = 8.0f;
        this.f37496i = 4;
        this.f37503p = new Rect();
        this.f37504q = false;
        this.f37506s = null;
        this.f37507t = 1.0f;
        this.f37508u = 2.0f;
        this.f37510w = false;
        this.f37511x = false;
        this.f37513z = new int[][]{new int[]{16842913}, new int[]{16842914}, new int[]{16842908}, new int[]{-16842908}};
        this.f37486A = new int[]{-16711936, SupportMenu.CATEGORY_MASK, -16777216, -7829368};
        this.f37487B = new ColorStateList(this.f37513z, this.f37486A);
        m35220a(context, attributeSet);
    }

    public void setMaxLength(int i) {
        this.f37496i = i;
        this.f37494g = i;
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        setText((CharSequence) null);
        invalidate();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private void m35220a(Context context, AttributeSet attributeSet) {
        float f = context.getResources().getDisplayMetrics().density;
        this.f37507t *= f;
        this.f37508u *= f;
        this.f37492e *= f;
        this.f37495h = f * this.f37495h;
        boolean z = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.PinEntryEditText, 0, 0);
        try {
            TypedValue typedValue = new TypedValue();
            obtainStyledAttributes.getValue(C8607R.styleable.PinEntryEditText_pinAnimationType, typedValue);
            this.f37491d = typedValue.data;
            this.f37488a = obtainStyledAttributes.getString(C8607R.styleable.PinEntryEditText_pinCharacterMask);
            this.f37490c = obtainStyledAttributes.getString(C8607R.styleable.PinEntryEditText_pinRepeatedHint);
            this.f37507t = obtainStyledAttributes.getDimension(C8607R.styleable.PinEntryEditText_pinLineStroke, this.f37507t);
            this.f37508u = obtainStyledAttributes.getDimension(C8607R.styleable.PinEntryEditText_pinLineStrokeSelected, this.f37508u);
            this.f37492e = obtainStyledAttributes.getDimension(C8607R.styleable.PinEntryEditText_pinCharacterSpacing, this.f37492e);
            this.f37495h = obtainStyledAttributes.getDimension(C8607R.styleable.PinEntryEditText_pinTextBottomPadding, this.f37495h);
            this.f37504q = obtainStyledAttributes.getBoolean(C8607R.styleable.PinEntryEditText_pinBackgroundIsSquare, this.f37504q);
            this.f37502o = obtainStyledAttributes.getDrawable(C8607R.styleable.PinEntryEditText_pinBackgroundDrawable);
            ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(C8607R.styleable.PinEntryEditText_pinLineColors);
            if (colorStateList != null) {
                this.f37487B = colorStateList;
            }
            obtainStyledAttributes.recycle();
            this.f37499l = new Paint(getPaint());
            this.f37500m = new Paint(getPaint());
            this.f37501n = new Paint(getPaint());
            this.f37509v = new Paint(getPaint());
            this.f37509v.setStrokeWidth(this.f37507t);
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(C8607R.attr.colorControlActivated, typedValue2, true);
            this.f37486A[0] = typedValue2.data;
            int i = -7829368;
            this.f37486A[1] = isInEditMode() ? -7829368 : ContextCompat.getColor(context, C8607R.color.pin_normal);
            if (!isInEditMode()) {
                i = ContextCompat.getColor(context, C8607R.color.pin_normal);
            }
            this.f37486A[2] = i;
            setBackgroundResource(0);
            this.f37496i = attributeSet.getAttributeIntValue(f37485C, "maxLength", 4);
            this.f37494g = this.f37496i;
            super.setCustomSelectionActionModeCallback(new ActionMode.Callback() { // from class: com.one.cucumber.widget.PinEntryEditText.1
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
            });
            super.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.PinEntryEditText.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    PinEntryEditText pinEntryEditText = PinEntryEditText.this;
                    pinEntryEditText.setSelection(pinEntryEditText.getText().length());
                    if (PinEntryEditText.this.f37505r != null) {
                        PinEntryEditText.this.f37505r.onClick(view);
                    }
                }
            });
            super.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.one.cucumber.widget.PinEntryEditText.3
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    PinEntryEditText pinEntryEditText = PinEntryEditText.this;
                    pinEntryEditText.setSelection(pinEntryEditText.getText().length());
                    return true;
                }
            });
            if ((getInputType() & 128) == 128 && TextUtils.isEmpty(this.f37488a)) {
                this.f37488a = "●";
            } else if ((getInputType() & 16) == 16 && TextUtils.isEmpty(this.f37488a)) {
                this.f37488a = "●";
            }
            if (!TextUtils.isEmpty(this.f37488a)) {
                this.f37489b = getMaskChars();
            }
            getPaint().getTextBounds("|", 0, 1, this.f37503p);
            if (this.f37491d > -1) {
                z = true;
            }
            this.f37510w = z;
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        float f;
        super.onSizeChanged(i, i2, i3, i4);
        this.f37512y = getTextColors();
        ColorStateList colorStateList = this.f37512y;
        if (colorStateList != null) {
            this.f37500m.setColor(colorStateList.getDefaultColor());
            this.f37499l.setColor(this.f37512y.getDefaultColor());
            this.f37501n.setColor(getCurrentHintTextColor());
        }
        int width = (getWidth() - ViewCompat.getPaddingEnd(this)) - ViewCompat.getPaddingStart(this);
        float f2 = this.f37492e;
        if (f2 < 0.0f) {
            this.f37493f = width / ((this.f37494g * 2.0f) - 1.0f);
        } else {
            float f3 = this.f37494g;
            this.f37493f = (width - (f2 * (f3 - 1.0f))) / f3;
        }
        float f4 = this.f37494g;
        this.f37497j = new RectF[(int) f4];
        this.f37498k = new float[(int) f4];
        int height = getHeight() - getPaddingBottom();
        int i6 = 1;
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            i6 = -1;
            i5 = (int) ((getWidth() - ViewCompat.getPaddingStart(this)) - this.f37493f);
        } else {
            i5 = ViewCompat.getPaddingStart(this);
        }
        for (int i7 = 0; i7 < this.f37494g; i7++) {
            float f5 = i5;
            float f6 = height;
            this.f37497j[i7] = new RectF(f5, f6, this.f37493f + f5, f6);
            if (this.f37502o != null) {
                if (this.f37504q) {
                    this.f37497j[i7].top = getPaddingTop();
                    RectF[] rectFArr = this.f37497j;
                    rectFArr[i7].right = rectFArr[i7].height() + f5;
                } else {
                    this.f37497j[i7].top -= this.f37503p.height() + (this.f37495h * 2.0f);
                }
            }
            float f7 = this.f37492e;
            if (f7 < 0.0f) {
                f = f5 + (i6 * this.f37493f * 2.0f);
            } else {
                f = f5 + (i6 * (this.f37493f + f7));
            }
            i5 = (int) f;
            this.f37498k[i7] = this.f37497j[i7].bottom - this.f37495h;
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f37505r = onClickListener;
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        throw new RuntimeException("setCustomSelectionActionModeCallback() not supported.");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        CharSequence fullText = getFullText();
        int length = fullText.length();
        float[] fArr = new float[length];
        getPaint().getTextWidths(fullText, 0, length, fArr);
        String str = this.f37490c;
        if (str != null) {
            float[] fArr2 = new float[str.length()];
            getPaint().getTextWidths(this.f37490c, fArr2);
            float f2 = 0.0f;
            for (float f3 : fArr2) {
                f2 += f3;
            }
            f = f2;
        } else {
            f = 0.0f;
        }
        int i = 0;
        while (i < this.f37494g) {
            boolean z = true;
            if (this.f37502o != null) {
                m35217a(i < length, i == length);
                this.f37502o.setBounds((int) this.f37497j[i].left, (int) this.f37497j[i].top, (int) this.f37497j[i].right, (int) this.f37497j[i].bottom);
                this.f37502o.draw(canvas);
            }
            float f4 = this.f37497j[i].left + (this.f37493f / 2.0f);
            if (length <= i) {
                String str2 = this.f37490c;
                if (str2 != null) {
                    canvas.drawText(str2, f4 - (f / 2.0f), this.f37498k[i], this.f37501n);
                }
            } else if (!this.f37510w || i != length - 1) {
                canvas.drawText(fullText, i, i + 1, f4 - (fArr[i] / 2.0f), this.f37498k[i], this.f37499l);
            } else {
                canvas.drawText(fullText, i, i + 1, f4 - (fArr[i] / 2.0f), this.f37498k[i], this.f37500m);
            }
            if (this.f37502o == null) {
                if (i > length) {
                    z = false;
                }
                m35218a(z);
                canvas.drawLine(this.f37497j[i].left, this.f37497j[i].top, this.f37497j[i].right, this.f37497j[i].bottom, this.f37509v);
            }
            i++;
        }
    }

    private CharSequence getFullText() {
        if (this.f37488a == null) {
            return getText();
        }
        return getMaskChars();
    }

    private StringBuilder getMaskChars() {
        if (this.f37489b == null) {
            this.f37489b = new StringBuilder();
        }
        int length = getText().length();
        while (this.f37489b.length() != length) {
            if (this.f37489b.length() < length) {
                this.f37489b.append(this.f37488a);
            } else {
                StringBuilder sb = this.f37489b;
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        return this.f37489b;
    }

    /* renamed from: a */
    private int m35216a(int... iArr) {
        return this.f37487B.getColorForState(iArr, -7829368);
    }

    /* renamed from: a */
    protected void m35218a(boolean z) {
        if (this.f37511x) {
            this.f37509v.setColor(m35216a(16842914));
        } else if (isFocused()) {
            this.f37509v.setStrokeWidth(this.f37508u);
            this.f37509v.setColor(m35216a(16842908));
            if (z) {
                this.f37509v.setColor(m35216a(16842913));
            }
        } else {
            this.f37509v.setStrokeWidth(this.f37507t);
            this.f37509v.setColor(m35216a(-16842908));
        }
    }

    /* renamed from: a */
    protected void m35217a(boolean z, boolean z2) {
        if (this.f37511x) {
            this.f37502o.setState(new int[]{16842914});
        } else if (isFocused()) {
            this.f37502o.setState(new int[]{16842908});
            if (z2) {
                this.f37502o.setState(new int[]{16842908, 16842913});
            } else if (z) {
                this.f37502o.setState(new int[]{16842908, 16842912});
            }
        } else {
            this.f37502o.setState(new int[]{-16842908});
        }
    }

    public void setError(boolean z) {
        this.f37511x = z;
    }

    /* renamed from: a */
    public boolean m35221a() {
        return this.f37511x;
    }

    /* renamed from: b */
    public void m35215b() {
        requestFocus();
        ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        setError(false);
        if (this.f37497j != null && this.f37510w) {
            int i4 = this.f37491d;
            if (i4 == -1) {
                invalidate();
            } else if (i3 <= i2) {
            } else {
                if (i4 == 0) {
                    m35214c();
                } else {
                    m35219a(charSequence, i);
                }
            }
        } else if (this.f37506s != null && charSequence.length() == this.f37496i) {
            this.f37506s.m35213a(charSequence);
        }
    }

    /* renamed from: c */
    private void m35214c() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, getPaint().getTextSize());
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator(new OvershootInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.widget.PinEntryEditText.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PinEntryEditText.this.f37500m.setTextSize(((Float) valueAnimator.getAnimatedValue()).floatValue());
                PinEntryEditText.this.invalidate();
            }
        });
        if (getText().length() == this.f37496i && this.f37506s != null) {
            ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.one.cucumber.widget.PinEntryEditText.5
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    PinEntryEditText.this.f37506s.m35213a(PinEntryEditText.this.getText());
                }
            });
        }
        ofFloat.start();
    }

    /* renamed from: a */
    private void m35219a(CharSequence charSequence, final int i) {
        this.f37498k[i] = this.f37497j[i].bottom - this.f37495h;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f37498k[i] + getPaint().getTextSize(), this.f37498k[i]);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(new OvershootInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.widget.PinEntryEditText.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PinEntryEditText.this.f37498k[i] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                PinEntryEditText.this.invalidate();
            }
        });
        this.f37500m.setAlpha(255);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.widget.PinEntryEditText.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PinEntryEditText.this.f37500m.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        if (charSequence.length() == this.f37496i && this.f37506s != null) {
            animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.one.cucumber.widget.PinEntryEditText.8
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    PinEntryEditText.this.f37506s.m35213a(PinEntryEditText.this.getText());
                }
            });
        }
        animatorSet.playTogether(ofFloat, ofInt);
        animatorSet.start();
    }

    public void setAnimateText(boolean z) {
        this.f37510w = z;
    }

    public void setOnPinEnteredListener(AbstractC10970a aVar) {
        this.f37506s = aVar;
    }
}
