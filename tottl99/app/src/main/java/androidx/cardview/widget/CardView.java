package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p006b.p019c.C0903a;
import p006b.p019c.C0904b;
import p006b.p019c.C0906d;
import p006b.p019c.C0907e;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: a */
    private static final int[] f1341a = {16842801};

    /* renamed from: b */
    private static final AbstractC0291e f1342b;

    /* renamed from: c */
    private boolean f1343c;

    /* renamed from: d */
    private boolean f1344d;

    /* renamed from: e */
    int f1345e;

    /* renamed from: f */
    int f1346f;

    /* renamed from: g */
    final Rect f1347g;

    /* renamed from: h */
    final Rect f1348h;

    /* renamed from: i */
    private final AbstractC0290d f1349i;

    /* renamed from: androidx.cardview.widget.CardView$a */
    /* loaded from: classes.dex */
    class C0284a implements AbstractC0290d {

        /* renamed from: a */
        private Drawable f1350a;

        C0284a() {
        }

        @Override // androidx.cardview.widget.AbstractC0290d
        /* renamed from: a */
        public void mo1973a(int i, int i2, int i3, int i4) {
            CardView.this.f1348h.set(i, i2, i3, i4);
            CardView cardView = CardView.this;
            Rect rect = cardView.f1347g;
            CardView.super.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
        }

        @Override // androidx.cardview.widget.AbstractC0290d
        /* renamed from: b */
        public void mo1974b(int i, int i2) {
            CardView cardView = CardView.this;
            if (i > cardView.f1345e) {
                CardView.super.setMinimumWidth(i);
            }
            CardView cardView2 = CardView.this;
            if (i2 > cardView2.f1346f) {
                CardView.super.setMinimumHeight(i2);
            }
        }

        @Override // androidx.cardview.widget.AbstractC0290d
        /* renamed from: c */
        public void mo1975c(Drawable drawable) {
            this.f1350a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.AbstractC0290d
        /* renamed from: d */
        public boolean mo1976d() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.AbstractC0290d
        /* renamed from: e */
        public boolean mo1977e() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.AbstractC0290d
        /* renamed from: f */
        public Drawable mo1978f() {
            return this.f1350a;
        }

        @Override // androidx.cardview.widget.AbstractC0290d
        /* renamed from: g */
        public View mo1979g() {
            return CardView.this;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f1342b = i >= 21 ? new C0287b() : i >= 17 ? new C0285a() : new C0288c();
        f1342b.mo1980j();
    }

    public CardView(Context context) {
        this(context, null);
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0903a.f4861a);
    }

    public CardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources;
        int i2;
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f1347g = rect;
        this.f1348h = new Rect();
        C0284a c0284a = new C0284a();
        this.f1349i = c0284a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0907e.f4868a, i, C0906d.f4867a);
        int i3 = C0907e.f4871d;
        if (obtainStyledAttributes.hasValue(i3)) {
            valueOf = obtainStyledAttributes.getColorStateList(i3);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f1341a);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                resources = getResources();
                i2 = C0904b.f4863b;
            } else {
                resources = getResources();
                i2 = C0904b.f4862a;
            }
            valueOf = ColorStateList.valueOf(resources.getColor(i2));
        }
        ColorStateList colorStateList = valueOf;
        float dimension = obtainStyledAttributes.getDimension(C0907e.f4872e, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(C0907e.f4873f, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(C0907e.f4874g, 0.0f);
        this.f1343c = obtainStyledAttributes.getBoolean(C0907e.f4876i, false);
        this.f1344d = obtainStyledAttributes.getBoolean(C0907e.f4875h, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0907e.f4877j, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(C0907e.f4879l, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(C0907e.f4881n, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(C0907e.f4880m, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(C0907e.f4878k, dimensionPixelSize);
        float f = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f1345e = obtainStyledAttributes.getDimensionPixelSize(C0907e.f4869b, 0);
        this.f1346f = obtainStyledAttributes.getDimensionPixelSize(C0907e.f4870c, 0);
        obtainStyledAttributes.recycle();
        f1342b.mo1982a(c0284a, context, colorStateList, dimension, dimension2, f);
    }

    public ColorStateList getCardBackgroundColor() {
        return f1342b.mo1989h(this.f1349i);
    }

    public float getCardElevation() {
        return f1342b.mo1984c(this.f1349i);
    }

    public int getContentPaddingBottom() {
        return this.f1347g.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f1347g.left;
    }

    public int getContentPaddingRight() {
        return this.f1347g.right;
    }

    public int getContentPaddingTop() {
        return this.f1347g.top;
    }

    public float getMaxCardElevation() {
        return f1342b.mo1988g(this.f1349i);
    }

    public boolean getPreventCornerOverlap() {
        return this.f1344d;
    }

    public float getRadius() {
        return f1342b.mo1985d(this.f1349i);
    }

    public boolean getUseCompatPadding() {
        return this.f1343c;
    }

    /* renamed from: h */
    public void mo1960h(int i, int i2, int i3, int i4) {
        this.f1347g.set(i, i2, i3, i4);
        f1342b.mo1990i(this.f1349i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        AbstractC0291e abstractC0291e = f1342b;
        if (!(abstractC0291e instanceof C0287b)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(abstractC0291e.mo1992l(this.f1349i)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(abstractC0291e.mo1991k(this.f1349i)), View.MeasureSpec.getSize(i2)), mode2);
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        f1342b.mo1994n(this.f1349i, ColorStateList.valueOf(i));
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f1342b.mo1994n(this.f1349i, colorStateList);
    }

    public void setCardElevation(float f) {
        f1342b.mo1987f(this.f1349i, f);
    }

    public void setMaxCardElevation(float f) {
        f1342b.mo1995o(this.f1349i, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.f1346f = i;
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.f1345e = i;
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f1344d) {
            this.f1344d = z;
            f1342b.mo1993m(this.f1349i);
        }
    }

    public void setRadius(float f) {
        f1342b.mo1983b(this.f1349i, f);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f1343c != z) {
            this.f1343c = z;
            f1342b.mo1986e(this.f1349i);
        }
    }
}
