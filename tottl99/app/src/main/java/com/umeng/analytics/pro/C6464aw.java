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
public final class C6464aw {

    /* renamed from: a */
    private static final Comparator f24148a = new C6466a();

    /* renamed from: com.umeng.analytics.pro.aw$a */
    /* loaded from: classes.dex */
    private static class C6466a implements Comparator {
        private C6466a() {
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
            return obj instanceof List ? C6464aw.m28271a((List) obj, (List) obj2) : obj instanceof Set ? C6464aw.m28273a((Set) obj, (Set) obj2) : obj instanceof Map ? C6464aw.m28272a((Map) obj, (Map) obj2) : obj instanceof byte[] ? C6464aw.m28276a((byte[]) obj, (byte[]) obj2) : C6464aw.m28267a((Comparable) obj, (Comparable) obj2);
        }
    }

    private C6464aw() {
    }

    /* renamed from: a */
    public static int m28263a(byte b, byte b2) {
        if (b < b2) {
            return -1;
        }
        return b2 < b ? 1 : 0;
    }

    /* renamed from: a */
    public static int m28264a(double d, double d2) {
        if (d < d2) {
            return -1;
        }
        return d2 < d ? 1 : 0;
    }

    /* renamed from: a */
    public static int m28265a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i2 < i ? 1 : 0;
    }

    /* renamed from: a */
    public static int m28266a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j2 < j ? 1 : 0;
    }

    /* renamed from: a */
    public static int m28267a(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    /* renamed from: a */
    public static int m28268a(Object obj, Object obj2) {
        if (obj instanceof Comparable) {
            return m28267a((Comparable) obj, (Comparable) obj2);
        }
        if (obj instanceof List) {
            return m28271a((List) obj, (List) obj2);
        }
        if (obj instanceof Set) {
            return m28273a((Set) obj, (Set) obj2);
        }
        if (obj instanceof Map) {
            return m28272a((Map) obj, (Map) obj2);
        }
        if (obj instanceof byte[]) {
            return m28276a((byte[]) obj, (byte[]) obj2);
        }
        throw new IllegalArgumentException("Cannot compare objects of type " + obj.getClass());
    }

    /* renamed from: a */
    public static int m28269a(String str, String str2) {
        return str.compareTo(str2);
    }

    /* renamed from: a */
    public static int m28270a(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int remaining = byteBuffer.remaining();
        System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), bArr, i, remaining);
        return remaining;
    }

    /* renamed from: a */
    public static int m28271a(List list, List list2) {
        int m28265a = m28265a(list.size(), list2.size());
        if (m28265a != 0) {
            return m28265a;
        }
        for (int i = 0; i < list.size(); i++) {
            int compare = f24148a.compare(list.get(i), list2.get(i));
            if (compare != 0) {
                return compare;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m28272a(Map map, Map map2) {
        int m28265a = m28265a(map.size(), map2.size());
        if (m28265a != 0) {
            return m28265a;
        }
        Comparator comparator = f24148a;
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        Iterator it = treeMap.entrySet().iterator();
        TreeMap treeMap2 = new TreeMap(comparator);
        treeMap2.putAll(map2);
        Iterator it2 = treeMap2.entrySet().iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            Comparator comparator2 = f24148a;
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
    public static int m28273a(Set set, Set set2) {
        int m28265a = m28265a(set.size(), set2.size());
        if (m28265a != 0) {
            return m28265a;
        }
        Comparator comparator = f24148a;
        TreeSet treeSet = new TreeSet(comparator);
        treeSet.addAll(set);
        TreeSet treeSet2 = new TreeSet(comparator);
        treeSet2.addAll(set2);
        Iterator it = treeSet.iterator();
        Iterator it2 = treeSet2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            int compare = f24148a.compare(it.next(), it2.next());
            if (compare != 0) {
                return compare;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m28274a(short s, short s2) {
        if (s < s2) {
            return -1;
        }
        return s2 < s ? 1 : 0;
    }

    /* renamed from: a */
    public static int m28275a(boolean z, boolean z2) {
        return Boolean.valueOf(z).compareTo(Boolean.valueOf(z2));
    }

    /* renamed from: a */
    public static int m28276a(byte[] bArr, byte[] bArr2) {
        int m28265a = m28265a(bArr.length, bArr2.length);
        if (m28265a != 0) {
            return m28265a;
        }
        for (int i = 0; i < bArr.length; i++) {
            int m28263a = m28263a(bArr[i], bArr2[i]);
            if (m28263a != 0) {
                return m28263a;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static String m28277a(byte b) {
        return Integer.toHexString((b | 256) & 511).toUpperCase().substring(1);
    }

    /* renamed from: a */
    public static void m28278a(ByteBuffer byteBuffer, StringBuilder sb) {
        byte[] array = byteBuffer.array();
        int arrayOffset = byteBuffer.arrayOffset();
        int position = byteBuffer.position() + arrayOffset;
        int limit = arrayOffset + byteBuffer.limit();
        int i = limit - position > 128 ? position + 128 : limit;
        for (int i2 = position; i2 < i; i2++) {
            if (i2 > position) {
                sb.append(" ");
            }
            sb.append(m28277a(array[i2]));
        }
        if (limit != i) {
            sb.append("...");
        }
    }

    /* renamed from: a */
    public static byte[] m28279a(ByteBuffer byteBuffer) {
        if (m28281b(byteBuffer)) {
            return byteBuffer.array();
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        m28270a(byteBuffer, bArr, 0);
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m28280a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* renamed from: b */
    public static boolean m28281b(ByteBuffer byteBuffer) {
        return byteBuffer.hasArray() && byteBuffer.position() == 0 && byteBuffer.arrayOffset() == 0 && byteBuffer.remaining() == byteBuffer.capacity();
    }

    /* renamed from: c */
    public static ByteBuffer m28282c(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        return m28281b(byteBuffer) ? byteBuffer : ByteBuffer.wrap(m28279a(byteBuffer));
    }

    /* renamed from: d */
    public static ByteBuffer m28283d(ByteBuffer byteBuffer) {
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
