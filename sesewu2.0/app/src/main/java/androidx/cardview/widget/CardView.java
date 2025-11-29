package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.qq.ssw6.R;
import tencent.p581s.C5250b;
import tencent.p612t.CardViewApi21Impl;
import tencent.p612t.CardViewDelegate;
import tencent.p612t.CardViewImpl;
import tencent.p612t.RoundRectDrawable;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: h */
    public static final int[] f502h = {16842801};

    /* renamed from: i */
    public static final CardViewImpl f503i = new CardViewApi21Impl();

    /* renamed from: a */
    public boolean f504a;

    /* renamed from: b */
    public boolean f505b;

    /* renamed from: c */
    public int f506c;

    /* renamed from: d */
    public int f507d;

    /* renamed from: e */
    public final Rect f508e;

    /* renamed from: f */
    public final Rect f509f;

    /* renamed from: g */
    public final CardViewDelegate f510g;

    /* renamed from: androidx.cardview.widget.CardView$a */
    /* loaded from: classes.dex */
    public class C0087a implements CardViewDelegate {

        /* renamed from: a */
        public Drawable f511a;

        public C0087a() {
        }

        /* renamed from: a */
        public boolean m12433a() {
            return CardView.this.getPreventCornerOverlap();
        }

        /* renamed from: b */
        public void m12432b(int i, int i2, int i3, int i4) {
            CardView.this.f509f.set(i, i2, i3, i4);
            CardView cardView = CardView.this;
            Rect rect = cardView.f508e;
            CardView.super.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
        }
    }

    public CardView(Context context) {
        this(context, null);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((RoundRectDrawable) ((C0087a) this.f510g).f511a).f20422h;
    }

    public float getCardElevation() {
        return CardView.this.getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f508e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f508e.left;
    }

    public int getContentPaddingRight() {
        return this.f508e.right;
    }

    public int getContentPaddingTop() {
        return this.f508e.top;
    }

    public float getMaxCardElevation() {
        return ((RoundRectDrawable) ((C0087a) this.f510g).f511a).f20419e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f505b;
    }

    public float getRadius() {
        return ((RoundRectDrawable) ((C0087a) this.f510g).f511a).f20415a;
    }

    public boolean getUseCompatPadding() {
        return this.f504a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        CardViewDelegate bVar = this.f510g;
        ColorStateList valueOf = ColorStateList.valueOf(i);
        RoundRectDrawable dVar = (RoundRectDrawable) ((C0087a) bVar).f511a;
        dVar.m3428b(valueOf);
        dVar.invalidateSelf();
    }

    public void setCardElevation(float f) {
        CardView.this.setElevation(f);
    }

    public void setMaxCardElevation(float f) {
        ((CardViewApi21Impl) f503i).m3431b(this.f510g, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.f507d = i;
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.f506c = i;
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f505b) {
            this.f505b = z;
            CardViewImpl cVar = f503i;
            CardViewDelegate bVar = this.f510g;
            CardViewApi21Impl aVar = (CardViewApi21Impl) cVar;
            aVar.m3431b(bVar, aVar.m3432a(bVar).f20419e);
        }
    }

    public void setRadius(float f) {
        RoundRectDrawable dVar = (RoundRectDrawable) ((C0087a) this.f510g).f511a;
        if (f != dVar.f20415a) {
            dVar.f20415a = f;
            dVar.m3427c(null);
            dVar.invalidateSelf();
        }
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f504a != z) {
            this.f504a = z;
            CardViewImpl cVar = f503i;
            CardViewDelegate bVar = this.f510g;
            CardViewApi21Impl aVar = (CardViewApi21Impl) cVar;
            aVar.m3431b(bVar, aVar.m3432a(bVar).f20419e);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.cardViewStyle);
    }

    public CardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ColorStateList colorStateList;
        int i2;
        Rect rect = new Rect();
        this.f508e = rect;
        this.f509f = new Rect();
        C0087a aVar = new C0087a();
        this.f510g = aVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5250b.f20092a, i, R.style.CardView);
        if (obtainStyledAttributes.hasValue(2)) {
            colorStateList = obtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f502h);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                i2 = getResources().getColor(R.color.cardview_light_background);
            } else {
                i2 = getResources().getColor(R.color.cardview_dark_background);
            }
            colorStateList = ColorStateList.valueOf(i2);
        }
        float dimension = obtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(5, 0.0f);
        this.f504a = obtainStyledAttributes.getBoolean(7, false);
        this.f505b = obtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f506c = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f507d = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        RoundRectDrawable dVar = new RoundRectDrawable(colorStateList, dimension);
        C0087a aVar2 = aVar;
        aVar2.f511a = dVar;
        CardView.this.setBackgroundDrawable(dVar);
        CardView cardView = CardView.this;
        cardView.setClipToOutline(true);
        cardView.setElevation(dimension2);
        ((CardViewApi21Impl) f503i).m3431b(aVar, dimension3);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        RoundRectDrawable dVar = (RoundRectDrawable) ((C0087a) this.f510g).f511a;
        dVar.m3428b(colorStateList);
        dVar.invalidateSelf();
    }
}
