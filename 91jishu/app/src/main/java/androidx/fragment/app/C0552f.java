package androidx.fragment.app;

import androidx.fragment.app.Fragment;
import p006b.p020d.C0939g;

/* renamed from: androidx.fragment.app.f */
/* loaded from: classes.dex */
public class C0552f {

    /* renamed from: a */
    private static final C0939g<String, Class<?>> f3082a = new C0939g<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m24266b(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(m24265c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: c */
    private static Class<?> m24265c(ClassLoader classLoader, String str) {
        C0939g<String, Class<?>> c0939g = f3082a;
        Class<?> cls = c0939g.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            c0939g.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    /* renamed from: d */
    public static Class<? extends Fragment> m24264d(ClassLoader classLoader, String str) {
        try {
            return m24265c(classLoader, str);
        } catch (ClassCastException e) {
            throw new Fragment.C0530e("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e);
        } catch (ClassNotFoundException e2) {
            throw new Fragment.C0530e("Unable to instantiate fragment " + str + ": make sure class name exists", e2);
        }
    }

    /* renamed from: a */
    public Fragment mo24126a(ClassLoader classLoader, String str) {
        throw null;
    }
}
