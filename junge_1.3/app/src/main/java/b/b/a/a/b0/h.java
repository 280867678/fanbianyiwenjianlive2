package b.b.a.a.b0;

import a.h.j.m;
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
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import b.b.a.a.x.g;
import b.b.a.a.x.j;
import com.google.android.material.textfield.TextInputLayout;
import com.junge.algorithmAide.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class h extends m {
    public static final boolean q;

    /* renamed from: d  reason: collision with root package name */
    public final TextWatcher f1986d = new a();

    /* renamed from: e  reason: collision with root package name */
    public final View.OnFocusChangeListener f1987e = new b();

    /* renamed from: f  reason: collision with root package name */
    public final TextInputLayout.e f1988f = new c(this.f2003a);

    /* renamed from: g  reason: collision with root package name */
    public final TextInputLayout.f f1989g = new d();
    @SuppressLint({"ClickableViewAccessibility"})
    public final TextInputLayout.g h = new e();
    public boolean i = false;
    public boolean j = false;
    public long k = Long.MAX_VALUE;
    public StateListDrawable l;
    public g m;
    public AccessibilityManager n;
    public ValueAnimator o;
    public ValueAnimator p;

    /* loaded from: classes.dex */
    public class a implements TextWatcher {

        /* renamed from: b.b.a.a.b0.h$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0037a implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ AutoCompleteTextView f1991b;

            public RunnableC0037a(AutoCompleteTextView autoCompleteTextView) {
                this.f1991b = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean isPopupShowing = this.f1991b.isPopupShowing();
                h.f(h.this, isPopupShowing);
                h.this.i = isPopupShowing;
            }
        }

        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            h hVar = h.this;
            AutoCompleteTextView e2 = h.e(hVar, hVar.f2003a.getEditText());
            e2.post(new RunnableC0037a(e2));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: classes.dex */
    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            h.this.f2003a.setEndIconActivated(z);
            if (!z) {
                h.f(h.this, false);
                h.this.i = false;
            }
        }
    }

    /* loaded from: classes.dex */
    public class c extends TextInputLayout.e {
        public c(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, a.h.j.a
        public void d(View view, a.h.j.w.b bVar) {
            boolean z;
            super.d(view, bVar);
            if (h.this.f2003a.getEditText().getKeyListener() == null) {
                bVar.f935a.setClassName(Spinner.class.getName());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                z = bVar.f935a.isShowingHintText();
            } else {
                Bundle h = bVar.h();
                z = h != null && (h.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 4) == 4;
            }
            if (z) {
                bVar.p(null);
            }
        }

        @Override // a.h.j.a
        public void e(View view, AccessibilityEvent accessibilityEvent) {
            this.f892a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            h hVar = h.this;
            AutoCompleteTextView e2 = h.e(hVar, hVar.f2003a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && h.this.n.isTouchExplorationEnabled()) {
                h.g(h.this, e2);
            }
        }
    }

    /* loaded from: classes.dex */
    public class d implements TextInputLayout.f {
        public d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            LayerDrawable layerDrawable;
            Drawable drawable;
            AutoCompleteTextView e2 = h.e(h.this, textInputLayout.getEditText());
            h hVar = h.this;
            hVar.getClass();
            boolean z = h.q;
            if (z) {
                int boxBackgroundMode = hVar.f2003a.getBoxBackgroundMode();
                if (boxBackgroundMode == 2) {
                    drawable = hVar.m;
                } else if (boxBackgroundMode == 1) {
                    drawable = hVar.l;
                }
                e2.setDropDownBackgroundDrawable(drawable);
            }
            h hVar2 = h.this;
            hVar2.getClass();
            if (e2.getKeyListener() == null) {
                int boxBackgroundMode2 = hVar2.f2003a.getBoxBackgroundMode();
                g boxBackground = hVar2.f2003a.getBoxBackground();
                int v = b.b.a.a.a.v(e2, R.attr.colorControlHighlight);
                int[][] iArr = {new int[]{16842919}, new int[0]};
                if (boxBackgroundMode2 == 2) {
                    int v2 = b.b.a.a.a.v(e2, R.attr.colorSurface);
                    g gVar = new g(boxBackground.f2342b.f2349a);
                    int E = b.b.a.a.a.E(v, v2, 0.1f);
                    gVar.p(new ColorStateList(iArr, new int[]{E, 0}));
                    if (z) {
                        gVar.setTint(v2);
                        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{E, v2});
                        g gVar2 = new g(boxBackground.f2342b.f2349a);
                        gVar2.setTint(-1);
                        layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar, gVar2), boxBackground});
                    } else {
                        layerDrawable = new LayerDrawable(new Drawable[]{gVar, boxBackground});
                    }
                    WeakHashMap<View, String> weakHashMap = m.f910a;
                    e2.setBackground(layerDrawable);
                } else if (boxBackgroundMode2 == 1) {
                    int boxBackgroundColor = hVar2.f2003a.getBoxBackgroundColor();
                    int[] iArr2 = {b.b.a.a.a.E(v, boxBackgroundColor, 0.1f), boxBackgroundColor};
                    if (z) {
                        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, iArr2), boxBackground, boxBackground);
                        WeakHashMap<View, String> weakHashMap2 = m.f910a;
                        e2.setBackground(rippleDrawable);
                    } else {
                        g gVar3 = new g(boxBackground.f2342b.f2349a);
                        gVar3.p(new ColorStateList(iArr, iArr2));
                        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{boxBackground, gVar3});
                        WeakHashMap<View, String> weakHashMap3 = m.f910a;
                        int paddingStart = e2.getPaddingStart();
                        int paddingTop = e2.getPaddingTop();
                        int paddingEnd = e2.getPaddingEnd();
                        int paddingBottom = e2.getPaddingBottom();
                        e2.setBackground(layerDrawable2);
                        e2.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
                    }
                }
            }
            h hVar3 = h.this;
            hVar3.getClass();
            e2.setOnTouchListener(new j(hVar3, e2));
            e2.setOnFocusChangeListener(hVar3.f1987e);
            if (z) {
                e2.setOnDismissListener(new k(hVar3));
            }
            e2.setThreshold(0);
            e2.removeTextChangedListener(h.this.f1986d);
            e2.addTextChangedListener(h.this.f1986d);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            textInputLayout.setTextInputAccessibilityDelegate(h.this.f1988f);
            textInputLayout.setEndIconVisible(true);
        }
    }

    /* loaded from: classes.dex */
    public class e implements TextInputLayout.g {
        public e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView != null && i == 3) {
                autoCompleteTextView.removeTextChangedListener(h.this.f1986d);
                if (autoCompleteTextView.getOnFocusChangeListener() == h.this.f1987e) {
                    autoCompleteTextView.setOnFocusChangeListener(null);
                }
                autoCompleteTextView.setOnTouchListener(null);
                if (h.q) {
                    autoCompleteTextView.setOnDismissListener(null);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.g(h.this, (AutoCompleteTextView) h.this.f2003a.getEditText());
        }
    }

    static {
        q = Build.VERSION.SDK_INT >= 21;
    }

    public h(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    public static AutoCompleteTextView e(h hVar, EditText editText) {
        hVar.getClass();
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    public static void f(h hVar, boolean z) {
        if (hVar.j != z) {
            hVar.j = z;
            hVar.p.cancel();
            hVar.o.start();
        }
    }

    public static void g(h hVar, AutoCompleteTextView autoCompleteTextView) {
        hVar.getClass();
        if (autoCompleteTextView != null) {
            if (hVar.i()) {
                hVar.i = false;
            }
            if (!hVar.i) {
                if (q) {
                    boolean z = hVar.j;
                    boolean z2 = !z;
                    if (z != z2) {
                        hVar.j = z2;
                        hVar.p.cancel();
                        hVar.o.start();
                    }
                } else {
                    hVar.j = !hVar.j;
                    hVar.f2005c.toggle();
                }
                if (hVar.j) {
                    autoCompleteTextView.requestFocus();
                    autoCompleteTextView.showDropDown();
                    return;
                }
                autoCompleteTextView.dismissDropDown();
                return;
            }
            hVar.i = false;
        }
    }

    @Override // b.b.a.a.b0.m
    public void a() {
        float dimensionPixelOffset = this.f2004b.getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = this.f2004b.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = this.f2004b.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        g h = h(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        g h2 = h(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.m = h;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.l = stateListDrawable;
        stateListDrawable.addState(new int[]{16842922}, h);
        this.l.addState(new int[0], h2);
        this.f2003a.setEndIconDrawable(a.b.d.a.a.b(this.f2004b, q ? R.drawable.mtrl_dropdown_arrow : R.drawable.mtrl_ic_arrow_drop_down));
        TextInputLayout textInputLayout = this.f2003a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.exposed_dropdown_menu_content_description));
        this.f2003a.setEndIconOnClickListener(new f());
        this.f2003a.a(this.f1989g);
        this.f2003a.g0.add(this.h);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = b.b.a.a.c.a.f2029a;
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.setDuration(67);
        ofFloat.addUpdateListener(new i(this));
        this.p = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration(50);
        ofFloat2.addUpdateListener(new i(this));
        this.o = ofFloat2;
        ofFloat2.addListener(new l(this));
        m.z(this.f2005c, 2);
        this.n = (AccessibilityManager) this.f2004b.getSystemService("accessibility");
    }

    @Override // b.b.a.a.b0.m
    public boolean b(int i) {
        return i != 0;
    }

    @Override // b.b.a.a.b0.m
    public boolean d() {
        return true;
    }

    public final g h(float f2, float f3, float f4, int i) {
        j.b bVar = new j.b();
        bVar.f2368e = new b.b.a.a.x.a(f2);
        bVar.f2369f = new b.b.a.a.x.a(f2);
        bVar.h = new b.b.a.a.x.a(f3);
        bVar.f2370g = new b.b.a.a.x.a(f3);
        j a2 = bVar.a();
        Context context = this.f2004b;
        String str = g.x;
        int M = b.b.a.a.a.M(context, R.attr.colorSurface, g.class.getSimpleName());
        g gVar = new g();
        gVar.f2342b.f2350b = new b.b.a.a.o.a(context);
        gVar.w();
        gVar.p(ColorStateList.valueOf(M));
        g.b bVar2 = gVar.f2342b;
        if (bVar2.o != f4) {
            bVar2.o = f4;
            gVar.w();
        }
        gVar.f2342b.f2349a = a2;
        gVar.invalidateSelf();
        g.b bVar3 = gVar.f2342b;
        if (bVar3.i == null) {
            bVar3.i = new Rect();
        }
        gVar.f2342b.i.set(0, i, 0, i);
        gVar.invalidateSelf();
        return gVar;
    }

    public final boolean i() {
        long currentTimeMillis = System.currentTimeMillis() - this.k;
        return currentTimeMillis < 0 || currentTimeMillis > 300;
    }
}
