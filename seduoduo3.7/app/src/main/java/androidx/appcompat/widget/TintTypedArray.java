package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.Nullable;
import androidx.annotation.StyleableRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;

/* loaded from: classes.dex */
public class TintTypedArray {

    /* renamed from: a */
    public final Context f1353a;

    /* renamed from: b */
    public final TypedArray f1354b;

    /* renamed from: c */
    public TypedValue f1355c;

    public TintTypedArray(Context context, TypedArray typedArray) {
        this.f1353a = context;
        this.f1354b = typedArray;
    }

    /* renamed from: a */
    public static TintTypedArray m41680a(Context context, AttributeSet attributeSet, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: b */
    public Drawable m41677b(int i) {
        int resourceId;
        if (!this.f1354b.hasValue(i) || (resourceId = this.f1354b.getResourceId(i, 0)) == 0) {
            return this.f1354b.getDrawable(i);
        }
        return AppCompatResources.m42475c(this.f1353a, resourceId);
    }

    /* renamed from: c */
    public Drawable m41674c(int i) {
        int resourceId;
        if (!this.f1354b.hasValue(i) || (resourceId = this.f1354b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return AppCompatDrawableManager.m42055b().m42057a(this.f1353a, resourceId, true);
    }

    /* renamed from: d */
    public String m41672d(int i) {
        return this.f1354b.getString(i);
    }

    /* renamed from: e */
    public CharSequence m41670e(int i) {
        return this.f1354b.getText(i);
    }

    /* renamed from: f */
    public int m41667f(int i, int i2) {
        return this.f1354b.getLayoutDimension(i, i2);
    }

    /* renamed from: g */
    public int m41665g(int i, int i2) {
        return this.f1354b.getResourceId(i, i2);
    }

    /* renamed from: a */
    public static TintTypedArray m41679a(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* renamed from: d */
    public int m41671d(int i, int i2) {
        return this.f1354b.getInt(i, i2);
    }

    /* renamed from: e */
    public int m41669e(int i, int i2) {
        return this.f1354b.getInteger(i, i2);
    }

    /* renamed from: f */
    public CharSequence[] m41668f(int i) {
        return this.f1354b.getTextArray(i);
    }

    /* renamed from: g */
    public boolean m41666g(int i) {
        return this.f1354b.hasValue(i);
    }

    /* renamed from: a */
    public static TintTypedArray m41681a(Context context, int i, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(i, iArr));
    }

    /* renamed from: c */
    public int m41673c(int i, int i2) {
        return this.f1354b.getDimensionPixelSize(i, i2);
    }

    /* renamed from: a */
    public TypedArray m41687a() {
        return this.f1354b;
    }

    /* renamed from: b */
    public float m41676b(int i, float f) {
        return this.f1354b.getFloat(i, f);
    }

    @Nullable
    /* renamed from: a */
    public Typeface m41683a(@StyleableRes int i, int i2, @Nullable ResourcesCompat.FontCallback fontCallback) {
        int resourceId = this.f1354b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1355c == null) {
            this.f1355c = new TypedValue();
        }
        return ResourcesCompat.m40080a(this.f1353a, resourceId, this.f1355c, i2, fontCallback);
    }

    /* renamed from: b */
    public int m41675b(int i, int i2) {
        return this.f1354b.getDimensionPixelOffset(i, i2);
    }

    /* renamed from: b */
    public void m41678b() {
        this.f1354b.recycle();
    }

    /* renamed from: a */
    public boolean m41682a(int i, boolean z) {
        return this.f1354b.getBoolean(i, z);
    }

    /* renamed from: a */
    public int m41684a(int i, int i2) {
        return this.f1354b.getColor(i, i2);
    }

    /* renamed from: a */
    public ColorStateList m41686a(int i) {
        int resourceId;
        ColorStateList b;
        return (!this.f1354b.hasValue(i) || (resourceId = this.f1354b.getResourceId(i, 0)) == 0 || (b = AppCompatResources.m42476b(this.f1353a, resourceId)) == null) ? this.f1354b.getColorStateList(i) : b;
    }

    /* renamed from: a */
    public float m41685a(int i, float f) {
        return this.f1354b.getDimension(i, f);
    }
}
