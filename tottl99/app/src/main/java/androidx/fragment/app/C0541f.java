package androidx.fragment.app;

import androidx.fragment.app.Fragment;
import p006b.p020d.C0921g;

/* renamed from: androidx.fragment.app.f */
/* loaded from: classes.dex */
public class C0541f {

    /* renamed from: a */
    private static final C0921g<String, Class<?>> f3081a = new C0921g<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m2901b(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(m2902c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: c */
    private static Class<?> m2902c(ClassLoader classLoader, String str) {
        C0921g<String, Class<?>> c0921g = f3081a;
        Class<?> cls = c0921g.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            c0921g.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    /* renamed from: d */
    public static Class<? extends Fragment> m2903d(ClassLoader classLoader, String str) {
        try {
            return m2902c(classLoader, str);
        } catch (ClassCastException e) {
            throw new Fragment.C0519e("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e);
        } catch (ClassNotFoundException e2) {
            throw new Fragment.C0519e("Unable to instantiate fragment " + str + ": make sure class name exists", e2);
        }
    }

    /* renamed from: a */
    public Fragment mo3290a(ClassLoader classLoader, String str) {
        throw null;
    }
}
