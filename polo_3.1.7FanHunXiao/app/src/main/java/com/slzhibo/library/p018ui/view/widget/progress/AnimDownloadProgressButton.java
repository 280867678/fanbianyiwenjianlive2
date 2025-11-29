package com.slzhibo.library.p018ui.view.widget.progress;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p001v4.view.animation.PathInterpolatorCompat;
import android.support.p004v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.p018ui.view.widget.progress.AnimDownloadProgressButton;
import p067e.p304t.p305a.p316h.p328f.p352k.p431z.ButtonController;
import p067e.p304t.p305a.p316h.p328f.p352k.p431z.DefaultButtonController;

/* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimDownloadProgressButton */
/* loaded from: classes2.dex */
public class AnimDownloadProgressButton extends AppCompatTextView {

    /* renamed from: A */
    public ButtonController f9212A;

    /* renamed from: B */
    public int f9213B;

    /* renamed from: C */
    public AbstractC2975d f9214C;

    /* renamed from: b */
    public Paint f9215b;

    /* renamed from: c */
    public volatile Paint f9216c;

    /* renamed from: d */
    public Paint f9217d;

    /* renamed from: e */
    public Paint f9218e;

    /* renamed from: f */
    public int[] f9219f;

    /* renamed from: g */
    public int[] f9220g;

    /* renamed from: h */
    public int f9221h;

    /* renamed from: i */
    public int f9222i;

    /* renamed from: j */
    public int f9223j;

    /* renamed from: k */
    public float f9224k;

    /* renamed from: l */
    public float f9225l;

    /* renamed from: m */
    public int f9226m;

    /* renamed from: n */
    public int f9227n;

    /* renamed from: o */
    public float f9228o;

    /* renamed from: p */
    public float f9229p;

    /* renamed from: q */
    public float f9230q;

    /* renamed from: r */
    public float f9231r;

    /* renamed from: s */
    public RectF f9232s;

    /* renamed from: t */
    public LinearGradient f9233t;

    /* renamed from: u */
    public LinearGradient f9234u;

    /* renamed from: v */
    public LinearGradient f9235v;

    /* renamed from: w */
    public AnimatorSet f9236w;

    /* renamed from: x */
    public ValueAnimator f9237x;

    /* renamed from: y */
    public CharSequence f9238y;

    /* renamed from: z */
    public ButtonController f9239z;

    /* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimDownloadProgressButton$SavedState */
    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2971a();

        /* renamed from: b */
        public int f9240b;

        /* renamed from: c */
        public int f9241c;

        /* renamed from: d */
        public String f9242d;

        /* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimDownloadProgressButton$SavedState$a */
        /* loaded from: classes2.dex */
        public static class C2971a implements Parcelable.Creator<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, C2972a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f9240b);
            parcel.writeInt(this.f9241c);
            parcel.writeString(this.f9242d);
        }

        public SavedState(Parcelable parcelable, int i, int i2, String str) {
            super(parcelable);
            this.f9240b = i;
            this.f9241c = i2;
            this.f9242d = str;
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f9240b = parcel.readInt();
            this.f9241c = parcel.readInt();
            this.f9242d = parcel.readString();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimDownloadProgressButton$a */
    /* loaded from: classes2.dex */
    public class C2972a implements ValueAnimator.AnimatorUpdateListener {
        public C2972a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AnimDownloadProgressButton.this.f9230q = floatValue;
            AnimDownloadProgressButton.this.f9231r = floatValue;
            AnimDownloadProgressButton.this.invalidate();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimDownloadProgressButton$b */
    /* loaded from: classes2.dex */
    public class C2973b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b */
        public final /* synthetic */ ValueAnimator f9244b;

        public C2973b(ValueAnimator valueAnimator) {
            this.f9244b = valueAnimator;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) this.f9244b.getAnimatedValue()).intValue();
            int a = AnimDownloadProgressButton.this.m13441a(intValue);
            int b = AnimDownloadProgressButton.this.m13433b(intValue);
            AnimDownloadProgressButton.this.f9217d.setColor(AnimDownloadProgressButton.this.f9223j);
            AnimDownloadProgressButton.this.f9218e.setColor(AnimDownloadProgressButton.this.f9223j);
            AnimDownloadProgressButton.this.f9217d.setAlpha(a);
            AnimDownloadProgressButton.this.f9218e.setAlpha(b);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimDownloadProgressButton$c */
    /* loaded from: classes2.dex */
    public class C2974c implements Animator.AnimatorListener {
        public C2974c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AnimDownloadProgressButton.this.f9217d.setAlpha(0);
            AnimDownloadProgressButton.this.f9218e.setAlpha(0);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimDownloadProgressButton$d */
    /* loaded from: classes2.dex */
    public interface AbstractC2975d {
        /* renamed from: a */
        void mo3519a();
    }

    public AnimDownloadProgressButton(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public final void m13424d() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 20.0f);
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.11f, 0.0f, 0.12f, 1.0f));
        ofFloat.addUpdateListener(new C2972a());
        ofFloat.setDuration(1243L);
        ofFloat.setRepeatMode(1);
        ofFloat.setRepeatCount(-1);
        ValueAnimator duration = ValueAnimator.ofInt(0, 1243).setDuration(1243L);
        duration.addUpdateListener(new C2973b(duration));
        duration.addListener(new C2974c());
        duration.setRepeatMode(1);
        duration.setRepeatCount(-1);
        this.f9236w = new AnimatorSet();
        this.f9236w.playTogether(duration, ofFloat);
        this.f9237x = ValueAnimator.ofFloat(0.0f, 0.3f, 0.5f, 0.8f, 1.0f).setDuration(3000L);
        this.f9237x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: e.t.a.h.f.k.z.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimDownloadProgressButton.this.m13440a(valueAnimator);
            }
        });
    }

    @Override // android.support.p004v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        ButtonController e = m13423e();
        if (e.mo1640a()) {
            if (this.f9220g == null) {
                this.f9220g = new int[2];
                int[] iArr = this.f9220g;
                int[] iArr2 = this.f9219f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
            if (isPressed()) {
                int b = e.mo1636b(this.f9219f[0]);
                int b2 = e.mo1636b(this.f9219f[1]);
                if (e.mo1637b()) {
                    m13427c(b, b2);
                } else {
                    m13427c(b, b);
                }
            } else if (e.mo1637b()) {
                int[] iArr3 = this.f9220g;
                m13427c(iArr3[0], iArr3[1]);
            } else {
                int[] iArr4 = this.f9220g;
                m13427c(iArr4[0], iArr4[0]);
            }
            invalidate();
        }
    }

    /* renamed from: e */
    public final ButtonController m13423e() {
        ButtonController bVar = this.f9212A;
        return bVar != null ? bVar : this.f9239z;
    }

    public float getButtonRadius() {
        return this.f9229p;
    }

    public int getMaxProgress() {
        return this.f9226m;
    }

    public int getMinProgress() {
        return this.f9227n;
    }

    public float getProgress() {
        return this.f9225l;
    }

    public int getState() {
        return this.f9213B;
    }

    public int getTextColor() {
        return this.f9222i;
    }

    public int getTextCoverColor() {
        return this.f9223j;
    }

    @Override // android.widget.TextView
    public float getTextSize() {
        return this.f9224k;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode()) {
            m13426c(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            this.f9213B = savedState.f9241c;
            this.f9225l = savedState.f9240b;
            this.f9238y = savedState.f9242d;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        CharSequence charSequence = this.f9238y;
        if (charSequence != null) {
            return new SavedState(onSaveInstanceState, (int) this.f9225l, this.f9213B, charSequence.toString());
        }
        return super.onSaveInstanceState();
    }

    public void setButtonRadius(float f) {
        this.f9229p = f;
    }

    public void setCurrentText(CharSequence charSequence) {
        this.f9238y = charSequence;
        invalidate();
    }

    public void setLoadingEndListener(AbstractC2975d dVar) {
        this.f9214C = dVar;
    }

    public void setMaxProgress(int i) {
        this.f9226m = i;
    }

    public void setMinProgress(int i) {
        this.f9227n = i;
    }

    public void setProgress(float f) {
        this.f9225l = f;
    }

    public void setProgressBtnBackgroundColor(int i) {
        m13427c(i, i);
    }

    public void setProgressBtnBackgroundSecondColor(int i) {
        this.f9221h = i;
    }

    @TargetApi(19)
    public void setProgressText(String str, float f) {
        if (f >= this.f9227n && f <= this.f9226m) {
            this.f9238y = str;
            if (this.f9237x.isRunning()) {
                this.f9237x.start();
            } else {
                this.f9237x.start();
            }
        } else if (f < this.f9227n) {
            this.f9225l = 0.0f;
        }
    }

    public void setState(int i) {
        if (this.f9213B != i) {
            this.f9213B = i;
            invalidate();
            if (i == 2) {
                this.f9236w.start();
            } else if (i == 0) {
                this.f9236w.cancel();
            } else if (i == 1) {
                this.f9236w.cancel();
            }
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        this.f9222i = i;
    }

    public void setTextCoverColor(int i) {
        this.f9223j = i;
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        this.f9224k = f;
        this.f9216c.setTextSize(f);
    }

    public AnimDownloadProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9224k = 50.0f;
        this.f9225l = -1.0f;
        if (!isInEditMode()) {
            m13428c();
            m13439a(context, attributeSet);
            m13434b();
            m13424d();
            return;
        }
        m13428c();
    }

    /* renamed from: c */
    public final void m13428c() {
        this.f9239z = new DefaultButtonController();
    }

    /* renamed from: c */
    public final int[] m13427c(int i, int i2) {
        this.f9219f = new int[2];
        int[] iArr = this.f9219f;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    /* renamed from: a */
    public final void m13439a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AnimDownloadProgressButton);
        int color = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_background_color, Color.parseColor("#6699ff"));
        m13427c(color, color);
        this.f9221h = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_background_second_color, -3355444);
        this.f9229p = obtainStyledAttributes.getFloat(R$styleable.AnimDownloadProgressButton_progressbtn_radius, getMeasuredHeight() / 2);
        this.f9224k = obtainStyledAttributes.getFloat(R$styleable.AnimDownloadProgressButton_progressbtn_text_size, 50.0f);
        this.f9222i = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_text_color, color);
        this.f9223j = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_text_covercolor, -1);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.AnimDownloadProgressButton_progressbtn_enable_gradient, false);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.AnimDownloadProgressButton_progressbtn_enable_press, false);
        DefaultButtonController cVar = (DefaultButtonController) this.f9239z;
        cVar.m1638a(z);
        cVar.m1635b(z2);
        if (z) {
            m13427c(this.f9239z.mo1639a(this.f9219f[0]), this.f9219f[0]);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public final void m13434b() {
        this.f9226m = 100;
        this.f9227n = 0;
        this.f9225l = 0.0f;
        this.f9215b = new Paint();
        this.f9215b.setAntiAlias(true);
        this.f9215b.setStyle(Paint.Style.FILL);
        this.f9216c = new Paint();
        this.f9216c.setAntiAlias(true);
        this.f9216c.setTextSize(this.f9224k);
        if (Build.VERSION.SDK_INT >= 11) {
            setLayerType(1, this.f9216c);
        }
        this.f9217d = new Paint();
        this.f9217d.setAntiAlias(true);
        this.f9217d.setTextSize(this.f9224k);
        this.f9218e = new Paint();
        this.f9218e.setAntiAlias(true);
        this.f9218e.setTextSize(this.f9224k);
        this.f9213B = 1;
        invalidate();
    }

    /* renamed from: c */
    public final void m13426c(Canvas canvas) {
        m13438a(canvas);
        m13432b(canvas);
    }

    /* renamed from: a */
    public /* synthetic */ void m13440a(ValueAnimator valueAnimator) {
        this.f9225l = ((Float) valueAnimator.getAnimatedValue()).floatValue() * 100.0f;
        if (this.f9225l >= 99.0f) {
            this.f9237x.cancel();
            AbstractC2975d dVar = this.f9214C;
            if (dVar != null) {
                dVar.mo3519a();
            }
        }
        invalidate();
    }

    /* renamed from: b */
    public final int m13433b(int i) {
        if (i >= 0 && i <= 83) {
            double d = i;
            Double.isNaN(d);
            return (int) (d * 3.072289156626506d);
        } else if (83 < i && i <= 1000) {
            return 255;
        } else {
            if (1000 >= i || i > 1083) {
                return (1083 >= i || i > 1243) ? 255 : 0;
            }
            double d2 = i - 1083;
            Double.isNaN(d2);
            return (int) (d2 * (-3.072289156626506d));
        }
    }

    /* renamed from: a */
    public void m13442a() {
        ValueAnimator valueAnimator = this.f9237x;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f9237x.cancel();
        }
    }

    /* renamed from: b */
    public final void m13432b(Canvas canvas) {
        float height = (canvas.getHeight() / 2) - ((this.f9216c.descent() / 2.0f) + (this.f9216c.ascent() / 2.0f));
        if (this.f9238y == null) {
            this.f9238y = "";
        }
        float measureText = this.f9216c.measureText(this.f9238y.toString());
        int i = this.f9213B;
        if (i == 0) {
            this.f9216c.setShader(null);
            this.f9216c.setColor(this.f9223j);
            canvas.drawText(this.f9238y.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f9216c);
        } else if (i == 1) {
            float measuredWidth = getMeasuredWidth() * this.f9228o;
            float f = measureText / 2.0f;
            float measuredWidth2 = (getMeasuredWidth() / 2) - f;
            float measuredWidth3 = (getMeasuredWidth() / 2) + f;
            float measuredWidth4 = ((f - (getMeasuredWidth() / 2)) + measuredWidth) / measureText;
            if (measuredWidth <= measuredWidth2) {
                this.f9216c.setShader(null);
                this.f9216c.setColor(this.f9222i);
            } else if (measuredWidth2 >= measuredWidth || measuredWidth > measuredWidth3) {
                this.f9216c.setShader(null);
                this.f9216c.setColor(this.f9223j);
            } else {
                this.f9235v = new LinearGradient((getMeasuredWidth() - measureText) / 2.0f, 0.0f, (getMeasuredWidth() + measureText) / 2.0f, 0.0f, new int[]{this.f9223j, this.f9222i}, new float[]{measuredWidth4, measuredWidth4 + 0.001f}, Shader.TileMode.CLAMP);
                this.f9216c.setColor(this.f9222i);
                this.f9216c.setShader(this.f9235v);
            }
            canvas.drawText(this.f9238y.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f9216c);
        } else if (i == 2) {
            this.f9216c.setColor(this.f9223j);
            canvas.drawText(this.f9238y.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f9216c);
            canvas.drawCircle(((getMeasuredWidth() + measureText) / 2.0f) + 4.0f + this.f9230q, height, 4.0f, this.f9217d);
            canvas.drawCircle(((getMeasuredWidth() + measureText) / 2.0f) + 24.0f + this.f9231r, height, 4.0f, this.f9218e);
        }
    }

    /* renamed from: a */
    public final int m13441a(int i) {
        double d;
        double d2;
        if (i >= 0 && i <= 160) {
            return 0;
        }
        if (160 < i && i <= 243) {
            d = 3.072289156626506d;
            d2 = i - 160;
            Double.isNaN(d2);
        } else if ((243 < i && i <= 1160) || 1160 >= i || i > 1243) {
            return 255;
        } else {
            d = -3.072289156626506d;
            d2 = i - 1243;
            Double.isNaN(d2);
        }
        return (int) (d2 * d);
    }

    /* renamed from: a */
    public final void m13438a(Canvas canvas) {
        this.f9232s = new RectF();
        if (this.f9229p == 0.0f) {
            this.f9229p = getMeasuredHeight() / 2;
        }
        RectF rectF = this.f9232s;
        rectF.left = 2.0f;
        rectF.top = 2.0f;
        rectF.right = getMeasuredWidth() - 2;
        this.f9232s.bottom = getMeasuredHeight() - 2;
        ButtonController e = m13423e();
        int i = this.f9213B;
        if (i == 0) {
            if (e.mo1637b()) {
                this.f9233t = new LinearGradient(0.0f, getMeasuredHeight() / 2, getMeasuredWidth(), getMeasuredHeight() / 2, this.f9219f, (float[]) null, Shader.TileMode.CLAMP);
                this.f9215b.setShader(this.f9233t);
            } else {
                if (this.f9215b.getShader() != null) {
                    this.f9215b.setShader(null);
                }
                this.f9215b.setColor(this.f9219f[0]);
            }
            RectF rectF2 = this.f9232s;
            float f = this.f9229p;
            canvas.drawRoundRect(rectF2, f, f, this.f9215b);
        } else if (i == 1) {
            if (e.mo1637b()) {
                this.f9228o = this.f9225l / (this.f9226m + 0.0f);
                int[] iArr = this.f9219f;
                int[] iArr2 = {iArr[0], iArr[1], this.f9221h};
                float f2 = this.f9228o;
                this.f9234u = new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, iArr2, new float[]{0.0f, f2, f2 + 0.001f}, Shader.TileMode.CLAMP);
                this.f9215b.setShader(this.f9234u);
            } else {
                this.f9228o = this.f9225l / (this.f9226m + 0.0f);
                float measuredWidth = getMeasuredWidth();
                int[] iArr3 = {this.f9219f[0], this.f9221h};
                float f3 = this.f9228o;
                this.f9234u = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr3, new float[]{f3, f3 + 0.001f}, Shader.TileMode.CLAMP);
                this.f9215b.setColor(this.f9219f[0]);
                this.f9215b.setShader(this.f9234u);
            }
            RectF rectF3 = this.f9232s;
            float f4 = this.f9229p;
            canvas.drawRoundRect(rectF3, f4, f4, this.f9215b);
        } else if (i == 2) {
            if (e.mo1637b()) {
                this.f9233t = new LinearGradient(0.0f, getMeasuredHeight() / 2, getMeasuredWidth(), getMeasuredHeight() / 2, this.f9219f, (float[]) null, Shader.TileMode.CLAMP);
                this.f9215b.setShader(this.f9233t);
            } else {
                this.f9215b.setShader(null);
                this.f9215b.setColor(this.f9219f[0]);
            }
            RectF rectF4 = this.f9232s;
            float f5 = this.f9229p;
            canvas.drawRoundRect(rectF4, f5, f5, this.f9215b);
        }
    }
}
