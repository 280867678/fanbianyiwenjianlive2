package androidx.core.graphics;

import android.graphics.Typeface;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(28)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.graphics.k */
/* loaded from: classes.dex */
public class TypefaceCompatApi28Impl extends TypefaceCompatApi26Impl {

    /* renamed from: h */
    private static final String f3483h = "createFromFamiliesWithDefault";

    /* renamed from: i */
    private static final int f3484i = -1;

    /* renamed from: j */
    private static final String f3485j = "sans-serif";

    @Override // androidx.core.graphics.TypefaceCompatApi26Impl
    /* renamed from: a */
    protected Typeface mo35608a(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f3476a, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f3482g.invoke(null, newInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatApi26Impl
    /* renamed from: f */
    protected Method mo35607f(Class cls) throws NoSuchMethodException {
        Method declaredMethod = Typeface.class.getDeclaredMethod(f3483h, Array.newInstance(cls, 1).getClass(), String.class, Integer.TYPE, Integer.TYPE);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
