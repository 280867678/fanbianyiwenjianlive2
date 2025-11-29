package com.google.android.material.chip;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.AnimatorRes;
import androidx.annotation.BoolRes;
import androidx.annotation.CallSuper;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.text.BidiFormatter;
import androidx.core.view.ViewCompat;
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.customview.p034a.ExploreByTouchHelper;
import com.google.android.material.C3846R;
import com.google.android.material.chip.ChipDrawable;
import com.google.android.material.internal.C3947l;
import com.google.android.material.p202a.MotionSpec;
import com.google.android.material.p207f.TextAppearance;
import com.google.android.material.p208g.RippleUtils;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements ChipDrawable.AbstractC3898a {

    /* renamed from: a */
    private static final String f22023a = "Chip";

    /* renamed from: b */
    private static final int f22024b = 0;

    /* renamed from: c */
    private static final Rect f22025c = new Rect();

    /* renamed from: d */
    private static final int[] f22026d = {16842913};

    /* renamed from: e */
    private static final String f22027e = "http://schemas.android.com/apk/res/android";
    @Nullable

    /* renamed from: f */
    private ChipDrawable f22028f;
    @Nullable

    /* renamed from: g */
    private RippleDrawable f22029g;
    @Nullable

    /* renamed from: h */
    private View.OnClickListener f22030h;
    @Nullable

    /* renamed from: i */
    private CompoundButton.OnCheckedChangeListener f22031i;

    /* renamed from: j */
    private boolean f22032j;

    /* renamed from: k */
    private int f22033k;

    /* renamed from: l */
    private boolean f22034l;

    /* renamed from: m */
    private boolean f22035m;

    /* renamed from: n */
    private boolean f22036n;

    /* renamed from: o */
    private final C3892a f22037o;

    /* renamed from: p */
    private final Rect f22038p;

    /* renamed from: q */
    private final RectF f22039q;

    /* renamed from: r */
    private final ResourcesCompat.AbstractC0404a f22040r;

    public Chip(Context context) {
        this(context, null);
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3846R.attr.chipStyle);
    }

    public Chip(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22033k = Integer.MIN_VALUE;
        this.f22038p = new Rect();
        this.f22039q = new RectF();
        this.f22040r = new ResourcesCompat.AbstractC0404a() { // from class: com.google.android.material.chip.Chip.1
            @Override // androidx.core.content.res.ResourcesCompat.AbstractC0404a
            /* renamed from: a */
            public void mo14960a(int i2) {
            }

            @Override // androidx.core.content.res.ResourcesCompat.AbstractC0404a
            /* renamed from: a */
            public void mo14959a(@NonNull Typeface typeface) {
                Chip chip = Chip.this;
                chip.setText(chip.getText());
                Chip.this.requestLayout();
                Chip.this.invalidate();
            }
        };
        m15210a(attributeSet);
        ChipDrawable a = ChipDrawable.m15133a(context, attributeSet, i, C3846R.style.Widget_MaterialComponents_Chip_Action);
        setChipDrawable(a);
        this.f22037o = new C3892a(this);
        ViewCompat.m35291a(this, this.f22037o);
        m15189l();
        setChecked(this.f22032j);
        a.m15058i(false);
        setText(a.m15051l());
        setEllipsize(a.m15045n());
        setIncludeFontPadding(false);
        if (getTextAppearance() != null) {
            m15206a(getTextAppearance());
        }
        setSingleLine();
        setGravity(8388627);
        m15190k();
    }

    /* renamed from: k */
    private void m15190k() {
        ChipDrawable aVar;
        if (!TextUtils.isEmpty(getText()) && (aVar = this.f22028f) != null) {
            float F = aVar.m15158F() + this.f22028f.m15149M() + this.f22028f.m15153I() + this.f22028f.m15152J();
            if ((this.f22028f.m15043o() && this.f22028f.m15039q() != null) || (this.f22028f.m15164C() != null && this.f22028f.m15168A() && isChecked())) {
                F += this.f22028f.m15156G() + this.f22028f.m15154H() + this.f22028f.m15035s();
            }
            if (this.f22028f.m15033t() && this.f22028f.m15029v() != null) {
                F += this.f22028f.m15151K() + this.f22028f.m15150L() + this.f22028f.m15025x();
            }
            if (ViewCompat.m35178x(this) != F) {
                ViewCompat.m35248b(this, ViewCompat.m35179w(this), getPaddingTop(), (int) F, getPaddingBottom());
            }
        }
    }

    /* renamed from: a */
    private void m15210a(@Nullable AttributeSet attributeSet) {
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue(f22027e, "background") != null) {
                throw new UnsupportedOperationException("Do not set the background; Chip manages its own background drawable.");
            } else if (attributeSet.getAttributeValue(f22027e, "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue(f22027e, "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue(f22027e, "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (attributeSet.getAttributeValue(f22027e, "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (!attributeSet.getAttributeBooleanValue(f22027e, "singleLine", true) || attributeSet.getAttributeIntValue(f22027e, "lines", 1) != 1 || attributeSet.getAttributeIntValue(f22027e, "minLines", 1) != 1 || attributeSet.getAttributeIntValue(f22027e, "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            } else if (attributeSet.getAttributeIntValue(f22027e, "gravity", 8388627) != 8388627) {
                Log.w(f22023a, "Chip text must be vertically center and start aligned");
            }
        }
    }

    /* renamed from: l */
    private void m15189l() {
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.google.android.material.chip.Chip.2
                @Override // android.view.ViewOutlineProvider
                @TargetApi(21)
                public void getOutline(View view, Outline outline) {
                    if (Chip.this.f22028f != null) {
                        Chip.this.f22028f.getOutline(outline);
                    } else {
                        outline.setAlpha(0.0f);
                    }
                }
            });
        }
    }

    public Drawable getChipDrawable() {
        return this.f22028f;
    }

    public void setChipDrawable(@NonNull ChipDrawable aVar) {
        ChipDrawable aVar2 = this.f22028f;
        if (aVar2 != aVar) {
            m15207a(aVar2);
            this.f22028f = aVar;
            m15202b(this.f22028f);
            if (RippleUtils.f22267a) {
                this.f22029g = new RippleDrawable(RippleUtils.m14863a(this.f22028f.m15054k()), this.f22028f, null);
                this.f22028f.m15119a(false);
                ViewCompat.m35300a(this, this.f22029g);
                return;
            }
            this.f22028f.m15119a(true);
            ViewCompat.m35300a(this, this.f22028f);
        }
    }

    /* renamed from: a */
    private void m15207a(@Nullable ChipDrawable aVar) {
        if (aVar != null) {
            aVar.m15123a((ChipDrawable.AbstractC3898a) null);
        }
    }

    /* renamed from: b */
    private void m15202b(@NonNull ChipDrawable aVar) {
        aVar.m15123a(this);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f22026d);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        ChipDrawable aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.f22028f) == null || aVar.m15147O()) {
            super.onDraw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.translate(m15199c(this.f22028f), 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w(f22023a, "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    /* renamed from: c */
    private float m15199c(@NonNull ChipDrawable aVar) {
        float chipStartPadding = getChipStartPadding() + aVar.m15103c() + getTextStartPadding();
        return ViewCompat.m35191p(this) == 0 ? chipStartPadding : -chipStartPadding;
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        throw new UnsupportedOperationException("Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        throw new UnsupportedOperationException("Do not set the background tint mode; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        throw new UnsupportedOperationException("Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i) {
        throw new UnsupportedOperationException("Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == this.f22028f || drawable == this.f22029g) {
            super.setBackground(drawable);
            return;
        }
        throw new UnsupportedOperationException("Do not set the background; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == this.f22028f || drawable == this.f22029g) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        throw new UnsupportedOperationException("Do not set the background drawable; Chip manages its own background drawable.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15045n();
        }
        return null;
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f22028f != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                ChipDrawable aVar = this.f22028f;
                if (aVar != null) {
                    aVar.m15126a(truncateAt);
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (z) {
            super.setSingleLine(z);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i <= 1) {
            super.setLines(i);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i <= 1) {
            super.setMinLines(i);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i <= 1) {
            super.setMaxLines(i);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@AbstractC0059Px int i) {
        super.setMaxWidth(i);
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15155G(i);
        }
    }

    @Override // com.google.android.material.chip.ChipDrawable.AbstractC3898a
    /* renamed from: a */
    public void mo15019a() {
        m15190k();
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        ChipDrawable aVar = this.f22028f;
        if (aVar == null) {
            this.f22032j = z;
        } else if (aVar.m15021z()) {
            boolean isChecked = isChecked();
            super.setChecked(z);
            if (isChecked != z && (onCheckedChangeListener = this.f22031i) != null) {
                onCheckedChangeListener.onCheckedChanged(this, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f22031i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f22030h = onClickListener;
    }

    @CallSuper
    /* renamed from: b */
    public boolean m15204b() {
        boolean z;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f22030h;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        } else {
            z = false;
        }
        this.f22037o.m34438a(0, 1);
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        switch (actionMasked) {
            case 0:
                if (contains) {
                    setCloseIconPressed(true);
                    z = true;
                    break;
                }
                z = false;
                break;
            case 1:
                if (this.f22034l) {
                    m15204b();
                    z = true;
                    setCloseIconPressed(false);
                    break;
                }
                z = false;
                setCloseIconPressed(false);
            case 2:
                if (this.f22034l) {
                    if (!contains) {
                        setCloseIconPressed(false);
                    }
                    z = true;
                    break;
                }
                z = false;
                break;
            case 3:
                z = false;
                setCloseIconPressed(false);
                break;
            default:
                z = false;
                break;
        }
        return z || super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: a */
    private boolean m15209a(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 10) {
            try {
                Field declaredField = ExploreByTouchHelper.class.getDeclaredField("n");
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(this.f22037o)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = ExploreByTouchHelper.class.getDeclaredMethod("f", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this.f22037o, Integer.MIN_VALUE);
                    return true;
                }
            } catch (IllegalAccessException e) {
                Log.e(f22023a, "Unable to send Accessibility Exit event", e);
            } catch (NoSuchFieldException e2) {
                Log.e(f22023a, "Unable to send Accessibility Exit event", e2);
            } catch (NoSuchMethodException e3) {
                Log.e(f22023a, "Unable to send Accessibility Exit event", e3);
            } catch (InvocationTargetException e4) {
                Log.e(f22023a, "Unable to send Accessibility Exit event", e4);
            }
        }
        return false;
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return m15209a(motionEvent) || this.f22037o.m34430a(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f22037o.m34431a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            setFocusedVirtualView(-1);
        } else {
            setFocusedVirtualView(Integer.MIN_VALUE);
        }
        invalidate();
        super.onFocusChanged(z, i, rect);
        this.f22037o.m34427a(z, i, rect);
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        int i2;
        int keyCode = keyEvent.getKeyCode();
        boolean z = false;
        if (keyCode != 61) {
            if (keyCode != 66) {
                switch (keyCode) {
                    case 21:
                        if (keyEvent.hasNoModifiers()) {
                            z = m15205a(C3947l.m14625a(this));
                            break;
                        }
                        break;
                    case 22:
                        if (keyEvent.hasNoModifiers()) {
                            z = m15205a(!C3947l.m14625a(this));
                            break;
                        }
                        break;
                }
            }
            switch (this.f22033k) {
                case -1:
                    performClick();
                    return true;
                case 0:
                    m15204b();
                    return true;
            }
        } else {
            if (keyEvent.hasNoModifiers()) {
                i2 = 2;
            } else {
                i2 = keyEvent.hasModifiers(1) ? 1 : 0;
            }
            if (i2 != 0) {
                ViewParent parent = getParent();
                View view = this;
                do {
                    view = view.focusSearch(i2);
                    if (view == null || view == this) {
                        break;
                    }
                } while (view.getParent() == parent);
                if (view != null) {
                    view.requestFocus();
                    return true;
                }
            }
        }
        if (!z) {
            return super.onKeyDown(i, keyEvent);
        }
        invalidate();
        return true;
    }

    /* renamed from: a */
    private boolean m15205a(boolean z) {
        m15188m();
        if (z) {
            if (this.f22033k == -1) {
                setFocusedVirtualView(0);
                return true;
            }
        } else if (this.f22033k == 0) {
            setFocusedVirtualView(-1);
            return true;
        }
        return false;
    }

    /* renamed from: m */
    private void m15188m() {
        if (this.f22033k == Integer.MIN_VALUE) {
            setFocusedVirtualView(-1);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f22033k == 0) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    private void setFocusedVirtualView(int i) {
        int i2 = this.f22033k;
        if (i2 != i) {
            if (i2 == 0) {
                setCloseIconFocused(false);
            }
            this.f22033k = i;
            if (i == 0) {
                setCloseIconFocused(true);
            }
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.f22034l != z) {
            this.f22034l = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconHovered(boolean z) {
        if (this.f22035m != z) {
            this.f22035m = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconFocused(boolean z) {
        if (this.f22036n != z) {
            this.f22036n = z;
            refreshDrawableState();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        ChipDrawable aVar = this.f22028f;
        if ((aVar == null || !aVar.m15094d()) ? false : this.f22028f.m15118a(m15187n())) {
            invalidate();
        }
    }

    /* renamed from: n */
    private int[] m15187n() {
        int i = 0;
        int i2 = isEnabled() ? 1 : 0;
        if (this.f22036n) {
            i2++;
        }
        if (this.f22035m) {
            i2++;
        }
        if (this.f22034l) {
            i2++;
        }
        if (isChecked()) {
            i2++;
        }
        int[] iArr = new int[i2];
        if (isEnabled()) {
            iArr[0] = 16842910;
            i = 1;
        }
        if (this.f22036n) {
            iArr[i] = 16842908;
            i++;
        }
        if (this.f22035m) {
            iArr[i] = 16843623;
            i++;
        }
        if (this.f22034l) {
            iArr[i] = 16842919;
            i++;
        }
        if (isChecked()) {
            iArr[i] = 16842913;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public boolean m15186o() {
        ChipDrawable aVar = this.f22028f;
        return (aVar == null || aVar.m15029v() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.f22039q.setEmpty();
        if (m15186o()) {
            this.f22028f.m15109b(this.f22039q);
        }
        return this.f22039q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f22038p.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f22038p;
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return null;
        }
        return PointerIcon.getSystemIcon(getContext(), 1002);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.chip.Chip$a */
    /* loaded from: classes.dex */
    public class C3892a extends ExploreByTouchHelper {
        C3892a(Chip chip) {
            super(chip);
        }

        @Override // androidx.customview.p034a.ExploreByTouchHelper
        /* renamed from: a */
        protected int mo15185a(float f, float f2) {
            return (!Chip.this.m15186o() || !Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? -1 : 0;
        }

        @Override // androidx.customview.p034a.ExploreByTouchHelper
        /* renamed from: a */
        protected void mo15182a(List<Integer> list) {
            if (Chip.this.m15186o()) {
                list.add(0);
            }
        }

        @Override // androidx.customview.p034a.ExploreByTouchHelper
        /* renamed from: a */
        protected void mo15184a(int i, AccessibilityNodeInfoCompat dVar) {
            if (Chip.this.m15186o()) {
                CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
                if (closeIconContentDescription != null) {
                    dVar.m35040e(closeIconContentDescription);
                } else {
                    CharSequence text = Chip.this.getText();
                    Context context = Chip.this.getContext();
                    int i2 = C3846R.string.mtrl_chip_close_icon_content_description;
                    Object[] objArr = new Object[1];
                    if (TextUtils.isEmpty(text)) {
                        text = "";
                    }
                    objArr[0] = text;
                    dVar.m35040e((CharSequence) context.getString(i2, objArr).trim());
                }
                dVar.m35069b(Chip.this.getCloseIconTouchBoundsInt());
                dVar.m35088a(AccessibilityNodeInfoCompat.C0474a.f3921e);
                dVar.m35009j(Chip.this.isEnabled());
                return;
            }
            dVar.m35040e("");
            dVar.m35069b(Chip.f22025c);
        }

        @Override // androidx.customview.p034a.ExploreByTouchHelper
        /* renamed from: a */
        protected void mo15183a(AccessibilityNodeInfoCompat dVar) {
            dVar.m35081a(Chip.this.f22028f != null && Chip.this.f22028f.m15021z());
            dVar.m35065b((CharSequence) Chip.class.getName());
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                dVar.m35056c(text);
            } else {
                dVar.m35040e(text);
            }
        }

        @Override // androidx.customview.p034a.ExploreByTouchHelper
        /* renamed from: b */
        protected boolean mo15181b(int i, int i2, Bundle bundle) {
            if (i2 == 16 && i == 0) {
                return Chip.this.m15204b();
            }
            return false;
        }
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15078f();
        }
        return null;
    }

    public void setChipBackgroundColorResource(@ColorRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15135a(i);
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15132a(colorStateList);
        }
    }

    public float getChipMinHeight() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15071g();
        }
        return 0.0f;
    }

    public void setChipMinHeightResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15113b(i);
        }
    }

    public void setChipMinHeight(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15136a(f);
        }
    }

    public float getChipCornerRadius() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15066h();
        }
        return 0.0f;
    }

    public void setChipCornerRadiusResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15101c(i);
        }
    }

    public void setChipCornerRadius(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15114b(f);
        }
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15061i();
        }
        return null;
    }

    public void setChipStrokeColorResource(@ColorRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15092d(i);
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15112b(colorStateList);
        }
    }

    public float getChipStrokeWidth() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15057j();
        }
        return 0.0f;
    }

    public void setChipStrokeWidthResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15084e(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15102c(f);
        }
    }

    @Nullable
    public ColorStateList getRippleColor() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15054k();
        }
        return null;
    }

    public void setRippleColorResource(@ColorRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15076f(i);
        }
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15100c(colorStateList);
        }
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        ChipDrawable aVar = this.f22028f;
        return aVar != null ? aVar.m15051l() : "";
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (this.f22028f != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            CharSequence b = BidiFormatter.m35443a().m35431b(charSequence);
            if (this.f22028f.m15147O()) {
                b = null;
            }
            super.setText(b, bufferType);
            ChipDrawable aVar = this.f22028f;
            if (aVar != null) {
                aVar.m15120a(charSequence);
            }
        }
    }

    @Deprecated
    public void setChipTextResource(@StringRes int i) {
        setText(getResources().getString(i));
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Nullable
    private TextAppearance getTextAppearance() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15048m();
        }
        return null;
    }

    /* renamed from: a */
    private void m15206a(TextAppearance bVar) {
        TextPaint paint = getPaint();
        paint.drawableState = this.f22028f.getState();
        bVar.m14962b(getContext(), paint, this.f22040r);
    }

    public void setTextAppearanceResource(@StyleRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15064h(i);
        }
        setTextAppearance(getContext(), i);
    }

    public void setTextAppearance(@Nullable TextAppearance bVar) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15121a(bVar);
        }
        if (getTextAppearance() != null) {
            getTextAppearance().m14961c(getContext(), getPaint(), this.f22040r);
            m15206a(bVar);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15064h(i);
        }
        if (getTextAppearance() != null) {
            getTextAppearance().m14961c(context, getPaint(), this.f22040r);
            m15206a(getTextAppearance());
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15064h(i);
        }
        if (getTextAppearance() != null) {
            getTextAppearance().m14961c(getContext(), getPaint(), this.f22040r);
            m15206a(getTextAppearance());
        }
    }

    /* renamed from: c */
    public boolean m15201c() {
        ChipDrawable aVar = this.f22028f;
        return aVar != null && aVar.m15043o();
    }

    @Deprecated
    /* renamed from: d */
    public boolean m15198d() {
        return m15201c();
    }

    public void setChipIconVisible(@BoolRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15059i(i);
        }
    }

    public void setChipIconVisible(boolean z) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15104b(z);
        }
    }

    @Deprecated
    public void setChipIconEnabledResource(@BoolRes int i) {
        setChipIconVisible(i);
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Nullable
    public Drawable getChipIcon() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15039q();
        }
        return null;
    }

    public void setChipIconResource(@DrawableRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15052k(i);
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15127a(drawable);
        }
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15037r();
        }
        return null;
    }

    public void setChipIconTintResource(@ColorRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15049l(i);
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15091d(colorStateList);
        }
    }

    public float getChipIconSize() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15035s();
        }
        return 0.0f;
    }

    public void setChipIconSizeResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15046m(i);
        }
    }

    public void setChipIconSize(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15093d(f);
        }
    }

    /* renamed from: e */
    public boolean m15196e() {
        ChipDrawable aVar = this.f22028f;
        return aVar != null && aVar.m15033t();
    }

    @Deprecated
    /* renamed from: f */
    public boolean m15195f() {
        return m15196e();
    }

    public void setCloseIconVisible(@BoolRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15044n(i);
        }
    }

    public void setCloseIconVisible(boolean z) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15087d(z);
        }
    }

    @Deprecated
    public void setCloseIconEnabledResource(@BoolRes int i) {
        setCloseIconVisible(i);
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Nullable
    public Drawable getCloseIcon() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15029v();
        }
        return null;
    }

    public void setCloseIconResource(@DrawableRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15040p(i);
        }
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15108b(drawable);
        }
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15027w();
        }
        return null;
    }

    public void setCloseIconTintResource(@ColorRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15038q(i);
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15083e(colorStateList);
        }
    }

    public float getCloseIconSize() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15025x();
        }
        return 0.0f;
    }

    public void setCloseIconSizeResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15036r(i);
        }
    }

    public void setCloseIconSize(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15085e(f);
        }
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15105b(charSequence);
        }
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15023y();
        }
        return null;
    }

    /* renamed from: g */
    public boolean m15194g() {
        ChipDrawable aVar = this.f22028f;
        return aVar != null && aVar.m15021z();
    }

    public void setCheckableResource(@BoolRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15034s(i);
        }
    }

    public void setCheckable(boolean z) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15072f(z);
        }
    }

    /* renamed from: h */
    public boolean m15193h() {
        ChipDrawable aVar = this.f22028f;
        return aVar != null && aVar.m15168A();
    }

    @Deprecated
    /* renamed from: i */
    public boolean m15192i() {
        return m15193h();
    }

    public void setCheckedIconVisible(@BoolRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15032t(i);
        }
    }

    public void setCheckedIconVisible(boolean z) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15067g(z);
        }
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i) {
        setCheckedIconVisible(i);
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Nullable
    public Drawable getCheckedIcon() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15164C();
        }
        return null;
    }

    public void setCheckedIconResource(@DrawableRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15028v(i);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15097c(drawable);
        }
    }

    @Nullable
    public MotionSpec getShowMotionSpec() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15162D();
        }
        return null;
    }

    public void setShowMotionSpecResource(@AnimatorRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15026w(i);
        }
    }

    public void setShowMotionSpec(@Nullable MotionSpec hVar) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15124a(hVar);
        }
    }

    @Nullable
    public MotionSpec getHideMotionSpec() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15160E();
        }
        return null;
    }

    public void setHideMotionSpecResource(@AnimatorRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15024x(i);
        }
    }

    public void setHideMotionSpec(@Nullable MotionSpec hVar) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15107b(hVar);
        }
    }

    public float getChipStartPadding() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15158F();
        }
        return 0.0f;
    }

    public void setChipStartPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15022y(i);
        }
    }

    public void setChipStartPadding(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15077f(f);
        }
    }

    public float getIconStartPadding() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15156G();
        }
        return 0.0f;
    }

    public void setIconStartPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15020z(i);
        }
    }

    public void setIconStartPadding(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15070g(f);
        }
    }

    public float getIconEndPadding() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15154H();
        }
        return 0.0f;
    }

    public void setIconEndPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15167A(i);
        }
    }

    public void setIconEndPadding(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15065h(f);
        }
    }

    public float getTextStartPadding() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15153I();
        }
        return 0.0f;
    }

    public void setTextStartPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15165B(i);
        }
    }

    public void setTextStartPadding(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15060i(f);
        }
    }

    public float getTextEndPadding() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15152J();
        }
        return 0.0f;
    }

    public void setTextEndPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15163C(i);
        }
    }

    public void setTextEndPadding(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15056j(f);
        }
    }

    public float getCloseIconStartPadding() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15151K();
        }
        return 0.0f;
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15161D(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15053k(f);
        }
    }

    public float getCloseIconEndPadding() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15150L();
        }
        return 0.0f;
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15159E(i);
        }
    }

    public void setCloseIconEndPadding(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15050l(f);
        }
    }

    public float getChipEndPadding() {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            return aVar.m15149M();
        }
        return 0.0f;
    }

    public void setChipEndPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15157F(i);
        }
    }

    public void setChipEndPadding(float f) {
        ChipDrawable aVar = this.f22028f;
        if (aVar != null) {
            aVar.m15047m(f);
        }
    }
}
