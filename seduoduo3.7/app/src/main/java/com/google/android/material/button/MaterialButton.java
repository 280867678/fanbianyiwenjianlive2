package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, Shapeable {

    /* renamed from: c */
    public static final int[] f22441c = {16842911};

    /* renamed from: d */
    public static final int[] f22442d = {16842912};

    /* renamed from: e */
    public static final int f22443e = C3162R.C3169style.Widget_MaterialComponents_Button;
    @NonNull

    /* renamed from: f */
    public final MaterialButtonHelper f22444f;
    @NonNull

    /* renamed from: g */
    public final LinkedHashSet<OnCheckedChangeListener> f22445g;
    @Nullable

    /* renamed from: h */
    public OnPressedChangeListener f22446h;
    @Nullable

    /* renamed from: i */
    public PorterDuff.Mode f22447i;
    @Nullable

    /* renamed from: j */
    public ColorStateList f22448j;
    @Nullable

    /* renamed from: k */
    public Drawable f22449k;
    @AbstractC0070Px

    /* renamed from: l */
    public int f22450l;
    @AbstractC0070Px

    /* renamed from: m */
    public int f22451m;
    @AbstractC0070Px

    /* renamed from: n */
    public int f22452n;
    @AbstractC0070Px

    /* renamed from: o */
    public int f22453o;

    /* renamed from: p */
    public boolean f22454p;

    /* renamed from: q */
    public boolean f22455q;

    /* renamed from: r */
    public int f22456r;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface IconGravity {
    }

    /* loaded from: classes.dex */
    public interface OnCheckedChangeListener {
        /* renamed from: a */
        void mo21347a(MaterialButton materialButton, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface OnPressedChangeListener {
        /* renamed from: a */
        void mo21340a(MaterialButton materialButton, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.button.MaterialButton.SavedState.1
            @Override // android.os.Parcelable.Creator
            @NonNull
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, null);
            }
        };

        /* renamed from: c */
        public boolean f22457c;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: a */
        public final void m21409a(@NonNull Parcel parcel) {
            boolean z = true;
            if (parcel.readInt() != 1) {
                z = false;
            }
            this.f22457c = z;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f22457c ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                SavedState.class.getClassLoader();
            }
            m21409a(parcel);
        }
    }

    public MaterialButton(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    private String getA11yClassName() {
        return (m21420a() ? CompoundButton.class : Button.class).getName();
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        return Math.min((int) paint.measureText(charSequence), getLayout().getEllipsizedWidth());
    }

    /* renamed from: a */
    public final void m21419a(int i, int i2) {
        if (this.f22449k != null && getLayout() != null) {
            if (m21414c() || m21416b()) {
                this.f22452n = 0;
                int i3 = this.f22456r;
                boolean z = true;
                if (i3 == 1 || i3 == 3) {
                    this.f22451m = 0;
                    m21417a(false);
                    return;
                }
                int i4 = this.f22450l;
                if (i4 == 0) {
                    i4 = this.f22449k.getIntrinsicWidth();
                }
                int textWidth = (((((i - getTextWidth()) - ViewCompat.m39586w(this)) - i4) - this.f22453o) - ViewCompat.m39585x(this)) / 2;
                boolean e = m21412e();
                if (this.f22456r != 4) {
                    z = false;
                }
                if (e != z) {
                    textWidth = -textWidth;
                }
                if (this.f22451m != textWidth) {
                    this.f22451m = textWidth;
                    m21417a(false);
                }
            } else if (m21413d()) {
                this.f22451m = 0;
                if (this.f22456r == 16) {
                    this.f22452n = 0;
                    m21417a(false);
                    return;
                }
                int i5 = this.f22450l;
                if (i5 == 0) {
                    i5 = this.f22449k.getIntrinsicHeight();
                }
                int textHeight = (((((i2 - getTextHeight()) - getPaddingTop()) - i5) - this.f22453o) - getPaddingBottom()) / 2;
                if (this.f22452n != textHeight) {
                    this.f22452n = textHeight;
                    m21417a(false);
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m21416b() {
        int i = this.f22456r;
        return i == 3 || i == 4;
    }

    /* renamed from: c */
    public final boolean m21414c() {
        int i = this.f22456r;
        return i == 1 || i == 2;
    }

    /* renamed from: d */
    public final boolean m21413d() {
        int i = this.f22456r;
        return i == 16 || i == 32;
    }

    /* renamed from: e */
    public final boolean m21412e() {
        return ViewCompat.m39591r(this) == 1;
    }

    /* renamed from: f */
    public final boolean m21411f() {
        MaterialButtonHelper materialButtonHelper = this.f22444f;
        return materialButtonHelper != null && !materialButtonHelper.m21377n();
    }

    /* renamed from: g */
    public final void m21410g() {
        if (m21414c()) {
            TextViewCompat.m39189a(this, this.f22449k, null, null, null);
        } else if (m21416b()) {
            TextViewCompat.m39189a(this, null, null, this.f22449k, null);
        } else if (m21413d()) {
            TextViewCompat.m39189a(this, null, this.f22449k, null, null);
        }
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    @AbstractC0070Px
    public int getCornerRadius() {
        if (m21411f()) {
            return this.f22444f.m21399b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f22449k;
    }

    public int getIconGravity() {
        return this.f22456r;
    }

    @AbstractC0070Px
    public int getIconPadding() {
        return this.f22453o;
    }

    @AbstractC0070Px
    public int getIconSize() {
        return this.f22450l;
    }

    public ColorStateList getIconTint() {
        return this.f22448j;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f22447i;
    }

    @Dimension
    public int getInsetBottom() {
        return this.f22444f.m21393c();
    }

    @Dimension
    public int getInsetTop() {
        return this.f22444f.m21389d();
    }

    @Nullable
    public ColorStateList getRippleColor() {
        if (m21411f()) {
            return this.f22444f.m21384g();
        }
        return null;
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        if (m21411f()) {
            return this.f22444f.m21383h();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m21411f()) {
            return this.f22444f.m21382i();
        }
        return null;
    }

    @AbstractC0070Px
    public int getStrokeWidth() {
        if (m21411f()) {
            return this.f22444f.m21381j();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        if (m21411f()) {
            return this.f22444f.m21380k();
        }
        return super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (m21411f()) {
            return this.f22444f.m21379l();
        }
        return super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f22454p;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m21411f()) {
            MaterialShapeUtils.m20141a(this, this.f22444f.m21385f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (m21420a()) {
            Button.mergeDrawableStates(onCreateDrawableState, f22441c);
        }
        if (isChecked()) {
            Button.mergeDrawableStates(onCreateDrawableState, f22442d);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m21420a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        MaterialButtonHelper materialButtonHelper;
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT == 21 && (materialButtonHelper = this.f22444f) != null) {
            materialButtonHelper.m21397b(i4 - i2, i3 - i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(@Nullable Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m39150a());
        setChecked(savedState.f22457c);
    }

    @Override // android.widget.TextView, android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f22457c = this.f22454p;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m21419a(i, i2);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        m21419a(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i) {
        if (m21411f()) {
            this.f22444f.m21407a(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!m21411f()) {
            super.setBackgroundDrawable(drawable);
        } else if (drawable != getBackground()) {
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f22444f.m21375p();
            super.setBackgroundDrawable(drawable);
        } else {
            getBackground().setState(drawable.getState());
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        setBackgroundDrawable(i != 0 ? AppCompatResources.m42475c(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (m21411f()) {
            this.f22444f.m21394b(z);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (m21420a() && isEnabled() && this.f22454p != z) {
            this.f22454p = z;
            refreshDrawableState();
            if (!this.f22455q) {
                this.f22455q = true;
                Iterator<OnCheckedChangeListener> it = this.f22445g.iterator();
                while (it.hasNext()) {
                    it.next().mo21347a(this, this.f22454p);
                }
                this.f22455q = false;
            }
        }
    }

    public void setCornerRadius(@AbstractC0070Px int i) {
        if (m21411f()) {
            this.f22444f.m21398b(i);
        }
    }

    public void setCornerRadiusResource(@DimenRes int i) {
        if (m21411f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (m21411f()) {
            this.f22444f.m21385f().m20185b(f);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (this.f22449k != drawable) {
            this.f22449k = drawable;
            m21417a(true);
            m21419a(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.f22456r != i) {
            this.f22456r = i;
            m21419a(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(@AbstractC0070Px int i) {
        if (this.f22453o != i) {
            this.f22453o = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(@DrawableRes int i) {
        setIcon(i != 0 ? AppCompatResources.m42475c(getContext(), i) : null);
    }

    public void setIconSize(@AbstractC0070Px int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.f22450l != i) {
            this.f22450l = i;
            m21417a(true);
        }
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f22448j != colorStateList) {
            this.f22448j = colorStateList;
            m21417a(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f22447i != mode) {
            this.f22447i = mode;
            m21417a(false);
        }
    }

    public void setIconTintResource(@ColorRes int i) {
        setIconTint(AppCompatResources.m42476b(getContext(), i));
    }

    public void setInsetBottom(@Dimension int i) {
        this.f22444f.m21392c(i);
    }

    public void setInsetTop(@Dimension int i) {
        this.f22444f.m21388d(i);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(@Nullable OnPressedChangeListener onPressedChangeListener) {
        this.f22446h = onPressedChangeListener;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        OnPressedChangeListener onPressedChangeListener = this.f22446h;
        if (onPressedChangeListener != null) {
            onPressedChangeListener.mo21340a(this, z);
        }
        super.setPressed(z);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (m21411f()) {
            this.f22444f.m21405a(colorStateList);
        }
    }

    public void setRippleColorResource(@ColorRes int i) {
        if (m21411f()) {
            setRippleColor(AppCompatResources.m42476b(getContext(), i));
        }
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        if (m21411f()) {
            this.f22444f.m21401a(shapeAppearanceModel);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (m21411f()) {
            this.f22444f.m21390c(z);
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (m21411f()) {
            this.f22444f.m21396b(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i) {
        if (m21411f()) {
            setStrokeColor(AppCompatResources.m42476b(getContext(), i));
        }
    }

    public void setStrokeWidth(@AbstractC0070Px int i) {
        if (m21411f()) {
            this.f22444f.m21386e(i);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i) {
        if (m21411f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (m21411f()) {
            this.f22444f.m21391c(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (m21411f()) {
            this.f22444f.m21403a(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f22454p);
    }

    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.materialButtonStyle);
    }

    /* renamed from: b */
    public void m21415b(@NonNull OnCheckedChangeListener onCheckedChangeListener) {
        this.f22445g.remove(onCheckedChangeListener);
    }

    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22443e), attributeSet, i);
        this.f22445g = new LinkedHashSet<>();
        boolean z = false;
        this.f22454p = false;
        this.f22455q = false;
        Context context2 = getContext();
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.MaterialButton, i, f22443e, new int[0]);
        this.f22453o = c.getDimensionPixelSize(C3162R.styleable.MaterialButton_iconPadding, 0);
        this.f22447i = ViewUtils.m20482a(c.getInt(C3162R.styleable.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f22448j = MaterialResources.m20256a(getContext(), c, C3162R.styleable.MaterialButton_iconTint);
        this.f22449k = MaterialResources.m20251b(getContext(), c, C3162R.styleable.MaterialButton_icon);
        this.f22456r = c.getInteger(C3162R.styleable.MaterialButton_iconGravity, 1);
        this.f22450l = c.getDimensionPixelSize(C3162R.styleable.MaterialButton_iconSize, 0);
        this.f22444f = new MaterialButtonHelper(this, ShapeAppearanceModel.m20131a(context2, attributeSet, i, f22443e).m20111a());
        this.f22444f.m21404a(c);
        c.recycle();
        setCompoundDrawablePadding(this.f22453o);
        m21417a(this.f22449k != null ? true : z);
    }

    /* renamed from: a */
    public final void m21417a(boolean z) {
        Drawable drawable = this.f22449k;
        if (drawable != null) {
            this.f22449k = DrawableCompat.m39953i(drawable).mutate();
            DrawableCompat.m39966a(this.f22449k, this.f22448j);
            PorterDuff.Mode mode = this.f22447i;
            if (mode != null) {
                DrawableCompat.m39963a(this.f22449k, mode);
            }
            int i = this.f22450l;
            if (i == 0) {
                i = this.f22449k.getIntrinsicWidth();
            }
            int i2 = this.f22450l;
            if (i2 == 0) {
                i2 = this.f22449k.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f22449k;
            int i3 = this.f22451m;
            int i4 = this.f22452n;
            drawable2.setBounds(i3, i4, i + i3, i2 + i4);
        }
        if (z) {
            m21410g();
            return;
        }
        Drawable[] a = TextViewCompat.m39193a(this);
        boolean z2 = false;
        Drawable drawable3 = a[0];
        Drawable drawable4 = a[1];
        Drawable drawable5 = a[2];
        if ((m21414c() && drawable3 != this.f22449k) || ((m21416b() && drawable5 != this.f22449k) || (m21413d() && drawable4 != this.f22449k))) {
            z2 = true;
        }
        if (z2) {
            m21410g();
        }
    }

    /* renamed from: a */
    public void m21418a(@NonNull OnCheckedChangeListener onCheckedChangeListener) {
        this.f22445g.add(onCheckedChangeListener);
    }

    /* renamed from: a */
    public boolean m21420a() {
        MaterialButtonHelper materialButtonHelper = this.f22444f;
        return materialButtonHelper != null && materialButtonHelper.m21376o();
    }
}
