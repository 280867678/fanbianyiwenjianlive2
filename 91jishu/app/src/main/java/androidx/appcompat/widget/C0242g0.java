package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.p005d.C0477f;
import p006b.p007a.p008k.p009a.C0873a;

/* renamed from: androidx.appcompat.widget.g0 */
/* loaded from: classes.dex */
public class C0242g0 {

    /* renamed from: a */
    private final Context f1153a;

    /* renamed from: b */
    private final TypedArray f1154b;

    /* renamed from: c */
    private TypedValue f1155c;

    private C0242g0(Context context, TypedArray typedArray) {
        this.f1153a = context;
        this.f1154b = typedArray;
    }

    /* renamed from: t */
    public static C0242g0 m25702t(Context context, int i, int[] iArr) {
        return new C0242g0(context, context.obtainStyledAttributes(i, iArr));
    }

    /* renamed from: u */
    public static C0242g0 m25701u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C0242g0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: v */
    public static C0242g0 m25700v(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new C0242g0(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* renamed from: a */
    public boolean m25721a(int i, boolean z) {
        return this.f1154b.getBoolean(i, z);
    }

    /* renamed from: b */
    public int m25720b(int i, int i2) {
        return this.f1154b.getColor(i, i2);
    }

    /* renamed from: c */
    public ColorStateList m25719c(int i) {
        int resourceId;
        ColorStateList m22741c;
        return (!this.f1154b.hasValue(i) || (resourceId = this.f1154b.getResourceId(i, 0)) == 0 || (m22741c = C0873a.m22741c(this.f1153a, resourceId)) == null) ? this.f1154b.getColorStateList(i) : m22741c;
    }

    /* renamed from: d */
    public float m25718d(int i, float f) {
        return this.f1154b.getDimension(i, f);
    }

    /* renamed from: e */
    public int m25717e(int i, int i2) {
        return this.f1154b.getDimensionPixelOffset(i, i2);
    }

    /* renamed from: f */
    public int m25716f(int i, int i2) {
        return this.f1154b.getDimensionPixelSize(i, i2);
    }

    /* renamed from: g */
    public Drawable m25715g(int i) {
        int resourceId;
        return (!this.f1154b.hasValue(i) || (resourceId = this.f1154b.getResourceId(i, 0)) == 0) ? this.f1154b.getDrawable(i) : C0873a.m22740d(this.f1153a, resourceId);
    }

    /* renamed from: h */
    public Drawable m25714h(int i) {
        int resourceId;
        if (!this.f1154b.hasValue(i) || (resourceId = this.f1154b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return C0240g.m25736b().m25734d(this.f1153a, resourceId, true);
    }

    /* renamed from: i */
    public float m25713i(int i, float f) {
        return this.f1154b.getFloat(i, f);
    }

    /* renamed from: j */
    public Typeface m25712j(int i, int i2, C0477f.AbstractC0478a abstractC0478a) {
        int resourceId = this.f1154b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1155c == null) {
            this.f1155c = new TypedValue();
        }
        return C0477f.m24591c(this.f1153a, resourceId, this.f1155c, i2, abstractC0478a);
    }

    /* renamed from: k */
    public int m25711k(int i, int i2) {
        return this.f1154b.getInt(i, i2);
    }

    /* renamed from: l */
    public int m25710l(int i, int i2) {
        return this.f1154b.getInteger(i, i2);
    }

    /* renamed from: m */
    public int m25709m(int i, int i2) {
        return this.f1154b.getLayoutDimension(i, i2);
    }

    /* renamed from: n */
    public int m25708n(int i, int i2) {
        return this.f1154b.getResourceId(i, i2);
    }

    /* renamed from: o */
    public String m25707o(int i) {
        return this.f1154b.getString(i);
    }

    /* renamed from: p */
    public CharSequence m25706p(int i) {
        return this.f1154b.getText(i);
    }

    /* renamed from: q */
    public CharSequence[] m25705q(int i) {
        return this.f1154b.getTextArray(i);
    }

    /* renamed from: r */
    public TypedArray m25704r() {
        return this.f1154b;
    }

    /* renamed from: s */
    public boolean m25703s(int i) {
        return this.f1154b.hasValue(i);
    }

    /* renamed from: w */
    public void m25699w() {
        this.f1154b.recycle();
    }
}
