package cd;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.support.annotation.RestrictTo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̖̙̖̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22554 extends ContextWrapper {

    /* renamed from: ̖̖̖̖̖̙̙  reason: not valid java name and contains not printable characters */
    private static ArrayList<WeakReference<C22554>> f68397;

    /* renamed from: ̙̙̖̙̙̙̗  reason: not valid java name and contains not printable characters */
    private static final Object f68398 = new Object();
    private final Resources mResources;

    /* renamed from: ̗̖̖̖̙̗̖  reason: not valid java name and contains not printable characters */
    private final Resources.Theme f68399;

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    public static Context m72929(@AbstractC22905 Context context) {
        if (!m72928(context)) {
            return context;
        }
        synchronized (f68398) {
            if (f68397 == null) {
                f68397 = new ArrayList<>();
            } else {
                for (int size = f68397.size() - 1; size >= 0; size--) {
                    WeakReference<C22554> weakReference = f68397.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f68397.remove(size);
                    }
                }
                for (int size2 = f68397.size() - 1; size2 >= 0; size2--) {
                    WeakReference<C22554> weakReference2 = f68397.get(size2);
                    C22554 r2 = weakReference2 != null ? weakReference2.get() : null;
                    if (r2 != null && r2.getBaseContext() == context) {
                        return r2;
                    }
                }
            }
            C22554 r1 = new C22554(context);
            f68397.add(new WeakReference<>(r1));
            return r1;
        }
    }

    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    private static boolean m72928(@AbstractC22905 Context context) {
        if ((context instanceof C22554) || (context.getResources() instanceof C22552) || (context.getResources() instanceof C22579)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || C22579.m72959();
    }

    private C22554(@AbstractC22905 Context context) {
        super(context);
        if (C22579.m72959()) {
            this.mResources = new C22579(this, context.getResources());
            this.f68399 = this.mResources.newTheme();
            this.f68399.setTo(context.getTheme());
            return;
        }
        this.mResources = new C22552(this, context.getResources());
        this.f68399 = null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f68399;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.f68399;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.mResources;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.mResources.getAssets();
    }
}
