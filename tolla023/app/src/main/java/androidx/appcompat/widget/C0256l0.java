package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.ref.WeakReference;

/* renamed from: androidx.appcompat.widget.l0 */
/* loaded from: classes.dex */
public class C0256l0 extends Resources {

    /* renamed from: a */
    private static boolean f1213a = false;

    /* renamed from: b */
    private final WeakReference<Context> f1214b;

    public C0256l0(Context context, Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f1214b = new WeakReference<>(context);
    }

    /* renamed from: a */
    public static boolean m26683a() {
        return f1213a;
    }

    /* renamed from: b */
    public static boolean m26682b() {
        return m26683a() && Build.VERSION.SDK_INT <= 20;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final Drawable m26681c(int i) {
        return super.getDrawable(i);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) {
        Context context = this.f1214b.get();
        return context != null ? C0286x.m26506h().m26494t(context, this, i) : super.getDrawable(i);
    }
}
