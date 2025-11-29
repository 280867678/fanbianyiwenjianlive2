package com.google.android.exoplayer2.source.dash.k;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* compiled from: Period.java */
/* loaded from: classes.dex */
public class f {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final String f5169a;

    /* renamed from: b  reason: collision with root package name */
    public final long f5170b;

    /* renamed from: c  reason: collision with root package name */
    public final List<a> f5171c;

    /* renamed from: d  reason: collision with root package name */
    public final List<e> f5172d;

    public f(@Nullable String str, long j, List<a> list) {
        this(str, j, list, Collections.emptyList());
    }

    public int a(int i) {
        int size = this.f5171c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f5171c.get(i2).f5147b == i) {
                return i2;
            }
        }
        return -1;
    }

    public f(@Nullable String str, long j, List<a> list, List<e> list2) {
        this.f5169a = str;
        this.f5170b = j;
        this.f5171c = Collections.unmodifiableList(list);
        this.f5172d = Collections.unmodifiableList(list2);
    }
}
