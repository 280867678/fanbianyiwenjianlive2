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

/* compiled from: TintContextWrapper.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class c0 extends ContextWrapper {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f221c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private static ArrayList<WeakReference<c0>> f222d;

    /* renamed from: a  reason: collision with root package name */
    private final Resources f223a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources.Theme f224b;

    private c0(@NonNull Context context) {
        super(context);
        if (k0.b()) {
            this.f223a = new k0(this, context.getResources());
            this.f224b = this.f223a.newTheme();
            this.f224b.setTo(context.getTheme());
            return;
        }
        this.f223a = new e0(this, context.getResources());
        this.f224b = null;
    }

    private static boolean a(@NonNull Context context) {
        if ((context instanceof c0) || (context.getResources() instanceof e0) || (context.getResources() instanceof k0)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || k0.b();
    }

    public static Context b(@NonNull Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f221c) {
            if (f222d == null) {
                f222d = new ArrayList<>();
            } else {
                for (int size = f222d.size() - 1; size >= 0; size--) {
                    WeakReference<c0> weakReference = f222d.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f222d.remove(size);
                    }
                }
                for (int size2 = f222d.size() - 1; size2 >= 0; size2--) {
                    WeakReference<c0> weakReference2 = f222d.get(size2);
                    c0 c0Var = weakReference2 != null ? weakReference2.get() : null;
                    if (c0Var != null && c0Var.getBaseContext() == context) {
                        return c0Var;
                    }
                }
            }
            c0 c0Var2 = new c0(context);
            f222d.add(new WeakReference<>(c0Var2));
            return c0Var2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f223a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f223a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f224b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.f224b;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }
}
