package com.google.android.gms.common.data;

import java.util.ArrayList;

/* renamed from: com.google.android.gms.common.data.k */
/* loaded from: classes.dex */
public final class C3130k {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T, E extends AbstractC3129j<T>> ArrayList<T> m21788a(ArrayList<E> arrayList) {
        ArrayList<T> arrayList2 = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(arrayList.get(i).m21791a());
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T, E extends AbstractC3129j<T>> ArrayList<T> m21787a(E[] eArr) {
        ArrayList<T> arrayList = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e : eArr) {
            arrayList.add(e.m21791a());
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T, E extends AbstractC3129j<T>> ArrayList<T> m21789a(Iterable<E> iterable) {
        ArrayList<T> arrayList = (ArrayList<T>) new ArrayList();
        for (E e : iterable) {
            arrayList.add(e.m21791a());
        }
        return arrayList;
    }
}
