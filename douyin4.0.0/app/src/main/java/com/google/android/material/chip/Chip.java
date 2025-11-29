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
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import androidx.customview.p037a.ExploreByTouchHelper;
import com.google.android.material.C4209R;
import com.google.android.material.chip.ChipDrawable;
import com.google.android.material.internal.C4310l;
import com.google.android.material.p222a.MotionSpec;
import com.google.android.material.p227f.TextAppearance;
import com.google.android.material.p228g.RippleUtils;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements ChipDrawable.AbstractC4261a {

    /* renamed from: a */
    private static final String f24049a = "Chip";

    /* renamed from: b */
    private static final int f24050b = 0;

    /* renamed from: c */
    private static final Rect f24051c = new Rect();

    /* renamed from: d */
    private static final int[] f24052d = {16842913};

    /* renamed from: e */
    private static final String f24053e = "http://schemas.android.com/apk/res/android";
    @Nullable

    /* renamed from: f */
    private ChipDrawable f24054f;
    @Nullable

    /* renamed from: g */
    private RippleDrawable f24055g;
    @Nullable

    /* renamed from: h */
    private View.OnClickListener f24056h;
    @Nullable

    /* renamed from: i */
    private CompoundButton.OnCheckedChangeListener f24057i;

    /* renamed from: j */
    private boolean f24058j;

    /* renamed from: k */
    private int f24059k;

    /* renamed from: l */
    private boolean f24060l;

    /* renamed from: m */
    private boolean f24061m;

    /* renamed from: n */
    private boolean f24062n;

    /* renamed from: o */
    private final C4255a f24063o;

    /* renamed from: p */
    private final Rect f24064p;

    /* renamed from: q */
    private final RectF f24065q;

    /* renamed from: r */
    private final ResourcesCompat.AbstractC0520a f24066r;

    public Chip(Context context) {
        this(context, null);
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4209R.attr.chipStyle);
    }

    public Chip(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24059k = Integer.MIN_VALUE;
        this.f24064p = new Rect();
        this.f24065q = new RectF();
        this.f24066r = new ResourcesCompat.AbstractC0520a() { // from class: com.google.android.material.chip.Chip.1
            @Override // androidx.core.content.res.ResourcesCompat.AbstractC0520a
            /* renamed from: a */
            public void mo17545a(int i2) {
            }

            @Override // androidx.core.content.res.ResourcesCompat.AbstractC0520a
            /* renamed from: a */
            public void mo17544a(@NonNull Typeface typeface) {
                Chip chip = Chip.this;
                chip.setText(chip.getText());
                Chip.this.requestLayout();
                Chip.this.invalidate();
            }
        };
        m17795a(attributeSet);
        ChipDrawable a = ChipDrawable.m17718a(context, attributeSet, i, C4209R.style.Widget_MaterialComponents_Chip_Action);
        setChipDrawable(a);
        this.f24063o = new C4255a(this);
        ViewCompat.m39058a(this, this.f24063o);
        m17774l();
        setChecked(this.f24058j);
        a.m17643i(false);
        setText(a.m17636l());
        setEllipsize(a.m17630n());
        setIncludeFontPadding(false);
        if (getTextAppearance() != null) {
            m17791a(getTextAppearance());
        }
        setSingleLine();
        setGravity(8388627);
        m17775k();
    }

    /* renamed from: k */
    private void m17775k() {
        ChipDrawable aVar;
        if (!TextUtils.isEmpty(getText()) && (aVar = this.f24054f) != null) {
            float F = aVar.m17743F() + this.f24054f.m17734M() + this.f24054f.m17738I() + this.f24054f.m17737J();
            if ((this.f24054f.m17628o() && this.f24054f.m17624q() != null) || (this.f24054f.m17749C() != null && this.f24054f.m17753A() && isChecked())) {
                F += this.f24054f.m17741G() + this.f24054f.m17739H() + this.f24054f.m17620s();
            }
            if (this.f24054f.m17618t() && this.f24054f.m17614v() != null) {
                F += this.f24054f.m17736K() + this.f24054f.m17735L() + this.f24054f.m17610x();
            }
            if (ViewCompat.m38940x(this) != F) {
                ViewCompat.m39010b(this, ViewCompat.m38941w(this), getPaddingTop(), (int) F, getPaddingBottom());
            }
        }
    }

    /* renamed from: a */
    private void m17795a(@Nullable AttributeSet attributeSet) {
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue(f24053e, "background") != null) {
                throw new UnsupportedOperationException("Do not set the background; Chip manages its own background drawable.");
            } else if (attributeSet.getAttributeValue(f24053e, "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue(f24053e, "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            } else if (attributeSet.getAttributeValue(f24053e, "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (attributeSet.getAttributeValue(f24053e, "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            } else if (!attributeSet.getAttributeBooleanValue(f24053e, "singleLine", true) || attributeSet.getAttributeIntValue(f24053e, "lines", 1) != 1 || attributeSet.getAttributeIntValue(f24053e, "minLines", 1) != 1 || attributeSet.getAttributeIntValue(f24053e, "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            } else if (attributeSet.getAttributeIntValue(f24053e, "gravity", 8388627) != 8388627) {
                Log.w(f24049a, "Chip text must be vertically center and start aligned");
            }
        }
    }

    /* renamed from: l */
    private void m17774l() {
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.google.android.material.chip.Chip.2
                @Override // android.view.ViewOutlineProvider
                @TargetApi(21)
                public void getOutline(View view, Outline outline) {
                    if (Chip.this.f24054f != null) {
                        Chip.this.f24054f.getOutline(outline);
                    } else {
                        outline.setAlpha(0.0f);
                    }
                }
            });
        }
    }

    public Drawable getChipDrawable() {
        return this.f24054f;
    }

    public void setChipDrawable(@NonNull ChipDrawable aVar) {
        ChipDrawable aVar2 = this.f24054f;
        if (aVar2 != aVar) {
            m17792a(aVar2);
            this.f24054f = aVar;
            m17787b(this.f24054f);
            if (RippleUtils.f24293a) {
                this.f24055g = new RippleDrawable(RippleUtils.m17448a(this.f24054f.m17639k()), this.f24054f, null);
                this.f24054f.m17704a(false);
                ViewCompat.m39067a(this, this.f24055g);
                return;
            }
            this.f24054f.m17704a(true);
            ViewCompat.m39067a(this, this.f24054f);
        }
    }

    /* renamed from: a */
    private void m17792a(@Nullable ChipDrawable aVar) {
        if (aVar != null) {
            aVar.m17708a((ChipDrawable.AbstractC4261a) null);
        }
    }

    /* renamed from: b */
    private void m17787b(@NonNull ChipDrawable aVar) {
        aVar.m17708a(this);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f24052d);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        ChipDrawable aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.f24054f) == null || aVar.m17732O()) {
            super.onDraw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.translate(m17784c(this.f24054f), 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w(f24049a, "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    /* renamed from: c */
    private float m17784c(@NonNull ChipDrawable aVar) {
        float chipStartPadding = getChipStartPadding() + aVar.m17688c() + getTextStartPadding();
        return ViewCompat.m38953p(this) == 0 ? chipStartPadding : -chipStartPadding;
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
        if (drawable == this.f24054f || drawable == this.f24055g) {
            super.setBackground(drawable);
            return;
        }
        throw new UnsupportedOperationException("Do not set the background; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == this.f24054f || drawable == this.f24055g) {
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
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17630n();
        }
        return null;
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f24054f != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                ChipDrawable aVar = this.f24054f;
                if (aVar != null) {
                    aVar.m17711a(truncateAt);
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
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17740G(i);
        }
    }

    @Override // com.google.android.material.chip.ChipDrawable.AbstractC4261a
    /* renamed from: a */
    public void mo17604a() {
        m17775k();
        requestLayout();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        ChipDrawable aVar = this.f24054f;
        if (aVar == null) {
            this.f24058j = z;
        } else if (aVar.m17606z()) {
            boolean isChecked = isChecked();
            super.setChecked(z);
            if (isChecked != z && (onCheckedChangeListener = this.f24057i) != null) {
                onCheckedChangeListener.onCheckedChanged(this, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f24057i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f24056h = onClickListener;
    }

    @CallSuper
    /* renamed from: b */
    public boolean m17789b() {
        boolean z;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f24056h;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z = true;
        } else {
            z = false;
        }
        this.f24063o.m38142a(0, 1);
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
                if (this.f24060l) {
                    m17789b();
                    z = true;
                    setCloseIconPressed(false);
                    break;
                }
                z = false;
                setCloseIconPressed(false);
            case 2:
                if (this.f24060l) {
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
    private boolean m17794a(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 10) {
            try {
                Field declaredField = ExploreByTouchHelper.class.getDeclaredField("n");
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(this.f24063o)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = ExploreByTouchHelper.class.getDeclaredMethod("f", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this.f24063o, Integer.MIN_VALUE);
                    return true;
                }
            } catch (IllegalAccessException e) {
                Log.e(f24049a, "Unable to send Accessibility Exit event", e);
            } catch (NoSuchFieldException e2) {
                Log.e(f24049a, "Unable to send Accessibility Exit event", e2);
            } catch (NoSuchMethodException e3) {
                Log.e(f24049a, "Unable to send Accessibility Exit event", e3);
            } catch (InvocationTargetException e4) {
                Log.e(f24049a, "Unable to send Accessibility Exit event", e4);
            }
        }
        return false;
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return m17794a(motionEvent) || this.f24063o.m38134a(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f24063o.m38135a(keyEvent) || super.dispatchKeyEvent(keyEvent);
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
        this.f24063o.m38131a(z, i, rect);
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
                            z = m17790a(C4310l.m17210a(this));
                            break;
                        }
                        break;
                    case 22:
                        if (keyEvent.hasNoModifiers()) {
                            z = m17790a(!C4310l.m17210a(this));
                            break;
                        }
                        break;
                }
            }
            switch (this.f24059k) {
                case -1:
                    performClick();
                    return true;
                case 0:
                    m17789b();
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
    private boolean m17790a(boolean z) {
        m17773m();
        if (z) {
            if (this.f24059k == -1) {
                setFocusedVirtualView(0);
                return true;
            }
        } else if (this.f24059k == 0) {
            setFocusedVirtualView(-1);
            return true;
        }
        return false;
    }

    /* renamed from: m */
    private void m17773m() {
        if (this.f24059k == Integer.MIN_VALUE) {
            setFocusedVirtualView(-1);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f24059k == 0) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    private void setFocusedVirtualView(int i) {
        int i2 = this.f24059k;
        if (i2 != i) {
            if (i2 == 0) {
                setCloseIconFocused(false);
            }
            this.f24059k = i;
            if (i == 0) {
                setCloseIconFocused(true);
            }
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.f24060l != z) {
            this.f24060l = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconHovered(boolean z) {
        if (this.f24061m != z) {
            this.f24061m = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconFocused(boolean z) {
        if (this.f24062n != z) {
            this.f24062n = z;
            refreshDrawableState();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        ChipDrawable aVar = this.f24054f;
        if ((aVar == null || !aVar.m17679d()) ? false : this.f24054f.m17703a(m17772n())) {
            invalidate();
        }
    }

    /* renamed from: n */
    private int[] m17772n() {
        int i = 0;
        int i2 = isEnabled() ? 1 : 0;
        if (this.f24062n) {
            i2++;
        }
        if (this.f24061m) {
            i2++;
        }
        if (this.f24060l) {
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
        if (this.f24062n) {
            iArr[i] = 16842908;
            i++;
        }
        if (this.f24061m) {
            iArr[i] = 16843623;
            i++;
        }
        if (this.f24060l) {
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
    public boolean m17771o() {
        ChipDrawable aVar = this.f24054f;
        return (aVar == null || aVar.m17614v() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.f24065q.setEmpty();
        if (m17771o()) {
            this.f24054f.m17694b(this.f24065q);
        }
        return this.f24065q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f24064p.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f24064p;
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
    public class C4255a extends ExploreByTouchHelper {
        C4255a(Chip chip) {
            super(chip);
        }

        @Override // androidx.customview.p037a.ExploreByTouchHelper
        /* renamed from: a */
        protected int mo17770a(float f, float f2) {
            return (!Chip.this.m17771o() || !Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? -1 : 0;
        }

        @Override // androidx.customview.p037a.ExploreByTouchHelper
        /* renamed from: a */
        protected void mo17767a(List<Integer> list) {
            if (Chip.this.m17771o()) {
                list.add(0);
            }
        }

        @Override // androidx.customview.p037a.ExploreByTouchHelper
        /* renamed from: a */
        protected void mo17769a(int i, AccessibilityNodeInfoCompat dVar) {
            if (Chip.this.m17771o()) {
                CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
                if (closeIconContentDescription != null) {
                    dVar.m38797e(closeIconContentDescription);
                } else {
                    CharSequence text = Chip.this.getText();
                    Context context = Chip.this.getContext();
                    int i2 = C4209R.string.mtrl_chip_close_icon_content_description;
                    Object[] objArr = new Object[1];
                    if (TextUtils.isEmpty(text)) {
                        text = "";
                    }
                    objArr[0] = text;
                    dVar.m38797e(context.getString(i2, objArr).trim());
                }
                dVar.m38826b(Chip.this.getCloseIconTouchBoundsInt());
                dVar.m38847a(AccessibilityNodeInfoCompat.C0597a.f5304e);
                dVar.m38767j(Chip.this.isEnabled());
                return;
            }
            dVar.m38797e("");
            dVar.m38826b(Chip.f24051c);
        }

        @Override // androidx.customview.p037a.ExploreByTouchHelper
        /* renamed from: a */
        protected void mo17768a(AccessibilityNodeInfoCompat dVar) {
            dVar.m38839a(Chip.this.f24054f != null && Chip.this.f24054f.m17606z());
            dVar.m38822b((CharSequence) Chip.class.getName());
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                dVar.m38813c(text);
            } else {
                dVar.m38797e(text);
            }
        }

        @Override // androidx.customview.p037a.ExploreByTouchHelper
        /* renamed from: b */
        protected boolean mo17766b(int i, int i2, Bundle bundle) {
            if (i2 == 16 && i == 0) {
                return Chip.this.m17789b();
            }
            return false;
        }
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17663f();
        }
        return null;
    }

    public void setChipBackgroundColorResource(@ColorRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17720a(i);
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17717a(colorStateList);
        }
    }

    public float getChipMinHeight() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17656g();
        }
        return 0.0f;
    }

    public void setChipMinHeightResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17698b(i);
        }
    }

    public void setChipMinHeight(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17721a(f);
        }
    }

    public float getChipCornerRadius() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17651h();
        }
        return 0.0f;
    }

    public void setChipCornerRadiusResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17686c(i);
        }
    }

    public void setChipCornerRadius(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17699b(f);
        }
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17646i();
        }
        return null;
    }

    public void setChipStrokeColorResource(@ColorRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17677d(i);
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17697b(colorStateList);
        }
    }

    public float getChipStrokeWidth() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17642j();
        }
        return 0.0f;
    }

    public void setChipStrokeWidthResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17669e(i);
        }
    }

    public void setChipStrokeWidth(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17687c(f);
        }
    }

    @Nullable
    public ColorStateList getRippleColor() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17639k();
        }
        return null;
    }

    public void setRippleColorResource(@ColorRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17661f(i);
        }
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17685c(colorStateList);
        }
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        ChipDrawable aVar = this.f24054f;
        return aVar != null ? aVar.m17636l() : "";
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (this.f24054f != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            CharSequence b = BidiFormatter.m39211a().m39199b(charSequence);
            if (this.f24054f.m17732O()) {
                b = null;
            }
            super.setText(b, bufferType);
            ChipDrawable aVar = this.f24054f;
            if (aVar != null) {
                aVar.m17705a(charSequence);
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
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17633m();
        }
        return null;
    }

    /* renamed from: a */
    private void m17791a(TextAppearance bVar) {
        TextPaint paint = getPaint();
        paint.drawableState = this.f24054f.getState();
        bVar.m17547b(getContext(), paint, this.f24066r);
    }

    public void setTextAppearanceResource(@StyleRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17649h(i);
        }
        setTextAppearance(getContext(), i);
    }

    public void setTextAppearance(@Nullable TextAppearance bVar) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17706a(bVar);
        }
        if (getTextAppearance() != null) {
            getTextAppearance().m17546c(getContext(), getPaint(), this.f24066r);
            m17791a(bVar);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17649h(i);
        }
        if (getTextAppearance() != null) {
            getTextAppearance().m17546c(context, getPaint(), this.f24066r);
            m17791a(getTextAppearance());
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17649h(i);
        }
        if (getTextAppearance() != null) {
            getTextAppearance().m17546c(getContext(), getPaint(), this.f24066r);
            m17791a(getTextAppearance());
        }
    }

    /* renamed from: c */
    public boolean m17786c() {
        ChipDrawable aVar = this.f24054f;
        return aVar != null && aVar.m17628o();
    }

    @Deprecated
    /* renamed from: d */
    public boolean m17783d() {
        return m17786c();
    }

    public void setChipIconVisible(@BoolRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17644i(i);
        }
    }

    public void setChipIconVisible(boolean z) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17689b(z);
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
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17624q();
        }
        return null;
    }

    public void setChipIconResource(@DrawableRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17637k(i);
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17712a(drawable);
        }
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17622r();
        }
        return null;
    }

    public void setChipIconTintResource(@ColorRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17634l(i);
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17676d(colorStateList);
        }
    }

    public float getChipIconSize() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17620s();
        }
        return 0.0f;
    }

    public void setChipIconSizeResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17631m(i);
        }
    }

    public void setChipIconSize(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17678d(f);
        }
    }

    /* renamed from: e */
    public boolean m17781e() {
        ChipDrawable aVar = this.f24054f;
        return aVar != null && aVar.m17618t();
    }

    @Deprecated
    /* renamed from: f */
    public boolean m17780f() {
        return m17781e();
    }

    public void setCloseIconVisible(@BoolRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17629n(i);
        }
    }

    public void setCloseIconVisible(boolean z) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17672d(z);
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
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17614v();
        }
        return null;
    }

    public void setCloseIconResource(@DrawableRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17625p(i);
        }
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17693b(drawable);
        }
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17612w();
        }
        return null;
    }

    public void setCloseIconTintResource(@ColorRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17623q(i);
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17668e(colorStateList);
        }
    }

    public float getCloseIconSize() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17610x();
        }
        return 0.0f;
    }

    public void setCloseIconSizeResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17621r(i);
        }
    }

    public void setCloseIconSize(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17670e(f);
        }
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17690b(charSequence);
        }
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17608y();
        }
        return null;
    }

    /* renamed from: g */
    public boolean m17779g() {
        ChipDrawable aVar = this.f24054f;
        return aVar != null && aVar.m17606z();
    }

    public void setCheckableResource(@BoolRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17619s(i);
        }
    }

    public void setCheckable(boolean z) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17657f(z);
        }
    }

    /* renamed from: h */
    public boolean m17778h() {
        ChipDrawable aVar = this.f24054f;
        return aVar != null && aVar.m17753A();
    }

    @Deprecated
    /* renamed from: i */
    public boolean m17777i() {
        return m17778h();
    }

    public void setCheckedIconVisible(@BoolRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17617t(i);
        }
    }

    public void setCheckedIconVisible(boolean z) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17652g(z);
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
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17749C();
        }
        return null;
    }

    public void setCheckedIconResource(@DrawableRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17613v(i);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17682c(drawable);
        }
    }

    @Nullable
    public MotionSpec getShowMotionSpec() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17747D();
        }
        return null;
    }

    public void setShowMotionSpecResource(@AnimatorRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17611w(i);
        }
    }

    public void setShowMotionSpec(@Nullable MotionSpec hVar) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17709a(hVar);
        }
    }

    @Nullable
    public MotionSpec getHideMotionSpec() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17745E();
        }
        return null;
    }

    public void setHideMotionSpecResource(@AnimatorRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17609x(i);
        }
    }

    public void setHideMotionSpec(@Nullable MotionSpec hVar) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17692b(hVar);
        }
    }

    public float getChipStartPadding() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17743F();
        }
        return 0.0f;
    }

    public void setChipStartPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17607y(i);
        }
    }

    public void setChipStartPadding(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17662f(f);
        }
    }

    public float getIconStartPadding() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17741G();
        }
        return 0.0f;
    }

    public void setIconStartPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17605z(i);
        }
    }

    public void setIconStartPadding(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17655g(f);
        }
    }

    public float getIconEndPadding() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17739H();
        }
        return 0.0f;
    }

    public void setIconEndPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17752A(i);
        }
    }

    public void setIconEndPadding(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17650h(f);
        }
    }

    public float getTextStartPadding() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17738I();
        }
        return 0.0f;
    }

    public void setTextStartPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17750B(i);
        }
    }

    public void setTextStartPadding(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17645i(f);
        }
    }

    public float getTextEndPadding() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17737J();
        }
        return 0.0f;
    }

    public void setTextEndPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17748C(i);
        }
    }

    public void setTextEndPadding(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17641j(f);
        }
    }

    public float getCloseIconStartPadding() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17736K();
        }
        return 0.0f;
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17746D(i);
        }
    }

    public void setCloseIconStartPadding(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17638k(f);
        }
    }

    public float getCloseIconEndPadding() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17735L();
        }
        return 0.0f;
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17744E(i);
        }
    }

    public void setCloseIconEndPadding(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17635l(f);
        }
    }

    public float getChipEndPadding() {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            return aVar.m17734M();
        }
        return 0.0f;
    }

    public void setChipEndPaddingResource(@DimenRes int i) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17742F(i);
        }
    }

    public void setChipEndPadding(float f) {
        ChipDrawable aVar = this.f24054f;
        if (aVar != null) {
            aVar.m17632m(f);
        }
    }
}
