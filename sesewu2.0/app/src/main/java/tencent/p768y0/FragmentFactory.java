package tencent.p768y0;

import tencent.p583s1.outline;
import tencent.p643u.SimpleArrayMap;
import tencent.p768y0.Fragment;

/* renamed from: tencent.y0.x */
/* loaded from: classes.dex */
public class FragmentFactory {

    /* renamed from: a */
    public static final SimpleArrayMap<ClassLoader, SimpleArrayMap<String, Class<?>>> f26139a = new SimpleArrayMap<>();

    /* renamed from: b */
    public static Class<?> m833b(ClassLoader classLoader, String str) {
        SimpleArrayMap<ClassLoader, SimpleArrayMap<String, Class<?>>> hVar = f26139a;
        SimpleArrayMap<String, Class<?>> orDefault = hVar.getOrDefault(classLoader, null);
        if (orDefault == null) {
            orDefault = new SimpleArrayMap<>();
            hVar.put(classLoader, orDefault);
        }
        Class<?> orDefault2 = orDefault.getOrDefault(str, null);
        if (orDefault2 != null) {
            return orDefault2;
        }
        Class<?> cls = Class.forName(str, false, classLoader);
        orDefault.put(str, cls);
        return cls;
    }

    /* renamed from: c */
    public static Class<? extends Fragment> m832c(ClassLoader classLoader, String str) {
        try {
            return m833b(classLoader, str);
        } catch (ClassCastException e) {
            throw new Fragment.C6894c(outline.m3661E("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new Fragment.C6894c(outline.m3661E("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    /* renamed from: a */
    public Fragment mo834a(ClassLoader classLoader, String str) {
        throw null;
    }
}
