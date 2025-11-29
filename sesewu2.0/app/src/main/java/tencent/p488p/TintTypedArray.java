package tencent.p488p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import tencent.p210g0.C2073f;
import tencent.p210g0.ResourcesCompat;
import tencent.p333k.AppCompatResources;

/* renamed from: tencent.p.k0 */
/* loaded from: classes.dex */
public class TintTypedArray {

    /* renamed from: a */
    public final Context f16730a;

    /* renamed from: b */
    public final TypedArray f16731b;

    /* renamed from: c */
    public TypedValue f16732c;

    public TintTypedArray(Context context, TypedArray typedArray) {
        this.f16730a = context;
        this.f16731b = typedArray;
    }

    /* renamed from: q */
    public static TintTypedArray m5158q(Context context, AttributeSet attributeSet, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: r */
    public static TintTypedArray m5157r(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* renamed from: a */
    public boolean m5174a(int i, boolean z) {
        return this.f16731b.getBoolean(i, z);
    }

    /* renamed from: b */
    public int m5173b(int i, int i2) {
        return this.f16731b.getColor(i, i2);
    }

    /* renamed from: c */
    public ColorStateList m5172c(int i) {
        int resourceId;
        if (this.f16731b.hasValue(i) && (resourceId = this.f16731b.getResourceId(i, 0)) != 0) {
            Context context = this.f16730a;
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            ColorStateList colorStateList = context.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return this.f16731b.getColorStateList(i);
    }

    /* renamed from: d */
    public float m5171d(int i, float f) {
        return this.f16731b.getDimension(i, f);
    }

    /* renamed from: e */
    public int m5170e(int i, int i2) {
        return this.f16731b.getDimensionPixelOffset(i, i2);
    }

    /* renamed from: f */
    public int m5169f(int i, int i2) {
        return this.f16731b.getDimensionPixelSize(i, i2);
    }

    /* renamed from: g */
    public Drawable m5168g(int i) {
        int resourceId;
        if (!this.f16731b.hasValue(i) || (resourceId = this.f16731b.getResourceId(i, 0)) == 0) {
            return this.f16731b.getDrawable(i);
        }
        return AppCompatResources.m7561a(this.f16730a, resourceId);
    }

    /* renamed from: h */
    public Drawable m5167h(int i) {
        int resourceId;
        Drawable f;
        if (!this.f16731b.hasValue(i) || (resourceId = this.f16731b.getResourceId(i, 0)) == 0) {
            return null;
        }
        AppCompatDrawableManager a = AppCompatDrawableManager.m5193a();
        Context context = this.f16730a;
        synchronized (a) {
            f = a.f16711a.m5239f(context, resourceId, true);
        }
        return f;
    }

    /* renamed from: i */
    public Typeface m5166i(int i, int i2, ResourcesCompat eVar) {
        int resourceId = this.f16731b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f16732c == null) {
            this.f16732c = new TypedValue();
        }
        Context context = this.f16730a;
        TypedValue typedValue = this.f16732c;
        if (context.isRestricted()) {
            return null;
        }
        return C2073f.m8519b(context, resourceId, typedValue, i2, eVar, null, true, false);
    }

    /* renamed from: j */
    public int m5165j(int i, int i2) {
        return this.f16731b.getInt(i, i2);
    }

    /* renamed from: k */
    public int m5164k(int i, int i2) {
        return this.f16731b.getInteger(i, i2);
    }

    /* renamed from: l */
    public int m5163l(int i, int i2) {
        return this.f16731b.getLayoutDimension(i, i2);
    }

    /* renamed from: m */
    public int m5162m(int i, int i2) {
        return this.f16731b.getResourceId(i, i2);
    }

    /* renamed from: n */
    public String m5161n(int i) {
        return this.f16731b.getString(i);
    }

    /* renamed from: o */
    public CharSequence m5160o(int i) {
        return this.f16731b.getText(i);
    }

    /* renamed from: p */
    public boolean m5159p(int i) {
        return this.f16731b.hasValue(i);
    }
}
