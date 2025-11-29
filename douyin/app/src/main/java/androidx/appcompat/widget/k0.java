package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.ref.WeakReference;

/* compiled from: VectorEnabledTintResources.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class k0 extends Resources {

    /* renamed from: b  reason: collision with root package name */
    private static boolean f270b = false;

    /* renamed from: c  reason: collision with root package name */
    public static final int f271c = 20;

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f272a;

    public k0(@NonNull Context context, @NonNull Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f272a = new WeakReference<>(context);
    }

    public static boolean b() {
        return a() && Build.VERSION.SDK_INT <= 20;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Drawable a(int i) {
        return super.getDrawable(i);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Context context = this.f272a.get();
        if (context != null) {
            return v.a().a(context, this, i);
        }
        return super.getDrawable(i);
    }

    public static void a(boolean z) {
        f270b = z;
    }

    public static boolean a() {
        return f270b;
    }
}
