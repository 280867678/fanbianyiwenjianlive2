package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.p025v4.content.p030a.ResourcesCompat;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.util.AttributeSet;
import android.util.TypedValue;

/* renamed from: android.support.v7.widget.bq */
/* loaded from: classes.dex */
public class TintTypedArray {

    /* renamed from: a */
    private final Context f4131a;

    /* renamed from: b */
    private final TypedArray f4132b;

    /* renamed from: c */
    private TypedValue f4133c;

    /* renamed from: a */
    public static TintTypedArray m22006a(Context context, AttributeSet attributeSet, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: a */
    public static TintTypedArray m22005a(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* renamed from: a */
    public static TintTypedArray m22007a(Context context, int i, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(i, iArr));
    }

    private TintTypedArray(Context context, TypedArray typedArray) {
        this.f4131a = context;
        this.f4132b = typedArray;
    }

    /* renamed from: a */
    public Drawable m22012a(int i) {
        int resourceId;
        if (!this.f4132b.hasValue(i) || (resourceId = this.f4132b.getResourceId(i, 0)) == 0) {
            return this.f4132b.getDrawable(i);
        }
        return AppCompatResources.m23187b(this.f4131a, resourceId);
    }

    /* renamed from: b */
    public Drawable m22004b(int i) {
        int resourceId;
        if (!this.f4132b.hasValue(i) || (resourceId = this.f4132b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return AppCompatDrawableManager.m21780a().m21773a(this.f4131a, resourceId, true);
    }

    /* renamed from: a */
    public Typeface m22009a(int i, int i2, ResourcesCompat.AbstractC0316a aVar) {
        int resourceId = this.f4132b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f4133c == null) {
            this.f4133c = new TypedValue();
        }
        return ResourcesCompat.m24423a(this.f4131a, resourceId, this.f4133c, i2, aVar);
    }

    /* renamed from: c */
    public CharSequence m22002c(int i) {
        return this.f4132b.getText(i);
    }

    /* renamed from: d */
    public String m22000d(int i) {
        return this.f4132b.getString(i);
    }

    /* renamed from: a */
    public boolean m22008a(int i, boolean z) {
        return this.f4132b.getBoolean(i, z);
    }

    /* renamed from: a */
    public int m22010a(int i, int i2) {
        return this.f4132b.getInt(i, i2);
    }

    /* renamed from: a */
    public float m22011a(int i, float f) {
        return this.f4132b.getFloat(i, f);
    }

    /* renamed from: b */
    public int m22003b(int i, int i2) {
        return this.f4132b.getColor(i, i2);
    }

    /* renamed from: e */
    public ColorStateList m21998e(int i) {
        int resourceId;
        ColorStateList a;
        return (!this.f4132b.hasValue(i) || (resourceId = this.f4132b.getResourceId(i, 0)) == 0 || (a = AppCompatResources.m23189a(this.f4131a, resourceId)) == null) ? this.f4132b.getColorStateList(i) : a;
    }

    /* renamed from: c */
    public int m22001c(int i, int i2) {
        return this.f4132b.getInteger(i, i2);
    }

    /* renamed from: d */
    public int m21999d(int i, int i2) {
        return this.f4132b.getDimensionPixelOffset(i, i2);
    }

    /* renamed from: e */
    public int m21997e(int i, int i2) {
        return this.f4132b.getDimensionPixelSize(i, i2);
    }

    /* renamed from: f */
    public int m21995f(int i, int i2) {
        return this.f4132b.getLayoutDimension(i, i2);
    }

    /* renamed from: g */
    public int m21993g(int i, int i2) {
        return this.f4132b.getResourceId(i, i2);
    }

    /* renamed from: f */
    public CharSequence[] m21996f(int i) {
        return this.f4132b.getTextArray(i);
    }

    /* renamed from: g */
    public boolean m21994g(int i) {
        return this.f4132b.hasValue(i);
    }

    /* renamed from: a */
    public void m22013a() {
        this.f4132b.recycle();
    }
}
