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
import androidx.appcompat.a.a.a;
import androidx.core.content.res.f;

/* compiled from: TintTypedArray.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class f0 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f246a;

    /* renamed from: b  reason: collision with root package name */
    private final TypedArray f247b;

    /* renamed from: c  reason: collision with root package name */
    private TypedValue f248c;

    private f0(Context context, TypedArray typedArray) {
        this.f246a = context;
        this.f247b = typedArray;
    }

    public static f0 a(Context context, AttributeSet attributeSet, int[] iArr) {
        return new f0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public Drawable b(int i) {
        int resourceId;
        if (!this.f247b.hasValue(i) || (resourceId = this.f247b.getResourceId(i, 0)) == 0) {
            return this.f247b.getDrawable(i);
        }
        return a.c(this.f246a, resourceId);
    }

    public Drawable c(int i) {
        int resourceId;
        if (!this.f247b.hasValue(i) || (resourceId = this.f247b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return f.b().a(this.f246a, resourceId, true);
    }

    public int d(int i) {
        return this.f247b.getIndex(i);
    }

    public TypedArray e() {
        return this.f247b;
    }

    public int f() {
        return this.f247b.length();
    }

    public CharSequence g(int i) {
        return this.f247b.getText(i);
    }

    public CharSequence[] h(int i) {
        return this.f247b.getTextArray(i);
    }

    public int i(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f247b.getType(i);
        }
        if (this.f248c == null) {
            this.f248c = new TypedValue();
        }
        this.f247b.getValue(i, this.f248c);
        return this.f248c.type;
    }

    public boolean j(int i) {
        return this.f247b.hasValue(i);
    }

    public TypedValue k(int i) {
        return this.f247b.peekValue(i);
    }

    public static f0 a(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new f0(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public Resources d() {
        return this.f247b.getResources();
    }

    public String e(int i) {
        return this.f247b.getNonResourceString(i);
    }

    public String f(int i) {
        return this.f247b.getString(i);
    }

    public int g(int i, int i2) {
        return this.f247b.getResourceId(i, i2);
    }

    public int d(int i, int i2) {
        return this.f247b.getInt(i, i2);
    }

    public int e(int i, int i2) {
        return this.f247b.getInteger(i, i2);
    }

    public int f(int i, int i2) {
        return this.f247b.getLayoutDimension(i, i2);
    }

    public void g() {
        this.f247b.recycle();
    }

    public static f0 a(Context context, int i, int[] iArr) {
        return new f0(context, context.obtainStyledAttributes(i, iArr));
    }

    public int c(int i, int i2) {
        return this.f247b.getDimensionPixelSize(i, i2);
    }

    @Nullable
    public Typeface a(@StyleableRes int i, int i2, @Nullable f.a aVar) {
        int resourceId = this.f247b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f248c == null) {
            this.f248c = new TypedValue();
        }
        return f.a(this.f246a, resourceId, this.f248c, i2, aVar);
    }

    public int b() {
        return this.f247b.getIndexCount();
    }

    public String c() {
        return this.f247b.getPositionDescription();
    }

    public float b(int i, float f) {
        return this.f247b.getFloat(i, f);
    }

    public int b(int i, int i2) {
        return this.f247b.getDimensionPixelOffset(i, i2);
    }

    public boolean a(int i, boolean z) {
        return this.f247b.getBoolean(i, z);
    }

    public int a(int i, int i2) {
        return this.f247b.getColor(i, i2);
    }

    public ColorStateList a(int i) {
        int resourceId;
        ColorStateList b2;
        return (!this.f247b.hasValue(i) || (resourceId = this.f247b.getResourceId(i, 0)) == 0 || (b2 = a.b(this.f246a, resourceId)) == null) ? this.f247b.getColorStateList(i) : b2;
    }

    public float a(int i, float f) {
        return this.f247b.getDimension(i, f);
    }

    public int a(int i, String str) {
        return this.f247b.getLayoutDimension(i, str);
    }

    public float a(int i, int i2, int i3, float f) {
        return this.f247b.getFraction(i, i2, i3, f);
    }

    public boolean a(int i, TypedValue typedValue) {
        return this.f247b.getValue(i, typedValue);
    }

    @RequiresApi(21)
    public int a() {
        return this.f247b.getChangingConfigurations();
    }
}
