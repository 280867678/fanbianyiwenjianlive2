package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.ref.WeakReference;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.ak */
/* loaded from: classes.dex */
public class VectorEnabledTintResources extends Resources {

    /* renamed from: a */
    public static final int f1528a = 20;

    /* renamed from: b */
    private static boolean f1529b;

    /* renamed from: c */
    private final WeakReference<Context> f1530c;

    /* renamed from: a */
    public static boolean m37744a() {
        return m37741b() && Build.VERSION.SDK_INT <= 20;
    }

    public VectorEnabledTintResources(@NonNull Context context, @NonNull Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f1530c = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Context context = this.f1530c.get();
        if (context != null) {
            return ResourceManagerInternal.m37468a().m37457a(context, this, i);
        }
        return super.getDrawable(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Drawable m37743a(int i) {
        return super.getDrawable(i);
    }

    /* renamed from: a */
    public static void m37742a(boolean z) {
        f1529b = z;
    }

    /* renamed from: b */
    public static boolean m37741b() {
        return f1529b;
    }
}
