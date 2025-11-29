package androidx.core.graphics;

import android.graphics.Typeface;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(28)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.graphics.n */
/* loaded from: classes.dex */
public class TypefaceCompatApi28Impl extends TypefaceCompatApi26Impl {

    /* renamed from: h */
    private static final String f4857h = "createFromFamiliesWithDefault";

    /* renamed from: i */
    private static final int f4858i = -1;

    /* renamed from: j */
    private static final String f4859j = "sans-serif";

    @Override // androidx.core.graphics.TypefaceCompatApi26Impl
    /* renamed from: a */
    protected Typeface mo39383a(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f4850a, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f4856g.invoke(null, newInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatApi26Impl
    /* renamed from: f */
    protected Method mo39382f(Class<?> cls) throws NoSuchMethodException {
        Method declaredMethod = Typeface.class.getDeclaredMethod(f4857h, Array.newInstance(cls, 1).getClass(), String.class, Integer.TYPE, Integer.TYPE);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
