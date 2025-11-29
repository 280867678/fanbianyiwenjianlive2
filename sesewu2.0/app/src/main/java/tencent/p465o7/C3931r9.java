package tencent.p465o7;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.r9 */
/* loaded from: classes.dex */
public class C3931r9 extends AbstractMap {

    /* renamed from: g */
    public static final /* synthetic */ int f16047g = 0;

    /* renamed from: a */
    public final int f16048a;

    /* renamed from: d */
    public boolean f16051d;

    /* renamed from: e */
    public volatile C3916q9 f16052e;

    /* renamed from: b */
    public List f16049b = Collections.emptyList();

    /* renamed from: c */
    public Map f16050c = Collections.emptyMap();

    /* renamed from: f */
    public Map f16053f = Collections.emptyMap();

    /* renamed from: a */
    public void mo5738a() {
        Map map;
        Map map2;
        if (!this.f16051d) {
            if (this.f16050c.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = Collections.unmodifiableMap(this.f16050c);
            }
            this.f16050c = map;
            if (this.f16053f.isEmpty()) {
                map2 = Collections.emptyMap();
            } else {
                map2 = Collections.unmodifiableMap(this.f16053f);
            }
            this.f16053f = map2;
            this.f16051d = true;
        }
    }

    /* renamed from: b */
    public final int m5737b() {
        return this.f16049b.size();
    }

    /* renamed from: c */
    public final Object put(Comparable comparable, Object obj) {
        m5731h();
        int e = m5734e(comparable);
        if (e >= 0) {
            C3886o9 o9Var = (C3886o9) this.f16049b.get(e);
            o9Var.f15989c.m5731h();
            Object obj2 = o9Var.f15988b;
            o9Var.f15988b = obj;
            return obj2;
        }
        m5731h();
        if (this.f16049b.isEmpty() && !(this.f16049b instanceof ArrayList)) {
            this.f16049b = new ArrayList(this.f16048a);
        }
        int i = -(e + 1);
        if (i >= this.f16048a) {
            return m5732g().put(comparable, obj);
        }
        int size = this.f16049b.size();
        int i2 = this.f16048a;
        if (size == i2) {
            C3886o9 o9Var2 = (C3886o9) this.f16049b.remove(i2 - 1);
            m5732g().put(o9Var2.f15987a, o9Var2.f15988b);
        }
        this.f16049b.add(i, new C3886o9(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m5731h();
        if (!this.f16049b.isEmpty()) {
            this.f16049b.clear();
        }
        if (!this.f16050c.isEmpty()) {
            this.f16050c.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m5734e(comparable) >= 0 || this.f16050c.containsKey(comparable);
    }

    /* renamed from: d */
    public final Map.Entry m5735d(int i) {
        return (Map.Entry) this.f16049b.get(i);
    }

    /* renamed from: e */
    public final int m5734e(Comparable comparable) {
        int size = this.f16049b.size() - 1;
        int i = 0;
        if (size >= 0) {
            int compareTo = comparable.compareTo(((C3886o9) this.f16049b.get(size)).f15987a);
            if (compareTo > 0) {
                return -(size + 2);
            }
            if (compareTo == 0) {
                return size;
            }
        }
        while (i <= size) {
            int i2 = (i + size) / 2;
            int compareTo2 = comparable.compareTo(((C3886o9) this.f16049b.get(i2)).f15987a);
            if (compareTo2 < 0) {
                size = i2 - 1;
            } else if (compareTo2 <= 0) {
                return i2;
            } else {
                i = i2 + 1;
            }
        }
        return -(i + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f16052e == null) {
            this.f16052e = new C3916q9(this);
        }
        return this.f16052e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3931r9)) {
            return super.equals(obj);
        }
        C3931r9 r9Var = (C3931r9) obj;
        int size = size();
        if (size != r9Var.size()) {
            return false;
        }
        int b = m5737b();
        if (b == r9Var.m5737b()) {
            for (int i = 0; i < b; i++) {
                if (!m5735d(i).equals(r9Var.m5735d(i))) {
                    return false;
                }
            }
            if (b != size) {
                return this.f16050c.equals(r9Var.f16050c);
            }
            return true;
        }
        return ((AbstractSet) entrySet()).equals(r9Var.entrySet());
    }

    /* renamed from: f */
    public final Object m5733f(int i) {
        m5731h();
        Object obj = ((C3886o9) this.f16049b.remove(i)).f15988b;
        if (!this.f16050c.isEmpty()) {
            Iterator it = m5732g().entrySet().iterator();
            List list = this.f16049b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C3886o9(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    /* renamed from: g */
    public final SortedMap m5732g() {
        m5731h();
        if (this.f16050c.isEmpty() && !(this.f16050c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f16050c = treeMap;
            this.f16053f = treeMap.descendingMap();
        }
        return (SortedMap) this.f16050c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int e = m5734e(comparable);
        if (e >= 0) {
            return ((C3886o9) this.f16049b.get(e)).f15988b;
        }
        return this.f16050c.get(comparable);
    }

    /* renamed from: h */
    public final void m5731h() {
        if (this.f16051d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int b = m5737b();
        int i = 0;
        for (int i2 = 0; i2 < b; i2++) {
            i += ((C3886o9) this.f16049b.get(i2)).hashCode();
        }
        return this.f16050c.size() > 0 ? this.f16050c.hashCode() + i : i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m5731h();
        Comparable comparable = (Comparable) obj;
        int e = m5734e(comparable);
        if (e >= 0) {
            return m5733f(e);
        }
        if (this.f16050c.isEmpty()) {
            return null;
        }
        return this.f16050c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f16050c.size() + this.f16049b.size();
    }
}
