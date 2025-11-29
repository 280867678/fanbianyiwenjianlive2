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
    private final Context f1468a;

    /* renamed from: b */
    private final TypedArray f1469b;

    /* renamed from: c */
    private TypedValue f1470c;

    /* renamed from: a */
    public static TintTypedArray m42709a(Context context, AttributeSet attributeSet, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: a */
    public static TintTypedArray m42708a(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* renamed from: a */
    public static TintTypedArray m42710a(Context context, int i, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(i, iArr));
    }

    private TintTypedArray(Context context, TypedArray typedArray) {
        this.f1468a = context;
        this.f1469b = typedArray;
    }

    /* renamed from: a */
    public TypedArray m42719a() {
        return this.f1469b;
    }

    /* renamed from: a */
    public Drawable m42718a(int i) {
        int resourceId;
        if (!this.f1469b.hasValue(i) || (resourceId = this.f1469b.getResourceId(i, 0)) == 0) {
            return this.f1469b.getDrawable(i);
        }
        return AppCompatResources.m43834b(this.f1468a, resourceId);
    }

    /* renamed from: b */
    public Drawable m42706b(int i) {
        int resourceId;
        if (!this.f1469b.hasValue(i) || (resourceId = this.f1469b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return AppCompatDrawableManager.m42604b().m42607a(this.f1468a, resourceId, true);
    }

    @Nullable
    /* renamed from: a */
    public Typeface m42714a(@StyleableRes int i, int i2, @Nullable ResourcesCompat.AbstractC0520a aVar) {
        int resourceId = this.f1469b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1470c == null) {
            this.f1470c = new TypedValue();
        }
        return ResourcesCompat.m39607a(this.f1468a, resourceId, this.f1470c, i2, aVar);
    }

    /* renamed from: b */
    public int m42707b() {
        return this.f1469b.length();
    }

    /* renamed from: c */
    public int m42703c() {
        return this.f1469b.getIndexCount();
    }

    /* renamed from: c */
    public int m42702c(int i) {
        return this.f1469b.getIndex(i);
    }

    /* renamed from: d */
    public Resources m42700d() {
        return this.f1469b.getResources();
    }

    /* renamed from: d */
    public CharSequence m42699d(int i) {
        return this.f1469b.getText(i);
    }

    /* renamed from: e */
    public String m42696e(int i) {
        return this.f1469b.getString(i);
    }

    /* renamed from: f */
    public String m42693f(int i) {
        return this.f1469b.getNonResourceString(i);
    }

    /* renamed from: a */
    public boolean m42711a(int i, boolean z) {
        return this.f1469b.getBoolean(i, z);
    }

    /* renamed from: a */
    public int m42716a(int i, int i2) {
        return this.f1469b.getInt(i, i2);
    }

    /* renamed from: a */
    public float m42717a(int i, float f) {
        return this.f1469b.getFloat(i, f);
    }

    /* renamed from: b */
    public int m42704b(int i, int i2) {
        return this.f1469b.getColor(i, i2);
    }

    /* renamed from: g */
    public ColorStateList m42690g(int i) {
        int resourceId;
        ColorStateList a;
        return (!this.f1469b.hasValue(i) || (resourceId = this.f1469b.getResourceId(i, 0)) == 0 || (a = AppCompatResources.m43836a(this.f1468a, resourceId)) == null) ? this.f1469b.getColorStateList(i) : a;
    }

    /* renamed from: c */
    public int m42701c(int i, int i2) {
        return this.f1469b.getInteger(i, i2);
    }

    /* renamed from: b */
    public float m42705b(int i, float f) {
        return this.f1469b.getDimension(i, f);
    }

    /* renamed from: d */
    public int m42698d(int i, int i2) {
        return this.f1469b.getDimensionPixelOffset(i, i2);
    }

    /* renamed from: e */
    public int m42695e(int i, int i2) {
        return this.f1469b.getDimensionPixelSize(i, i2);
    }

    /* renamed from: a */
    public int m42712a(int i, String str) {
        return this.f1469b.getLayoutDimension(i, str);
    }

    /* renamed from: f */
    public int m42692f(int i, int i2) {
        return this.f1469b.getLayoutDimension(i, i2);
    }

    /* renamed from: a */
    public float m42715a(int i, int i2, int i3, float f) {
        return this.f1469b.getFraction(i, i2, i3, f);
    }

    /* renamed from: g */
    public int m42689g(int i, int i2) {
        return this.f1469b.getResourceId(i, i2);
    }

    /* renamed from: h */
    public CharSequence[] m42688h(int i) {
        return this.f1469b.getTextArray(i);
    }

    /* renamed from: a */
    public boolean m42713a(int i, TypedValue typedValue) {
        return this.f1469b.getValue(i, typedValue);
    }

    /* renamed from: i */
    public int m42687i(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f1469b.getType(i);
        }
        if (this.f1470c == null) {
            this.f1470c = new TypedValue();
        }
        this.f1469b.getValue(i, this.f1470c);
        return this.f1470c.type;
    }

    /* renamed from: j */
    public boolean m42686j(int i) {
        return this.f1469b.hasValue(i);
    }

    /* renamed from: k */
    public TypedValue m42685k(int i) {
        return this.f1469b.peekValue(i);
    }

    /* renamed from: e */
    public String m42697e() {
        return this.f1469b.getPositionDescription();
    }

    /* renamed from: f */
    public void m42694f() {
        this.f1469b.recycle();
    }

    @RequiresApi(21)
    /* renamed from: g */
    public int m42691g() {
        return this.f1469b.getChangingConfigurations();
    }
}
