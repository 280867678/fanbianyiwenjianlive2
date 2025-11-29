package com.niming.framework.widget;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

/* compiled from: ColorGenerator.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: c  reason: collision with root package name */
    public static b f8301c = a((List<Integer>) Arrays.asList(-957596, -686759, -416706, -1784274, -9977996, -10902850, -14642227, -5414233, -8366207));

    /* renamed from: d  reason: collision with root package name */
    public static b f8302d = a((List<Integer>) Arrays.asList(-1739917, -1023342, -4560696, -6982195, -8812853, -10177034, -11549705, -11677471, -11684180, -8271996, -5319295, -30107, -2825897, -10929, -18611, -6190977, -7297874));

    /* renamed from: a  reason: collision with root package name */
    private final List<Integer> f8303a;

    /* renamed from: b  reason: collision with root package name */
    private final Random f8304b = new Random(System.currentTimeMillis());

    private b(List<Integer> list) {
        this.f8303a = list;
    }

    public static b a(List<Integer> list) {
        return new b(list);
    }

    public int a() {
        List<Integer> list = this.f8303a;
        return list.get(this.f8304b.nextInt(list.size())).intValue();
    }

    public int a(Object obj) {
        return this.f8303a.get(Math.abs(obj.hashCode()) % this.f8303a.size()).intValue();
    }
}
