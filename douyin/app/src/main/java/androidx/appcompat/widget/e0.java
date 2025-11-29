package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* compiled from: TintResources.java */
/* loaded from: classes.dex */
class e0 extends w {

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<Context> f237b;

    public e0(@NonNull Context context, @NonNull Resources resources) {
        super(resources);
        this.f237b = new WeakReference<>(context);
    }

    @Override // androidx.appcompat.widget.w, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = super.getDrawable(i);
        Context context = this.f237b.get();
        if (!(drawable == null || context == null)) {
            v.a().a(context, i, drawable);
        }
        return drawable;
    }
}
