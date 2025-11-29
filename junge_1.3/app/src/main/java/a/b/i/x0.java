package a.b.i;

import a.b.d.a.a;
import a.h.c.b.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* loaded from: classes.dex */
public class x0 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f489a;

    /* renamed from: b  reason: collision with root package name */
    public final TypedArray f490b;

    /* renamed from: c  reason: collision with root package name */
    public TypedValue f491c;

    public x0(Context context, TypedArray typedArray) {
        this.f489a = context;
        this.f490b = typedArray;
    }

    public static x0 p(Context context, AttributeSet attributeSet, int[] iArr) {
        return new x0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static x0 q(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new x0(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public boolean a(int i, boolean z) {
        return this.f490b.getBoolean(i, z);
    }

    public int b(int i, int i2) {
        return this.f490b.getColor(i, i2);
    }

    public ColorStateList c(int i) {
        int resourceId;
        ColorStateList a2;
        return (!this.f490b.hasValue(i) || (resourceId = this.f490b.getResourceId(i, 0)) == 0 || (a2 = a.a(this.f489a, resourceId)) == null) ? this.f490b.getColorStateList(i) : a2;
    }

    public float d(int i, float f2) {
        return this.f490b.getDimension(i, f2);
    }

    public int e(int i, int i2) {
        return this.f490b.getDimensionPixelOffset(i, i2);
    }

    public int f(int i, int i2) {
        return this.f490b.getDimensionPixelSize(i, i2);
    }

    public Drawable g(int i) {
        int resourceId;
        return (!this.f490b.hasValue(i) || (resourceId = this.f490b.getResourceId(i, 0)) == 0) ? this.f490b.getDrawable(i) : a.b(this.f489a, resourceId);
    }

    public Drawable h(int i) {
        int resourceId;
        Drawable g2;
        if (!this.f490b.hasValue(i) || (resourceId = this.f490b.getResourceId(i, 0)) == 0) {
            return null;
        }
        j a2 = j.a();
        Context context = this.f489a;
        synchronized (a2) {
            g2 = a2.f382a.g(context, resourceId, true);
        }
        return g2;
    }

    public Typeface i(int i, int i2, g.a aVar) {
        int resourceId = this.f490b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f491c == null) {
            this.f491c = new TypedValue();
        }
        Context context = this.f489a;
        TypedValue typedValue = this.f491c;
        if (context.isRestricted()) {
            return null;
        }
        return g.i(context, resourceId, typedValue, i2, aVar, null, true);
    }

    public int j(int i, int i2) {
        return this.f490b.getInt(i, i2);
    }

    public int k(int i, int i2) {
        return this.f490b.getLayoutDimension(i, i2);
    }

    public int l(int i, int i2) {
        return this.f490b.getResourceId(i, i2);
    }

    public String m(int i) {
        return this.f490b.getString(i);
    }

    public CharSequence n(int i) {
        return this.f490b.getText(i);
    }

    public boolean o(int i) {
        return this.f490b.hasValue(i);
    }
}
