package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class TintContextWrapper extends ContextWrapper {

    /* renamed from: a */
    public static final Object f1344a = new Object();

    /* renamed from: b */
    public static ArrayList<WeakReference<TintContextWrapper>> f1345b;

    /* renamed from: c */
    public final Resources f1346c;

    /* renamed from: d */
    public final Resources.Theme f1347d;

    public TintContextWrapper(@NonNull Context context) {
        super(context);
        if (VectorEnabledTintResources.m41573b()) {
            this.f1346c = new VectorEnabledTintResources(this, context.getResources());
            this.f1347d = this.f1346c.newTheme();
            this.f1347d.setTo(context.getTheme());
            return;
        }
        this.f1346c = new TintResources(this, context.getResources());
        this.f1347d = null;
    }

    /* renamed from: a */
    public static boolean m41690a(@NonNull Context context) {
        if ((context instanceof TintContextWrapper) || (context.getResources() instanceof TintResources) || (context.getResources() instanceof VectorEnabledTintResources)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || VectorEnabledTintResources.m41573b();
    }

    /* renamed from: b */
    public static Context m41689b(@NonNull Context context) {
        if (!m41690a(context)) {
            return context;
        }
        synchronized (f1344a) {
            if (f1345b == null) {
                f1345b = new ArrayList<>();
            } else {
                for (int size = f1345b.size() - 1; size >= 0; size--) {
                    WeakReference<TintContextWrapper> weakReference = f1345b.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f1345b.remove(size);
                    }
                }
                for (int size2 = f1345b.size() - 1; size2 >= 0; size2--) {
                    WeakReference<TintContextWrapper> weakReference2 = f1345b.get(size2);
                    TintContextWrapper tintContextWrapper = weakReference2 != null ? weakReference2.get() : null;
                    if (tintContextWrapper != null && tintContextWrapper.getBaseContext() == context) {
                        return tintContextWrapper;
                    }
                }
            }
            TintContextWrapper tintContextWrapper2 = new TintContextWrapper(context);
            f1345b.add(new WeakReference<>(tintContextWrapper2));
            return tintContextWrapper2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1346c.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1346c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1347d;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.f1347d;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }
}
