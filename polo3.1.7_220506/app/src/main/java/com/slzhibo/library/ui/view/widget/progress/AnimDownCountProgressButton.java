package com.slzhibo.library.ui.view.widget.progress;

import android.animation.ValueAnimator;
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
import android.support.p004v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.slzhibo.library.R$string;
import com.slzhibo.library.R$styleable;
import p067e.slzhibo.library.ui.view.widget.progress.ButtonController;
import p067e.slzhibo.library.ui.view.widget.progress.DefaultButtonController;
import p067e.slzhibo.library.utils.SystemUtils;

/* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimDownCountProgressButton */
/* loaded from: classes2.dex */
public class AnimDownCountProgressButton extends AppCompatTextView {

    /* renamed from: b */
    public Paint f9185b;

    /* renamed from: c */
    public volatile Paint f9186c;

    /* renamed from: d */
    public int[] f9187d;

    /* renamed from: e */
    public int f9188e;

    /* renamed from: f */
    public int f9189f;

    /* renamed from: g */
    public int f9190g;

    /* renamed from: h */
    public float f9191h;

    /* renamed from: i */
    public float f9192i;

    /* renamed from: j */
    public int f9193j;

    /* renamed from: k */
    public int f9194k;

    /* renamed from: l */
    public int f9195l;

    /* renamed from: m */
    public float f9196m;

    /* renamed from: n */
    public float f9197n;

    /* renamed from: o */
    public RectF f9198o;

    /* renamed from: p */
    public LinearGradient f9199p;

    /* renamed from: q */
    public LinearGradient f9200q;

    /* renamed from: r */
    public ValueAnimator f9201r;

    /* renamed from: s */
    public CharSequence f9202s;

    /* renamed from: t */
    public ButtonController f9203t;

    /* renamed from: u */
    public int f9204u;

    /* renamed from: v */
    public boolean f9205v;

    /* renamed from: w */
    public boolean f9206w;

    /* renamed from: x */
    public AbstractC2970b f9207x;

    /* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimDownCountProgressButton$SavedState */
    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2968a();

        /* renamed from: b */
        public int f9208b;

        /* renamed from: c */
        public int f9209c;

        /* renamed from: d */
        public String f9210d;

        /* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimDownCountProgressButton$SavedState$a */
        /* loaded from: classes2.dex */
        public static class C2968a implements Parcelable.Creator<SavedState> {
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

        public /* synthetic */ SavedState(Parcel parcel, C2969a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f9208b);
            parcel.writeInt(this.f9209c);
            parcel.writeString(this.f9210d);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f9208b = parcel.readInt();
            this.f9209c = parcel.readInt();
            this.f9210d = parcel.readString();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimDownCountProgressButton$a */
    /* loaded from: classes2.dex */
    public class C2969a implements ValueAnimator.AnimatorUpdateListener {
        public C2969a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AnimDownCountProgressButton animDownCountProgressButton = AnimDownCountProgressButton.this;
            animDownCountProgressButton.f9193j = (int) (animDownCountProgressButton.f9192i * (1.0f - floatValue));
            if (AnimDownCountProgressButton.this.f9193j > 0) {
                AnimDownCountProgressButton animDownCountProgressButton2 = AnimDownCountProgressButton.this;
                animDownCountProgressButton2.f9202s = animDownCountProgressButton2.getContext().getString(R$string.fq_git_batter, String.valueOf(AnimDownCountProgressButton.this.f9193j));
                AnimDownCountProgressButton.this.invalidate();
            } else if (AnimDownCountProgressButton.this.f9193j == 0 && AnimDownCountProgressButton.this.f9206w) {
                AnimDownCountProgressButton.this.f9206w = false;
                AnimDownCountProgressButton.this.setCurrentText(R$string.fq_text_send);
                if (AnimDownCountProgressButton.this.f9207x != null) {
                    AnimDownCountProgressButton.this.f9207x.onFinish();
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.progress.AnimDownCountProgressButton$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2970b {
        void onFinish();

        void onStart();
    }

    public AnimDownCountProgressButton(Context context) {
        this(context, null);
    }

    @Override // android.support.p004v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
    }

    public float getButtonRadius() {
        return this.f9197n;
    }

    public int getMaxProgress() {
        return this.f9194k;
    }

    public int getMinProgress() {
        return this.f9195l;
    }

    public float getProgress() {
        return this.f9192i;
    }

    public int getState() {
        return this.f9204u;
    }

    public int getTextColor() {
        return this.f9189f;
    }

    public int getTextCoverColor() {
        return this.f9190g;
    }

    @Override // android.widget.TextView
    public float getTextSize() {
        return this.f9191h;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode()) {
            m13446c(canvas);
        }
    }

    public void setButtonRadius(float f) {
        this.f9197n = f;
    }

    public void setCurrentText(CharSequence charSequence) {
        this.f9202s = charSequence;
        invalidate();
    }

    public void setDownCountListener(AbstractC2970b bVar) {
        this.f9207x = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f9204u = 0;
        m13448c();
        invalidate();
    }

    public void setFullCorner(boolean z) {
        this.f9205v = z;
        invalidate();
    }

    public void setMaxProgress(int i) {
        this.f9194k = i;
    }

    public void setMinProgress(int i) {
        this.f9195l = i;
    }

    public void setProgress(float f) {
        this.f9192i = f;
    }

    public void setProgressBtnBackgroundColor(int i) {
        m13447c(i, i);
    }

    public void setProgressBtnBackgroundSecondColor(int i) {
        this.f9188e = i;
    }

    public void setState(int i) {
        if (this.f9204u != i) {
            this.f9204u = i;
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        this.f9189f = i;
    }

    public void setTextCoverColor(int i) {
        this.f9190g = i;
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        this.f9191h = f;
        this.f9186c.setTextSize(SystemUtils.m1595b(f));
    }

    public AnimDownCountProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9191h = 50.0f;
        this.f9192i = -1.0f;
        this.f9205v = true;
        this.f9206w = true;
        if (!isInEditMode()) {
            m13451b();
            m13457a(context, attributeSet);
            m13459a();
            m13444d();
            return;
        }
        m13451b();
    }

    /* renamed from: b */
    public final void m13451b() {
        this.f9203t = new DefaultButtonController();
    }

    /* renamed from: c */
    public final int[] m13447c(int i, int i2) {
        this.f9187d = new int[2];
        int[] iArr = this.f9187d;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    /* renamed from: d */
    public final void m13444d() {
        this.f9201r = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(5000L);
        this.f9201r.setInterpolator(new LinearInterpolator());
        this.f9201r.addUpdateListener(new C2969a());
    }

    /* renamed from: b */
    public final void m13450b(Canvas canvas) {
        float height = (canvas.getHeight() / 2) - ((this.f9186c.descent() / 2.0f) + (this.f9186c.ascent() / 2.0f));
        if (this.f9202s == null) {
            this.f9202s = "";
        }
        float measureText = this.f9186c.measureText(this.f9202s.toString());
        int i = this.f9204u;
        if (i == 0) {
            this.f9186c.setShader(null);
            this.f9186c.setColor(this.f9190g);
            canvas.drawText(this.f9202s.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f9186c);
        } else if (i == 1) {
            float measuredWidth = getMeasuredWidth() * this.f9196m;
            float f = measureText / 2.0f;
            float measuredWidth2 = (getMeasuredWidth() / 2) - f;
            float measuredWidth3 = (getMeasuredWidth() / 2) + f;
            float measuredWidth4 = ((f - (getMeasuredWidth() / 2)) + measuredWidth) / measureText;
            if (measuredWidth <= measuredWidth2) {
                this.f9186c.setShader(null);
                this.f9186c.setColor(this.f9189f);
            } else if (measuredWidth2 >= measuredWidth || measuredWidth > measuredWidth3) {
                this.f9186c.setShader(null);
                this.f9186c.setColor(this.f9190g);
            } else {
                this.f9200q = new LinearGradient((getMeasuredWidth() - measureText) / 2.0f, 0.0f, (getMeasuredWidth() + measureText) / 2.0f, 0.0f, new int[]{this.f9190g, this.f9189f}, new float[]{measuredWidth4, measuredWidth4 + 0.001f}, Shader.TileMode.CLAMP);
                this.f9186c.setColor(this.f9189f);
                this.f9186c.setShader(this.f9200q);
            }
            canvas.drawText(this.f9202s.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f9186c);
        }
    }

    public void setCurrentText(int i) {
        this.f9202s = getContext().getResources().getText(i);
        invalidate();
    }

    /* renamed from: a */
    public final void m13457a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AnimDownloadProgressButton);
        int color = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_background_color, Color.parseColor("#6699ff"));
        m13447c(color, color);
        this.f9188e = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_background_second_color, -3355444);
        this.f9197n = obtainStyledAttributes.getFloat(R$styleable.AnimDownloadProgressButton_progressbtn_radius, getMeasuredHeight() / 2);
        this.f9191h = obtainStyledAttributes.getFloat(R$styleable.AnimDownloadProgressButton_progressbtn_text_size, 50.0f);
        this.f9189f = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_text_color, color);
        this.f9190g = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_text_covercolor, -1);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.AnimDownloadProgressButton_progressbtn_enable_gradient, false);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.AnimDownloadProgressButton_progressbtn_enable_press, false);
        DefaultButtonController cVar = (DefaultButtonController) this.f9203t;
        cVar.m1638a(z);
        cVar.m1635b(z2);
        if (z) {
            m13447c(this.f9203t.mo1639a(this.f9187d[0]), this.f9187d[0]);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: c */
    public final void m13446c(Canvas canvas) {
        m13456a(canvas);
        m13450b(canvas);
    }

    /* renamed from: c */
    public void m13448c() {
        ValueAnimator valueAnimator = this.f9201r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f9201r.removeAllListeners();
        }
    }

    /* renamed from: a */
    public final void m13459a() {
        this.f9194k = 50;
        this.f9195l = 0;
        this.f9192i = 0.0f;
        this.f9185b = new Paint();
        this.f9185b.setAntiAlias(true);
        this.f9185b.setStyle(Paint.Style.FILL);
        this.f9186c = new Paint();
        this.f9186c.setAntiAlias(true);
        this.f9186c.setTextSize(SystemUtils.m1595b(this.f9191h));
        if (Build.VERSION.SDK_INT >= 11) {
            setLayerType(1, this.f9186c);
        }
        this.f9204u = 0;
        invalidate();
    }

    /* renamed from: a */
    public final void m13456a(Canvas canvas) {
        this.f9198o = new RectF();
        if (this.f9197n == 0.0f) {
            this.f9197n = getMeasuredHeight() / 2;
        }
        this.f9198o.left = this.f9205v ? 0.0f : -100.0f;
        RectF rectF = this.f9198o;
        rectF.top = 0.0f;
        rectF.right = getMeasuredWidth();
        this.f9198o.bottom = getMeasuredHeight();
        int i = this.f9204u;
        if (i == 0) {
            if (this.f9185b.getShader() != null) {
                this.f9185b.setShader(null);
            }
            if (isEnabled()) {
                this.f9185b.setColor(this.f9188e);
            } else {
                this.f9185b.setColor(Color.parseColor("#ff666666"));
            }
            RectF rectF2 = this.f9198o;
            float f = this.f9197n;
            canvas.drawRoundRect(rectF2, f, f, this.f9185b);
        } else if (i == 1) {
            this.f9196m = this.f9193j / (this.f9194k + 0.0f);
            float measuredWidth = getMeasuredWidth();
            int[] iArr = {this.f9187d[0], this.f9188e};
            float f2 = this.f9196m;
            this.f9199p = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr, new float[]{f2, f2 + 0.001f}, Shader.TileMode.CLAMP);
            this.f9185b.setColor(this.f9187d[0]);
            this.f9185b.setShader(this.f9199p);
            RectF rectF3 = this.f9198o;
            float f3 = this.f9197n;
            canvas.drawRoundRect(rectF3, f3, f3, this.f9185b);
        }
    }

    /* renamed from: a */
    public void m13458a(int i) {
        this.f9204u = 1;
        this.f9192i = i;
        this.f9193j = 0;
        AbstractC2970b bVar = this.f9207x;
        if (bVar != null) {
            bVar.onStart();
        }
        this.f9206w = true;
        this.f9201r.start();
    }
}
