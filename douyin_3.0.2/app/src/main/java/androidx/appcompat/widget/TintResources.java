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
    private final WeakReference<Context> f1473a;

    public TintResources(@NonNull Context context, @NonNull Resources resources) {
        super(resources);
        this.f1473a = new WeakReference<>(context);
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = super.getDrawable(i);
        Context context = this.f1473a.get();
        if (!(drawable == null || context == null)) {
            ResourceManagerInternal.m37468a().m37462a(context, i, drawable);
        }
        return drawable;
    }
}
