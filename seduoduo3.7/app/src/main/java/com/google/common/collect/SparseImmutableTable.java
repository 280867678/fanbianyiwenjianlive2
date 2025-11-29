package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Table;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

@GwtCompatible
/* loaded from: classes2.dex */
public final class SparseImmutableTable<R, C, V> extends RegularImmutableTable<R, C, V> {

    /* renamed from: c */
    public static final ImmutableTable<Object, Object, Object> f25547c = new SparseImmutableTable(ImmutableList.m18412o(), ImmutableSet.m18356q(), ImmutableSet.m18356q());

    /* renamed from: d */
    public final ImmutableMap<R, ImmutableMap<C, V>> f25548d;

    /* renamed from: e */
    public final ImmutableMap<C, ImmutableMap<R, V>> f25549e;

    /* renamed from: f */
    public final int[] f25550f;

    /* renamed from: g */
    public final int[] f25551g;

    /* JADX WARN: Multi-variable type inference failed */
    public SparseImmutableTable(ImmutableList<Table.Cell<R, C, V>> immutableList, ImmutableSet<R> immutableSet, ImmutableSet<C> immutableSet2) {
        ImmutableMap a = Maps.m18064a((Collection) immutableSet);
        LinkedHashMap e = Maps.m18024e();
        UnmodifiableIterator<R> it = immutableSet.iterator();
        while (it.hasNext()) {
            e.put(it.next(), new LinkedHashMap());
        }
        LinkedHashMap e2 = Maps.m18024e();
        UnmodifiableIterator<C> it2 = immutableSet2.iterator();
        while (it2.hasNext()) {
            e2.put(it2.next(), new LinkedHashMap());
        }
        int[] iArr = new int[immutableList.size()];
        int[] iArr2 = new int[immutableList.size()];
        for (int i = 0; i < immutableList.size(); i++) {
            Table.Cell<R, C, V> cell = immutableList.get(i);
            R b = cell.mo17657b();
            C c = cell.mo17656c();
            V value = cell.getValue();
            iArr[i] = ((Integer) a.get(b)).intValue();
            Map map = (Map) e.get(b);
            iArr2[i] = map.size();
            m17760a(b, c, map.put(c, value), value);
            ((Map) e2.get(c)).put(b, value);
        }
        this.f25550f = iArr;
        this.f25551g = iArr2;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(e.size());
        for (Map.Entry entry : e.entrySet()) {
            builder.mo18335a(entry.getKey(), ImmutableMap.m18400a((Map) entry.getValue()));
        }
        this.f25548d = builder.mo18338a();
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder(e2.size());
        for (Map.Entry entry2 : e2.entrySet()) {
            builder2.mo18335a(entry2.getKey(), ImmutableMap.m18400a((Map) entry2.getValue()));
        }
        this.f25549e = builder2.mo18338a();
    }

    @Override // com.google.common.collect.RegularImmutableTable
    /* renamed from: a */
    public Table.Cell<R, C, V> mo17712a(int i) {
        Map.Entry<R, ImmutableMap<C, V>> entry = this.f25548d.entrySet().mo17766e().get(this.f25550f[i]);
        Map.Entry<C, V> entry2 = entry.getValue().entrySet().mo17766e().get(this.f25551g[i]);
        return ImmutableTable.m18317a(entry.getKey(), entry2.getKey(), entry2.getValue());
    }

    @Override // com.google.common.collect.RegularImmutableTable
    /* renamed from: b */
    public V mo17711b(int i) {
        int i2 = this.f25550f[i];
        return this.f25548d.values().mo17766e().get(i2).values().mo17766e().get(this.f25551g[i]);
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return this.f25550f.length;
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* renamed from: n */
    public ImmutableMap<C, Map<R, V>> mo17648n() {
        return ImmutableMap.m18400a(this.f25549e);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* renamed from: p */
    public ImmutableMap<R, Map<C, V>> mo17641p() {
        return ImmutableMap.m18400a(this.f25548d);
    }
}
