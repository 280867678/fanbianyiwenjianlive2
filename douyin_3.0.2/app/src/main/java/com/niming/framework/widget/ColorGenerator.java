package com.niming.framework.widget;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

/* renamed from: com.niming.framework.widget.b */
/* loaded from: classes2.dex */
public class ColorGenerator {

    /* renamed from: a */
    public static ColorGenerator f26667a = m9336a((List<Integer>) Arrays.asList(-957596, -686759, -416706, -1784274, -9977996, -10902850, -14642227, -5414233, -8366207));

    /* renamed from: b */
    public static ColorGenerator f26668b = m9336a((List<Integer>) Arrays.asList(-1739917, -1023342, -4560696, -6982195, -8812853, -10177034, -11549705, -11677471, -11684180, -8271996, -5319295, -30107, -2825897, -10929, -18611, -6190977, -7297874));

    /* renamed from: c */
    private final List<Integer> f26669c;

    /* renamed from: d */
    private final Random f26670d = new Random(System.currentTimeMillis());

    /* renamed from: a */
    public static ColorGenerator m9336a(List<Integer> list) {
        return new ColorGenerator(list);
    }

    private ColorGenerator(List<Integer> list) {
        this.f26669c = list;
    }

    /* renamed from: a */
    public int m9338a() {
        List<Integer> list = this.f26669c;
        return list.get(this.f26670d.nextInt(list.size())).intValue();
    }

    /* renamed from: a */
    public int m9337a(Object obj) {
        return this.f26669c.get(Math.abs(obj.hashCode()) % this.f26669c.size()).intValue();
    }
}
