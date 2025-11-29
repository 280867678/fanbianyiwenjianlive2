package com.google.android.exoplayer2.source.dash.p190a;

import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.a */
/* loaded from: classes.dex */
public class AdaptationSet {

    /* renamed from: a */
    public static final int f18016a = -1;

    /* renamed from: b */
    public final int f18017b;

    /* renamed from: c */
    public final int f18018c;

    /* renamed from: d */
    public final List<Representation> f18019d;

    /* renamed from: e */
    public final List<Descriptor> f18020e;

    /* renamed from: f */
    public final List<Descriptor> f18021f;

    public AdaptationSet(int i, int i2, List<Representation> list, List<Descriptor> list2, List<Descriptor> list3) {
        List<Descriptor> list4;
        List<Descriptor> list5;
        this.f18017b = i;
        this.f18018c = i2;
        this.f18019d = Collections.unmodifiableList(list);
        if (list2 == null) {
            list4 = Collections.emptyList();
        } else {
            list4 = Collections.unmodifiableList(list2);
        }
        this.f18020e = list4;
        if (list3 == null) {
            list5 = Collections.emptyList();
        } else {
            list5 = Collections.unmodifiableList(list3);
        }
        this.f18021f = list5;
    }
}
