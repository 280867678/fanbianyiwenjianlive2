package com.bumptech.glide.load.engine.p149d;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.engine.d.c */
/* loaded from: classes.dex */
final class PreFillQueue {

    /* renamed from: a */
    private final Map<PreFillType, Integer> f13604a;

    /* renamed from: b */
    private final List<PreFillType> f13605b;

    /* renamed from: c */
    private int f13606c;

    /* renamed from: d */
    private int f13607d;

    public PreFillQueue(Map<PreFillType, Integer> map) {
        this.f13604a = map;
        this.f13605b = new ArrayList(map.keySet());
        for (Integer num : map.values()) {
            this.f13606c += num.intValue();
        }
    }

    /* renamed from: a */
    public PreFillType m28086a() {
        PreFillType dVar = this.f13605b.get(this.f13607d);
        Integer num = this.f13604a.get(dVar);
        if (num.intValue() == 1) {
            this.f13604a.remove(dVar);
            this.f13605b.remove(this.f13607d);
        } else {
            this.f13604a.put(dVar, Integer.valueOf(num.intValue() - 1));
        }
        this.f13606c--;
        this.f13607d = this.f13605b.isEmpty() ? 0 : (this.f13607d + 1) % this.f13605b.size();
        return dVar;
    }

    /* renamed from: b */
    public int m28085b() {
        return this.f13606c;
    }

    /* renamed from: c */
    public boolean m28084c() {
        return this.f13606c == 0;
    }
}
