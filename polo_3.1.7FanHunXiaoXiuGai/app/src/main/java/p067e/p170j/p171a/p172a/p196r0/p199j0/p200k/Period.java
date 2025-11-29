package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import android.support.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* renamed from: e.j.a.a.r0.j0.k.f */
/* loaded from: classes.dex */
public class Period {
    @Nullable

    /* renamed from: a */
    public final String f15227a;

    /* renamed from: b */
    public final long f15228b;

    /* renamed from: c */
    public final List<AdaptationSet> f15229c;

    /* renamed from: d */
    public final List<EventStream> f15230d;

    public Period(@Nullable String str, long j, List<AdaptationSet> list, List<EventStream> list2) {
        this.f15227a = str;
        this.f15228b = j;
        this.f15229c = Collections.unmodifiableList(list);
        this.f15230d = Collections.unmodifiableList(list2);
    }

    /* renamed from: a */
    public int m7357a(int i) {
        int size = this.f15229c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f15229c.get(i2).f15191b == i) {
                return i2;
            }
        }
        return -1;
    }
}
