package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class TintResources extends ResourcesWrapper {

    /* renamed from: b */
    public final WeakReference<Context> f1352b;

    public TintResources(@NonNull Context context, @NonNull Resources resources) {
        super(resources);
        this.f1352b = new WeakReference<>(context);
    }

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = super.getDrawable(i);
        Context context = this.f1352b.get();
        if (!(drawable == null || context == null)) {
            ResourceManagerInternal.m41828a().m41822a(context, i, drawable);
        }
        return drawable;
    }
}
