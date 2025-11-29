package com.google.android.exoplayer2.source.dash.p170a;

import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.a */
/* loaded from: classes.dex */
public class AdaptationSet {

    /* renamed from: a */
    public static final int f15990a = -1;

    /* renamed from: b */
    public final int f15991b;

    /* renamed from: c */
    public final int f15992c;

    /* renamed from: d */
    public final List<Representation> f15993d;

    /* renamed from: e */
    public final List<Descriptor> f15994e;

    /* renamed from: f */
    public final List<Descriptor> f15995f;

    public AdaptationSet(int i, int i2, List<Representation> list, List<Descriptor> list2, List<Descriptor> list3) {
        List<Descriptor> list4;
        List<Descriptor> list5;
        this.f15991b = i;
        this.f15992c = i2;
        this.f15993d = Collections.unmodifiableList(list);
        if (list2 == null) {
            list4 = Collections.emptyList();
        } else {
            list4 = Collections.unmodifiableList(list2);
        }
        this.f15994e = list4;
        if (list3 == null) {
            list5 = Collections.emptyList();
        } else {
            list5 = Collections.unmodifiableList(list3);
        }
        this.f15995f = list5;
    }
}
