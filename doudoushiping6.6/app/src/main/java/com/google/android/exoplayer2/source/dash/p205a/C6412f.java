package com.google.android.exoplayer2.source.dash.p205a;

import android.support.annotation.AbstractC0209ag;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.f */
/* loaded from: classes4.dex */
public class C6412f {
    @AbstractC0209ag

    /* renamed from: a */
    public final String f20147a;

    /* renamed from: b */
    public final long f20148b;

    /* renamed from: c */
    public final List<C6406a> f20149c;

    /* renamed from: d */
    public final List<C6411e> f20150d;

    public C6412f(@AbstractC0209ag String str, long j, List<C6406a> list) {
        this(str, j, list, Collections.emptyList());
    }

    public C6412f(@AbstractC0209ag String str, long j, List<C6406a> list, List<C6411e> list2) {
        this.f20147a = str;
        this.f20148b = j;
        this.f20149c = Collections.unmodifiableList(list);
        this.f20150d = Collections.unmodifiableList(list2);
    }

    /* renamed from: a */
    public int m49447a(int i) {
        int size = this.f20149c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f20149c.get(i2).f20111c == i) {
                return i2;
            }
        }
        return -1;
    }
}
