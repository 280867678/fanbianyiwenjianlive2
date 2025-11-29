package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.p005d.C0477f;
import p006b.p007a.p008k.p009a.C0881a;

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
    public static C0242g0 m26737t(Context context, int i, int[] iArr) {
        return new C0242g0(context, context.obtainStyledAttributes(i, iArr));
    }

    /* renamed from: u */
    public static C0242g0 m26736u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C0242g0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: v */
    public static C0242g0 m26735v(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new C0242g0(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* renamed from: a */
    public boolean m26756a(int i, boolean z) {
        return this.f1154b.getBoolean(i, z);
    }

    /* renamed from: b */
    public int m26755b(int i, int i2) {
        return this.f1154b.getColor(i, i2);
    }

    /* renamed from: c */
    public ColorStateList m26754c(int i) {
        int resourceId;
        ColorStateList m23786c;
        return (!this.f1154b.hasValue(i) || (resourceId = this.f1154b.getResourceId(i, 0)) == 0 || (m23786c = C0881a.m23786c(this.f1153a, resourceId)) == null) ? this.f1154b.getColorStateList(i) : m23786c;
    }

    /* renamed from: d */
    public float m26753d(int i, float f) {
        return this.f1154b.getDimension(i, f);
    }

    /* renamed from: e */
    public int m26752e(int i, int i2) {
        return this.f1154b.getDimensionPixelOffset(i, i2);
    }

    /* renamed from: f */
    public int m26751f(int i, int i2) {
        return this.f1154b.getDimensionPixelSize(i, i2);
    }

    /* renamed from: g */
    public Drawable m26750g(int i) {
        int resourceId;
        return (!this.f1154b.hasValue(i) || (resourceId = this.f1154b.getResourceId(i, 0)) == 0) ? this.f1154b.getDrawable(i) : C0881a.m23785d(this.f1153a, resourceId);
    }

    /* renamed from: h */
    public Drawable m26749h(int i) {
        int resourceId;
        if (!this.f1154b.hasValue(i) || (resourceId = this.f1154b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return C0240g.m26771b().m26769d(this.f1153a, resourceId, true);
    }

    /* renamed from: i */
    public float m26748i(int i, float f) {
        return this.f1154b.getFloat(i, f);
    }

    /* renamed from: j */
    public Typeface m26747j(int i, int i2, C0477f.AbstractC0478a abstractC0478a) {
        int resourceId = this.f1154b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1155c == null) {
            this.f1155c = new TypedValue();
        }
        return C0477f.m25626c(this.f1153a, resourceId, this.f1155c, i2, abstractC0478a);
    }

    /* renamed from: k */
    public int m26746k(int i, int i2) {
        return this.f1154b.getInt(i, i2);
    }

    /* renamed from: l */
    public int m26745l(int i, int i2) {
        return this.f1154b.getInteger(i, i2);
    }

    /* renamed from: m */
    public int m26744m(int i, int i2) {
        return this.f1154b.getLayoutDimension(i, i2);
    }

    /* renamed from: n */
    public int m26743n(int i, int i2) {
        return this.f1154b.getResourceId(i, i2);
    }

    /* renamed from: o */
    public String m26742o(int i) {
        return this.f1154b.getString(i);
    }

    /* renamed from: p */
    public CharSequence m26741p(int i) {
        return this.f1154b.getText(i);
    }

    /* renamed from: q */
    public CharSequence[] m26740q(int i) {
        return this.f1154b.getTextArray(i);
    }

    /* renamed from: r */
    public TypedArray m26739r() {
        return this.f1154b;
    }

    /* renamed from: s */
    public boolean m26738s(int i) {
        return this.f1154b.hasValue(i);
    }

    /* renamed from: w */
    public void m26734w() {
        this.f1154b.recycle();
    }
}
