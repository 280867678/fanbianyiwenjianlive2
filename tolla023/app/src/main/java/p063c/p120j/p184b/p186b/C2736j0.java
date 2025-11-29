package p063c.p120j.p184b.p186b;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;

/* renamed from: c.j.b.b.j0 */
/* loaded from: classes.dex */
final class C2736j0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T[] m17249a(Object[] objArr, int i, int i2, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i, i2, tArr.getClass());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static <T> T[] m17248b(T[] tArr, int i) {
        return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static <K, V> Map<K, V> m17247c() {
        return C2727j.m17274f();
    }
}
