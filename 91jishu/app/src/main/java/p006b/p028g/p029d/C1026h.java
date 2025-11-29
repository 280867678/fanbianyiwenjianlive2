package p006b.p028g.p029d;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: b.g.d.h */
/* loaded from: classes.dex */
public class C1026h extends C1025g {
    @Override // p006b.p028g.p029d.C1025g
    /* renamed from: l */
    protected Typeface mo21975l(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f5526g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f5532m.invoke(null, newInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p006b.p028g.p029d.C1025g
    /* renamed from: x */
    protected Method mo21974x(Class<?> cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), String.class, cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
