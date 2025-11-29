package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleableRes;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.af */
/* loaded from: classes.dex */
public class TintTypedArray {

    /* renamed from: a */
    private final Context f1474a;

    /* renamed from: b */
    private final TypedArray f1475b;

    /* renamed from: c */
    private TypedValue f1476c;

    /* renamed from: a */
    public static TintTypedArray m37788a(Context context, AttributeSet attributeSet, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: a */
    public static TintTypedArray m37787a(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* renamed from: a */
    public static TintTypedArray m37789a(Context context, int i, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(i, iArr));
    }

    private TintTypedArray(Context context, TypedArray typedArray) {
        this.f1474a = context;
        this.f1475b = typedArray;
    }

    /* renamed from: a */
    public Drawable m37797a(int i) {
        int resourceId;
        if (!this.f1475b.hasValue(i) || (resourceId = this.f1475b.getResourceId(i, 0)) == 0) {
            return this.f1475b.getDrawable(i);
        }
        return AppCompatResources.m38901b(this.f1474a, resourceId);
    }

    /* renamed from: b */
    public Drawable m37785b(int i) {
        int resourceId;
        if (!this.f1475b.hasValue(i) || (resourceId = this.f1475b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return AppCompatDrawableManager.m37683b().m37686a(this.f1474a, resourceId, true);
    }

    @Nullable
    /* renamed from: a */
    public Typeface m37793a(@StyleableRes int i, int i2, @Nullable ResourcesCompat.AbstractC0404a aVar) {
        int resourceId = this.f1475b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1476c == null) {
            this.f1476c = new TypedValue();
        }
        return ResourcesCompat.m35814a(this.f1474a, resourceId, this.f1476c, i2, aVar);
    }

    /* renamed from: a */
    public int m37798a() {
        return this.f1475b.length();
    }

    /* renamed from: b */
    public int m37786b() {
        return this.f1475b.getIndexCount();
    }

    /* renamed from: c */
    public int m37781c(int i) {
        return this.f1475b.getIndex(i);
    }

    /* renamed from: c */
    public Resources m37782c() {
        return this.f1475b.getResources();
    }

    /* renamed from: d */
    public CharSequence m37778d(int i) {
        return this.f1475b.getText(i);
    }

    /* renamed from: e */
    public String m37775e(int i) {
        return this.f1475b.getString(i);
    }

    /* renamed from: f */
    public String m37772f(int i) {
        return this.f1475b.getNonResourceString(i);
    }

    /* renamed from: a */
    public boolean m37790a(int i, boolean z) {
        return this.f1475b.getBoolean(i, z);
    }

    /* renamed from: a */
    public int m37795a(int i, int i2) {
        return this.f1475b.getInt(i, i2);
    }

    /* renamed from: a */
    public float m37796a(int i, float f) {
        return this.f1475b.getFloat(i, f);
    }

    /* renamed from: b */
    public int m37783b(int i, int i2) {
        return this.f1475b.getColor(i, i2);
    }

    /* renamed from: g */
    public ColorStateList m37770g(int i) {
        int resourceId;
        ColorStateList a;
        return (!this.f1475b.hasValue(i) || (resourceId = this.f1475b.getResourceId(i, 0)) == 0 || (a = AppCompatResources.m38903a(this.f1474a, resourceId)) == null) ? this.f1475b.getColorStateList(i) : a;
    }

    /* renamed from: c */
    public int m37780c(int i, int i2) {
        return this.f1475b.getInteger(i, i2);
    }

    /* renamed from: b */
    public float m37784b(int i, float f) {
        return this.f1475b.getDimension(i, f);
    }

    /* renamed from: d */
    public int m37777d(int i, int i2) {
        return this.f1475b.getDimensionPixelOffset(i, i2);
    }

    /* renamed from: e */
    public int m37774e(int i, int i2) {
        return this.f1475b.getDimensionPixelSize(i, i2);
    }

    /* renamed from: a */
    public int m37791a(int i, String str) {
        return this.f1475b.getLayoutDimension(i, str);
    }

    /* renamed from: f */
    public int m37771f(int i, int i2) {
        return this.f1475b.getLayoutDimension(i, i2);
    }

    /* renamed from: a */
    public float m37794a(int i, int i2, int i3, float f) {
        return this.f1475b.getFraction(i, i2, i3, f);
    }

    /* renamed from: g */
    public int m37769g(int i, int i2) {
        return this.f1475b.getResourceId(i, i2);
    }

    /* renamed from: h */
    public CharSequence[] m37768h(int i) {
        return this.f1475b.getTextArray(i);
    }

    /* renamed from: a */
    public boolean m37792a(int i, TypedValue typedValue) {
        return this.f1475b.getValue(i, typedValue);
    }

    /* renamed from: i */
    public int m37767i(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f1475b.getType(i);
        }
        if (this.f1476c == null) {
            this.f1476c = new TypedValue();
        }
        this.f1475b.getValue(i, this.f1476c);
        return this.f1476c.type;
    }

    /* renamed from: j */
    public boolean m37766j(int i) {
        return this.f1475b.hasValue(i);
    }

    /* renamed from: k */
    public TypedValue m37765k(int i) {
        return this.f1475b.peekValue(i);
    }

    /* renamed from: d */
    public String m37779d() {
        return this.f1475b.getPositionDescription();
    }

    /* renamed from: e */
    public void m37776e() {
        this.f1475b.recycle();
    }

    @RequiresApi(21)
    /* renamed from: f */
    public int m37773f() {
        return this.f1475b.getChangingConfigurations();
    }
}
