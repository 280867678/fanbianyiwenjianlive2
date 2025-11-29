package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.ref.WeakReference;

/* renamed from: android.support.v7.widget.bv */
/* loaded from: classes.dex */
public class VectorEnabledTintResources extends Resources {

    /* renamed from: a */
    private static boolean f4176a = false;

    /* renamed from: b */
    private final WeakReference<Context> f4177b;

    /* renamed from: a */
    public static boolean m21932a() {
        return m21930b() && Build.VERSION.SDK_INT <= 20;
    }

    public VectorEnabledTintResources(Context context, Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f4177b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Context context = this.f4177b.get();
        if (context != null) {
            return AppCompatDrawableManager.m21780a().m21769a(context, this, i);
        }
        return super.getDrawable(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Drawable m21931a(int i) {
        return super.getDrawable(i);
    }

    /* renamed from: b */
    public static boolean m21930b() {
        return f4176a;
    }
}
