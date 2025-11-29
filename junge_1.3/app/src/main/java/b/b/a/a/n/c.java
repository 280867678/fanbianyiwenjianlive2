package b.b.a.a.n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import b.b.a.a.a;
import b.b.a.a.b;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final b f2153a;

    /* renamed from: b  reason: collision with root package name */
    public final b f2154b;

    /* renamed from: c  reason: collision with root package name */
    public final b f2155c;

    /* renamed from: d  reason: collision with root package name */
    public final b f2156d;

    /* renamed from: e  reason: collision with root package name */
    public final b f2157e;

    /* renamed from: f  reason: collision with root package name */
    public final b f2158f;

    /* renamed from: g  reason: collision with root package name */
    public final b f2159g;
    public final Paint h;

    public c(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(a.M(context, R.attr.materialCalendarStyle, f.class.getCanonicalName()), b.m);
        this.f2153a = b.a(context, obtainStyledAttributes.getResourceId(3, 0));
        this.f2159g = b.a(context, obtainStyledAttributes.getResourceId(1, 0));
        this.f2154b = b.a(context, obtainStyledAttributes.getResourceId(2, 0));
        this.f2155c = b.a(context, obtainStyledAttributes.getResourceId(4, 0));
        ColorStateList w = a.w(context, obtainStyledAttributes, 5);
        this.f2156d = b.a(context, obtainStyledAttributes.getResourceId(7, 0));
        this.f2157e = b.a(context, obtainStyledAttributes.getResourceId(6, 0));
        this.f2158f = b.a(context, obtainStyledAttributes.getResourceId(8, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(w.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
