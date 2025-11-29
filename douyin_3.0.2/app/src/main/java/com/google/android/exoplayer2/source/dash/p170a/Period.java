package com.google.android.exoplayer2.source.dash.p170a;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.f */
/* loaded from: classes.dex */
public class Period {
    @Nullable

    /* renamed from: a */
    public final String f16028a;

    /* renamed from: b */
    public final long f16029b;

    /* renamed from: c */
    public final List<AdaptationSet> f16030c;

    /* renamed from: d */
    public final List<EventStream> f16031d;

    public Period(@Nullable String str, long j, List<AdaptationSet> list) {
        this(str, j, list, Collections.emptyList());
    }

    public Period(@Nullable String str, long j, List<AdaptationSet> list, List<EventStream> list2) {
        this.f16028a = str;
        this.f16029b = j;
        this.f16030c = Collections.unmodifiableList(list);
        this.f16031d = Collections.unmodifiableList(list2);
    }

    /* renamed from: a */
    public int m22000a(int i) {
        int size = this.f16030c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f16030c.get(i2).f15992c == i) {
                return i2;
            }
        }
        return -1;
    }
}
