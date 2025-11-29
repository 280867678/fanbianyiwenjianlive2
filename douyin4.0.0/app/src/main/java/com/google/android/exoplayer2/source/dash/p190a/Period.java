package com.google.android.exoplayer2.source.dash.p190a;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.f */
/* loaded from: classes.dex */
public class Period {
    @Nullable

    /* renamed from: a */
    public final String f18054a;

    /* renamed from: b */
    public final long f18055b;

    /* renamed from: c */
    public final List<AdaptationSet> f18056c;

    /* renamed from: d */
    public final List<EventStream> f18057d;

    public Period(@Nullable String str, long j, List<AdaptationSet> list) {
        this(str, j, list, Collections.emptyList());
    }

    public Period(@Nullable String str, long j, List<AdaptationSet> list, List<EventStream> list2) {
        this.f18054a = str;
        this.f18055b = j;
        this.f18056c = Collections.unmodifiableList(list);
        this.f18057d = Collections.unmodifiableList(list2);
    }

    /* renamed from: a */
    public int m24585a(int i) {
        int size = this.f18056c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f18056c.get(i2).f18018c == i) {
                return i2;
            }
        }
        return -1;
    }
}
