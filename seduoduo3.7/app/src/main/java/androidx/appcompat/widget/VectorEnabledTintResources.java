package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class VectorEnabledTintResources extends Resources {

    /* renamed from: a */
    public static boolean f1440a;

    /* renamed from: b */
    public final WeakReference<Context> f1441b;

    public VectorEnabledTintResources(@NonNull Context context, @NonNull Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f1441b = new WeakReference<>(context);
    }

    /* renamed from: b */
    public static boolean m41573b() {
        return m41575a() && Build.VERSION.SDK_INT <= 20;
    }

    /* renamed from: a */
    public final Drawable m41574a(int i) {
        return super.getDrawable(i);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Context context = this.f1441b.get();
        if (context != null) {
            return ResourceManagerInternal.m41828a().m41817a(context, this, i);
        }
        return super.getDrawable(i);
    }

    /* renamed from: a */
    public static boolean m41575a() {
        return f1440a;
    }
}
