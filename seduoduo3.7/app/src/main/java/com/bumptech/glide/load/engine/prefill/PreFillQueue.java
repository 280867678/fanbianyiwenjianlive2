package com.bumptech.glide.load.engine.prefill;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class PreFillQueue {

    /* renamed from: a */
    public final Map<PreFillType, Integer> f11803a;

    /* renamed from: b */
    public final List<PreFillType> f11804b;

    /* renamed from: c */
    public int f11805c;

    /* renamed from: d */
    public int f11806d;

    /* renamed from: a */
    public boolean m32695a() {
        return this.f11805c == 0;
    }

    /* renamed from: b */
    public PreFillType m32694b() {
        PreFillType preFillType = this.f11804b.get(this.f11806d);
        Integer num = this.f11803a.get(preFillType);
        if (num.intValue() == 1) {
            this.f11803a.remove(preFillType);
            this.f11804b.remove(this.f11806d);
        } else {
            this.f11803a.put(preFillType, Integer.valueOf(num.intValue() - 1));
        }
        this.f11805c--;
        this.f11806d = this.f11804b.isEmpty() ? 0 : (this.f11806d + 1) % this.f11804b.size();
        return preFillType;
    }
}
