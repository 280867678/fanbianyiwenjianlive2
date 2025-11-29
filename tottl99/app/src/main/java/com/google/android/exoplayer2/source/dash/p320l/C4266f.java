package com.google.android.exoplayer2.source.dash.p320l;

import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.l.f */
/* loaded from: classes.dex */
public class C4266f {

    /* renamed from: a */
    public final String f16073a;

    /* renamed from: b */
    public final long f16074b;

    /* renamed from: c */
    public final List<C4260a> f16075c;

    /* renamed from: d */
    public final List<C4265e> f16076d;

    /* renamed from: e */
    public final C4264d f16077e;

    public C4266f(String str, long j, List<C4260a> list, List<C4265e> list2) {
        this(str, j, list, list2, null);
    }

    public C4266f(String str, long j, List<C4260a> list, List<C4265e> list2, C4264d c4264d) {
        this.f16073a = str;
        this.f16074b = j;
        this.f16075c = Collections.unmodifiableList(list);
        this.f16076d = Collections.unmodifiableList(list2);
        this.f16077e = c4264d;
    }

    /* renamed from: a */
    public int mo15145a(int i) {
        int size = this.f16075c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f16075c.get(i2).f16035b == i) {
                return i2;
            }
        }
        return -1;
    }
}
