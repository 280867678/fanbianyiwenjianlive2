package com.bumptech.glide.load.engine.p142d;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.engine.d.c */
/* loaded from: classes.dex */
final class PreFillQueue {

    /* renamed from: a */
    private final Map<PreFillType, Integer> f11860a;

    /* renamed from: b */
    private final List<PreFillType> f11861b;

    /* renamed from: c */
    private int f11862c;

    /* renamed from: d */
    private int f11863d;

    public PreFillQueue(Map<PreFillType, Integer> map) {
        this.f11860a = map;
        this.f11861b = new ArrayList(map.keySet());
        for (Integer num : map.values()) {
            this.f11862c += num.intValue();
        }
    }

    /* renamed from: a */
    public PreFillType m24953a() {
        PreFillType dVar = this.f11861b.get(this.f11863d);
        Integer num = this.f11860a.get(dVar);
        if (num.intValue() == 1) {
            this.f11860a.remove(dVar);
            this.f11861b.remove(this.f11863d);
        } else {
            this.f11860a.put(dVar, Integer.valueOf(num.intValue() - 1));
        }
        this.f11862c--;
        this.f11863d = this.f11861b.isEmpty() ? 0 : (this.f11863d + 1) % this.f11861b.size();
        return dVar;
    }

    /* renamed from: b */
    public int m24952b() {
        return this.f11862c;
    }

    /* renamed from: c */
    public boolean m24951c() {
        return this.f11862c == 0;
    }
}
