package com.google.android.material.textfield;

import a.b.i.e0;
import a.b.i.z;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import b.b.a.a.b0.m;
import b.b.a.a.b0.n;
import b.b.a.a.x.j;
import com.google.android.material.internal.CheckableImageButton;
import com.junge.algorithmAide.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    public CharSequence A;
    public int A0;
    public boolean B;
    public int B0;
    public b.b.a.a.x.g C;
    public int C0;
    public b.b.a.a.x.g D;
    public boolean D0;
    public j E;
    public final b.b.a.a.r.c E0;
    public final int F;
    public boolean F0;
    public int G;
    public ValueAnimator G0;
    public final int H;
    public boolean H0;
    public int I;
    public boolean I0;
    public int J;
    public int K;
    public int L;
    public int M;
    public Typeface Q;
    public final CheckableImageButton R;
    public ColorStateList S;
    public boolean T;
    public PorterDuff.Mode U;
    public boolean V;
    public Drawable W;
    public int a0;

    /* renamed from: b  reason: collision with root package name */
    public final FrameLayout f2829b;
    public View.OnLongClickListener b0;

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f2830c;

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f2831d;

    /* renamed from: e  reason: collision with root package name */
    public final FrameLayout f2832e;
    public final SparseArray<m> e0;

    /* renamed from: f  reason: collision with root package name */
    public EditText f2833f;
    public final CheckableImageButton f0;

    /* renamed from: g  reason: collision with root package name */
    public CharSequence f2834g;
    public ColorStateList h0;
    public boolean i;
    public boolean i0;
    public int j;
    public PorterDuff.Mode j0;
    public boolean k;
    public boolean k0;
    public TextView l;
    public Drawable l0;
    public int m;
    public int m0;
    public int n;
    public Drawable n0;
    public CharSequence o;
    public View.OnLongClickListener o0;
    public boolean p;
    public View.OnLongClickListener p0;
    public TextView q;
    public final CheckableImageButton q0;
    public ColorStateList r;
    public ColorStateList r0;
    public int s;
    public ColorStateList s0;
    public ColorStateList t;
    public ColorStateList t0;
    public ColorStateList u;
    public int u0;
    public CharSequence v;
    public int v0;
    public final TextView w;
    public int w0;
    public CharSequence x;
    public ColorStateList x0;
    public final TextView y;
    public int y0;
    public boolean z;
    public int z0;
    public final n h = new n(this);
    public final Rect N = new Rect();
    public final Rect O = new Rect();
    public final RectF P = new RectF();
    public final LinkedHashSet<f> c0 = new LinkedHashSet<>();
    public int d0 = 0;
    public final LinkedHashSet<g> g0 = new LinkedHashSet<>();

    /* loaded from: classes.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.y(!textInputLayout.I0, false);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.i) {
                textInputLayout2.s(editable.length());
            }
            TextInputLayout textInputLayout3 = TextInputLayout.this;
            if (textInputLayout3.p) {
                textInputLayout3.z(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f0.performClick();
            TextInputLayout.this.f0.jumpDrawablesToCurrentState();
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f2833f.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.E0.o(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* loaded from: classes.dex */
    public static class e extends a.h.j.a {

        /* renamed from: d  reason: collision with root package name */
        public final TextInputLayout f2839d;

        public e(TextInputLayout textInputLayout) {
            this.f2839d = textInputLayout;
        }

        @Override // a.h.j.a
        public void d(View view, a.h.j.w.b bVar) {
            int i = Build.VERSION.SDK_INT;
            this.f892a.onInitializeAccessibilityNodeInfo(view, bVar.f935a);
            EditText editText = this.f2839d.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f2839d.getHint();
            CharSequence helperText = this.f2839d.getHelperText();
            CharSequence error = this.f2839d.getError();
            int counterMaxLength = this.f2839d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f2839d.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !TextUtils.isEmpty(helperText);
            boolean z4 = !TextUtils.isEmpty(error);
            boolean z5 = z4 || !TextUtils.isEmpty(counterOverflowDescription);
            String charSequence = z2 ? hint.toString() : "";
            StringBuilder i2 = b.a.a.a.a.i(charSequence);
            i2.append(((z4 || z3) && !TextUtils.isEmpty(charSequence)) ? ", " : "");
            StringBuilder i3 = b.a.a.a.a.i(i2.toString());
            if (z4) {
                helperText = error;
            } else if (!z3) {
                helperText = "";
            }
            i3.append((Object) helperText);
            String sb = i3.toString();
            if (z) {
                bVar.f935a.setText(text);
            } else if (!TextUtils.isEmpty(sb)) {
                bVar.f935a.setText(sb);
            }
            if (!TextUtils.isEmpty(sb)) {
                if (i >= 26) {
                    bVar.p(sb);
                } else {
                    if (z) {
                        sb = ((Object) text) + ", " + sb;
                    }
                    bVar.f935a.setText(sb);
                }
                boolean z6 = !z;
                if (i >= 26) {
                    bVar.f935a.setShowingHintText(z6);
                } else {
                    bVar.m(4, z6);
                }
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            if (i >= 21) {
                bVar.f935a.setMaxTextLength(counterMaxLength);
            }
            if (z5) {
                if (!z4) {
                    error = counterOverflowDescription;
                }
                if (i >= 21) {
                    bVar.f935a.setError(error);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(TextInputLayout textInputLayout, int i);
    }

    /* loaded from: classes.dex */
    public static class h extends a.j.a.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        public CharSequence f2840d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f2841e;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new h[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2840d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2841e = parcel.readInt() != 1 ? false : true;
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder i = b.a.a.a.a.i("TextInputLayout.SavedState{");
            i.append(Integer.toHexString(System.identityHashCode(this)));
            i.append(" error=");
            i.append((Object) this.f2840d);
            i.append("}");
            return i.toString();
        }

        @Override // a.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f980b, i);
            TextUtils.writeToParcel(this.f2840d, parcel, i);
            parcel.writeInt(this.f2841e ? 1 : 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0575  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TextInputLayout(android.content.Context r31, android.util.AttributeSet r32) {
        /*
            Method dump skipped, instructions count: 1494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private m getEndIconDelegate() {
        m mVar = this.e0.get(this.d0);
        return mVar != null ? mVar : this.e0.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.q0.getVisibility() == 0) {
            return this.q0;
        }
        if (!k() || !l()) {
            return null;
        }
        return this.f0;
    }

    public static void o(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                o((ViewGroup) childAt, z);
            }
        }
    }

    public static void p(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = false;
        int i = 1;
        boolean z2 = onLongClickListener != null;
        if (hasOnClickListeners || z2) {
            z = true;
        }
        checkableImageButton.setFocusable(z);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z2);
        if (!z) {
            i = 2;
        }
        a.h.j.m.z(checkableImageButton, i);
    }

    private void setEditText(EditText editText) {
        if (this.f2833f == null) {
            if (this.d0 != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f2833f = editText;
            m();
            setTextInputAccessibilityDelegate(new e(this));
            this.E0.q(this.f2833f.getTypeface());
            b.b.a.a.r.c cVar = this.E0;
            float textSize = this.f2833f.getTextSize();
            if (cVar.i != textSize) {
                cVar.i = textSize;
                cVar.k();
            }
            int gravity = this.f2833f.getGravity();
            this.E0.n((gravity & (-113)) | 48);
            b.b.a.a.r.c cVar2 = this.E0;
            if (cVar2.f2243g != gravity) {
                cVar2.f2243g = gravity;
                cVar2.k();
            }
            this.f2833f.addTextChangedListener(new a());
            if (this.s0 == null) {
                this.s0 = this.f2833f.getHintTextColors();
            }
            if (this.z) {
                if (TextUtils.isEmpty(this.A)) {
                    CharSequence hint = this.f2833f.getHint();
                    this.f2834g = hint;
                    setHint(hint);
                    this.f2833f.setHint((CharSequence) null);
                }
                this.B = true;
            }
            if (this.l != null) {
                s(this.f2833f.getText().length());
            }
            v();
            this.h.b();
            this.f2830c.bringToFront();
            this.f2831d.bringToFront();
            this.f2832e.bringToFront();
            this.q0.bringToFront();
            Iterator<f> it = this.c0.iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            A();
            D();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            y(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setErrorIconVisible(boolean z) {
        int i = 0;
        this.q0.setVisibility(z ? 0 : 8);
        FrameLayout frameLayout = this.f2832e;
        if (z) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        D();
        if (!k()) {
            u();
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.A)) {
            this.A = charSequence;
            b.b.a.a.r.c cVar = this.E0;
            if (charSequence == null || !TextUtils.equals(cVar.w, charSequence)) {
                cVar.w = charSequence;
                cVar.x = null;
                Bitmap bitmap = cVar.A;
                if (bitmap != null) {
                    bitmap.recycle();
                    cVar.A = null;
                }
                cVar.k();
            }
            if (!this.D0) {
                n();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.p != z) {
            if (z) {
                z zVar = new z(getContext(), null);
                this.q = zVar;
                zVar.setId(R.id.textinput_placeholder);
                a.h.j.m.w(this.q, 1);
                setPlaceholderTextAppearance(this.s);
                setPlaceholderTextColor(this.r);
                TextView textView = this.q;
                if (textView != null) {
                    this.f2829b.addView(textView);
                    this.q.setVisibility(0);
                }
            } else {
                TextView textView2 = this.q;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                this.q = null;
            }
            this.p = z;
        }
    }

    public final void A() {
        int i;
        if (this.f2833f != null) {
            if (this.R.getVisibility() == 0) {
                i = 0;
            } else {
                EditText editText = this.f2833f;
                WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
                i = editText.getPaddingStart();
            }
            TextView textView = this.w;
            int compoundPaddingTop = this.f2833f.getCompoundPaddingTop();
            int compoundPaddingBottom = this.f2833f.getCompoundPaddingBottom();
            WeakHashMap<View, String> weakHashMap2 = a.h.j.m.f910a;
            textView.setPaddingRelative(i, compoundPaddingTop, 0, compoundPaddingBottom);
        }
    }

    public final void B() {
        this.w.setVisibility((this.v == null || this.D0) ? 8 : 0);
        u();
    }

    public final void C(boolean z, boolean z2) {
        int defaultColor = this.x0.getDefaultColor();
        int colorForState = this.x0.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.x0.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z) {
            this.L = colorForState2;
        } else if (z2) {
            this.L = colorForState;
        } else {
            this.L = defaultColor;
        }
    }

    public final void D() {
        int i;
        if (this.f2833f != null) {
            if (!l()) {
                if (!(this.q0.getVisibility() == 0)) {
                    EditText editText = this.f2833f;
                    WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
                    i = editText.getPaddingEnd();
                    TextView textView = this.y;
                    int paddingTop = this.f2833f.getPaddingTop();
                    int paddingBottom = this.f2833f.getPaddingBottom();
                    WeakHashMap<View, String> weakHashMap2 = a.h.j.m.f910a;
                    textView.setPaddingRelative(0, paddingTop, i, paddingBottom);
                }
            }
            i = 0;
            TextView textView2 = this.y;
            int paddingTop2 = this.f2833f.getPaddingTop();
            int paddingBottom2 = this.f2833f.getPaddingBottom();
            WeakHashMap<View, String> weakHashMap22 = a.h.j.m.f910a;
            textView2.setPaddingRelative(0, paddingTop2, i, paddingBottom2);
        }
    }

    public final void E() {
        int visibility = this.y.getVisibility();
        int i = 0;
        boolean z = this.x != null && !this.D0;
        TextView textView = this.y;
        if (!z) {
            i = 8;
        }
        textView.setVisibility(i);
        if (visibility != this.y.getVisibility()) {
            getEndIconDelegate().c(z);
        }
        u();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F() {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.F():void");
    }

    public void a(f fVar) {
        this.c0.add(fVar);
        if (this.f2833f != null) {
            fVar.a(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            this.f2829b.addView(view, layoutParams2);
            this.f2829b.setLayoutParams(layoutParams);
            x();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    public void b(float f2) {
        if (this.E0.f2239c != f2) {
            if (this.G0 == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.G0 = valueAnimator;
                valueAnimator.setInterpolator(b.b.a.a.c.a.f2030b);
                this.G0.setDuration(167L);
                this.G0.addUpdateListener(new d());
            }
            this.G0.setFloatValues(this.E0.f2239c, f2);
            this.G0.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r6 = this;
            b.b.a.a.x.g r0 = r6.C
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            b.b.a.a.x.j r1 = r6.E
            r0.setShapeAppearanceModel(r1)
            int r0 = r6.G
            r1 = 2
            r2 = -1
            r3 = 0
            r4 = 1
            if (r0 != r1) goto L_0x0021
            int r0 = r6.I
            if (r0 <= r2) goto L_0x001c
            int r0 = r6.L
            if (r0 == 0) goto L_0x001c
            r0 = 1
            goto L_0x001d
        L_0x001c:
            r0 = 0
        L_0x001d:
            if (r0 == 0) goto L_0x0021
            r0 = 1
            goto L_0x0022
        L_0x0021:
            r0 = 0
        L_0x0022:
            if (r0 == 0) goto L_0x002e
            b.b.a.a.x.g r0 = r6.C
            int r1 = r6.I
            float r1 = (float) r1
            int r5 = r6.L
            r0.r(r1, r5)
        L_0x002e:
            int r0 = r6.M
            int r1 = r6.G
            if (r1 != r4) goto L_0x0045
            r0 = 2130968762(0x7f0400ba, float:1.7546187E38)
            android.content.Context r1 = r6.getContext()
            int r0 = b.b.a.a.a.u(r1, r0, r3)
            int r1 = r6.M
            int r0 = a.h.d.a.a(r1, r0)
        L_0x0045:
            r6.M = r0
            b.b.a.a.x.g r1 = r6.C
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r1.p(r0)
            int r0 = r6.d0
            r1 = 3
            if (r0 != r1) goto L_0x005e
            android.widget.EditText r0 = r6.f2833f
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            r0.invalidateSelf()
        L_0x005e:
            b.b.a.a.x.g r0 = r6.D
            if (r0 != 0) goto L_0x0063
            goto L_0x007a
        L_0x0063:
            int r1 = r6.I
            if (r1 <= r2) goto L_0x006c
            int r1 = r6.L
            if (r1 == 0) goto L_0x006c
            r3 = 1
        L_0x006c:
            if (r3 == 0) goto L_0x0077
            int r1 = r6.L
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r0.p(r1)
        L_0x0077:
            r6.invalidate()
        L_0x007a:
            r6.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.c():void");
    }

    public final void d() {
        e(this.f0, this.i0, this.h0, this.k0, this.j0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText;
        if (this.f2834g == null || (editText = this.f2833f) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        boolean z = this.B;
        this.B = false;
        CharSequence hint = editText.getHint();
        this.f2833f.setHint(this.f2834g);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
        } finally {
            this.f2833f.setHint(hint);
            this.B = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.I0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.I0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.z) {
            b.b.a.a.r.c cVar = this.E0;
            cVar.getClass();
            int save = canvas.save();
            if (cVar.x != null && cVar.f2238b) {
                boolean z = false;
                cVar.O.getLineLeft(0);
                cVar.G.setTextSize(cVar.D);
                float f2 = cVar.q;
                float f3 = cVar.r;
                if (cVar.z && cVar.A != null) {
                    z = true;
                }
                float f4 = cVar.C;
                if (f4 != 1.0f) {
                    canvas.scale(f4, f4, f2, f3);
                }
                if (z) {
                    canvas.drawBitmap(cVar.A, f2, f3, cVar.B);
                } else {
                    canvas.translate(f2, f3);
                    cVar.O.draw(canvas);
                }
                canvas.restoreToCount(save);
            }
        }
        b.b.a.a.x.g gVar = this.D;
        if (gVar != null) {
            Rect bounds = gVar.getBounds();
            bounds.top = bounds.bottom - this.I;
            this.D.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        if (!this.H0) {
            boolean z3 = true;
            this.H0 = true;
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            b.b.a.a.r.c cVar = this.E0;
            if (cVar != null) {
                cVar.E = drawableState;
                ColorStateList colorStateList2 = cVar.l;
                if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = cVar.k) != null && colorStateList.isStateful())) {
                    cVar.k();
                    z2 = true;
                } else {
                    z2 = false;
                }
                z = z2 | false;
            } else {
                z = false;
            }
            if (this.f2833f != null) {
                if (!a.h.j.m.m(this) || !isEnabled()) {
                    z3 = false;
                }
                y(z3, false);
            }
            v();
            F();
            if (z) {
                invalidate();
            }
            this.H0 = false;
        }
    }

    public final void e(CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = a.h.b.g.f0(drawable).mutate();
            if (z) {
                a.h.b.g.Z(drawable, colorStateList);
            }
            if (z2) {
                a.h.b.g.a0(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public final void f() {
        e(this.R, this.T, this.S, this.V, this.U);
    }

    public final int g() {
        float f2;
        if (!this.z) {
            return 0;
        }
        int i = this.G;
        if (i == 0 || i == 1) {
            f2 = this.E0.f();
        } else if (i != 2) {
            return 0;
        } else {
            f2 = this.E0.f() / 2.0f;
        }
        return (int) f2;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f2833f;
        if (editText == null) {
            return super.getBaseline();
        }
        return g() + getPaddingTop() + editText.getBaseline();
    }

    public b.b.a.a.x.g getBoxBackground() {
        int i = this.G;
        if (i == 1 || i == 2) {
            return this.C;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.M;
    }

    public int getBoxBackgroundMode() {
        return this.G;
    }

    public float getBoxCornerRadiusBottomEnd() {
        b.b.a.a.x.g gVar = this.C;
        return gVar.f2342b.f2349a.h.a(gVar.h());
    }

    public float getBoxCornerRadiusBottomStart() {
        b.b.a.a.x.g gVar = this.C;
        return gVar.f2342b.f2349a.f2363g.a(gVar.h());
    }

    public float getBoxCornerRadiusTopEnd() {
        b.b.a.a.x.g gVar = this.C;
        return gVar.f2342b.f2349a.f2362f.a(gVar.h());
    }

    public float getBoxCornerRadiusTopStart() {
        return this.C.l();
    }

    public int getBoxStrokeColor() {
        return this.w0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.x0;
    }

    public int getBoxStrokeWidth() {
        return this.J;
    }

    public int getBoxStrokeWidthFocused() {
        return this.K;
    }

    public int getCounterMaxLength() {
        return this.j;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.i || !this.k || (textView = this.l) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.t;
    }

    public ColorStateList getCounterTextColor() {
        return this.t;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.s0;
    }

    public EditText getEditText() {
        return this.f2833f;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f0.getDrawable();
    }

    public int getEndIconMode() {
        return this.d0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f0;
    }

    public CharSequence getError() {
        n nVar = this.h;
        if (nVar.l) {
            return nVar.k;
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.h.n;
    }

    public int getErrorCurrentTextColors() {
        return this.h.g();
    }

    public Drawable getErrorIconDrawable() {
        return this.q0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        return this.h.g();
    }

    public CharSequence getHelperText() {
        n nVar = this.h;
        if (nVar.r) {
            return nVar.q;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        TextView textView = this.h.s;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.z) {
            return this.A;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.E0.f();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.E0.g();
    }

    public ColorStateList getHintTextColor() {
        return this.t0;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.p) {
            return this.o;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.s;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.r;
    }

    public CharSequence getPrefixText() {
        return this.v;
    }

    public ColorStateList getPrefixTextColor() {
        return this.w.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.w;
    }

    public CharSequence getStartIconContentDescription() {
        return this.R.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.R.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.x;
    }

    public ColorStateList getSuffixTextColor() {
        return this.y.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.y;
    }

    public Typeface getTypeface() {
        return this.Q;
    }

    public final boolean h() {
        return this.z && !TextUtils.isEmpty(this.A) && (this.C instanceof b.b.a.a.b0.g);
    }

    public final int i(int i, boolean z) {
        int compoundPaddingLeft = this.f2833f.getCompoundPaddingLeft() + i;
        return (this.v == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - this.w.getMeasuredWidth()) + this.w.getPaddingLeft();
    }

    public final int j(int i, boolean z) {
        int compoundPaddingRight = i - this.f2833f.getCompoundPaddingRight();
        return (this.v == null || !z) ? compoundPaddingRight : compoundPaddingRight + (this.w.getMeasuredWidth() - this.w.getPaddingRight());
    }

    public final boolean k() {
        return this.d0 != 0;
    }

    public boolean l() {
        return this.f2832e.getVisibility() == 0 && this.f0.getVisibility() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m() {
        /*
            r4 = this;
            int r0 = r4.G
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0051
            if (r0 == r2) goto L_0x0040
            r3 = 2
            if (r0 != r3) goto L_0x0027
            boolean r0 = r4.z
            if (r0 == 0) goto L_0x001d
            b.b.a.a.x.g r0 = r4.C
            boolean r0 = r0 instanceof b.b.a.a.b0.g
            if (r0 != 0) goto L_0x001d
            b.b.a.a.b0.g r0 = new b.b.a.a.b0.g
            b.b.a.a.x.j r3 = r4.E
            r0.<init>(r3)
            goto L_0x0024
        L_0x001d:
            b.b.a.a.x.g r0 = new b.b.a.a.x.g
            b.b.a.a.x.j r3 = r4.E
            r0.<init>(r3)
        L_0x0024:
            r4.C = r0
            goto L_0x0053
        L_0x0027:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = r4.G
            r1.append(r2)
            java.lang.String r2 = " is illegal; only @BoxBackgroundMode constants are supported."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0040:
            b.b.a.a.x.g r0 = new b.b.a.a.x.g
            b.b.a.a.x.j r1 = r4.E
            r0.<init>(r1)
            r4.C = r0
            b.b.a.a.x.g r0 = new b.b.a.a.x.g
            r0.<init>()
            r4.D = r0
            goto L_0x0055
        L_0x0051:
            r4.C = r1
        L_0x0053:
            r4.D = r1
        L_0x0055:
            android.widget.EditText r0 = r4.f2833f
            if (r0 == 0) goto L_0x0068
            b.b.a.a.x.g r1 = r4.C
            if (r1 == 0) goto L_0x0068
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            if (r0 != 0) goto L_0x0068
            int r0 = r4.G
            if (r0 == 0) goto L_0x0068
            goto L_0x0069
        L_0x0068:
            r2 = 0
        L_0x0069:
            if (r2 == 0) goto L_0x0074
            android.widget.EditText r0 = r4.f2833f
            b.b.a.a.x.g r1 = r4.C
            java.util.WeakHashMap<android.view.View, java.lang.String> r2 = a.h.j.m.f910a
            r0.setBackground(r1)
        L_0x0074:
            r4.F()
            int r0 = r4.G
            if (r0 == 0) goto L_0x007e
            r4.x()
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m():void");
    }

    public final void n() {
        float f2;
        float f3;
        float f4;
        if (h()) {
            RectF rectF = this.P;
            b.b.a.a.r.c cVar = this.E0;
            int width = this.f2833f.getWidth();
            int gravity = this.f2833f.getGravity();
            boolean c2 = cVar.c(cVar.w);
            cVar.y = c2;
            if (gravity == 17 || (gravity & 7) == 1) {
                f4 = width / 2.0f;
                f3 = cVar.b() / 2.0f;
            } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !c2 : c2) {
                f4 = cVar.f2241e.right;
                f3 = cVar.b();
            } else {
                f2 = cVar.f2241e.left;
                rectF.left = f2;
                Rect rect = cVar.f2241e;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    float f5 = (width / 2.0f) + (cVar.b() / 2.0f);
                } else {
                    f5 = ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !cVar.y : cVar.y) ? rect.right : cVar.b() + f2;
                }
                rectF.right = f5;
                float f6 = cVar.f() + cVar.f2241e.top;
                rectF.bottom = f6;
                float f7 = rectF.left;
                float f8 = this.F;
                rectF.left = f7 - f8;
                rectF.top -= f8;
                rectF.right += f8;
                rectF.bottom = f6 + f8;
                rectF.offset(-getPaddingLeft(), -getPaddingTop());
                b.b.a.a.b0.g gVar = (b.b.a.a.b0.g) this.C;
                gVar.getClass();
                gVar.x(rectF.left, rectF.top, rectF.right, rectF.bottom);
            }
            f2 = f4 - f3;
            rectF.left = f2;
            Rect rect2 = cVar.f2241e;
            rectF.top = rect2.top;
            if (gravity != 17) {
            }
            float f52 = (width / 2.0f) + (cVar.b() / 2.0f);
            rectF.right = f52;
            float f62 = cVar.f() + cVar.f2241e.top;
            rectF.bottom = f62;
            float f72 = rectF.left;
            float f82 = this.F;
            rectF.left = f72 - f82;
            rectF.top -= f82;
            rectF.right += f82;
            rectF.bottom = f62 + f82;
            rectF.offset(-getPaddingLeft(), -getPaddingTop());
            b.b.a.a.b0.g gVar2 = (b.b.a.a.b0.g) this.C;
            gVar2.getClass();
            gVar2.x(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0171  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        EditText editText;
        int max;
        super.onMeasure(i, i2);
        boolean z = false;
        if (this.f2833f != null && this.f2833f.getMeasuredHeight() < (max = Math.max(this.f2831d.getMeasuredHeight(), this.f2830c.getMeasuredHeight()))) {
            this.f2833f.setMinimumHeight(max);
            z = true;
        }
        boolean u = u();
        if (z || u) {
            this.f2833f.post(new c());
        }
        if (!(this.q == null || (editText = this.f2833f) == null)) {
            this.q.setGravity(editText.getGravity());
            this.q.setPadding(this.f2833f.getCompoundPaddingLeft(), this.f2833f.getCompoundPaddingTop(), this.f2833f.getCompoundPaddingRight(), this.f2833f.getCompoundPaddingBottom());
        }
        A();
        D();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f980b);
        setError(hVar.f2840d);
        if (hVar.f2841e) {
            this.f0.post(new b());
        }
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.h.e()) {
            hVar.f2840d = getError();
        }
        hVar.f2841e = k() && this.f0.isChecked();
        return hVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r3.getTextColors().getDefaultColor() == (-65281)) goto L_0x001c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(android.widget.TextView r3, int r4) {
        /*
            r2 = this;
            r0 = 1
            a.h.b.g.X(r3, r4)     // Catch: Exception -> 0x001b
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: Exception -> 0x001b
            r1 = 23
            if (r4 < r1) goto L_0x0018
            android.content.res.ColorStateList r4 = r3.getTextColors()     // Catch: Exception -> 0x001b
            int r4 = r4.getDefaultColor()     // Catch: Exception -> 0x001b
            r1 = -65281(0xffffffffffff00ff, float:NaN)
            if (r4 != r1) goto L_0x0018
            goto L_0x001c
        L_0x0018:
            r4 = 0
            r0 = 0
            goto L_0x001c
        L_0x001b:
        L_0x001c:
            if (r0 == 0) goto L_0x0032
            r4 = 2131820887(0x7f110157, float:1.9274502E38)
            a.h.b.g.X(r3, r4)
            android.content.Context r4 = r2.getContext()
            r0 = 2131099764(0x7f060074, float:1.781189E38)
            int r4 = a.h.c.a.a(r4, r0)
            r3.setTextColor(r4)
        L_0x0032:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.q(android.widget.TextView, int):void");
    }

    public final void r() {
        if (this.l != null) {
            EditText editText = this.f2833f;
            s(editText == null ? 0 : editText.getText().length());
        }
    }

    public void s(int i) {
        boolean z = this.k;
        int i2 = this.j;
        String str = null;
        if (i2 == -1) {
            this.l.setText(String.valueOf(i));
            this.l.setContentDescription(null);
            this.k = false;
        } else {
            this.k = i > i2;
            Context context = getContext();
            this.l.setContentDescription(context.getString(this.k ? R.string.character_counter_overflowed_content_description : R.string.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(this.j)));
            if (z != this.k) {
                t();
            }
            a.h.h.a c2 = a.h.h.a.c();
            TextView textView = this.l;
            String string = getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.j));
            a.h.h.c cVar = c2.f868c;
            if (string != null) {
                str = c2.d(string, cVar, true).toString();
            }
            textView.setText(str);
        }
        if (this.f2833f != null && z != this.k) {
            y(false, false);
            F();
            v();
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.M != i) {
            this.M = i;
            this.y0 = i;
            this.A0 = i;
            this.B0 = i;
            c();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(a.h.c.a.a(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.y0 = defaultColor;
        this.M = defaultColor;
        this.z0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.A0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.B0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        c();
    }

    public void setBoxBackgroundMode(int i) {
        if (i != this.G) {
            this.G = i;
            if (this.f2833f != null) {
                m();
            }
        }
    }

    public void setBoxStrokeColor(int i) {
        if (this.w0 != i) {
            this.w0 = i;
            F();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (colorStateList.isStateful()) {
            this.u0 = colorStateList.getDefaultColor();
            this.C0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.v0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        } else {
            if (this.w0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            F();
        }
        this.w0 = defaultColor;
        F();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.x0 != colorStateList) {
            this.x0 = colorStateList;
            F();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.J = i;
        F();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.K = i;
        F();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.i != z) {
            if (z) {
                z zVar = new z(getContext(), null);
                this.l = zVar;
                zVar.setId(R.id.textinput_counter);
                Typeface typeface = this.Q;
                if (typeface != null) {
                    this.l.setTypeface(typeface);
                }
                this.l.setMaxLines(1);
                this.h.a(this.l, 2);
                ((ViewGroup.MarginLayoutParams) this.l.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                t();
                r();
            } else {
                this.h.i(this.l, 2);
                this.l = null;
            }
            this.i = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.j != i) {
            if (i <= 0) {
                i = -1;
            }
            this.j = i;
            if (this.i) {
                r();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.m != i) {
            this.m = i;
            t();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.u != colorStateList) {
            this.u = colorStateList;
            t();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.n != i) {
            this.n = i;
            t();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.t != colorStateList) {
            this.t = colorStateList;
            t();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.s0 = colorStateList;
        this.t0 = colorStateList;
        if (this.f2833f != null) {
            y(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        o(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.f0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.f0.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? a.b.d.a.a.b(getContext(), i) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f0.setImageDrawable(drawable);
    }

    public void setEndIconMode(int i) {
        int i2 = this.d0;
        this.d0 = i;
        Iterator<g> it = this.g0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i2);
        }
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().b(this.G)) {
            getEndIconDelegate().a();
            d();
            return;
        }
        StringBuilder i3 = b.a.a.a.a.i("The current box background mode ");
        i3.append(this.G);
        i3.append(" is not supported by the end icon mode ");
        i3.append(i);
        throw new IllegalStateException(i3.toString());
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.f0;
        View.OnLongClickListener onLongClickListener = this.o0;
        checkableImageButton.setOnClickListener(onClickListener);
        p(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.o0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        p(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.h0 != colorStateList) {
            this.h0 = colorStateList;
            this.i0 = true;
            d();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.j0 != mode) {
            this.j0 = mode;
            this.k0 = true;
            d();
        }
    }

    public void setEndIconVisible(boolean z) {
        if (l() != z) {
            this.f0.setVisibility(z ? 0 : 8);
            D();
            u();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.h.l) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            n nVar = this.h;
            nVar.c();
            nVar.k = charSequence;
            nVar.m.setText(charSequence);
            int i = nVar.i;
            if (i != 1) {
                nVar.j = 1;
            }
            nVar.k(i, nVar.j, nVar.j(nVar.m, charSequence));
            return;
        }
        this.h.h();
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        n nVar = this.h;
        nVar.n = charSequence;
        TextView textView = nVar.m;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        n nVar = this.h;
        if (nVar.l != z) {
            nVar.c();
            if (z) {
                z zVar = new z(nVar.f2006a, null);
                nVar.m = zVar;
                zVar.setId(R.id.textinput_error);
                nVar.m.setTextAlignment(5);
                Typeface typeface = nVar.v;
                if (typeface != null) {
                    nVar.m.setTypeface(typeface);
                }
                int i = nVar.o;
                nVar.o = i;
                TextView textView = nVar.m;
                if (textView != null) {
                    nVar.f2007b.q(textView, i);
                }
                ColorStateList colorStateList = nVar.p;
                nVar.p = colorStateList;
                TextView textView2 = nVar.m;
                if (!(textView2 == null || colorStateList == null)) {
                    textView2.setTextColor(colorStateList);
                }
                CharSequence charSequence = nVar.n;
                nVar.n = charSequence;
                TextView textView3 = nVar.m;
                if (textView3 != null) {
                    textView3.setContentDescription(charSequence);
                }
                nVar.m.setVisibility(4);
                a.h.j.m.w(nVar.m, 1);
                nVar.a(nVar.m, 0);
            } else {
                nVar.h();
                nVar.i(nVar.m, 0);
                nVar.m = null;
                nVar.f2007b.v();
                nVar.f2007b.F();
            }
            nVar.l = z;
        }
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? a.b.d.a.a.b(getContext(), i) : null);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.q0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.h.l);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.q0;
        View.OnLongClickListener onLongClickListener = this.p0;
        checkableImageButton.setOnClickListener(onClickListener);
        p(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.p0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.q0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        p(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.r0 = colorStateList;
        Drawable drawable = this.q0.getDrawable();
        if (drawable != null) {
            drawable = a.h.b.g.f0(drawable).mutate();
            a.h.b.g.Z(drawable, colorStateList);
        }
        if (this.q0.getDrawable() != drawable) {
            this.q0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.q0.getDrawable();
        if (drawable != null) {
            drawable = a.h.b.g.f0(drawable).mutate();
            a.h.b.g.a0(drawable, mode);
        }
        if (this.q0.getDrawable() != drawable) {
            this.q0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i) {
        n nVar = this.h;
        nVar.o = i;
        TextView textView = nVar.m;
        if (textView != null) {
            nVar.f2007b.q(textView, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        n nVar = this.h;
        nVar.p = colorStateList;
        TextView textView = nVar.m;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (!this.h.r) {
                setHelperTextEnabled(true);
            }
            n nVar = this.h;
            nVar.c();
            nVar.q = charSequence;
            nVar.s.setText(charSequence);
            int i = nVar.i;
            if (i != 2) {
                nVar.j = 2;
            }
            nVar.k(i, nVar.j, nVar.j(nVar.s, charSequence));
        } else if (this.h.r) {
            setHelperTextEnabled(false);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        n nVar = this.h;
        nVar.u = colorStateList;
        TextView textView = nVar.s;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setHelperTextEnabled(boolean z) {
        n nVar = this.h;
        if (nVar.r != z) {
            nVar.c();
            if (z) {
                z zVar = new z(nVar.f2006a, null);
                nVar.s = zVar;
                zVar.setId(R.id.textinput_helper_text);
                nVar.s.setTextAlignment(5);
                Typeface typeface = nVar.v;
                if (typeface != null) {
                    nVar.s.setTypeface(typeface);
                }
                nVar.s.setVisibility(4);
                a.h.j.m.w(nVar.s, 1);
                int i = nVar.t;
                nVar.t = i;
                TextView textView = nVar.s;
                if (textView != null) {
                    a.h.b.g.X(textView, i);
                }
                ColorStateList colorStateList = nVar.u;
                nVar.u = colorStateList;
                TextView textView2 = nVar.s;
                if (!(textView2 == null || colorStateList == null)) {
                    textView2.setTextColor(colorStateList);
                }
                nVar.a(nVar.s, 1);
            } else {
                nVar.c();
                int i2 = nVar.i;
                if (i2 == 2) {
                    nVar.j = 0;
                }
                nVar.k(i2, nVar.j, nVar.j(nVar.s, null));
                nVar.i(nVar.s, 1);
                nVar.s = null;
                nVar.f2007b.v();
                nVar.f2007b.F();
            }
            nVar.r = z;
        }
    }

    public void setHelperTextTextAppearance(int i) {
        n nVar = this.h;
        nVar.t = i;
        TextView textView = nVar.s;
        if (textView != null) {
            a.h.b.g.X(textView, i);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.z) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.F0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.z) {
            this.z = z;
            if (!z) {
                this.B = false;
                if (!TextUtils.isEmpty(this.A) && TextUtils.isEmpty(this.f2833f.getHint())) {
                    this.f2833f.setHint(this.A);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f2833f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.A)) {
                        setHint(hint);
                    }
                    this.f2833f.setHint((CharSequence) null);
                }
                this.B = true;
            }
            if (this.f2833f != null) {
                x();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        b.b.a.a.r.c cVar = this.E0;
        b.b.a.a.u.b bVar = new b.b.a.a.u.b(cVar.f2237a.getContext(), i);
        ColorStateList colorStateList = bVar.f2311b;
        if (colorStateList != null) {
            cVar.l = colorStateList;
        }
        float f2 = bVar.f2310a;
        if (f2 != 0.0f) {
            cVar.j = f2;
        }
        ColorStateList colorStateList2 = bVar.f2315f;
        if (colorStateList2 != null) {
            cVar.N = colorStateList2;
        }
        cVar.L = bVar.f2316g;
        cVar.M = bVar.h;
        cVar.K = bVar.i;
        b.b.a.a.u.a aVar = cVar.v;
        if (aVar != null) {
            aVar.f2309c = true;
        }
        b.b.a.a.r.b bVar2 = new b.b.a.a.r.b(cVar);
        bVar.a();
        cVar.v = new b.b.a.a.u.a(bVar2, bVar.l);
        bVar.b(cVar.f2237a.getContext(), cVar.v);
        cVar.k();
        this.t0 = this.E0.l;
        if (this.f2833f != null) {
            y(false, false);
            x();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.t0 != colorStateList) {
            if (this.s0 == null) {
                b.b.a.a.r.c cVar = this.E0;
                if (cVar.l != colorStateList) {
                    cVar.l = colorStateList;
                    cVar.k();
                }
            }
            this.t0 = colorStateList;
            if (this.f2833f != null) {
                y(false, false);
            }
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? a.b.d.a.a.b(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f0.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.d0 != 1) {
            setEndIconMode(1);
        } else if (!z) {
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.h0 = colorStateList;
        this.i0 = true;
        d();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.j0 = mode;
        this.k0 = true;
        d();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        int i = 0;
        if (!this.p || !TextUtils.isEmpty(charSequence)) {
            if (!this.p) {
                setPlaceholderTextEnabled(true);
            }
            this.o = charSequence;
        } else {
            setPlaceholderTextEnabled(false);
        }
        EditText editText = this.f2833f;
        if (editText != null) {
            i = editText.getText().length();
        }
        z(i);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.s = i;
        TextView textView = this.q;
        if (textView != null) {
            a.h.b.g.X(textView, i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.r != colorStateList) {
            this.r = colorStateList;
            TextView textView = this.q;
            if (textView != null && colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.v = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.w.setText(charSequence);
        B();
    }

    public void setPrefixTextAppearance(int i) {
        a.h.b.g.X(this.w, i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.w.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.R.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.R.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? a.b.d.a.a.b(getContext(), i) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.R.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            f();
            return;
        }
        setStartIconVisible(false);
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        setStartIconContentDescription((CharSequence) null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.R;
        View.OnLongClickListener onLongClickListener = this.b0;
        checkableImageButton.setOnClickListener(onClickListener);
        p(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.b0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.R;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        p(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.S != colorStateList) {
            this.S = colorStateList;
            this.T = true;
            f();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.U != mode) {
            this.U = mode;
            this.V = true;
            f();
        }
    }

    public void setStartIconVisible(boolean z) {
        int i = 0;
        if ((this.R.getVisibility() == 0) != z) {
            CheckableImageButton checkableImageButton = this.R;
            if (!z) {
                i = 8;
            }
            checkableImageButton.setVisibility(i);
            A();
            u();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.x = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.y.setText(charSequence);
        E();
    }

    public void setSuffixTextAppearance(int i) {
        a.h.b.g.X(this.y, i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.y.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f2833f;
        if (editText != null) {
            a.h.j.m.v(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.Q) {
            this.Q = typeface;
            this.E0.q(typeface);
            n nVar = this.h;
            if (typeface != nVar.v) {
                nVar.v = typeface;
                TextView textView = nVar.m;
                if (textView != null) {
                    textView.setTypeface(typeface);
                }
                TextView textView2 = nVar.s;
                if (textView2 != null) {
                    textView2.setTypeface(typeface);
                }
            }
            TextView textView3 = this.l;
            if (textView3 != null) {
                textView3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.l;
        if (textView != null) {
            q(textView, this.k ? this.m : this.n);
            if (!this.k && (colorStateList2 = this.t) != null) {
                this.l.setTextColor(colorStateList2);
            }
            if (this.k && (colorStateList = this.u) != null) {
                this.l.setTextColor(colorStateList);
            }
        }
    }

    public final boolean u() {
        boolean z;
        if (this.f2833f == null) {
            return false;
        }
        boolean z2 = true;
        if (!(getStartIconDrawable() == null && this.v == null) && this.f2830c.getMeasuredWidth() > 0) {
            int measuredWidth = this.f2830c.getMeasuredWidth() - this.f2833f.getPaddingLeft();
            if (this.W == null || this.a0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.W = colorDrawable;
                this.a0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] v = a.h.b.g.v(this.f2833f);
            Drawable drawable = v[0];
            Drawable drawable2 = this.W;
            if (drawable != drawable2) {
                a.h.b.g.N(this.f2833f, drawable2, v[1], v[2], v[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.W != null) {
                Drawable[] v2 = a.h.b.g.v(this.f2833f);
                a.h.b.g.N(this.f2833f, null, v2[1], v2[2], v2[3]);
                this.W = null;
                z = true;
            }
            z = false;
        }
        if ((this.q0.getVisibility() == 0 || ((k() && l()) || this.x != null)) && this.f2831d.getMeasuredWidth() > 0) {
            int measuredWidth2 = this.y.getMeasuredWidth() - this.f2833f.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()).getMarginStart() + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] v3 = a.h.b.g.v(this.f2833f);
            Drawable drawable3 = this.l0;
            if (drawable3 == null || this.m0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.l0 = colorDrawable2;
                    this.m0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = v3[2];
                Drawable drawable5 = this.l0;
                if (drawable4 != drawable5) {
                    this.n0 = v3[2];
                    a.h.b.g.N(this.f2833f, v3[0], v3[1], drawable5, v3[3]);
                } else {
                    z2 = z;
                }
            } else {
                this.m0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                a.h.b.g.N(this.f2833f, v3[0], v3[1], this.l0, v3[3]);
            }
        } else if (this.l0 == null) {
            return z;
        } else {
            Drawable[] v4 = a.h.b.g.v(this.f2833f);
            if (v4[2] == this.l0) {
                a.h.b.g.N(this.f2833f, v4[0], v4[1], this.n0, v4[3]);
            } else {
                z2 = z;
            }
            this.l0 = null;
        }
        return z2;
    }

    public void v() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.f2833f;
        if (editText != null && this.G == 0 && (background = editText.getBackground()) != null) {
            if (e0.a(background)) {
                background = background.mutate();
            }
            if (this.h.e()) {
                currentTextColor = this.h.g();
            } else if (!this.k || (textView = this.l) == null) {
                a.h.b.g.i(background);
                this.f2833f.refreshDrawableState();
                return;
            } else {
                currentTextColor = textView.getCurrentTextColor();
            }
            background.setColorFilter(a.b.i.j.c(currentTextColor, PorterDuff.Mode.SRC_IN));
        }
    }

    public final void w(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() != null && colorStateList != null && colorStateList.isStateful()) {
            int colorForState = colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
            Drawable mutate = a.h.b.g.f0(drawable).mutate();
            a.h.b.g.Z(mutate, ColorStateList.valueOf(colorForState));
            checkableImageButton.setImageDrawable(mutate);
        }
    }

    public final void x() {
        if (this.G != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2829b.getLayoutParams();
            int g2 = g();
            if (g2 != layoutParams.topMargin) {
                layoutParams.topMargin = g2;
                this.f2829b.requestLayout();
            }
        }
    }

    public final void y(boolean z, boolean z2) {
        b.b.a.a.r.c cVar;
        ColorStateList colorStateList;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.f2833f;
        int i = 0;
        boolean z3 = editText != null && !TextUtils.isEmpty(editText.getText());
        EditText editText2 = this.f2833f;
        boolean z4 = editText2 != null && editText2.hasFocus();
        boolean e2 = this.h.e();
        ColorStateList colorStateList2 = this.s0;
        if (colorStateList2 != null) {
            b.b.a.a.r.c cVar2 = this.E0;
            if (cVar2.l != colorStateList2) {
                cVar2.l = colorStateList2;
                cVar2.k();
            }
            b.b.a.a.r.c cVar3 = this.E0;
            ColorStateList colorStateList3 = this.s0;
            if (cVar3.k != colorStateList3) {
                cVar3.k = colorStateList3;
                cVar3.k();
            }
        }
        if (!isEnabled) {
            ColorStateList colorStateList4 = this.s0;
            int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(new int[]{-16842910}, this.C0) : this.C0;
            this.E0.m(ColorStateList.valueOf(colorForState));
            b.b.a.a.r.c cVar4 = this.E0;
            ColorStateList valueOf = ColorStateList.valueOf(colorForState);
            if (cVar4.k != valueOf) {
                cVar4.k = valueOf;
                cVar4.k();
            }
        } else if (e2) {
            b.b.a.a.r.c cVar5 = this.E0;
            TextView textView2 = this.h.m;
            cVar5.m(textView2 != null ? textView2.getTextColors() : null);
        } else {
            if (this.k && (textView = this.l) != null) {
                cVar = this.E0;
                colorStateList = textView.getTextColors();
            } else if (z4 && (colorStateList = this.t0) != null) {
                cVar = this.E0;
            }
            cVar.m(colorStateList);
        }
        if (z3 || (isEnabled() && (z4 || e2))) {
            if (z2 || this.D0) {
                ValueAnimator valueAnimator = this.G0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.G0.cancel();
                }
                if (!z || !this.F0) {
                    this.E0.o(1.0f);
                } else {
                    b(1.0f);
                }
                this.D0 = false;
                if (h()) {
                    n();
                }
                EditText editText3 = this.f2833f;
                if (editText3 != null) {
                    i = editText3.getText().length();
                }
                z(i);
                B();
                E();
            }
        } else if (z2 || !this.D0) {
            ValueAnimator valueAnimator2 = this.G0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.G0.cancel();
            }
            if (!z || !this.F0) {
                this.E0.o(0.0f);
            } else {
                b(0.0f);
            }
            if (h() && (!((b.b.a.a.b0.g) this.C).A.isEmpty()) && h()) {
                ((b.b.a.a.b0.g) this.C).x(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.D0 = true;
            TextView textView3 = this.q;
            if (textView3 != null && this.p) {
                textView3.setText((CharSequence) null);
                this.q.setVisibility(4);
            }
            B();
            E();
        }
    }

    public final void z(int i) {
        if (i != 0 || this.D0) {
            TextView textView = this.q;
            if (textView != null && this.p) {
                textView.setText((CharSequence) null);
                this.q.setVisibility(4);
                return;
            }
            return;
        }
        TextView textView2 = this.q;
        if (textView2 != null && this.p) {
            textView2.setText(this.o);
            this.q.setVisibility(0);
            this.q.bringToFront();
        }
    }
}
