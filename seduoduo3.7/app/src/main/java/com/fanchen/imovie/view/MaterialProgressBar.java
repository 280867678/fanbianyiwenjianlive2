package com.fanchen.imovie.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import com.aiyouni.sdd67.R;
import us.ljj.vip01.C5413R;

/* loaded from: classes.dex */
public class MaterialProgressBar extends View {

    /* renamed from: t */
    public boolean f12928t;

    /* renamed from: x */
    public ProgressCallback f12932x;

    /* renamed from: a */
    public int f12909a = 15;

    /* renamed from: b */
    public int f12910b = 3;

    /* renamed from: c */
    public int f12911c = 1;

    /* renamed from: d */
    public final int f12912d = 16;

    /* renamed from: e */
    public final int f12913e = 270;

    /* renamed from: f */
    public boolean f12914f = false;

    /* renamed from: g */
    public double f12915g = 0.0d;

    /* renamed from: h */
    public double f12916h = 460.0d;

    /* renamed from: i */
    public float f12917i = 0.0f;

    /* renamed from: j */
    public boolean f12918j = true;

    /* renamed from: k */
    public long f12919k = 0;

    /* renamed from: l */
    public final long f12920l = 200;

    /* renamed from: m */
    public int f12921m = Color.parseColor("#3CAAFF");

    /* renamed from: n */
    public int f12922n = 16777215;

    /* renamed from: o */
    public Paint f12923o = new Paint();

    /* renamed from: p */
    public Paint f12924p = new Paint();

    /* renamed from: q */
    public RectF f12925q = new RectF();

    /* renamed from: r */
    public float f12926r = 230.0f;

    /* renamed from: s */
    public long f12927s = 0;

    /* renamed from: u */
    public float f12929u = 0.0f;

    /* renamed from: v */
    public float f12930v = 0.0f;

    /* renamed from: w */
    public boolean f12931w = false;

    /* loaded from: classes.dex */
    public interface ProgressCallback {
        /* renamed from: a */
        void m31485a(float f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class WheelSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<WheelSavedState> CREATOR = new Parcelable.Creator<WheelSavedState>() { // from class: com.fanchen.imovie.view.MaterialProgressBar.WheelSavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public WheelSavedState createFromParcel(Parcel parcel) {
                return new WheelSavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public WheelSavedState[] newArray(int i) {
                return new WheelSavedState[i];
            }
        };

        /* renamed from: a */
        public float f12933a;

        /* renamed from: b */
        public float f12934b;

        /* renamed from: c */
        public boolean f12935c;

        /* renamed from: d */
        public float f12936d;

        /* renamed from: e */
        public int f12937e;

        /* renamed from: f */
        public int f12938f;

        /* renamed from: g */
        public int f12939g;

        /* renamed from: h */
        public int f12940h;

        /* renamed from: i */
        public int f12941i;

        /* renamed from: j */
        public boolean f12942j;

        /* renamed from: k */
        public boolean f12943k;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.f12933a);
            parcel.writeFloat(this.f12934b);
            parcel.writeByte(this.f12935c ? (byte) 1 : (byte) 0);
            parcel.writeFloat(this.f12936d);
            parcel.writeInt(this.f12937e);
            parcel.writeInt(this.f12938f);
            parcel.writeInt(this.f12939g);
            parcel.writeInt(this.f12940h);
            parcel.writeInt(this.f12941i);
            parcel.writeByte(this.f12942j ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f12943k ? (byte) 1 : (byte) 0);
        }

        public WheelSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public WheelSavedState(Parcel parcel) {
            super(parcel);
            this.f12933a = parcel.readFloat();
            this.f12934b = parcel.readFloat();
            boolean z = true;
            this.f12935c = parcel.readByte() != 0;
            this.f12936d = parcel.readFloat();
            this.f12937e = parcel.readInt();
            this.f12938f = parcel.readInt();
            this.f12939g = parcel.readInt();
            this.f12940h = parcel.readInt();
            this.f12941i = parcel.readInt();
            this.f12942j = parcel.readByte() != 0;
            this.f12943k = parcel.readByte() == 0 ? false : z;
        }
    }

    public MaterialProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m31488a(context.obtainStyledAttributes(attributeSet, C5413R.styleable.ProgressWheel));
    }

    /* renamed from: a */
    public final void m31490a(int i, int i2) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        if (!this.f12914f) {
            int i3 = (i - paddingLeft) - paddingRight;
            int min = Math.min(Math.min(i3, (i2 - paddingBottom) - paddingTop), (this.f12909a * 2) - (this.f12910b * 2));
            int i4 = ((i3 - min) / 2) + paddingLeft;
            int i5 = ((((i2 - paddingTop) - paddingBottom) - min) / 2) + paddingTop;
            int i6 = this.f12910b;
            this.f12925q = new RectF(i4 + i6, i5 + i6, (i4 + min) - i6, (i5 + min) - i6);
            return;
        }
        int i7 = this.f12910b;
        this.f12925q = new RectF(paddingLeft + i7, paddingTop + i7, (i - paddingRight) - i7, (i2 - paddingBottom) - i7);
    }

    /* renamed from: b */
    public final void m31487b() {
        this.f12923o.setColor(this.f12921m);
        this.f12923o.setAntiAlias(true);
        this.f12923o.setStyle(Paint.Style.STROKE);
        this.f12923o.setStrokeWidth(this.f12910b);
        this.f12924p.setColor(this.f12922n);
        this.f12924p.setAntiAlias(true);
        this.f12924p.setStyle(Paint.Style.STROKE);
        this.f12924p.setStrokeWidth(this.f12911c);
    }

    /* renamed from: c */
    public void m31486c() {
        this.f12927s = SystemClock.uptimeMillis();
        this.f12931w = true;
        invalidate();
    }

    public int getBarColor() {
        return this.f12921m;
    }

    public int getBarWidth() {
        return this.f12910b;
    }

    public int getCircleRadius() {
        return this.f12909a;
    }

    public float getProgress() {
        if (this.f12931w) {
            return -1.0f;
        }
        return this.f12929u / 360.0f;
    }

    public int getRimColor() {
        return this.f12922n;
    }

    public int getRimWidth() {
        return this.f12911c;
    }

    public float getSpinSpeed() {
        return this.f12926r / 360.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        float f2;
        super.onDraw(canvas);
        canvas.drawArc(this.f12925q, 360.0f, 360.0f, false, this.f12924p);
        boolean z = true;
        if (this.f12931w) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.f12927s;
            m31489a(uptimeMillis);
            this.f12929u += (((float) uptimeMillis) * this.f12926r) / 1000.0f;
            float f3 = this.f12929u;
            if (f3 > 360.0f) {
                this.f12929u = f3 - 360.0f;
                m31492a(-1.0f);
            }
            this.f12927s = SystemClock.uptimeMillis();
            float f4 = this.f12929u - 90.0f;
            float f5 = this.f12917i + 16.0f;
            if (isInEditMode()) {
                f4 = 0.0f;
                f5 = 135.0f;
            }
            canvas.drawArc(this.f12925q, f4, f5, false, this.f12923o);
        } else {
            float f6 = this.f12929u;
            if (f6 != this.f12930v) {
                this.f12929u = Math.min(this.f12929u + ((((float) (SystemClock.uptimeMillis() - this.f12927s)) / 1000.0f) * this.f12926r), this.f12930v);
                this.f12927s = SystemClock.uptimeMillis();
            } else {
                z = false;
            }
            if (f6 != this.f12929u) {
                m31493a();
            }
            float f7 = this.f12929u;
            if (!this.f12928t) {
                f2 = ((float) (1.0d - Math.pow(1.0f - (f7 / 360.0f), 4.0f))) * 360.0f;
                f = ((float) (1.0d - Math.pow(1.0f - (this.f12929u / 360.0f), 2.0f))) * 360.0f;
            } else {
                f = f7;
                f2 = 0.0f;
            }
            canvas.drawArc(this.f12925q, f2 - 90.0f, isInEditMode() ? 360.0f : f, false, this.f12923o);
        }
        if (z) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int paddingLeft = this.f12909a + getPaddingLeft() + getPaddingRight();
        int paddingTop = this.f12909a + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            paddingLeft = size;
        } else if (mode == Integer.MIN_VALUE) {
            paddingLeft = Math.min(paddingLeft, size);
        }
        if (mode2 == 1073741824 || mode == 1073741824) {
            paddingTop = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            paddingTop = Math.min(paddingTop, size2);
        }
        setMeasuredDimension(paddingLeft, paddingTop);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof WheelSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        WheelSavedState wheelSavedState = (WheelSavedState) parcelable;
        super.onRestoreInstanceState(wheelSavedState.getSuperState());
        this.f12929u = wheelSavedState.f12933a;
        this.f12930v = wheelSavedState.f12934b;
        this.f12931w = wheelSavedState.f12935c;
        this.f12926r = wheelSavedState.f12936d;
        this.f12910b = wheelSavedState.f12937e;
        this.f12921m = wheelSavedState.f12938f;
        this.f12911c = wheelSavedState.f12939g;
        this.f12922n = wheelSavedState.f12940h;
        this.f12909a = wheelSavedState.f12941i;
        this.f12928t = wheelSavedState.f12942j;
        this.f12914f = wheelSavedState.f12943k;
        this.f12927s = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        WheelSavedState wheelSavedState = new WheelSavedState(super.onSaveInstanceState());
        wheelSavedState.f12933a = this.f12929u;
        wheelSavedState.f12934b = this.f12930v;
        wheelSavedState.f12935c = this.f12931w;
        wheelSavedState.f12936d = this.f12926r;
        wheelSavedState.f12937e = this.f12910b;
        wheelSavedState.f12938f = this.f12921m;
        wheelSavedState.f12939g = this.f12911c;
        wheelSavedState.f12940h = this.f12922n;
        wheelSavedState.f12941i = this.f12909a;
        wheelSavedState.f12942j = this.f12928t;
        wheelSavedState.f12943k = this.f12914f;
        return wheelSavedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m31490a(i, i2);
        m31487b();
        invalidate();
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            this.f12927s = SystemClock.uptimeMillis();
        }
    }

    public void setBarColor(int i) {
        this.f12921m = i;
        m31487b();
        if (!this.f12931w) {
            invalidate();
        }
    }

    public void setBarWidth(int i) {
        this.f12910b = i;
        if (!this.f12931w) {
            invalidate();
        }
    }

    public void setCallback(ProgressCallback progressCallback) {
        this.f12932x = progressCallback;
        if (!this.f12931w) {
            m31493a();
        }
    }

    public void setCircleRadius(int i) {
        this.f12909a = i;
        if (!this.f12931w) {
            invalidate();
        }
    }

    public void setInstantProgress(float f) {
        if (this.f12931w) {
            this.f12929u = 0.0f;
            this.f12931w = false;
        }
        if (f > 1.0f) {
            f -= 1.0f;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        if (f != this.f12930v) {
            this.f12930v = Math.min(f * 360.0f, 360.0f);
            this.f12929u = this.f12930v;
            this.f12927s = SystemClock.uptimeMillis();
            invalidate();
        }
    }

    public void setLinearProgress(boolean z) {
        this.f12928t = z;
        if (!this.f12931w) {
            invalidate();
        }
    }

    public void setProgress(float f) {
        if (this.f12931w) {
            this.f12929u = 0.0f;
            this.f12931w = false;
            m31493a();
        }
        if (f > 1.0f) {
            f -= 1.0f;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        float f2 = this.f12930v;
        if (f != f2) {
            if (this.f12929u == f2) {
                this.f12927s = SystemClock.uptimeMillis();
            }
            this.f12930v = Math.min(f * 360.0f, 360.0f);
            invalidate();
        }
    }

    public void setRimColor(int i) {
        this.f12922n = i;
        m31487b();
        if (!this.f12931w) {
            invalidate();
        }
    }

    public void setRimWidth(int i) {
        this.f12911c = i;
        if (!this.f12931w) {
            invalidate();
        }
    }

    public void setSpinSpeed(float f) {
        this.f12926r = f * 360.0f;
    }

    /* renamed from: a */
    public final void m31488a(TypedArray typedArray) {
        this.f12910b = m31491a(this.f12910b, getResources());
        this.f12911c = m31491a(this.f12911c, getResources());
        this.f12909a = m31491a(this.f12909a, getResources());
        this.f12914f = false;
        this.f12926r = (this.f12926r / 360.0f) * 360.0f;
        this.f12909a = (int) typedArray.getDimension(1, this.f12909a);
        this.f12910b = (int) typedArray.getDimension(0, this.f12910b);
        this.f12911c = (int) typedArray.getDimension(2, this.f12911c);
        this.f12928t = false;
        m31486c();
        typedArray.recycle();
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
        this.f12921m = typedValue.data;
    }

    public MaterialProgressBar(Context context) {
        super(context);
    }

    /* renamed from: a */
    public final void m31489a(long j) {
        long j2 = this.f12919k;
        if (j2 >= 200) {
            this.f12915g += j;
            double d = this.f12915g;
            double d2 = this.f12916h;
            if (d > d2) {
                this.f12915g = d - d2;
                this.f12919k = 0L;
                this.f12918j = !this.f12918j;
            }
            float cos = (((float) Math.cos(((this.f12915g / this.f12916h) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
            if (this.f12918j) {
                this.f12917i = cos * 254.0f;
                return;
            }
            float f = (1.0f - cos) * 254.0f;
            this.f12929u += this.f12917i - f;
            this.f12917i = f;
            return;
        }
        this.f12919k = j2 + j;
    }

    /* renamed from: a */
    public final void m31492a(float f) {
        ProgressCallback progressCallback = this.f12932x;
        if (progressCallback != null) {
            progressCallback.m31485a(f);
        }
    }

    /* renamed from: a */
    public final void m31493a() {
        if (this.f12932x != null) {
            this.f12932x.m31485a(Math.round((this.f12929u * 100.0f) / 360.0f) / 100.0f);
        }
    }

    /* renamed from: a */
    public int m31491a(float f, Resources resources) {
        return (int) TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
    }
}
