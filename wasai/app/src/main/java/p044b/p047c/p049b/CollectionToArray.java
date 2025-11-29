package p044b.p047c.p049b;

import com.zhihu.matisse.filter.Filter;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: b.c.b.a */
/* loaded from: classes.dex */
public class CollectionToArray {

    /* renamed from: a */
    private static final Object[] f4364a = new Object[0];

    /* renamed from: a */
    public static Object[] m21625a(Collection<?> collection) {
        int size = collection.size();
        if (size == 0) {
            return f4364a;
        }
        Object[] objArr = new Object[size];
        Iterator<?> it2 = collection.iterator();
        for (int i = 0; i < size; i++) {
            if (!it2.hasNext()) {
                return Arrays.copyOf(objArr, i);
            }
            objArr[i] = it2.next();
        }
        return it2.hasNext() ? m21623a(objArr, it2) : objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T, E> T[] m21624a(Collection<E> collection, T[] tArr) {
        int size = collection.size();
        T[] tArr2 = tArr.length >= size ? tArr : (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        Iterator<E> it2 = collection.iterator();
        for (int i = 0; i < tArr2.length; i++) {
            if (it2.hasNext()) {
                tArr2[i] = it2.next();
            } else if (tArr != tArr2) {
                return (T[]) Arrays.copyOf(tArr2, i);
            } else {
                tArr2[i] = null;
                return tArr2;
            }
        }
        return it2.hasNext() ? (T[]) m21623a((Object[]) tArr2, (Iterator<?>) it2) : tArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static <T> T[] m21623a(T[] tArr, Iterator<?> it2) {
        int length = tArr.length;
        while (it2.hasNext()) {
            int length2 = tArr.length;
            if (length == length2) {
                int i = ((length2 / 2) + 1) * 3;
                if (i <= length2) {
                    if (length2 != Integer.MAX_VALUE) {
                        i = Filter.MAX;
                    } else {
                        throw new OutOfMemoryError("Required array size too large");
                    }
                }
                tArr = (T[]) Arrays.copyOf(tArr, i);
            }
            length++;
            tArr[length] = it2.next();
        }
        return length == tArr.length ? tArr : (T[]) Arrays.copyOf(tArr, length);
    }
}
