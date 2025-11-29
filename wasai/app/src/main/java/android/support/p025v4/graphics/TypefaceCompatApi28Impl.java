package android.support.p025v4.graphics;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: android.support.v4.graphics.g */
/* loaded from: classes.dex */
public class TypefaceCompatApi28Impl extends TypefaceCompatApi26Impl {
    @Override // android.support.p025v4.graphics.TypefaceCompatApi26Impl
    /* renamed from: a */
    protected Typeface mo24153a(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f2147a, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f2153g.invoke(null, newInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // android.support.p025v4.graphics.TypefaceCompatApi26Impl
    /* renamed from: f */
    protected Method mo24152f(Class cls) throws NoSuchMethodException {
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), String.class, Integer.TYPE, Integer.TYPE);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
