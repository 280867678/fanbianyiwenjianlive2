package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.widget.d0 */
/* loaded from: classes.dex */
public class C0235d0 extends ContextWrapper {

    /* renamed from: a */
    private static final Object f1123a = new Object();

    /* renamed from: b */
    private static ArrayList<WeakReference<C0235d0>> f1124b;

    /* renamed from: c */
    private final Resources f1125c;

    /* renamed from: d */
    private final Resources.Theme f1126d;

    private C0235d0(Context context) {
        super(context);
        if (!C0256l0.m25647b()) {
            this.f1125c = new C0239f0(this, context.getResources());
            this.f1126d = null;
            return;
        }
        C0256l0 c0256l0 = new C0256l0(this, context.getResources());
        this.f1125c = c0256l0;
        Resources.Theme newTheme = c0256l0.newTheme();
        this.f1126d = newTheme;
        newTheme.setTo(context.getTheme());
    }

    /* renamed from: a */
    private static boolean m25759a(Context context) {
        if ((context instanceof C0235d0) || (context.getResources() instanceof C0239f0) || (context.getResources() instanceof C0256l0)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || C0256l0.m25647b();
    }

    /* renamed from: b */
    public static Context m25758b(Context context) {
        if (m25759a(context)) {
            synchronized (f1123a) {
                ArrayList<WeakReference<C0235d0>> arrayList = f1124b;
                if (arrayList == null) {
                    f1124b = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<C0235d0> weakReference = f1124b.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f1124b.remove(size);
                        }
                    }
                    for (int size2 = f1124b.size() - 1; size2 >= 0; size2--) {
                        WeakReference<C0235d0> weakReference2 = f1124b.get(size2);
                        C0235d0 c0235d0 = weakReference2 != null ? weakReference2.get() : null;
                        if (c0235d0 != null && c0235d0.getBaseContext() == context) {
                            return c0235d0;
                        }
                    }
                }
                C0235d0 c0235d02 = new C0235d0(context);
                f1124b.add(new WeakReference<>(c0235d02));
                return c0235d02;
            }
        }
        return context;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1125c.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1125c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1126d;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.f1126d;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }
}
