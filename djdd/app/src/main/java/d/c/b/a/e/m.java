package d.c.b.a.e;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: NetworkResponse.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public final int f7445a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f7446b;

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, String> f7447c;

    /* renamed from: d  reason: collision with root package name */
    public final List<a> f7448d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f7449e;

    /* renamed from: f  reason: collision with root package name */
    public final long f7450f;

    @Deprecated
    public m(int i2, byte[] bArr, Map<String, String> map, boolean z, long j2) {
        this(i2, bArr, map, a(map), z, j2);
    }

    private static Map<String, String> a(List<a> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (a aVar : list) {
            treeMap.put(aVar.a(), aVar.b());
        }
        return treeMap;
    }

    public m(int i2, byte[] bArr, boolean z, long j2, List<a> list) {
        this(i2, bArr, a(list), list, z, j2);
    }

    @Deprecated
    public m(byte[] bArr, Map<String, String> map) {
        this(200, bArr, map, false, 0L);
    }

    private m(int i2, byte[] bArr, Map<String, String> map, List<a> list, boolean z, long j2) {
        this.f7445a = i2;
        this.f7446b = bArr;
        this.f7447c = map;
        if (list == null) {
            this.f7448d = null;
        } else {
            this.f7448d = Collections.unmodifiableList(list);
        }
        this.f7449e = z;
        this.f7450f = j2;
    }

    private static List<a> a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new a(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }
}
