package cd;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import java.lang.ref.WeakReference;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̖̙̖̙̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22579 extends Resources {

    /* renamed from: ̖̖̖̖̗̙̗  reason: not valid java name and contains not printable characters */
    public static final int f68449 = 20;

    /* renamed from: ̖̖̙̙̙̙̙  reason: not valid java name and contains not printable characters */
    private final WeakReference<Context> f68450;

    /* renamed from: ̗̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    public static boolean m72959() {
        return AbstractC22981.m73442() && Build.VERSION.SDK_INT <= 20;
    }

    public C22579(@AbstractC22905 Context context, @AbstractC22905 Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f68450 = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Context context = this.f68450.get();
        if (context != null) {
            return C22666.m73003().m69246(context, this, i);
        }
        return super.getDrawable(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̖̖̙̗  reason: not valid java name and contains not printable characters */
    public final Drawable m72960(int i) {
        return super.getDrawable(i);
    }
}
