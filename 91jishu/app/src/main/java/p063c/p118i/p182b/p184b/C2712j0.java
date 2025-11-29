package p063c.p118i.p182b.p184b;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;

/* renamed from: c.i.b.b.j0 */
/* loaded from: classes.dex */
final class C2712j0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T[] m16242a(Object[] objArr, int i, int i2, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i, i2, tArr.getClass());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static <T> T[] m16241b(T[] tArr, int i) {
        return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static <K, V> Map<K, V> m16240c() {
        return C2703j.m16267f();
    }
}
