package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* renamed from: androidx.appcompat.widget.ae */
/* loaded from: classes.dex */
class TintResources extends ResourcesWrapper {

    /* renamed from: a */
    private final WeakReference<Context> f1467a;

    public TintResources(@NonNull Context context, @NonNull Resources resources) {
        super(resources);
        this.f1467a = new WeakReference<>(context);
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = super.getDrawable(i);
        Context context = this.f1467a.get();
        if (!(drawable == null || context == null)) {
            ResourceManagerInternal.m42388a().m42382a(context, i, drawable);
        }
        return drawable;
    }
}
