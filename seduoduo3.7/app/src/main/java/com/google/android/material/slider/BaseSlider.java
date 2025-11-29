package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewOverlayImpl;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.slider.BaseOnChangeListener;
import com.google.android.material.slider.BaseOnSliderTouchListener;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.google.android.material.tooltip.TooltipDrawable;
import com.lody.virtual.remote.InstalledAppInfo;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends BaseOnChangeListener<S>, T extends BaseOnSliderTouchListener<S>> extends View {

    /* renamed from: a */
    public static final String f23501a = "BaseSlider";

    /* renamed from: b */
    public static final int f23502b = C3162R.C3169style.Widget_MaterialComponents_Slider;

    /* renamed from: A */
    public int f23503A;

    /* renamed from: B */
    public int f23504B;

    /* renamed from: C */
    public int f23505C;

    /* renamed from: D */
    public float f23506D;

    /* renamed from: E */
    public MotionEvent f23507E;

    /* renamed from: F */
    public LabelFormatter f23508F;

    /* renamed from: G */
    public boolean f23509G;

    /* renamed from: H */
    public float f23510H;

    /* renamed from: I */
    public float f23511I;

    /* renamed from: J */
    public ArrayList<Float> f23512J;

    /* renamed from: K */
    public int f23513K;

    /* renamed from: L */
    public int f23514L;

    /* renamed from: M */
    public float f23515M;

    /* renamed from: N */
    public float[] f23516N;

    /* renamed from: O */
    public boolean f23517O;

    /* renamed from: P */
    public int f23518P;

    /* renamed from: Q */
    public boolean f23519Q;

    /* renamed from: R */
    public boolean f23520R;

    /* renamed from: S */
    public boolean f23521S;
    @NonNull

    /* renamed from: T */
    public ColorStateList f23522T;
    @NonNull

    /* renamed from: U */
    public ColorStateList f23523U;
    @NonNull

    /* renamed from: V */
    public ColorStateList f23524V;
    @NonNull

    /* renamed from: W */
    public ColorStateList f23525W;
    @NonNull

    /* renamed from: aa */
    public ColorStateList f23526aa;
    @NonNull

    /* renamed from: ba */
    public final MaterialShapeDrawable f23527ba;
    @NonNull

    /* renamed from: c */
    public final Paint f23528c;

    /* renamed from: ca */
    public float f23529ca;
    @NonNull

    /* renamed from: d */
    public final Paint f23530d;

    /* renamed from: da */
    public int f23531da;
    @NonNull

    /* renamed from: e */
    public final Paint f23532e;
    @NonNull

    /* renamed from: f */
    public final Paint f23533f;
    @NonNull

    /* renamed from: g */
    public final Paint f23534g;
    @NonNull

    /* renamed from: h */
    public final Paint f23535h;
    @NonNull

    /* renamed from: i */
    public final AccessibilityHelper f23536i;

    /* renamed from: j */
    public final AccessibilityManager f23537j;

    /* renamed from: k */
    public BaseSlider<S, L, T>.AccessibilityEventSender f23538k;
    @NonNull

    /* renamed from: l */
    public final TooltipDrawableFactory f23539l;
    @NonNull

    /* renamed from: m */
    public final List<TooltipDrawable> f23540m;
    @NonNull

    /* renamed from: n */
    public final List<L> f23541n;
    @NonNull

    /* renamed from: o */
    public final List<T> f23542o;

    /* renamed from: p */
    public boolean f23543p;

    /* renamed from: q */
    public ValueAnimator f23544q;

    /* renamed from: r */
    public ValueAnimator f23545r;

    /* renamed from: s */
    public final int f23546s;

    /* renamed from: t */
    public int f23547t;

    /* renamed from: u */
    public int f23548u;

    /* renamed from: v */
    public int f23549v;

    /* renamed from: w */
    public int f23550w;

    /* renamed from: x */
    public int f23551x;

    /* renamed from: y */
    public int f23552y;

    /* renamed from: z */
    public int f23553z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class AccessibilityEventSender implements Runnable {

        /* renamed from: a */
        public int f23556a;

        public AccessibilityEventSender() {
            this.f23556a = -1;
        }

        /* renamed from: a */
        public void m19938a(int i) {
            this.f23556a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.f23536i.m39127d(this.f23556a, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new Parcelable.Creator<SliderState>() { // from class: com.google.android.material.slider.BaseSlider.SliderState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NonNull
            public SliderState createFromParcel(@NonNull Parcel parcel) {
                return new SliderState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NonNull
            public SliderState[] newArray(int i) {
                return new SliderState[i];
            }
        };

        /* renamed from: a */
        public float f23559a;

        /* renamed from: b */
        public float f23560b;

        /* renamed from: c */
        public ArrayList<Float> f23561c;

        /* renamed from: d */
        public float f23562d;

        /* renamed from: e */
        public boolean f23563e;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.f23559a);
            parcel.writeFloat(this.f23560b);
            parcel.writeList(this.f23561c);
            parcel.writeFloat(this.f23562d);
            parcel.writeBooleanArray(new boolean[]{this.f23563e});
        }

        public SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        public SliderState(@NonNull Parcel parcel) {
            super(parcel);
            this.f23559a = parcel.readFloat();
            this.f23560b = parcel.readFloat();
            this.f23561c = new ArrayList<>();
            parcel.readList(this.f23561c, Float.class.getClassLoader());
            this.f23562d = parcel.readFloat();
            this.f23563e = parcel.createBooleanArray()[0];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface TooltipDrawableFactory {
        /* renamed from: a */
        TooltipDrawable mo19932a();
    }

    public BaseSlider(@NonNull Context context) {
        this(context, null);
    }

    private float[] getActiveRange() {
        float floatValue = ((Float) Collections.max(getValues())).floatValue();
        float floatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.f23512J.size() == 1) {
            floatValue2 = this.f23510H;
        }
        float c = m19972c(floatValue2);
        float c2 = m19972c(floatValue);
        return m19952j() ? new float[]{c2, c} : new float[]{c, c2};
    }

    private float getValueOfTouchPosition() {
        double e = m19963e(this.f23529ca);
        if (m19952j()) {
            e = 1.0d - e;
        }
        float f = this.f23511I;
        float f2 = this.f23510H;
        return (float) ((e * (f - f2)) + f2);
    }

    private float getValueOfTouchPositionAbsolute() {
        float f = this.f23529ca;
        if (m19952j()) {
            f = 1.0f - f;
        }
        float f2 = this.f23511I;
        float f3 = this.f23510H;
        return (f * (f2 - f3)) + f3;
    }

    private void setValuesInternal(@NonNull ArrayList<Float> arrayList) {
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
            if (this.f23512J.size() != arrayList.size() || !this.f23512J.equals(arrayList)) {
                this.f23512J = arrayList;
                this.f23521S = true;
                this.f23514L = 0;
                m19945r();
                m19973c();
                m19968d();
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("At least one value must be set");
    }

    /* renamed from: d */
    public final void m19965d(@NonNull Canvas canvas, int i, int i2) {
        if (m19947p()) {
            int c = (int) (this.f23552y + (m19972c(this.f23512J.get(this.f23514L).floatValue()) * i));
            if (Build.VERSION.SDK_INT < 28) {
                int i3 = this.f23504B;
                canvas.clipRect(c - i3, i2 - i3, c + i3, i3 + i2, Region.Op.UNION);
            }
            canvas.drawCircle(c, i2, this.f23504B, this.f23533f);
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        return this.f23536i.m39142a(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(@NonNull KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.f23528c.setColor(m19993a(this.f23526aa));
        this.f23530d.setColor(m19993a(this.f23525W));
        this.f23534g.setColor(m19993a(this.f23524V));
        this.f23535h.setColor(m19993a(this.f23523U));
        for (TooltipDrawable tooltipDrawable : this.f23540m) {
            if (tooltipDrawable.isStateful()) {
                tooltipDrawable.setState(getDrawableState());
            }
        }
        if (this.f23527ba.isStateful()) {
            this.f23527ba.setState(getDrawableState());
        }
        this.f23533f.setColor(m19993a(this.f23522T));
        this.f23533f.setAlpha(63);
    }

    /* renamed from: e */
    public final double m19963e(float f) {
        float f2 = this.f23515M;
        if (f2 <= 0.0f) {
            return f;
        }
        int i = (int) ((this.f23511I - this.f23510H) / f2);
        return Math.round(f * i) / i;
    }

    /* renamed from: f */
    public final boolean m19960f(float f) {
        double doubleValue = new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.f23510H))).divide(new BigDecimal(Float.toString(this.f23515M)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(doubleValue)) - doubleValue) < 1.0E-4d;
    }

    /* renamed from: g */
    public boolean m19958g() {
        return this.f23508F != null;
    }

    @Override // android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @VisibleForTesting
    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f23536i.m39129d();
    }

    public int getActiveThumbIndex() {
        return this.f23513K;
    }

    public int getFocusedThumbIndex() {
        return this.f23514L;
    }

    @Dimension
    public int getHaloRadius() {
        return this.f23504B;
    }

    @NonNull
    public ColorStateList getHaloTintList() {
        return this.f23522T;
    }

    public int getLabelBehavior() {
        return this.f23550w;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.f23515M;
    }

    public float getThumbElevation() {
        return this.f23527ba.m20165g();
    }

    @Dimension
    public int getThumbRadius() {
        return this.f23503A;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f23527ba.m20158n();
    }

    public float getThumbStrokeWidth() {
        return this.f23527ba.m20156p();
    }

    @NonNull
    public ColorStateList getThumbTintList() {
        return this.f23527ba.m20164h();
    }

    @NonNull
    public ColorStateList getTickActiveTintList() {
        return this.f23523U;
    }

    @NonNull
    public ColorStateList getTickInactiveTintList() {
        return this.f23524V;
    }

    @NonNull
    public ColorStateList getTickTintList() {
        if (this.f23524V.equals(this.f23523U)) {
            return this.f23523U;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    @NonNull
    public ColorStateList getTrackActiveTintList() {
        return this.f23525W;
    }

    @Dimension
    public int getTrackHeight() {
        return this.f23551x;
    }

    @NonNull
    public ColorStateList getTrackInactiveTintList() {
        return this.f23526aa;
    }

    @Dimension
    public int getTrackSidePadding() {
        return this.f23552y;
    }

    @NonNull
    public ColorStateList getTrackTintList() {
        if (this.f23526aa.equals(this.f23525W)) {
            return this.f23525W;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    @Dimension
    public int getTrackWidth() {
        return this.f23518P;
    }

    public float getValueFrom() {
        return this.f23510H;
    }

    public float getValueTo() {
        return this.f23511I;
    }

    @NonNull
    public List<Float> getValues() {
        return new ArrayList(this.f23512J);
    }

    /* renamed from: h */
    public final void m19954h(int i) {
        this.f23518P = Math.max(i - (this.f23552y * 2), 0);
        m19951k();
    }

    /* renamed from: i */
    public final boolean m19953i() {
        ViewParent parent = getParent();
        while (true) {
            boolean z = false;
            if (!(parent instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) {
                z = true;
            }
            if (z && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = parent.getParent();
        }
    }

    /* renamed from: j */
    public final boolean m19952j() {
        return ViewCompat.m39591r(this) == 1;
    }

    /* renamed from: k */
    public final void m19951k() {
        if (this.f23515M > 0.0f) {
            m19944s();
            int min = Math.min((int) (((this.f23511I - this.f23510H) / this.f23515M) + 1.0f), (this.f23518P / (this.f23551x * 2)) + 1);
            float[] fArr = this.f23516N;
            if (fArr == null || fArr.length != min * 2) {
                this.f23516N = new float[min * 2];
            }
            float f = this.f23518P / (min - 1);
            for (int i = 0; i < min * 2; i += 2) {
                float[] fArr2 = this.f23516N;
                fArr2[i] = this.f23552y + ((i / 2) * f);
                fArr2[i + 1] = m19981b();
            }
        }
    }

    /* renamed from: l */
    public final void m19950l() {
        this.f23552y = this.f23547t + Math.max(this.f23503A - this.f23548u, 0);
        if (ViewCompat.m39666K(this)) {
            m19954h(getWidth());
        }
    }

    /* renamed from: m */
    public final void m19949m() {
        for (T t : this.f23542o) {
            t.m20004a(this);
        }
    }

    /* renamed from: n */
    public final void m19948n() {
        for (T t : this.f23542o) {
            t.m20003b(this);
        }
    }

    /* renamed from: o */
    public boolean mo19925o() {
        if (this.f23513K != -1) {
            return true;
        }
        float valueOfTouchPositionAbsolute = getValueOfTouchPositionAbsolute();
        float g = m19957g(valueOfTouchPositionAbsolute);
        this.f23513K = 0;
        float abs = Math.abs(this.f23512J.get(this.f23513K).floatValue() - valueOfTouchPositionAbsolute);
        for (int i = 1; i < this.f23512J.size(); i++) {
            float abs2 = Math.abs(this.f23512J.get(i).floatValue() - valueOfTouchPositionAbsolute);
            float g2 = m19957g(this.f23512J.get(i).floatValue());
            if (Float.compare(abs2, abs) > 1) {
                break;
            }
            boolean z = !m19952j() ? g2 - g < 0.0f : g2 - g > 0.0f;
            if (Float.compare(abs2, abs) < 0) {
                this.f23513K = i;
            } else {
                if (Float.compare(abs2, abs) != 0) {
                    continue;
                } else if (Math.abs(g2 - g) < this.f23546s) {
                    this.f23513K = -1;
                    return false;
                } else if (z) {
                    this.f23513K = i;
                }
            }
            abs = abs2;
        }
        return this.f23513K != -1;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (TooltipDrawable tooltipDrawable : this.f23540m) {
            m19985a(tooltipDrawable);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        BaseSlider<S, L, T>.AccessibilityEventSender accessibilityEventSender = this.f23538k;
        if (accessibilityEventSender != null) {
            removeCallbacks(accessibilityEventSender);
        }
        this.f23543p = false;
        for (TooltipDrawable tooltipDrawable : this.f23540m) {
            m19974b(tooltipDrawable);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        if (this.f23521S) {
            m19944s();
            m19951k();
        }
        super.onDraw(canvas);
        int b = m19981b();
        m19976b(canvas, this.f23518P, b);
        if (((Float) Collections.max(getValues())).floatValue() > this.f23510H) {
            m19990a(canvas, this.f23518P, b);
        }
        m19991a(canvas);
        if ((this.f23509G || isFocused()) && isEnabled()) {
            m19965d(canvas, this.f23518P, b);
            if (this.f23513K != -1) {
                m19964e();
            }
        }
        m19970c(canvas, this.f23518P, b);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, @Nullable Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!z) {
            this.f23513K = -1;
            m19961f();
            this.f23536i.m39137b(this.f23514L);
            return;
        }
        m19966d(i);
        this.f23536i.m39120i(this.f23514L);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, @NonNull KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.f23512J.size() == 1) {
            this.f23513K = 0;
        }
        if (this.f23513K == -1) {
            Boolean a = m19997a(i, keyEvent);
            return a != null ? a.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        this.f23520R |= keyEvent.isLongPress();
        Float a2 = m20000a(i);
        if (a2 != null) {
            if (m19967d(this.f23512J.get(this.f23513K).floatValue() + a2.floatValue())) {
                m19945r();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i != 61) {
                if (i != 66) {
                    return super.onKeyDown(i, keyEvent);
                }
            } else if (keyEvent.hasNoModifiers()) {
                return m19962e(1);
            } else {
                if (keyEvent.isShiftPressed()) {
                    return m19962e(-1);
                }
                return false;
            }
        }
        this.f23513K = -1;
        m19961f();
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, @NonNull KeyEvent keyEvent) {
        this.f23520R = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.f23549v;
        int i4 = 0;
        if (this.f23550w == 1) {
            i4 = this.f23540m.get(0).getIntrinsicHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3 + i4, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.f23510H = sliderState.f23559a;
        this.f23511I = sliderState.f23560b;
        setValuesInternal(sliderState.f23561c);
        this.f23515M = sliderState.f23562d;
        if (sliderState.f23563e) {
            requestFocus();
        }
        m19968d();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.f23559a = this.f23510H;
        sliderState.f23560b = this.f23511I;
        sliderState.f23561c = new ArrayList<>(this.f23512J);
        sliderState.f23562d = this.f23515M;
        sliderState.f23563e = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        m19954h(i);
        m19945r();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        this.f23529ca = (x - this.f23552y) / this.f23518P;
        this.f23529ca = Math.max(0.0f, this.f23529ca);
        this.f23529ca = Math.min(1.0f, this.f23529ca);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f23506D = x;
            if (!m19953i()) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (mo19925o()) {
                    requestFocus();
                    this.f23509G = true;
                    m19946q();
                    m19945r();
                    invalidate();
                    m19949m();
                }
            }
        } else if (actionMasked == 1) {
            this.f23509G = false;
            MotionEvent motionEvent2 = this.f23507E;
            if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.f23507E.getX() - motionEvent.getX()) <= this.f23546s && Math.abs(this.f23507E.getY() - motionEvent.getY()) <= this.f23546s && mo19925o()) {
                m19949m();
            }
            if (this.f23513K != -1) {
                m19946q();
                this.f23513K = -1;
                m19948n();
            }
            m19961f();
            invalidate();
        } else if (actionMasked == 2) {
            if (!this.f23509G) {
                if (m19953i() && Math.abs(x - this.f23506D) < this.f23546s) {
                    return false;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                m19949m();
            }
            if (mo19925o()) {
                this.f23509G = true;
                m19946q();
                m19945r();
                invalidate();
            }
        }
        setPressed(this.f23509G);
        this.f23507E = MotionEvent.obtain(motionEvent);
        return true;
    }

    /* renamed from: p */
    public final boolean m19947p() {
        return this.f23519Q || Build.VERSION.SDK_INT < 21 || !(getBackground() instanceof RippleDrawable);
    }

    /* renamed from: q */
    public final boolean m19946q() {
        return m19967d(getValueOfTouchPosition());
    }

    /* renamed from: r */
    public final void m19945r() {
        if (!m19947p() && getMeasuredWidth() > 0) {
            Drawable background = getBackground();
            if (background instanceof RippleDrawable) {
                int c = (int) ((m19972c(this.f23512J.get(this.f23514L).floatValue()) * this.f23518P) + this.f23552y);
                int b = m19981b();
                int i = this.f23504B;
                DrawableCompat.m39967a(background, c - i, b - i, c + i, b + i);
            }
        }
    }

    /* renamed from: s */
    public final void m19944s() {
        if (this.f23521S) {
            m19942u();
            m19941v();
            m19943t();
            m19940w();
            m19939x();
            this.f23521S = false;
        }
    }

    public void setActiveThumbIndex(int i) {
        this.f23513K = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.f23512J.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.f23514L = i;
        this.f23536i.m39120i(this.f23514L);
        postInvalidate();
    }

    public void setHaloRadius(@IntRange(from = 0) @Dimension int i) {
        if (i != this.f23504B) {
            this.f23504B = i;
            Drawable background = getBackground();
            if (m19947p() || !(background instanceof RippleDrawable)) {
                postInvalidate();
            } else {
                DrawableUtils.m20866a((RippleDrawable) background, this.f23504B);
            }
        }
    }

    public void setHaloRadiusResource(@DimenRes int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(@NonNull ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f23522T)) {
            this.f23522T = colorStateList;
            Drawable background = getBackground();
            if (m19947p() || !(background instanceof RippleDrawable)) {
                this.f23533f.setColor(m19993a(colorStateList));
                this.f23533f.setAlpha(63);
                invalidate();
                return;
            }
            ((RippleDrawable) background).setColor(colorStateList);
        }
    }

    public void setLabelBehavior(int i) {
        if (this.f23550w != i) {
            this.f23550w = i;
            requestLayout();
        }
    }

    public void setLabelFormatter(@Nullable LabelFormatter labelFormatter) {
        this.f23508F = labelFormatter;
    }

    public void setSeparationUnit(int i) {
        this.f23531da = i;
    }

    public void setStepSize(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(f), Float.toString(this.f23510H), Float.toString(this.f23511I)));
        } else if (this.f23515M != f) {
            this.f23515M = f;
            this.f23521S = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f) {
        this.f23527ba.m20185b(f);
    }

    public void setThumbElevationResource(@DimenRes int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbRadius(@IntRange(from = 0) @Dimension int i) {
        if (i != this.f23503A) {
            this.f23503A = i;
            m19950l();
            this.f23527ba.setShapeAppearanceModel(ShapeAppearanceModel.m20136a().m20109a(0, this.f23503A).m20111a());
            MaterialShapeDrawable materialShapeDrawable = this.f23527ba;
            int i2 = this.f23503A;
            materialShapeDrawable.setBounds(0, 0, i2 * 2, i2 * 2);
            postInvalidate();
        }
    }

    public void setThumbRadiusResource(@DimenRes int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(@Nullable ColorStateList colorStateList) {
        this.f23527ba.m20183b(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(@ColorRes int i) {
        if (i != 0) {
            setThumbStrokeColor(AppCompatResources.m42476b(getContext(), i));
        }
    }

    public void setThumbStrokeWidth(float f) {
        this.f23527ba.m20169e(f);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(@DimenRes int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(@NonNull ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f23527ba.m20164h())) {
            this.f23527ba.m20200a(colorStateList);
            invalidate();
        }
    }

    public void setTickActiveTintList(@NonNull ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f23523U)) {
            this.f23523U = colorStateList;
            this.f23535h.setColor(m19993a(this.f23523U));
            invalidate();
        }
    }

    public void setTickInactiveTintList(@NonNull ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f23524V)) {
            this.f23524V = colorStateList;
            this.f23534g.setColor(m19993a(this.f23524V));
            invalidate();
        }
    }

    public void setTickTintList(@NonNull ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.f23517O != z) {
            this.f23517O = z;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(@NonNull ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f23525W)) {
            this.f23525W = colorStateList;
            this.f23530d.setColor(m19993a(this.f23525W));
            invalidate();
        }
    }

    public void setTrackHeight(@IntRange(from = 0) @Dimension int i) {
        if (this.f23551x != i) {
            this.f23551x = i;
            m19955h();
            postInvalidate();
        }
    }

    public void setTrackInactiveTintList(@NonNull ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f23526aa)) {
            this.f23526aa = colorStateList;
            this.f23528c.setColor(m19993a(this.f23526aa));
            invalidate();
        }
    }

    public void setTrackTintList(@NonNull ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.f23510H = f;
        this.f23521S = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.f23511I = f;
        this.f23521S = true;
        postInvalidate();
    }

    public void setValues(@NonNull Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }

    /* renamed from: t */
    public final void m19943t() {
        if (this.f23515M > 0.0f && !m19960f(this.f23511I)) {
            throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(this.f23515M), Float.toString(this.f23510H), Float.toString(this.f23511I)));
        }
    }

    /* renamed from: u */
    public final void m19942u() {
        float f = this.f23510H;
        if (f >= this.f23511I) {
            throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.toString(f), Float.toString(this.f23511I)));
        }
    }

    /* renamed from: v */
    public final void m19941v() {
        float f = this.f23511I;
        if (f <= this.f23510H) {
            throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.toString(f), Float.toString(this.f23510H)));
        }
    }

    /* renamed from: w */
    public final void m19940w() {
        Iterator<Float> it = this.f23512J.iterator();
        while (it.hasNext()) {
            Float next = it.next();
            if (next.floatValue() < this.f23510H || next.floatValue() > this.f23511I) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", Float.toString(next.floatValue()), Float.toString(this.f23510H), Float.toString(this.f23511I)));
            } else if (this.f23515M > 0.0f && !m19960f(next.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", Float.toString(next.floatValue()), Float.toString(this.f23510H), Float.toString(this.f23515M), Float.toString(this.f23515M)));
            }
        }
    }

    /* renamed from: x */
    public final void m19939x() {
        float f = this.f23515M;
        if (f != 0.0f) {
            if (((int) f) != f) {
                Log.w(f23501a, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "stepSize", Float.valueOf(f)));
            }
            float f2 = this.f23510H;
            if (((int) f2) != f2) {
                Log.w(f23501a, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueFrom", Float.valueOf(f2)));
            }
            float f3 = this.f23511I;
            if (((int) f3) != f3) {
                Log.w(f23501a, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueTo", Float.valueOf(f3)));
            }
        }
    }

    public BaseSlider(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.sliderStyle);
    }

    @NonNull
    /* renamed from: b */
    public static TooltipDrawable m19977b(@NonNull Context context, @NonNull TypedArray typedArray) {
        return TooltipDrawable.m19409a(context, (AttributeSet) null, 0, typedArray.getResourceId(C3162R.styleable.Slider_labelStyle, C3162R.C3169style.Widget_MaterialComponents_Tooltip));
    }

    /* renamed from: c */
    public final void m19973c() {
        if (this.f23540m.size() > this.f23512J.size()) {
            List<TooltipDrawable> subList = this.f23540m.subList(this.f23512J.size(), this.f23540m.size());
            for (TooltipDrawable tooltipDrawable : subList) {
                if (ViewCompat.m39667J(this)) {
                    m19974b(tooltipDrawable);
                }
            }
            subList.clear();
        }
        while (this.f23540m.size() < this.f23512J.size()) {
            TooltipDrawable a = this.f23539l.mo19932a();
            this.f23540m.add(a);
            if (ViewCompat.m39667J(this)) {
                m19985a(a);
            }
        }
        int i = 1;
        if (this.f23540m.size() == 1) {
            i = 0;
        }
        for (TooltipDrawable tooltipDrawable2 : this.f23540m) {
            tooltipDrawable2.m20169e(i);
        }
    }

    /* renamed from: g */
    public final float m19957g(float f) {
        return (m19972c(f) * this.f23518P) + this.f23552y;
    }

    /* loaded from: classes.dex */
    private static class AccessibilityHelper extends ExploreByTouchHelper {

        /* renamed from: q */
        public final BaseSlider<?, ?, ?> f23557q;

        /* renamed from: r */
        public Rect f23558r = new Rect();

        public AccessibilityHelper(BaseSlider<?, ?, ?> baseSlider) {
            super(baseSlider);
            this.f23557q = baseSlider;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* renamed from: a */
        public int mo19937a(float f, float f2) {
            for (int i = 0; i < this.f23557q.getValues().size(); i++) {
                this.f23557q.m19998a(i, this.f23558r);
                if (this.f23558r.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        @NonNull
        /* renamed from: k */
        public final String m19933k(int i) {
            if (i == this.f23557q.getValues().size() - 1) {
                return this.f23557q.getContext().getString(C3162R.string.material_slider_range_end);
            }
            return i == 0 ? this.f23557q.getContext().getString(C3162R.string.material_slider_range_start) : "";
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* renamed from: a */
        public void mo19934a(List<Integer> list) {
            for (int i = 0; i < this.f23557q.getValues().size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* renamed from: a */
        public void mo19935a(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.m39423a(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3712H);
            List<Float> values = this.f23557q.getValues();
            float floatValue = values.get(i).floatValue();
            float valueFrom = this.f23557q.getValueFrom();
            float valueTo = this.f23557q.getValueTo();
            if (this.f23557q.isEnabled()) {
                if (floatValue > valueFrom) {
                    accessibilityNodeInfoCompat.m39432a(8192);
                }
                if (floatValue < valueTo) {
                    accessibilityNodeInfoCompat.m39432a(4096);
                }
            }
            accessibilityNodeInfoCompat.m39422a(AccessibilityNodeInfoCompat.RangeInfoCompat.m39341a(1, valueFrom, valueTo, floatValue));
            accessibilityNodeInfoCompat.m39409b((CharSequence) SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.f23557q.getContentDescription() != null) {
                sb.append(this.f23557q.getContentDescription());
                sb.append(",");
            }
            if (values.size() > 1) {
                sb.append(m19933k(i));
                sb.append(this.f23557q.m19980b(floatValue));
            }
            accessibilityNodeInfoCompat.m39401c(sb.toString());
            this.f23557q.m19998a(i, this.f23558r);
            accessibilityNodeInfoCompat.m39404c(this.f23558r);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* renamed from: a */
        public boolean mo19936a(int i, int i2, Bundle bundle) {
            if (!this.f23557q.isEnabled()) {
                return false;
            }
            if (i2 == 4096 || i2 == 8192) {
                float b = this.f23557q.m19979b(20);
                if (i2 == 8192) {
                    b = -b;
                }
                if (this.f23557q.m19952j()) {
                    b = -b;
                }
                if (!this.f23557q.m19978b(i, MathUtils.m39903a(this.f23557q.getValues().get(i).floatValue() + b, this.f23557q.getValueFrom(), this.f23557q.getValueTo()))) {
                    return false;
                }
                this.f23557q.m19945r();
                this.f23557q.postInvalidate();
                m39125e(i);
                return true;
            }
            if (i2 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                if (this.f23557q.m19978b(i, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                    this.f23557q.m19945r();
                    this.f23557q.postInvalidate();
                    m39125e(i);
                    return true;
                }
            }
            return false;
        }
    }

    public BaseSlider(@NonNull Context context, @Nullable final AttributeSet attributeSet, final int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f23502b), attributeSet, i);
        this.f23540m = new ArrayList();
        this.f23541n = new ArrayList();
        this.f23542o = new ArrayList();
        this.f23543p = false;
        this.f23509G = false;
        this.f23512J = new ArrayList<>();
        this.f23513K = -1;
        this.f23514L = -1;
        this.f23515M = 0.0f;
        this.f23517O = true;
        this.f23520R = false;
        this.f23527ba = new MaterialShapeDrawable();
        this.f23531da = 0;
        Context context2 = getContext();
        this.f23528c = new Paint();
        this.f23528c.setStyle(Paint.Style.STROKE);
        this.f23528c.setStrokeCap(Paint.Cap.ROUND);
        this.f23530d = new Paint();
        this.f23530d.setStyle(Paint.Style.STROKE);
        this.f23530d.setStrokeCap(Paint.Cap.ROUND);
        this.f23532e = new Paint(1);
        this.f23532e.setStyle(Paint.Style.FILL);
        this.f23532e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f23533f = new Paint(1);
        this.f23533f.setStyle(Paint.Style.FILL);
        this.f23534g = new Paint();
        this.f23534g.setStyle(Paint.Style.STROKE);
        this.f23534g.setStrokeCap(Paint.Cap.ROUND);
        this.f23535h = new Paint();
        this.f23535h.setStyle(Paint.Style.STROKE);
        this.f23535h.setStrokeCap(Paint.Cap.ROUND);
        m19992a(context2.getResources());
        this.f23539l = new TooltipDrawableFactory() { // from class: com.google.android.material.slider.BaseSlider.1
            @Override // com.google.android.material.slider.BaseSlider.TooltipDrawableFactory
            /* renamed from: a */
            public TooltipDrawable mo19932a() {
                TypedArray c = ThemeEnforcement.m20497c(BaseSlider.this.getContext(), attributeSet, C3162R.styleable.Slider, i, BaseSlider.f23502b, new int[0]);
                TooltipDrawable b = BaseSlider.m19977b(BaseSlider.this.getContext(), c);
                c.recycle();
                return b;
            }
        };
        m19994a(context2, attributeSet, i);
        setFocusable(true);
        setClickable(true);
        this.f23527ba.m20172d(2);
        this.f23546s = ViewConfiguration.get(context2).getScaledTouchSlop();
        this.f23536i = new AccessibilityHelper(this);
        ViewCompat.m39642a(this, this.f23536i);
        this.f23537j = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    /* renamed from: g */
    public final void m19956g(int i) {
        BaseSlider<S, L, T>.AccessibilityEventSender accessibilityEventSender = this.f23538k;
        if (accessibilityEventSender == null) {
            this.f23538k = new AccessibilityEventSender();
        } else {
            removeCallbacks(accessibilityEventSender);
        }
        this.f23538k.m19938a(i);
        postDelayed(this.f23538k, 200L);
    }

    /* renamed from: h */
    public final void m19955h() {
        this.f23528c.setStrokeWidth(this.f23551x);
        this.f23530d.setStrokeWidth(this.f23551x);
        this.f23534g.setStrokeWidth(this.f23551x / 2.0f);
        this.f23535h.setStrokeWidth(this.f23551x / 2.0f);
    }

    /* renamed from: e */
    public final void m19964e() {
        if (this.f23550w != 2) {
            if (!this.f23543p) {
                this.f23543p = true;
                this.f23544q = m19983a(true);
                this.f23545r = null;
                this.f23544q.start();
            }
            Iterator<TooltipDrawable> it = this.f23540m.iterator();
            for (int i = 0; i < this.f23512J.size() && it.hasNext(); i++) {
                if (i != this.f23514L) {
                    m19984a(it.next(), this.f23512J.get(i).floatValue());
                }
            }
            if (it.hasNext()) {
                m19984a(it.next(), this.f23512J.get(this.f23514L).floatValue());
                return;
            }
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.f23540m.size()), Integer.valueOf(this.f23512J.size())));
        }
    }

    public void setValues(@NonNull List<Float> list) {
        setValuesInternal(new ArrayList<>(list));
    }

    /* renamed from: b */
    public final void m19974b(TooltipDrawable tooltipDrawable) {
        ViewOverlayImpl b = ViewUtils.m20477b(this);
        if (b != null) {
            b.mo20483b(tooltipDrawable);
            tooltipDrawable.m19406a(ViewUtils.m20480a(this));
        }
    }

    /* renamed from: a */
    public final void m19992a(@NonNull Resources resources) {
        this.f23549v = resources.getDimensionPixelSize(C3162R.dimen.mtrl_slider_widget_height);
        this.f23547t = resources.getDimensionPixelOffset(C3162R.dimen.mtrl_slider_track_side_padding);
        this.f23552y = this.f23547t;
        this.f23548u = resources.getDimensionPixelSize(C3162R.dimen.mtrl_slider_thumb_radius);
        this.f23553z = resources.getDimensionPixelOffset(C3162R.dimen.mtrl_slider_track_top);
        this.f23505C = resources.getDimensionPixelSize(C3162R.dimen.mtrl_slider_label_padding);
    }

    /* renamed from: d */
    public final boolean m19967d(float f) {
        return m19978b(this.f23513K, f);
    }

    /* renamed from: d */
    public final void m19968d() {
        for (L l : this.f23541n) {
            Iterator<Float> it = this.f23512J.iterator();
            while (it.hasNext()) {
                l.m20005a(this, it.next().floatValue(), false);
            }
        }
    }

    /* renamed from: f */
    public final void m19961f() {
        if (this.f23543p) {
            this.f23543p = false;
            this.f23545r = m19983a(false);
            this.f23544q = null;
            this.f23545r.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.slider.BaseSlider.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    for (TooltipDrawable tooltipDrawable : BaseSlider.this.f23540m) {
                        ViewUtils.m20477b(BaseSlider.this).mo20483b(tooltipDrawable);
                    }
                }
            });
            this.f23545r.start();
        }
    }

    /* renamed from: b */
    public final int m19981b() {
        int i = this.f23553z;
        int i2 = 0;
        if (this.f23550w == 1) {
            i2 = this.f23540m.get(0).getIntrinsicHeight();
        }
        return i + i2;
    }

    /* renamed from: b */
    public final void m19976b(@NonNull Canvas canvas, int i, int i2) {
        int i3;
        float[] activeRange = getActiveRange();
        float f = i;
        float f2 = this.f23552y + (activeRange[1] * f);
        if (f2 < i3 + i) {
            float f3 = i2;
            canvas.drawLine(f2, f3, i3 + i, f3, this.f23528c);
        }
        int i4 = this.f23552y;
        float f4 = i4 + (activeRange[0] * f);
        if (f4 > i4) {
            float f5 = i2;
            canvas.drawLine(i4, f5, f4, f5, this.f23528c);
        }
    }

    /* renamed from: d */
    public final void m19966d(int i) {
        if (i == 1) {
            m19962e(Integer.MAX_VALUE);
        } else if (i == 2) {
            m19962e(Integer.MIN_VALUE);
        } else if (i == 17) {
            m19959f(Integer.MAX_VALUE);
        } else if (i == 66) {
            m19959f(Integer.MIN_VALUE);
        }
    }

    /* renamed from: a */
    public final void m19994a(Context context, AttributeSet attributeSet, int i) {
        TypedArray c = ThemeEnforcement.m20497c(context, attributeSet, C3162R.styleable.Slider, i, f23502b, new int[0]);
        this.f23510H = c.getFloat(C3162R.styleable.Slider_android_valueFrom, 0.0f);
        this.f23511I = c.getFloat(C3162R.styleable.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.f23510H));
        this.f23515M = c.getFloat(C3162R.styleable.Slider_android_stepSize, 0.0f);
        boolean hasValue = c.hasValue(C3162R.styleable.Slider_trackColor);
        int i2 = hasValue ? C3162R.styleable.Slider_trackColor : C3162R.styleable.Slider_trackColorInactive;
        int i3 = hasValue ? C3162R.styleable.Slider_trackColor : C3162R.styleable.Slider_trackColorActive;
        ColorStateList a = MaterialResources.m20256a(context, c, i2);
        if (a == null) {
            a = AppCompatResources.m42476b(context, C3162R.C3164color.material_slider_inactive_track_color);
        }
        setTrackInactiveTintList(a);
        ColorStateList a2 = MaterialResources.m20256a(context, c, i3);
        if (a2 == null) {
            a2 = AppCompatResources.m42476b(context, C3162R.C3164color.material_slider_active_track_color);
        }
        setTrackActiveTintList(a2);
        this.f23527ba.m20200a(MaterialResources.m20256a(context, c, C3162R.styleable.Slider_thumbColor));
        if (c.hasValue(C3162R.styleable.Slider_thumbStrokeColor)) {
            setThumbStrokeColor(MaterialResources.m20256a(context, c, C3162R.styleable.Slider_thumbStrokeColor));
        }
        setThumbStrokeWidth(c.getDimension(C3162R.styleable.Slider_thumbStrokeWidth, 0.0f));
        ColorStateList a3 = MaterialResources.m20256a(context, c, C3162R.styleable.Slider_haloColor);
        if (a3 == null) {
            a3 = AppCompatResources.m42476b(context, C3162R.C3164color.material_slider_halo_color);
        }
        setHaloTintList(a3);
        this.f23517O = c.getBoolean(C3162R.styleable.Slider_tickVisible, true);
        boolean hasValue2 = c.hasValue(C3162R.styleable.Slider_tickColor);
        int i4 = hasValue2 ? C3162R.styleable.Slider_tickColor : C3162R.styleable.Slider_tickColorInactive;
        int i5 = hasValue2 ? C3162R.styleable.Slider_tickColor : C3162R.styleable.Slider_tickColorActive;
        ColorStateList a4 = MaterialResources.m20256a(context, c, i4);
        if (a4 == null) {
            a4 = AppCompatResources.m42476b(context, C3162R.C3164color.material_slider_inactive_tick_marks_color);
        }
        setTickInactiveTintList(a4);
        ColorStateList a5 = MaterialResources.m20256a(context, c, i5);
        if (a5 == null) {
            a5 = AppCompatResources.m42476b(context, C3162R.C3164color.material_slider_active_tick_marks_color);
        }
        setTickActiveTintList(a5);
        setThumbRadius(c.getDimensionPixelSize(C3162R.styleable.Slider_thumbRadius, 0));
        setHaloRadius(c.getDimensionPixelSize(C3162R.styleable.Slider_haloRadius, 0));
        setThumbElevation(c.getDimension(C3162R.styleable.Slider_thumbElevation, 0.0f));
        setTrackHeight(c.getDimensionPixelSize(C3162R.styleable.Slider_trackHeight, 0));
        this.f23550w = c.getInt(C3162R.styleable.Slider_labelBehavior, 0);
        if (!c.getBoolean(C3162R.styleable.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        c.recycle();
    }

    /* renamed from: f */
    public final boolean m19959f(int i) {
        if (m19952j()) {
            i = i == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i;
        }
        return m19962e(i);
    }

    /* renamed from: b */
    public final boolean m19978b(int i, float f) {
        if (Math.abs(f - this.f23512J.get(i).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.f23512J.set(i, Float.valueOf(m19999a(i, f)));
        this.f23514L = i;
        m19971c(i);
        return true;
    }

    /* renamed from: c */
    public final float m19972c(float f) {
        float f2 = this.f23510H;
        float f3 = (f - f2) / (this.f23511I - f2);
        return m19952j() ? 1.0f - f3 : f3;
    }

    /* renamed from: c */
    public final void m19970c(@NonNull Canvas canvas, int i, int i2) {
        if (!isEnabled()) {
            Iterator<Float> it = this.f23512J.iterator();
            while (it.hasNext()) {
                canvas.drawCircle(this.f23552y + (m19972c(it.next().floatValue()) * i), i2, this.f23503A, this.f23532e);
            }
        }
        Iterator<Float> it2 = this.f23512J.iterator();
        while (it2.hasNext()) {
            canvas.save();
            int c = this.f23552y + ((int) (m19972c(it2.next().floatValue()) * i));
            int i3 = this.f23503A;
            canvas.translate(c - i3, i2 - i3);
            this.f23527ba.draw(canvas);
            canvas.restore();
        }
    }

    /* renamed from: e */
    public final boolean m19962e(int i) {
        int i2 = this.f23514L;
        this.f23514L = (int) MathUtils.m39901a(i2 + i, 0L, this.f23512J.size() - 1);
        int i3 = this.f23514L;
        if (i3 == i2) {
            return false;
        }
        if (this.f23513K != -1) {
            this.f23513K = i3;
        }
        m19945r();
        postInvalidate();
        return true;
    }

    /* renamed from: b */
    public final String m19980b(float f) {
        if (m19958g()) {
            return this.f23508F.mo19931a(f);
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    /* renamed from: b */
    public final float m19979b(int i) {
        float f;
        float f2;
        float a = m20002a();
        return (this.f23511I - this.f23510H) / a <= i ? a : Math.round(f / f2) * a;
    }

    /* renamed from: c */
    public final void m19971c(int i) {
        for (L l : this.f23541n) {
            l.m20005a(this, this.f23512J.get(i).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.f23537j;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            m19956g(i);
        }
    }

    /* renamed from: a */
    public final void m19985a(TooltipDrawable tooltipDrawable) {
        tooltipDrawable.m19402b(ViewUtils.m20480a(this));
    }

    /* renamed from: a */
    public final void m19990a(@NonNull Canvas canvas, int i, int i2) {
        float[] activeRange = getActiveRange();
        int i3 = this.f23552y;
        float f = i;
        float f2 = i2;
        canvas.drawLine(i3 + (activeRange[0] * f), f2, i3 + (activeRange[1] * f), f2, this.f23530d);
    }

    /* renamed from: a */
    public final void m19991a(@NonNull Canvas canvas) {
        if (this.f23517O && this.f23515M > 0.0f) {
            float[] activeRange = getActiveRange();
            int a = m19982a(this.f23516N, activeRange[0]);
            int a2 = m19982a(this.f23516N, activeRange[1]);
            int i = a * 2;
            canvas.drawPoints(this.f23516N, 0, i, this.f23534g);
            int i2 = a2 * 2;
            canvas.drawPoints(this.f23516N, i, i2 - i, this.f23535h);
            float[] fArr = this.f23516N;
            canvas.drawPoints(fArr, i2, fArr.length - i2, this.f23534g);
        }
    }

    /* renamed from: a */
    public static int m19982a(float[] fArr, float f) {
        return Math.round(f * ((fArr.length / 2) - 1));
    }

    /* renamed from: a */
    public final float m19999a(int i, float f) {
        float f2 = 0.0f;
        if (this.f23515M == 0.0f) {
            f2 = getMinSeparation();
        }
        if (this.f23531da == 0) {
            f2 = m20001a(f2);
        }
        if (m19952j()) {
            f2 = -f2;
        }
        int i2 = i + 1;
        int i3 = i - 1;
        return MathUtils.m39903a(f, i3 < 0 ? this.f23510H : this.f23512J.get(i3).floatValue() + f2, i2 >= this.f23512J.size() ? this.f23511I : this.f23512J.get(i2).floatValue() - f2);
    }

    /* renamed from: a */
    public final float m20001a(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        float f2 = (f - this.f23552y) / this.f23518P;
        float f3 = this.f23510H;
        return (f2 * (f3 - this.f23511I)) + f3;
    }

    /* renamed from: a */
    public static float m19996a(ValueAnimator valueAnimator, float f) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f;
        }
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return floatValue;
    }

    /* renamed from: a */
    public final ValueAnimator m19983a(boolean z) {
        float f = 0.0f;
        float a = m19996a(z ? this.f23545r : this.f23544q, z ? 0.0f : 1.0f);
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(a, f);
        ofFloat.setDuration(z ? 83L : 117L);
        ofFloat.setInterpolator(z ? AnimationUtils.f22136e : AnimationUtils.f22134c);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.slider.BaseSlider.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (TooltipDrawable tooltipDrawable : BaseSlider.this.f23540m) {
                    tooltipDrawable.m19400f(floatValue);
                }
                ViewCompat.m39662O(BaseSlider.this);
            }
        });
        return ofFloat;
    }

    /* renamed from: a */
    public final void m19984a(TooltipDrawable tooltipDrawable, float f) {
        tooltipDrawable.m19403a(m19980b(f));
        int c = (this.f23552y + ((int) (m19972c(f) * this.f23518P))) - (tooltipDrawable.getIntrinsicWidth() / 2);
        int b = m19981b() - (this.f23505C + this.f23503A);
        tooltipDrawable.setBounds(c, b - tooltipDrawable.getIntrinsicHeight(), tooltipDrawable.getIntrinsicWidth() + c, b);
        Rect rect = new Rect(tooltipDrawable.getBounds());
        DescendantOffsetUtils.m20588b(ViewUtils.m20480a(this), this, rect);
        tooltipDrawable.setBounds(rect);
        ViewUtils.m20477b(this).mo20484a(tooltipDrawable);
    }

    @ColorInt
    /* renamed from: a */
    public final int m19993a(@NonNull ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    /* renamed from: a */
    public final Boolean m19997a(int i, @NonNull KeyEvent keyEvent) {
        if (i != 61) {
            if (i != 66) {
                if (i != 81) {
                    if (i == 69) {
                        m19962e(-1);
                        return true;
                    } else if (i != 70) {
                        switch (i) {
                            case 21:
                                m19959f(-1);
                                return true;
                            case 22:
                                m19959f(1);
                                return true;
                            case 23:
                                break;
                            default:
                                return null;
                        }
                    }
                }
                m19962e(1);
                return true;
            }
            this.f23513K = this.f23514L;
            postInvalidate();
            return true;
        } else if (keyEvent.hasNoModifiers()) {
            return Boolean.valueOf(m19962e(1));
        } else {
            if (keyEvent.isShiftPressed()) {
                return Boolean.valueOf(m19962e(-1));
            }
            return false;
        }
    }

    /* renamed from: a */
    public final Float m20000a(int i) {
        float b = this.f23520R ? m19979b(20) : m20002a();
        if (i == 21) {
            if (!m19952j()) {
                b = -b;
            }
            return Float.valueOf(b);
        } else if (i == 22) {
            if (m19952j()) {
                b = -b;
            }
            return Float.valueOf(b);
        } else if (i == 69) {
            return Float.valueOf(-b);
        } else {
            if (i == 70 || i == 81) {
                return Float.valueOf(b);
            }
            return null;
        }
    }

    /* renamed from: a */
    public final float m20002a() {
        float f = this.f23515M;
        if (f == 0.0f) {
            return 1.0f;
        }
        return f;
    }

    /* renamed from: a */
    public void m19998a(int i, Rect rect) {
        int c = this.f23552y + ((int) (m19972c(getValues().get(i).floatValue()) * this.f23518P));
        int b = m19981b();
        int i2 = this.f23503A;
        rect.set(c - i2, b - i2, c + i2, b + i2);
    }
}
