package com.google.android.exoplayer2.source.dash.p324l;

import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.l.f */
/* loaded from: classes.dex */
public class C4361f {

    /* renamed from: a */
    public final String f16259a;

    /* renamed from: b */
    public final long f16260b;

    /* renamed from: c */
    public final List<C4355a> f16261c;

    /* renamed from: d */
    public final List<C4360e> f16262d;

    /* renamed from: e */
    public final C4359d f16263e;

    public C4361f(String str, long j, List<C4355a> list, List<C4360e> list2) {
        this(str, j, list, list2, null);
    }

    public C4361f(String str, long j, List<C4355a> list, List<C4360e> list2, C4359d c4359d) {
        this.f16259a = str;
        this.f16260b = j;
        this.f16261c = Collections.unmodifiableList(list);
        this.f16262d = Collections.unmodifiableList(list2);
        this.f16263e = c4359d;
    }

    /* renamed from: a */
    public int m12966a(int i) {
        int size = this.f16261c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f16261c.get(i2).f16221b == i) {
                return i2;
            }
        }
        return -1;
    }
}
