package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* renamed from: android.support.v7.widget.bp */
/* loaded from: classes.dex */
class TintResources extends ResourcesWrapper {

    /* renamed from: a */
    private final WeakReference<Context> f4130a;

    public TintResources(Context context, Resources resources) {
        super(resources);
        this.f4130a = new WeakReference<>(context);
    }

    @Override // android.support.p036v7.widget.ResourcesWrapper, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = super.getDrawable(i);
        Context context = this.f4130a.get();
        if (!(drawable == null || context == null)) {
            AppCompatDrawableManager.m21780a();
            AppCompatDrawableManager.m21774a(context, i, drawable);
        }
        return drawable;
    }
}
