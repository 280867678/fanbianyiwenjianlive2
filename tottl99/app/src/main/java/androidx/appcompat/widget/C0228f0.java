package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* renamed from: androidx.appcompat.widget.f0 */
/* loaded from: classes.dex */
class C0228f0 extends C0282y {

    /* renamed from: b */
    private final WeakReference<Context> f1143b;

    public C0228f0(Context context, Resources resources) {
        super(resources);
        this.f1143b = new WeakReference<>(context);
    }

    @Override // androidx.appcompat.widget.C0282y, android.content.res.Resources
    public Drawable getDrawable(int i) {
        Drawable drawable = super.getDrawable(i);
        Context context = this.f1143b.get();
        if (drawable != null && context != null) {
            C0275x.m1474h().mo1896x(context, i, drawable);
        }
        return drawable;
    }
}
