package b.b.a.a.n;

import a.h.b.g;
import a.h.j.m;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import b.b.a.a.a;
import b.b.a.a.x.j;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f2147a;

    /* renamed from: b  reason: collision with root package name */
    public final ColorStateList f2148b;

    /* renamed from: c  reason: collision with root package name */
    public final ColorStateList f2149c;

    /* renamed from: d  reason: collision with root package name */
    public final ColorStateList f2150d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2151e;

    /* renamed from: f  reason: collision with root package name */
    public final j f2152f;

    public b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, j jVar, Rect rect) {
        g.e(rect.left);
        g.e(rect.top);
        g.e(rect.right);
        g.e(rect.bottom);
        this.f2147a = rect;
        this.f2148b = colorStateList2;
        this.f2149c = colorStateList;
        this.f2150d = colorStateList3;
        this.f2151e = i;
        this.f2152f = jVar;
    }

    public static b a(Context context, int i) {
        if (i != 0) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, b.b.a.a.b.n);
            Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
            ColorStateList w = a.w(context, obtainStyledAttributes, 4);
            ColorStateList w2 = a.w(context, obtainStyledAttributes, 9);
            ColorStateList w3 = a.w(context, obtainStyledAttributes, 7);
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
            j a2 = j.a(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0), new b.b.a.a.x.a(0)).a();
            obtainStyledAttributes.recycle();
            return new b(w, w2, w3, dimensionPixelSize, a2, rect);
        }
        throw new IllegalArgumentException("Cannot create a CalendarItemStyle with a styleResId of 0");
    }

    public void b(TextView textView) {
        b.b.a.a.x.g gVar = new b.b.a.a.x.g();
        b.b.a.a.x.g gVar2 = new b.b.a.a.x.g();
        gVar.setShapeAppearanceModel(this.f2152f);
        gVar2.setShapeAppearanceModel(this.f2152f);
        gVar.p(this.f2149c);
        gVar.s(this.f2151e, this.f2150d);
        textView.setTextColor(this.f2148b);
        Drawable rippleDrawable = Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(this.f2148b.withAlpha(30), gVar, gVar2) : gVar;
        Rect rect = this.f2147a;
        InsetDrawable insetDrawable = new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap<View, String> weakHashMap = m.f910a;
        textView.setBackground(insetDrawable);
    }
}
