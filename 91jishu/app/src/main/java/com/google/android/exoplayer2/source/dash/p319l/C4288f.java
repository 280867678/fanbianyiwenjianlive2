package com.google.android.exoplayer2.source.dash.p319l;

import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.l.f */
/* loaded from: classes.dex */
public class C4288f {

    /* renamed from: a */
    public final String f16086a;

    /* renamed from: b */
    public final long f16087b;

    /* renamed from: c */
    public final List<C4282a> f16088c;

    /* renamed from: d */
    public final List<C4287e> f16089d;

    /* renamed from: e */
    public final C4286d f16090e;

    public C4288f(String str, long j, List<C4282a> list, List<C4287e> list2) {
        this(str, j, list, list2, null);
    }

    public C4288f(String str, long j, List<C4282a> list, List<C4287e> list2, C4286d c4286d) {
        this.f16086a = str;
        this.f16087b = j;
        this.f16088c = Collections.unmodifiableList(list);
        this.f16089d = Collections.unmodifiableList(list2);
        this.f16090e = c4286d;
    }

    /* renamed from: a */
    public int m12056a(int i) {
        int size = this.f16088c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f16088c.get(i2).f16048b == i) {
                return i2;
            }
        }
        return -1;
    }
}
