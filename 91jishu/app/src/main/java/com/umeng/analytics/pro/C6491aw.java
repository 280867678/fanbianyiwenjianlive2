package com.umeng.analytics.pro;

import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* renamed from: com.umeng.analytics.pro.aw */
/* loaded from: classes.dex */
public final class C6491aw {

    /* renamed from: a */
    private static final Comparator f26309a = new C6493a();

    /* renamed from: com.umeng.analytics.pro.aw$a */
    /* loaded from: classes.dex */
    private static class C6493a implements Comparator {
        private C6493a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (obj == null && obj2 == null) {
                return 0;
            }
            if (obj == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            return obj instanceof List ? C6491aw.m3866a((List) obj, (List) obj2) : obj instanceof Set ? C6491aw.m3864a((Set) obj, (Set) obj2) : obj instanceof Map ? C6491aw.m3865a((Map) obj, (Map) obj2) : obj instanceof byte[] ? C6491aw.m3860a((byte[]) obj, (byte[]) obj2) : C6491aw.m3872a((Comparable) obj, (Comparable) obj2);
        }
    }

    private C6491aw() {
    }

    /* renamed from: a */
    public static int m3876a(byte b, byte b2) {
        if (b < b2) {
            return -1;
        }
        return b2 < b ? 1 : 0;
    }

    /* renamed from: a */
    public static int m3875a(double d, double d2) {
        if (d < d2) {
            return -1;
        }
        return d2 < d ? 1 : 0;
    }

    /* renamed from: a */
    public static int m3874a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i2 < i ? 1 : 0;
    }

    /* renamed from: a */
    public static int m3873a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j2 < j ? 1 : 0;
    }

    /* renamed from: a */
    public static int m3872a(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    /* renamed from: a */
    public static int m3871a(Object obj, Object obj2) {
        if (obj instanceof Comparable) {
            return m3872a((Comparable) obj, (Comparable) obj2);
        }
        if (obj instanceof List) {
            return m3866a((List) obj, (List) obj2);
        }
        if (obj instanceof Set) {
            return m3864a((Set) obj, (Set) obj2);
        }
        if (obj instanceof Map) {
            return m3865a((Map) obj, (Map) obj2);
        }
        if (obj instanceof byte[]) {
            return m3860a((byte[]) obj, (byte[]) obj2);
        }
        throw new IllegalArgumentException("Cannot compare objects of type " + obj.getClass());
    }

    /* renamed from: a */
    public static int m3870a(String str, String str2) {
        return str.compareTo(str2);
    }

    /* renamed from: a */
    public static int m3867a(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int remaining = byteBuffer.remaining();
        System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), bArr, i, remaining);
        return remaining;
    }

    /* renamed from: a */
    public static int m3866a(List list, List list2) {
        int m3874a = m3874a(list.size(), list2.size());
        if (m3874a != 0) {
            return m3874a;
        }
        for (int i = 0; i < list.size(); i++) {
            int compare = f26309a.compare(list.get(i), list2.get(i));
            if (compare != 0) {
                return compare;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m3865a(Map map, Map map2) {
        int m3874a = m3874a(map.size(), map2.size());
        if (m3874a != 0) {
            return m3874a;
        }
        Comparator comparator = f26309a;
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        Iterator it = treeMap.entrySet().iterator();
        TreeMap treeMap2 = new TreeMap(comparator);
        treeMap2.putAll(map2);
        Iterator it2 = treeMap2.entrySet().iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            Comparator comparator2 = f26309a;
            int compare = comparator2.compare(entry.getKey(), entry2.getKey());
            if (compare != 0) {
                return compare;
            }
            int compare2 = comparator2.compare(entry.getValue(), entry2.getValue());
            if (compare2 != 0) {
                return compare2;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m3864a(Set set, Set set2) {
        int m3874a = m3874a(set.size(), set2.size());
        if (m3874a != 0) {
            return m3874a;
        }
        Comparator comparator = f26309a;
        TreeSet treeSet = new TreeSet(comparator);
        treeSet.addAll(set);
        TreeSet treeSet2 = new TreeSet(comparator);
        treeSet2.addAll(set2);
        Iterator it = treeSet.iterator();
        Iterator it2 = treeSet2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            int compare = f26309a.compare(it.next(), it2.next());
            if (compare != 0) {
                return compare;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m3863a(short s, short s2) {
        if (s < s2) {
            return -1;
        }
        return s2 < s ? 1 : 0;
    }

    /* renamed from: a */
    public static int m3862a(boolean z, boolean z2) {
        return Boolean.valueOf(z).compareTo(Boolean.valueOf(z2));
    }

    /* renamed from: a */
    public static int m3860a(byte[] bArr, byte[] bArr2) {
        int m3874a = m3874a(bArr.length, bArr2.length);
        if (m3874a != 0) {
            return m3874a;
        }
        for (int i = 0; i < bArr.length; i++) {
            int m3876a = m3876a(bArr[i], bArr2[i]);
            if (m3876a != 0) {
                return m3876a;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static String m3877a(byte b) {
        return Integer.toHexString((b | 256) & 511).toUpperCase().substring(1);
    }

    /* renamed from: a */
    public static void m3868a(ByteBuffer byteBuffer, StringBuilder sb) {
        byte[] array = byteBuffer.array();
        int arrayOffset = byteBuffer.arrayOffset();
        int position = byteBuffer.position() + arrayOffset;
        int limit = arrayOffset + byteBuffer.limit();
        int i = limit - position > 128 ? position + 128 : limit;
        for (int i2 = position; i2 < i; i2++) {
            if (i2 > position) {
                sb.append(" ");
            }
            sb.append(m3877a(array[i2]));
        }
        if (limit != i) {
            sb.append("...");
        }
    }

    /* renamed from: a */
    public static byte[] m3869a(ByteBuffer byteBuffer) {
        if (m3859b(byteBuffer)) {
            return byteBuffer.array();
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        m3867a(byteBuffer, bArr, 0);
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m3861a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* renamed from: b */
    public static boolean m3859b(ByteBuffer byteBuffer) {
        return byteBuffer.hasArray() && byteBuffer.position() == 0 && byteBuffer.arrayOffset() == 0 && byteBuffer.remaining() == byteBuffer.capacity();
    }

    /* renamed from: c */
    public static ByteBuffer m3858c(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        return m3859b(byteBuffer) ? byteBuffer : ByteBuffer.wrap(m3869a(byteBuffer));
    }

    /* renamed from: d */
    public static ByteBuffer m3857d(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        ByteBuffer wrap = ByteBuffer.wrap(new byte[byteBuffer.remaining()]);
        if (byteBuffer.hasArray()) {
            System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), wrap.array(), 0, byteBuffer.remaining());
        } else {
            byteBuffer.slice().get(wrap.array());
        }
        return wrap;
    }
}
