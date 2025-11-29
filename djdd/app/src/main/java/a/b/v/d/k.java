package a.b.v.d;

import a.b.a.l0;
import a.b.a.o0;
import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: TypefaceCompatApi28Impl.java */
@l0(28)
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class k extends j {
    private static final String t = "TypefaceCompatApi28Impl";
    private static final String u = "createFromFamiliesWithDefault";
    private static final int v = -1;
    private static final String w = "sans-serif";

    @Override // a.b.v.d.j
    protected Typeface a(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f365d, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f371j.invoke(null, newInstance, w, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // a.b.v.d.j
    protected Method d(Class cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod(u, Array.newInstance(cls, 1).getClass(), String.class, cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
