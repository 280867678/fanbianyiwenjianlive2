package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.p005d.C0466f;
import p006b.p007a.p008k.p009a.C0855a;

/* renamed from: androidx.appcompat.widget.g0 */
/* loaded from: classes.dex */
public class C0231g0 {

    /* renamed from: a */
    private final Context f1153a;

    /* renamed from: b */
    private final TypedArray f1154b;

    /* renamed from: c */
    private TypedValue f1155c;

    private C0231g0(Context context, TypedArray typedArray) {
        this.f1153a = context;
        this.f1154b = typedArray;
    }

    /* renamed from: t */
    public static C0231g0 m1191t(Context context, int i, int[] iArr) {
        return new C0231g0(context, context.obtainStyledAttributes(i, iArr));
    }

    /* renamed from: u */
    public static C0231g0 m1192u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C0231g0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: v */
    public static C0231g0 m1193v(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new C0231g0(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* renamed from: a */
    public boolean mo1700a(int i, boolean z) {
        return this.f1154b.getBoolean(i, z);
    }

    /* renamed from: b */
    public int mo1701b(int i, int i2) {
        return this.f1154b.getColor(i, i2);
    }

    /* renamed from: c */
    public ColorStateList mo1702c(int i) {
        int resourceId;
        ColorStateList m4859c;
        return (!this.f1154b.hasValue(i) || (resourceId = this.f1154b.getResourceId(i, 0)) == 0 || (m4859c = C0855a.m4859c(this.f1153a, resourceId)) == null) ? this.f1154b.getColorStateList(i) : m4859c;
    }

    /* renamed from: d */
    public float mo1703d(int i, float f) {
        return this.f1154b.getDimension(i, f);
    }

    /* renamed from: e */
    public int mo1704e(int i, int i2) {
        return this.f1154b.getDimensionPixelOffset(i, i2);
    }

    /* renamed from: f */
    public int mo1705f(int i, int i2) {
        return this.f1154b.getDimensionPixelSize(i, i2);
    }

    /* renamed from: g */
    public Drawable mo1706g(int i) {
        int resourceId;
        return (!this.f1154b.hasValue(i) || (resourceId = this.f1154b.getResourceId(i, 0)) == 0) ? this.f1154b.getDrawable(i) : C0855a.m4860d(this.f1153a, resourceId);
    }

    /* renamed from: h */
    public Drawable mo1707h(int i) {
        int resourceId;
        if (!this.f1154b.hasValue(i) || (resourceId = this.f1154b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return C0229g.m1171b().mo1692d(this.f1153a, resourceId, true);
    }

    /* renamed from: i */
    public float mo1708i(int i, float f) {
        return this.f1154b.getFloat(i, f);
    }

    /* renamed from: j */
    public Typeface mo1709j(int i, int i2, C0466f.AbstractC0467a abstractC0467a) {
        int resourceId = this.f1154b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1155c == null) {
            this.f1155c = new TypedValue();
        }
        return C0466f.m2522c(this.f1153a, resourceId, this.f1155c, i2, abstractC0467a);
    }

    /* renamed from: k */
    public int mo1710k(int i, int i2) {
        return this.f1154b.getInt(i, i2);
    }

    /* renamed from: l */
    public int mo1711l(int i, int i2) {
        return this.f1154b.getInteger(i, i2);
    }

    /* renamed from: m */
    public int mo1712m(int i, int i2) {
        return this.f1154b.getLayoutDimension(i, i2);
    }

    /* renamed from: n */
    public int mo1713n(int i, int i2) {
        return this.f1154b.getResourceId(i, i2);
    }

    /* renamed from: o */
    public String mo1714o(int i) {
        return this.f1154b.getString(i);
    }

    /* renamed from: p */
    public CharSequence mo1715p(int i) {
        return this.f1154b.getText(i);
    }

    /* renamed from: q */
    public CharSequence[] mo1716q(int i) {
        return this.f1154b.getTextArray(i);
    }

    /* renamed from: r */
    public TypedArray mo1717r() {
        return this.f1154b;
    }

    /* renamed from: s */
    public boolean mo1718s(int i) {
        return this.f1154b.hasValue(i);
    }

    /* renamed from: w */
    public void mo1719w() {
        this.f1154b.recycle();
    }
}
