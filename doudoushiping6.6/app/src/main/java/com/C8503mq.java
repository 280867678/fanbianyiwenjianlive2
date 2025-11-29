package com;

import arm.l;
import arm.y;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: ۖۖۢۖۖۢۖۖۢۖۢۢۢۖۖۖۢۖۢۖۖۖۢۢۖۢۖۖۖۢ */
/* renamed from: com.mq */
/* loaded from: classes6.dex */
public final class C8503mq<T> {

    /* renamed from: a */
    public final y<ArrayList<T>> f27474a = new C7977k(10);

    /* renamed from: b */
    public final l<T, ArrayList<T>> f27475b = new C4568eV();

    /* renamed from: c */
    public final ArrayList<T> f27476c = new ArrayList<>();

    /* renamed from: d */
    public final HashSet<T> f27477d = new HashSet<>();

    /* renamed from: a */
    public void m42224a(T t) {
        if (!(this.f27475b.m55396a(t) >= 0)) {
            this.f27475b.put(t, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m42223a(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (!arrayList.contains(t)) {
            if (!hashSet.contains(t)) {
                hashSet.add(t);
                ArrayList arrayList2 = (ArrayList) this.f27475b.get(t);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        m42223a(arrayList2.get(i), arrayList, hashSet);
                    }
                }
                hashSet.remove(t);
                arrayList.add(t);
                return;
            }
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
    }
}
