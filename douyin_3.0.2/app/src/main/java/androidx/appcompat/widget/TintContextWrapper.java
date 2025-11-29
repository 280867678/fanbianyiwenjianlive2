package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.ac */
/* loaded from: classes.dex */
public class TintContextWrapper extends ContextWrapper {

    /* renamed from: a */
    private static final Object f1465a = new Object();

    /* renamed from: b */
    private static ArrayList<WeakReference<TintContextWrapper>> f1466b;

    /* renamed from: c */
    private final Resources f1467c;

    /* renamed from: d */
    private final Resources.Theme f1468d;

    /* renamed from: a */
    public static Context m37801a(@NonNull Context context) {
        if (!m37800b(context)) {
            return context;
        }
        synchronized (f1465a) {
            if (f1466b == null) {
                f1466b = new ArrayList<>();
            } else {
                for (int size = f1466b.size() - 1; size >= 0; size--) {
                    WeakReference<TintContextWrapper> weakReference = f1466b.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f1466b.remove(size);
                    }
                }
                for (int size2 = f1466b.size() - 1; size2 >= 0; size2--) {
                    WeakReference<TintContextWrapper> weakReference2 = f1466b.get(size2);
                    TintContextWrapper acVar = weakReference2 != null ? weakReference2.get() : null;
                    if (acVar != null && acVar.getBaseContext() == context) {
                        return acVar;
                    }
                }
            }
            TintContextWrapper acVar2 = new TintContextWrapper(context);
            f1466b.add(new WeakReference<>(acVar2));
            return acVar2;
        }
    }

    /* renamed from: b */
    private static boolean m37800b(@NonNull Context context) {
        if ((context instanceof TintContextWrapper) || (context.getResources() instanceof TintResources) || (context.getResources() instanceof VectorEnabledTintResources)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || VectorEnabledTintResources.m37744a();
    }

    private TintContextWrapper(@NonNull Context context) {
        super(context);
        if (VectorEnabledTintResources.m37744a()) {
            this.f1467c = new VectorEnabledTintResources(this, context.getResources());
            this.f1468d = this.f1467c.newTheme();
            this.f1468d.setTo(context.getTheme());
            return;
        }
        this.f1467c = new TintResources(this, context.getResources());
        this.f1468d = null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1468d;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.f1468d;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1467c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1467c.getAssets();
    }
}
