package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.f0 */
/* loaded from: classes.dex */
public class C0239f0 extends C0293y {

    /* renamed from: b */
    private final WeakReference<Context> f1143b;

    public C0239f0(Context context, Resources resources) {
        super(resources);
        this.f1143b = new WeakReference<>(context);
    }

    @Override // androidx.appcompat.widget.C0293y, android.content.res.Resources
    public Drawable getDrawable(int i) {
        Drawable drawable = super.getDrawable(i);
        Context context = this.f1143b.get();
        if (drawable != null && context != null) {
            C0286x.m25471h().m25455x(context, i, drawable);
        }
        return drawable;
    }
}
