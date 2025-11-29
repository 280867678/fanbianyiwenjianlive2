package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public class DropdownMenuEndIconDelegate extends EndIconDelegate {

    /* renamed from: d */
    public static final boolean f23736d;

    /* renamed from: e */
    public final TextWatcher f23737e = new TextWatcherAdapter() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.1
        @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            final AutoCompleteTextView c = DropdownMenuEndIconDelegate.m19688c(DropdownMenuEndIconDelegate.this.f23753a.getEditText());
            if (DropdownMenuEndIconDelegate.this.f23747o.isTouchExplorationEnabled() && DropdownMenuEndIconDelegate.m19683d((EditText) c) && !DropdownMenuEndIconDelegate.this.f23755c.hasFocus()) {
                c.dismissDropDown();
            }
            c.post(new Runnable() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.1.1
                @Override // java.lang.Runnable
                public void run() {
                    boolean isPopupShowing = c.isPopupShowing();
                    DropdownMenuEndIconDelegate.this.m19691b(isPopupShowing);
                    DropdownMenuEndIconDelegate.this.f23742j = isPopupShowing;
                }
            });
        }
    };

    /* renamed from: f */
    public final View.OnFocusChangeListener f23738f = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.2
        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            DropdownMenuEndIconDelegate.this.f23753a.setEndIconActivated(z);
            if (!z) {
                DropdownMenuEndIconDelegate.this.m19691b(false);
                DropdownMenuEndIconDelegate.this.f23742j = false;
            }
        }
    };

    /* renamed from: g */
    public final TextInputLayout.AccessibilityDelegate f23739g = new TextInputLayout.AccessibilityDelegate(this.f23753a) { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.3
        @Override // com.google.android.material.textfield.TextInputLayout.AccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo19505a(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo19505a(view, accessibilityNodeInfoCompat);
            if (!DropdownMenuEndIconDelegate.m19683d(DropdownMenuEndIconDelegate.this.f23753a.getEditText())) {
                accessibilityNodeInfoCompat.m39409b((CharSequence) Spinner.class.getName());
            }
            if (accessibilityNodeInfoCompat.m39351x()) {
                accessibilityNodeInfoCompat.m39390e((CharSequence) null);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: c */
        public void mo19676c(View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.mo19676c(view, accessibilityEvent);
            AutoCompleteTextView c = DropdownMenuEndIconDelegate.m19688c(DropdownMenuEndIconDelegate.this.f23753a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && DropdownMenuEndIconDelegate.this.f23747o.isTouchExplorationEnabled() && !DropdownMenuEndIconDelegate.m19683d(DropdownMenuEndIconDelegate.this.f23753a.getEditText())) {
                DropdownMenuEndIconDelegate.this.m19684d(c);
            }
        }
    };

    /* renamed from: h */
    public final TextInputLayout.OnEditTextAttachedListener f23740h = new TextInputLayout.OnEditTextAttachedListener() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.4
        @Override // com.google.android.material.textfield.TextInputLayout.OnEditTextAttachedListener
        /* renamed from: a */
        public void mo19536a(@NonNull TextInputLayout textInputLayout) {
            AutoCompleteTextView c = DropdownMenuEndIconDelegate.m19688c(textInputLayout.getEditText());
            DropdownMenuEndIconDelegate.this.m19697b(c);
            DropdownMenuEndIconDelegate.this.m19704a(c);
            DropdownMenuEndIconDelegate.this.m19689c(c);
            c.setThreshold(0);
            c.removeTextChangedListener(DropdownMenuEndIconDelegate.this.f23737e);
            c.addTextChangedListener(DropdownMenuEndIconDelegate.this.f23737e);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!DropdownMenuEndIconDelegate.m19683d((EditText) c)) {
                ViewCompat.m39602h(DropdownMenuEndIconDelegate.this.f23755c, 2);
            }
            textInputLayout.setTextInputAccessibilityDelegate(DropdownMenuEndIconDelegate.this.f23739g);
            textInputLayout.setEndIconVisible(true);
        }
    };
    @SuppressLint({"ClickableViewAccessibility"})

    /* renamed from: i */
    public final TextInputLayout.OnEndIconChangedListener f23741i = new TextInputLayout.OnEndIconChangedListener() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.5
        @Override // com.google.android.material.textfield.TextInputLayout.OnEndIconChangedListener
        /* renamed from: a */
        public void mo19535a(@NonNull TextInputLayout textInputLayout, int i) {
            final AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView != null && i == 3) {
                autoCompleteTextView.post(new Runnable() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        autoCompleteTextView.removeTextChangedListener(DropdownMenuEndIconDelegate.this.f23737e);
                    }
                });
                if (autoCompleteTextView.getOnFocusChangeListener() == DropdownMenuEndIconDelegate.this.f23738f) {
                    autoCompleteTextView.setOnFocusChangeListener(null);
                }
                autoCompleteTextView.setOnTouchListener(null);
                if (DropdownMenuEndIconDelegate.f23736d) {
                    autoCompleteTextView.setOnDismissListener(null);
                }
            }
        }
    };

    /* renamed from: j */
    public boolean f23742j = false;

    /* renamed from: k */
    public boolean f23743k = false;

    /* renamed from: l */
    public long f23744l = Long.MAX_VALUE;

    /* renamed from: m */
    public StateListDrawable f23745m;

    /* renamed from: n */
    public MaterialShapeDrawable f23746n;
    @Nullable

    /* renamed from: o */
    public AccessibilityManager f23747o;

    /* renamed from: p */
    public ValueAnimator f23748p;

    /* renamed from: q */
    public ValueAnimator f23749q;

    static {
        f23736d = Build.VERSION.SDK_INT >= 21;
    }

    public DropdownMenuEndIconDelegate(@NonNull TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* renamed from: a */
    public boolean mo19675a(int i) {
        return i != 0;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* renamed from: b */
    public boolean mo19673b() {
        return true;
    }

    /* renamed from: e */
    public final boolean m19680e() {
        long currentTimeMillis = System.currentTimeMillis() - this.f23744l;
        return currentTimeMillis < 0 || currentTimeMillis > 300;
    }

    /* renamed from: d */
    public final void m19684d(@Nullable AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView != null) {
            if (m19680e()) {
                this.f23742j = false;
            }
            if (!this.f23742j) {
                if (f23736d) {
                    m19691b(!this.f23743k);
                } else {
                    this.f23743k = !this.f23743k;
                    this.f23755c.toggle();
                }
                if (this.f23743k) {
                    autoCompleteTextView.requestFocus();
                    autoCompleteTextView.showDropDown();
                    return;
                }
                autoCompleteTextView.dismissDropDown();
                return;
            }
            this.f23742j = false;
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: c */
    public final void m19689c(@NonNull final AutoCompleteTextView autoCompleteTextView) {
        autoCompleteTextView.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(@NonNull View view, @NonNull MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1) {
                    if (DropdownMenuEndIconDelegate.this.m19680e()) {
                        DropdownMenuEndIconDelegate.this.f23742j = false;
                    }
                    DropdownMenuEndIconDelegate.this.m19684d(autoCompleteTextView);
                }
                return false;
            }
        });
        autoCompleteTextView.setOnFocusChangeListener(this.f23738f);
        if (f23736d) {
            autoCompleteTextView.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.8
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public void onDismiss() {
                    DropdownMenuEndIconDelegate.this.f23742j = true;
                    DropdownMenuEndIconDelegate.this.f23744l = System.currentTimeMillis();
                    DropdownMenuEndIconDelegate.this.m19691b(false);
                }
            });
        }
    }

    /* renamed from: b */
    public final void m19697b(@NonNull AutoCompleteTextView autoCompleteTextView) {
        if (f23736d) {
            int boxBackgroundMode = this.f23753a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                autoCompleteTextView.setDropDownBackgroundDrawable(this.f23746n);
            } else if (boxBackgroundMode == 1) {
                autoCompleteTextView.setDropDownBackgroundDrawable(this.f23745m);
            }
        }
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* renamed from: a */
    public void mo19626a() {
        float dimensionPixelOffset = this.f23754b.getResources().getDimensionPixelOffset(C3162R.dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = this.f23754b.getResources().getDimensionPixelOffset(C3162R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = this.f23754b.getResources().getDimensionPixelOffset(C3162R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        MaterialShapeDrawable a = m19706a(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        MaterialShapeDrawable a2 = m19706a(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f23746n = a;
        this.f23745m = new StateListDrawable();
        this.f23745m.addState(new int[]{16842922}, a);
        this.f23745m.addState(new int[0], a2);
        this.f23753a.setEndIconDrawable(AppCompatResources.m42475c(this.f23754b, f23736d ? C3162R.C3165drawable.mtrl_dropdown_arrow : C3162R.C3165drawable.mtrl_ic_arrow_drop_down));
        TextInputLayout textInputLayout = this.f23753a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C3162R.string.exposed_dropdown_menu_content_description));
        this.f23753a.setEndIconOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DropdownMenuEndIconDelegate.this.m19684d((AutoCompleteTextView) DropdownMenuEndIconDelegate.this.f23753a.getEditText());
            }
        });
        this.f23753a.m19580a(this.f23740h);
        this.f23753a.m19579a(this.f23741i);
        m19685d();
        this.f23747o = (AccessibilityManager) this.f23754b.getSystemService("accessibility");
    }

    @NonNull
    /* renamed from: c */
    public static AutoCompleteTextView m19688c(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* renamed from: b */
    public final void m19696b(@NonNull AutoCompleteTextView autoCompleteTextView, int i, int[][] iArr, @NonNull MaterialShapeDrawable materialShapeDrawable) {
        LayerDrawable layerDrawable;
        int a = MaterialColors.m21056a(autoCompleteTextView, C3162R.attr.colorSurface);
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(materialShapeDrawable.getShapeAppearanceModel());
        int a2 = MaterialColors.m21059a(i, a, 0.1f);
        materialShapeDrawable2.m20200a(new ColorStateList(iArr, new int[]{a2, 0}));
        if (f23736d) {
            materialShapeDrawable2.setTint(a);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{a2, a});
            MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(materialShapeDrawable.getShapeAppearanceModel());
            materialShapeDrawable3.setTint(-1);
            layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, materialShapeDrawable2, materialShapeDrawable3), materialShapeDrawable});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable});
        }
        ViewCompat.m39644a(autoCompleteTextView, layerDrawable);
    }

    /* renamed from: d */
    public static boolean m19683d(@NonNull EditText editText) {
        return editText.getKeyListener() != null;
    }

    /* renamed from: d */
    public final void m19685d() {
        this.f23749q = m19705a(67, 0.0f, 1.0f);
        this.f23748p = m19705a(50, 1.0f, 0.0f);
        this.f23748p.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.9
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate = DropdownMenuEndIconDelegate.this;
                dropdownMenuEndIconDelegate.f23755c.setChecked(dropdownMenuEndIconDelegate.f23743k);
                DropdownMenuEndIconDelegate.this.f23749q.start();
            }
        });
    }

    /* renamed from: b */
    public final void m19691b(boolean z) {
        if (this.f23743k != z) {
            this.f23743k = z;
            this.f23749q.cancel();
            this.f23748p.start();
        }
    }

    /* renamed from: a */
    public final void m19704a(@NonNull AutoCompleteTextView autoCompleteTextView) {
        if (!m19683d((EditText) autoCompleteTextView)) {
            int boxBackgroundMode = this.f23753a.getBoxBackgroundMode();
            MaterialShapeDrawable boxBackground = this.f23753a.getBoxBackground();
            int a = MaterialColors.m21056a(autoCompleteTextView, C3162R.attr.colorControlHighlight);
            int[][] iArr = {new int[]{16842919}, new int[0]};
            if (boxBackgroundMode == 2) {
                m19696b(autoCompleteTextView, a, iArr, boxBackground);
            } else if (boxBackgroundMode == 1) {
                m19703a(autoCompleteTextView, a, iArr, boxBackground);
            }
        }
    }

    /* renamed from: a */
    public final void m19703a(@NonNull AutoCompleteTextView autoCompleteTextView, int i, int[][] iArr, @NonNull MaterialShapeDrawable materialShapeDrawable) {
        int boxBackgroundColor = this.f23753a.getBoxBackgroundColor();
        int[] iArr2 = {MaterialColors.m21059a(i, boxBackgroundColor, 0.1f), boxBackgroundColor};
        if (f23736d) {
            ViewCompat.m39644a(autoCompleteTextView, new RippleDrawable(new ColorStateList(iArr, iArr2), materialShapeDrawable, materialShapeDrawable));
            return;
        }
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(materialShapeDrawable.getShapeAppearanceModel());
        materialShapeDrawable2.m20200a(new ColorStateList(iArr, iArr2));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{materialShapeDrawable, materialShapeDrawable2});
        int x = ViewCompat.m39585x(autoCompleteTextView);
        int paddingTop = autoCompleteTextView.getPaddingTop();
        int w = ViewCompat.m39586w(autoCompleteTextView);
        int paddingBottom = autoCompleteTextView.getPaddingBottom();
        ViewCompat.m39644a(autoCompleteTextView, layerDrawable);
        ViewCompat.m39623b(autoCompleteTextView, x, paddingTop, w, paddingBottom);
    }

    /* renamed from: a */
    public final MaterialShapeDrawable m19706a(float f, float f2, float f3, int i) {
        ShapeAppearanceModel a = ShapeAppearanceModel.m20136a().m20092d(f).m20087e(f).m20103b(f2).m20097c(f2).m20111a();
        MaterialShapeDrawable a2 = MaterialShapeDrawable.m20201a(this.f23754b, f3);
        a2.setShapeAppearanceModel(a);
        a2.m20203a(0, i, 0, i);
        return a2;
    }

    /* renamed from: a */
    public final ValueAnimator m19705a(int i, float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(AnimationUtils.f22132a);
        ofFloat.setDuration(i);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                DropdownMenuEndIconDelegate.this.f23755c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        return ofFloat;
    }
}
