package tencent.p241h0;

import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: tencent.h0.f */
/* loaded from: classes.dex */
public class TypefaceCompatApi28Impl extends TypefaceCompatApi26Impl {
    @Override // tencent.p241h0.TypefaceCompatApi26Impl
    /* renamed from: i */
    public Typeface mo8367i(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f10042g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f10048m.invoke(null, newInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // tencent.p241h0.TypefaceCompatApi26Impl
    /* renamed from: o */
    public Method mo8366o(Class<?> cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), String.class, cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
