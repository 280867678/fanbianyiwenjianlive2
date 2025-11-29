package com.google.android.exoplayer2.source.dash.manifest;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class Period {
    @Nullable

    /* renamed from: a */
    public final String f17186a;

    /* renamed from: b */
    public final long f17187b;

    /* renamed from: c */
    public final List<AdaptationSet> f17188c;

    /* renamed from: d */
    public final List<EventStream> f17189d;
    @Nullable

    /* renamed from: e */
    public final Descriptor f17190e;

    public Period(@Nullable String str, long j, List<AdaptationSet> list, List<EventStream> list2) {
        this(str, j, list, list2, null);
    }

    /* renamed from: a */
    public int m27656a(int i) {
        int size = this.f17188c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f17188c.get(i2).f17148b == i) {
                return i2;
            }
        }
        return -1;
    }

    public Period(@Nullable String str, long j, List<AdaptationSet> list, List<EventStream> list2, @Nullable Descriptor descriptor) {
        this.f17186a = str;
        this.f17187b = j;
        this.f17188c = Collections.unmodifiableList(list);
        this.f17189d = Collections.unmodifiableList(list2);
        this.f17190e = descriptor;
    }
}
