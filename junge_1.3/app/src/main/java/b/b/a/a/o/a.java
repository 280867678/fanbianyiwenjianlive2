package b.b.a.a.o;

import android.content.Context;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2206a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2207b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2208c;

    /* renamed from: d  reason: collision with root package name */
    public final float f2209d;

    public a(Context context) {
        this.f2206a = b.b.a.a.a.L(context, R.attr.elevationOverlayEnabled, false);
        this.f2207b = b.b.a.a.a.u(context, R.attr.elevationOverlayColor, 0);
        this.f2208c = b.b.a.a.a.u(context, R.attr.colorSurface, 0);
        this.f2209d = context.getResources().getDisplayMetrics().density;
    }
}
