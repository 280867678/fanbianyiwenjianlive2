package android.support.p036v7.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: android.support.v7.widget.bn */
/* loaded from: classes.dex */
public class TintContextWrapper extends ContextWrapper {

    /* renamed from: a */
    private static final Object f4122a = new Object();

    /* renamed from: b */
    private static ArrayList<WeakReference<TintContextWrapper>> f4123b;

    /* renamed from: c */
    private final Resources f4124c;

    /* renamed from: d */
    private final Resources.Theme f4125d;

    /* renamed from: a */
    public static Context m22016a(Context context) {
        if (!m22015b(context)) {
            return context;
        }
        synchronized (f4122a) {
            if (f4123b == null) {
                f4123b = new ArrayList<>();
            } else {
                for (int size = f4123b.size() - 1; size >= 0; size--) {
                    WeakReference<TintContextWrapper> weakReference = f4123b.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f4123b.remove(size);
                    }
                }
                for (int size2 = f4123b.size() - 1; size2 >= 0; size2--) {
                    WeakReference<TintContextWrapper> weakReference2 = f4123b.get(size2);
                    TintContextWrapper bnVar = weakReference2 != null ? weakReference2.get() : null;
                    if (bnVar != null && bnVar.getBaseContext() == context) {
                        return bnVar;
                    }
                }
            }
            TintContextWrapper bnVar2 = new TintContextWrapper(context);
            f4123b.add(new WeakReference<>(bnVar2));
            return bnVar2;
        }
    }

    /* renamed from: b */
    private static boolean m22015b(Context context) {
        if ((context instanceof TintContextWrapper) || (context.getResources() instanceof TintResources) || (context.getResources() instanceof VectorEnabledTintResources)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || VectorEnabledTintResources.m21932a();
    }

    private TintContextWrapper(Context context) {
        super(context);
        if (VectorEnabledTintResources.m21932a()) {
            this.f4124c = new VectorEnabledTintResources(this, context.getResources());
            this.f4125d = this.f4124c.newTheme();
            this.f4125d.setTo(context.getTheme());
            return;
        }
        this.f4124c = new TintResources(this, context.getResources());
        this.f4125d = null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f4125d;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.f4125d;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f4124c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f4124c.getAssets();
    }
}
