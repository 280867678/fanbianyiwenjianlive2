package com.google.common.collect;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class Platform {
    /* renamed from: a */
    public static <K, V> Map<K, V> m17838a(int i) {
        return CompactHashMap.m18654b(i);
    }

    /* renamed from: b */
    public static <E> Set<E> m17833b(int i) {
        return CompactHashSet.m18630d(i);
    }

    /* renamed from: c */
    public static <K, V> Map<K, V> m17832c(int i) {
        return CompactLinkedHashMap.m18618b(i);
    }

    /* renamed from: d */
    public static <E> Set<E> m17831d(int i) {
        return CompactLinkedHashSet.m18605d(i);
    }

    /* renamed from: a */
    public static <E> Set<E> m17839a() {
        return CompactHashSet.m18629e();
    }

    /* renamed from: b */
    public static <K, V> Map<K, V> m17834b() {
        return CompactHashMap.m18655b();
    }

    /* renamed from: a */
    public static <T> T[] m17836a(T[] tArr, int i) {
        return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
    }

    /* renamed from: a */
    public static <T> T[] m17835a(Object[] objArr, int i, int i2, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i, i2, tArr.getClass());
    }

    /* renamed from: a */
    public static MapMaker m17837a(MapMaker mapMaker) {
        return mapMaker.m18175g();
    }
}
