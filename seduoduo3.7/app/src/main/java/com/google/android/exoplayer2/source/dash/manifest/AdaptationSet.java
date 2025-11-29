package com.google.android.exoplayer2.source.dash.manifest;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class AdaptationSet {

    /* renamed from: a */
    public final int f17147a;

    /* renamed from: b */
    public final int f17148b;

    /* renamed from: c */
    public final List<Representation> f17149c;

    /* renamed from: d */
    public final List<Descriptor> f17150d;

    /* renamed from: e */
    public final List<Descriptor> f17151e;

    /* renamed from: f */
    public final List<Descriptor> f17152f;

    public AdaptationSet(int i, int i2, List<Representation> list, List<Descriptor> list2, List<Descriptor> list3, List<Descriptor> list4) {
        this.f17147a = i;
        this.f17148b = i2;
        this.f17149c = Collections.unmodifiableList(list);
        this.f17150d = Collections.unmodifiableList(list2);
        this.f17151e = Collections.unmodifiableList(list3);
        this.f17152f = Collections.unmodifiableList(list4);
    }
}
