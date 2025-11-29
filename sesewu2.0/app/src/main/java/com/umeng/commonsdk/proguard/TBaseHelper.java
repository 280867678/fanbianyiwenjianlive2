package com.umeng.commonsdk.proguard;

import androidx.recyclerview.widget.RecyclerView;
import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.proguard.j */
/* loaded from: classes.dex */
public final class TBaseHelper {

    /* renamed from: a */
    private static final Comparator f4448a = new C0702a();

    /* compiled from: TBaseHelper.java */
    /* renamed from: com.umeng.commonsdk.proguard.j$a */
    /* loaded from: classes.dex */
    public static class C0702a implements Comparator {
        private C0702a() {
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
            if (obj instanceof List) {
                return TBaseHelper.m10560a((List) obj, (List) obj2);
            }
            if (obj instanceof Set) {
                return TBaseHelper.m10558a((Set) obj, (Set) obj2);
            }
            if (obj instanceof Map) {
                return TBaseHelper.m10559a((Map) obj, (Map) obj2);
            }
            if (obj instanceof byte[]) {
                return TBaseHelper.m10554a((byte[]) obj, (byte[]) obj2);
            }
            return TBaseHelper.m10566a((Comparable) obj, (Comparable) obj2);
        }
    }

    private TBaseHelper() {
    }

    /* renamed from: a */
    public static int m10570a(byte b, byte b2) {
        if (b < b2) {
            return -1;
        }
        return b2 < b ? 1 : 0;
    }

    /* renamed from: a */
    public static int m10569a(double d, double d2) {
        if (d < d2) {
            return -1;
        }
        return d2 < d ? 1 : 0;
    }

    /* renamed from: a */
    public static int m10568a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i2 < i ? 1 : 0;
    }

    /* renamed from: a */
    public static int m10567a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j2 < j ? 1 : 0;
    }

    /* renamed from: a */
    public static int m10565a(Object obj, Object obj2) {
        if (obj instanceof Comparable) {
            return m10566a((Comparable) obj, (Comparable) obj2);
        }
        if (obj instanceof List) {
            return m10560a((List) obj, (List) obj2);
        }
        if (obj instanceof Set) {
            return m10558a((Set) obj, (Set) obj2);
        }
        if (obj instanceof Map) {
            return m10559a((Map) obj, (Map) obj2);
        }
        if (obj instanceof byte[]) {
            return m10554a((byte[]) obj, (byte[]) obj2);
        }
        StringBuilder T = outline.m3646T("Cannot compare objects of type ");
        T.append(obj.getClass());
        throw new IllegalArgumentException(T.toString());
    }

    /* renamed from: a */
    public static int m10557a(short s, short s2) {
        if (s < s2) {
            return -1;
        }
        return s2 < s ? 1 : 0;
    }

    /* renamed from: b */
    public static boolean m10553b(ByteBuffer byteBuffer) {
        return byteBuffer.hasArray() && byteBuffer.position() == 0 && byteBuffer.arrayOffset() == 0 && byteBuffer.remaining() == byteBuffer.capacity();
    }

    /* renamed from: c */
    public static ByteBuffer m10552c(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        return m10553b(byteBuffer) ? byteBuffer : ByteBuffer.wrap(m10563a(byteBuffer));
    }

    /* renamed from: d */
    public static ByteBuffer m10551d(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        ByteBuffer wrap = ByteBuffer.wrap(new byte[byteBuffer.remaining()]);
        if (byteBuffer.hasArray()) {
            System.arraycopy(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), wrap.array(), 0, byteBuffer.remaining());
        } else {
            byteBuffer.slice().get(wrap.array());
        }
        return wrap;
    }

    /* renamed from: a */
    public static int m10556a(boolean z, boolean z2) {
        return Boolean.valueOf(z).compareTo(Boolean.valueOf(z2));
    }

    /* renamed from: a */
    public static int m10564a(String str, String str2) {
        return str.compareTo(str2);
    }

    /* renamed from: a */
    public static int m10554a(byte[] bArr, byte[] bArr2) {
        int a = m10568a(bArr.length, bArr2.length);
        if (a != 0) {
            return a;
        }
        for (int i = 0; i < bArr.length; i++) {
            int a2 = m10570a(bArr[i], bArr2[i]);
            if (a2 != 0) {
                return a2;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m10566a(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    /* renamed from: a */
    public static int m10560a(List list, List list2) {
        int a = m10568a(list.size(), list2.size());
        if (a != 0) {
            return a;
        }
        for (int i = 0; i < list.size(); i++) {
            int compare = f4448a.compare(list.get(i), list2.get(i));
            if (compare != 0) {
                return compare;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m10558a(Set set, Set set2) {
        int a = m10568a(set.size(), set2.size());
        if (a != 0) {
            return a;
        }
        Comparator comparator = f4448a;
        TreeSet treeSet = new TreeSet(comparator);
        treeSet.addAll(set);
        TreeSet treeSet2 = new TreeSet(comparator);
        treeSet2.addAll(set2);
        Iterator it = treeSet.iterator();
        Iterator it2 = treeSet2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            int compare = f4448a.compare(it.next(), it2.next());
            if (compare != 0) {
                return compare;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m10559a(Map map, Map map2) {
        int a = m10568a(map.size(), map2.size());
        if (a != 0) {
            return a;
        }
        Comparator comparator = f4448a;
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        Iterator it = treeMap.entrySet().iterator();
        TreeMap treeMap2 = new TreeMap(comparator);
        treeMap2.putAll(map2);
        Iterator it2 = treeMap2.entrySet().iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            Comparator comparator2 = f4448a;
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
    public static void m10562a(ByteBuffer byteBuffer, StringBuilder sb) {
        byte[] array = byteBuffer.array();
        int arrayOffset = byteBuffer.arrayOffset();
        int position = byteBuffer.position() + arrayOffset;
        int limit = byteBuffer.limit() + arrayOffset;
        int i = limit - position > 128 ? position + RecyclerView.AbstractC0155d0.FLAG_IGNORE : limit;
        for (int i2 = position; i2 < i; i2++) {
            if (i2 > position) {
                sb.append(" ");
            }
            sb.append(m10571a(array[i2]));
        }
        if (limit != i) {
            sb.append("...");
        }
    }

    /* renamed from: a */
    public static String m10571a(byte b) {
        return Integer.toHexString((b | TType.f4273a) & 511).toUpperCase().substring(1);
    }

    /* renamed from: a */
    public static byte[] m10563a(ByteBuffer byteBuffer) {
        if (m10553b(byteBuffer)) {
            return byteBuffer.array();
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        m10561a(byteBuffer, bArr, 0);
        return bArr;
    }

    /* renamed from: a */
    public static int m10561a(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int remaining = byteBuffer.remaining();
        System.arraycopy(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), bArr, i, remaining);
        return remaining;
    }

    /* renamed from: a */
    public static byte[] m10555a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }
}
