package g.f;

import g.i.b.d;
import g.j.j;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: _Arrays.kt */
/* loaded from: classes2.dex */
public class e extends d {
    public static final boolean a(byte[] bArr, byte b2) {
        d.b(bArr, "$this$contains");
        return b(bArr, b2) >= 0;
    }

    public static final int b(byte[] bArr, byte b2) {
        d.b(bArr, "$this$indexOf");
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (b2 == bArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final int c(byte[] bArr, byte b2) {
        d.b(bArr, "$this$lastIndexOf");
        for (int length = bArr.length - 1; length >= 0; length--) {
            if (b2 == bArr[length]) {
                return length;
            }
        }
        return -1;
    }

    public static final char a(char[] cArr) {
        d.b(cArr, "$this$single");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return cArr[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }

    public static final <T> T b(T[] tArr) {
        d.b(tArr, "$this$singleOrNull");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static final <T> Set<T> c(T[] tArr) {
        d.b(tArr, "$this$toSet");
        int length = tArr.length;
        if (length == 0) {
            return y.a();
        }
        if (length == 1) {
            return x.a(tArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(w.a(tArr.length));
        a(tArr, linkedHashSet);
        return linkedHashSet;
    }

    public static final List<Byte> a(byte[] bArr, j jVar) {
        d.b(bArr, "$this$slice");
        d.b(jVar, "indices");
        return jVar.isEmpty() ? i.a() : d.a(d.a(bArr, jVar.e().intValue(), jVar.d().intValue() + 1));
    }

    public static final <T, C extends Collection<? super T>> C a(T[] tArr, C c2) {
        d.b(tArr, "$this$toCollection");
        d.b(c2, "destination");
        for (T t : tArr) {
            c2.add(t);
        }
        return c2;
    }
}
