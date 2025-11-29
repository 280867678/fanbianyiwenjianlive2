package a.b.i;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class u0 extends ContextWrapper {

    /* renamed from: b  reason: collision with root package name */
    public static final Object f461b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static ArrayList<WeakReference<u0>> f462c;

    /* renamed from: a  reason: collision with root package name */
    public final Resources f463a;

    public u0(Context context) {
        super(context);
        int i = c1.f328a;
        this.f463a = new w0(this, context.getResources());
    }

    public static Context a(Context context) {
        boolean z = false;
        if (!(context instanceof u0) && !(context.getResources() instanceof w0)) {
            context.getResources();
            if (Build.VERSION.SDK_INT >= 21) {
                int i = c1.f328a;
            } else {
                z = true;
            }
        }
        if (!z) {
            return context;
        }
        synchronized (f461b) {
            ArrayList<WeakReference<u0>> arrayList = f462c;
            if (arrayList == null) {
                f462c = new ArrayList<>();
            } else {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    WeakReference<u0> weakReference = f462c.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f462c.remove(size);
                    }
                }
                for (int size2 = f462c.size() - 1; size2 >= 0; size2--) {
                    WeakReference<u0> weakReference2 = f462c.get(size2);
                    u0 u0Var = weakReference2 != null ? weakReference2.get() : null;
                    if (u0Var != null && u0Var.getBaseContext() == context) {
                        return u0Var;
                    }
                }
            }
            u0 u0Var2 = new u0(context);
            f462c.add(new WeakReference<>(u0Var2));
            return u0Var2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f463a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f463a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        return super.getTheme();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
    }
}
