package cd;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* renamed from: cd.̖̙̖̖̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22552 extends C22656 {

    /* renamed from: ̖̖̙̙̙̙̙  reason: not valid java name and contains not printable characters */
    private final WeakReference<Context> f68393;

    public C22552(@AbstractC22905 Context context, @AbstractC22905 Resources resources) {
        super(resources);
        this.f68393 = new WeakReference<>(context);
    }

    @Override // cd.C22656, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawable = super.getDrawable(i);
        Context context = this.f68393.get();
        if (!(drawable == null || context == null)) {
            C22666.m73003();
            C22666.m69251(context, i, drawable);
        }
        return drawable;
    }
}
