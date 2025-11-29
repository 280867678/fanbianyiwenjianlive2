package tencent.p714w8;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.qq.ssw6.R;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p333k.AppCompatResources;
import tencent.p342k8.TextWatcherAdapter;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p559r8.AbsoluteCornerSize;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p682v7.AnimationUtils;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.w8.h */
/* loaded from: classes.dex */
public class DropdownMenuEndIconDelegate extends EndIconDelegate {

    /* renamed from: d */
    public final TextWatcher f23615d = new C6166a();

    /* renamed from: e */
    public final View.OnFocusChangeListener f23616e = new View$OnFocusChangeListenerC6168b();

    /* renamed from: f */
    public final TextInputLayout.C0439e f23617f = new C6169c(this.f23631a);

    /* renamed from: g */
    public final TextInputLayout.AbstractC0440f f23618g = new C6170d();
    @SuppressLint({"ClickableViewAccessibility"})

    /* renamed from: h */
    public final TextInputLayout.AbstractC0441g f23619h = new C6171e();

    /* renamed from: i */
    public boolean f23620i = false;

    /* renamed from: j */
    public boolean f23621j = false;

    /* renamed from: k */
    public long f23622k = RecyclerView.FOREVER_NS;

    /* renamed from: l */
    public StateListDrawable f23623l;

    /* renamed from: m */
    public MaterialShapeDrawable f23624m;

    /* renamed from: n */
    public AccessibilityManager f23625n;

    /* renamed from: o */
    public ValueAnimator f23626o;

    /* renamed from: p */
    public ValueAnimator f23627p;

    /* compiled from: DropdownMenuEndIconDelegate.java */
    /* renamed from: tencent.w8.h$a */
    /* loaded from: classes.dex */
    public class C6166a extends TextWatcherAdapter {

        /* compiled from: DropdownMenuEndIconDelegate.java */
        /* renamed from: tencent.w8.h$a$a */
        /* loaded from: classes.dex */
        public class RunnableC6167a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ AutoCompleteTextView f23628a;

            public RunnableC6167a(AutoCompleteTextView autoCompleteTextView) {
                this.f23628a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean isPopupShowing = this.f23628a.isPopupShowing();
                DropdownMenuEndIconDelegate.m1824g(DropdownMenuEndIconDelegate.this, isPopupShowing);
                DropdownMenuEndIconDelegate.this.f23620i = isPopupShowing;
            }
        }

        public C6166a() {
        }

        @Override // tencent.p342k8.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoCompleteTextView e = DropdownMenuEndIconDelegate.m1826e(DropdownMenuEndIconDelegate.this.f23631a.getEditText());
            if (DropdownMenuEndIconDelegate.this.f23625n.isTouchExplorationEnabled() && DropdownMenuEndIconDelegate.m1825f(e) && !DropdownMenuEndIconDelegate.this.f23633c.hasFocus()) {
                e.dismissDropDown();
            }
            e.post(new RunnableC6167a(e));
        }
    }

    /* compiled from: DropdownMenuEndIconDelegate.java */
    /* renamed from: tencent.w8.h$b */
    /* loaded from: classes.dex */
    public class View$OnFocusChangeListenerC6168b implements View.OnFocusChangeListener {
        public View$OnFocusChangeListenerC6168b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            DropdownMenuEndIconDelegate.this.f23631a.setEndIconActivated(z);
            if (!z) {
                DropdownMenuEndIconDelegate.m1824g(DropdownMenuEndIconDelegate.this, false);
                DropdownMenuEndIconDelegate.this.f23620i = false;
            }
        }
    }

    /* compiled from: DropdownMenuEndIconDelegate.java */
    /* renamed from: tencent.w8.h$c */
    /* loaded from: classes.dex */
    public class C6169c extends TextInputLayout.C0439e {
        public C6169c(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.C0439e, tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            super.mo557d(view, bVar);
            if (!DropdownMenuEndIconDelegate.m1825f(DropdownMenuEndIconDelegate.this.f23631a.getEditText())) {
                bVar.f16854a.setClassName(Spinner.class.getName());
            }
            if (bVar.f16854a.isShowingHintText()) {
                bVar.f16854a.setHintText(null);
            }
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: e */
        public void mo1820e(View view, AccessibilityEvent accessibilityEvent) {
            this.f15228a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            AutoCompleteTextView e = DropdownMenuEndIconDelegate.m1826e(DropdownMenuEndIconDelegate.this.f23631a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && DropdownMenuEndIconDelegate.this.f23625n.isTouchExplorationEnabled() && !DropdownMenuEndIconDelegate.m1825f(DropdownMenuEndIconDelegate.this.f23631a.getEditText())) {
                DropdownMenuEndIconDelegate.m1823h(DropdownMenuEndIconDelegate.this, e);
            }
        }
    }

    /* compiled from: DropdownMenuEndIconDelegate.java */
    /* renamed from: tencent.w8.h$d */
    /* loaded from: classes.dex */
    public class C6170d implements TextInputLayout.AbstractC0440f {
        public C6170d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC0440f
        /* renamed from: a */
        public void mo1802a(TextInputLayout textInputLayout) {
            AutoCompleteTextView e = DropdownMenuEndIconDelegate.m1826e(textInputLayout.getEditText());
            DropdownMenuEndIconDelegate hVar = DropdownMenuEndIconDelegate.this;
            int boxBackgroundMode = hVar.f23631a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                e.setDropDownBackgroundDrawable(hVar.f23624m);
            } else if (boxBackgroundMode == 1) {
                e.setDropDownBackgroundDrawable(hVar.f23623l);
            }
            DropdownMenuEndIconDelegate hVar2 = DropdownMenuEndIconDelegate.this;
            Objects.requireNonNull(hVar2);
            boolean z = false;
            if (!(e.getKeyListener() != null)) {
                int boxBackgroundMode2 = hVar2.f23631a.getBoxBackgroundMode();
                MaterialShapeDrawable boxBackground = hVar2.f23631a.getBoxBackground();
                int L = AnimatorSetCompat.m2369L(e, R.attr.colorControlHighlight);
                int[][] iArr = {new int[]{16842919}, new int[0]};
                if (boxBackgroundMode2 == 2) {
                    int L2 = AnimatorSetCompat.m2369L(e, R.attr.colorSurface);
                    MaterialShapeDrawable hVar3 = new MaterialShapeDrawable(boxBackground.f19615a.f19637a);
                    int f0 = AnimatorSetCompat.m2343f0(L, L2, 0.1f);
                    hVar3.m3862q(new ColorStateList(iArr, new int[]{f0, 0}));
                    hVar3.setTint(L2);
                    ColorStateList colorStateList = new ColorStateList(iArr, new int[]{f0, L2});
                    MaterialShapeDrawable hVar4 = new MaterialShapeDrawable(boxBackground.f19615a.f19637a);
                    hVar4.setTint(-1);
                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, hVar3, hVar4), boxBackground});
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    e.setBackground(layerDrawable);
                } else if (boxBackgroundMode2 == 1) {
                    int boxBackgroundColor = hVar2.f23631a.getBoxBackgroundColor();
                    RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{AnimatorSetCompat.m2343f0(L, boxBackgroundColor, 0.1f), boxBackgroundColor}), boxBackground, boxBackground);
                    AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                    e.setBackground(rippleDrawable);
                }
            }
            DropdownMenuEndIconDelegate hVar5 = DropdownMenuEndIconDelegate.this;
            Objects.requireNonNull(hVar5);
            e.setOnTouchListener(new View$OnTouchListenerC6175j(hVar5, e));
            e.setOnFocusChangeListener(hVar5.f23616e);
            e.setOnDismissListener(new C6176k(hVar5));
            e.setThreshold(0);
            e.removeTextChangedListener(DropdownMenuEndIconDelegate.this.f23615d);
            e.addTextChangedListener(DropdownMenuEndIconDelegate.this.f23615d);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (e.getKeyListener() != null) {
                z = true;
            }
            if (!z) {
                CheckableImageButton checkableImageButton = DropdownMenuEndIconDelegate.this.f23633c;
                AtomicInteger atomicInteger3 = ViewCompat.f15283a;
                checkableImageButton.setImportantForAccessibility(2);
            }
            textInputLayout.setTextInputAccessibilityDelegate(DropdownMenuEndIconDelegate.this.f23617f);
            textInputLayout.setEndIconVisible(true);
        }
    }

    /* compiled from: DropdownMenuEndIconDelegate.java */
    /* renamed from: tencent.w8.h$e */
    /* loaded from: classes.dex */
    public class C6171e implements TextInputLayout.AbstractC0441g {

        /* compiled from: DropdownMenuEndIconDelegate.java */
        /* renamed from: tencent.w8.h$e$a */
        /* loaded from: classes.dex */
        public class RunnableC6172a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ AutoCompleteTextView f23629a;

            public RunnableC6172a(AutoCompleteTextView autoCompleteTextView) {
                this.f23629a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f23629a.removeTextChangedListener(DropdownMenuEndIconDelegate.this.f23615d);
            }
        }

        public C6171e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC0441g
        /* renamed from: a */
        public void mo1801a(TextInputLayout textInputLayout, int i) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView != null && i == 3) {
                autoCompleteTextView.post(new RunnableC6172a(autoCompleteTextView));
                if (autoCompleteTextView.getOnFocusChangeListener() == DropdownMenuEndIconDelegate.this.f23616e) {
                    autoCompleteTextView.setOnFocusChangeListener(null);
                }
                autoCompleteTextView.setOnTouchListener(null);
                autoCompleteTextView.setOnDismissListener(null);
            }
        }
    }

    /* compiled from: DropdownMenuEndIconDelegate.java */
    /* renamed from: tencent.w8.h$f */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC6173f implements View.OnClickListener {
        public View$OnClickListenerC6173f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DropdownMenuEndIconDelegate.m1823h(DropdownMenuEndIconDelegate.this, (AutoCompleteTextView) DropdownMenuEndIconDelegate.this.f23631a.getEditText());
        }
    }

    public DropdownMenuEndIconDelegate(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    /* renamed from: e */
    public static AutoCompleteTextView m1826e(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* renamed from: f */
    public static boolean m1825f(EditText editText) {
        return editText.getKeyListener() != null;
    }

    /* renamed from: g */
    public static void m1824g(DropdownMenuEndIconDelegate hVar, boolean z) {
        if (hVar.f23621j != z) {
            hVar.f23621j = z;
            hVar.f23627p.cancel();
            hVar.f23626o.start();
        }
    }

    /* renamed from: h */
    public static void m1823h(DropdownMenuEndIconDelegate hVar, AutoCompleteTextView autoCompleteTextView) {
        Objects.requireNonNull(hVar);
        if (autoCompleteTextView != null) {
            if (hVar.m1821j()) {
                hVar.f23620i = false;
            }
            if (!hVar.f23620i) {
                boolean z = hVar.f23621j;
                boolean z2 = !z;
                if (z != z2) {
                    hVar.f23621j = z2;
                    hVar.f23627p.cancel();
                    hVar.f23626o.start();
                }
                if (hVar.f23621j) {
                    autoCompleteTextView.requestFocus();
                    autoCompleteTextView.showDropDown();
                    return;
                }
                autoCompleteTextView.dismissDropDown();
                return;
            }
            hVar.f23620i = false;
        }
    }

    @Override // tencent.p714w8.EndIconDelegate
    /* renamed from: a */
    public void mo1804a() {
        float dimensionPixelOffset = this.f23632b.getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = this.f23632b.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = this.f23632b.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        MaterialShapeDrawable i = m1822i(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        MaterialShapeDrawable i2 = m1822i(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f23624m = i;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f23623l = stateListDrawable;
        stateListDrawable.addState(new int[]{16842922}, i);
        this.f23623l.addState(new int[0], i2);
        this.f23631a.setEndIconDrawable(AppCompatResources.m7561a(this.f23632b, R.drawable.mtrl_dropdown_arrow));
        TextInputLayout textInputLayout = this.f23631a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.exposed_dropdown_menu_content_description));
        this.f23631a.setEndIconOnClickListener(new View$OnClickListenerC6173f());
        this.f23631a.m11688a(this.f23618g);
        this.f23631a.f2537s0.add(this.f23619h);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = AnimationUtils.f22475a;
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.setDuration(67);
        ofFloat.addUpdateListener(new C6174i(this));
        this.f23627p = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration(50);
        ofFloat2.addUpdateListener(new C6174i(this));
        this.f23626o = ofFloat2;
        ofFloat2.addListener(new C6177l(this));
        this.f23625n = (AccessibilityManager) this.f23632b.getSystemService("accessibility");
    }

    @Override // tencent.p714w8.EndIconDelegate
    /* renamed from: b */
    public boolean mo1819b(int i) {
        return i != 0;
    }

    @Override // tencent.p714w8.EndIconDelegate
    /* renamed from: d */
    public boolean mo1817d() {
        return true;
    }

    /* renamed from: i */
    public final MaterialShapeDrawable m1822i(float f, float f2, float f3, int i) {
        ShapeAppearanceModel.C5079b bVar = new ShapeAppearanceModel.C5079b();
        bVar.f19679e = new AbsoluteCornerSize(f);
        bVar.f19680f = new AbsoluteCornerSize(f);
        bVar.f19682h = new AbsoluteCornerSize(f2);
        bVar.f19681g = new AbsoluteCornerSize(f2);
        ShapeAppearanceModel a = bVar.m3844a();
        Context context = this.f23632b;
        String str = MaterialShapeDrawable.f19613w;
        int o0 = AnimatorSetCompat.m2325o0(context, R.attr.colorSurface, MaterialShapeDrawable.class.getSimpleName());
        MaterialShapeDrawable hVar = new MaterialShapeDrawable();
        hVar.f19615a.f19638b = new ElevationOverlayProvider(context);
        hVar.m3878B();
        hVar.m3862q(ColorStateList.valueOf(o0));
        MaterialShapeDrawable.C5077b bVar2 = hVar.f19615a;
        if (bVar2.f19651o != f3) {
            bVar2.f19651o = f3;
            hVar.m3878B();
        }
        hVar.f19615a.f19637a = a;
        hVar.invalidateSelf();
        MaterialShapeDrawable.C5077b bVar3 = hVar.f19615a;
        if (bVar3.f19645i == null) {
            bVar3.f19645i = new Rect();
        }
        hVar.f19615a.f19645i.set(0, i, 0, i);
        hVar.invalidateSelf();
        return hVar;
    }

    /* renamed from: j */
    public final boolean m1821j() {
        long currentTimeMillis = System.currentTimeMillis() - this.f23622k;
        return currentTimeMillis < 0 || currentTimeMillis > 300;
    }
}
