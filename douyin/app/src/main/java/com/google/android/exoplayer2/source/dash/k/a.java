package com.google.android.exoplayer2.source.dash.k;

import java.util.Collections;
import java.util.List;

/* compiled from: AdaptationSet.java */
/* loaded from: classes.dex */
public class a {
    public static final int f = -1;

    /* renamed from: a  reason: collision with root package name */
    public final int f5146a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5147b;

    /* renamed from: c  reason: collision with root package name */
    public final List<h> f5148c;

    /* renamed from: d  reason: collision with root package name */
    public final List<d> f5149d;
    public final List<d> e;

    public a(int i, int i2, List<h> list, List<d> list2, List<d> list3) {
        List<d> list4;
        List<d> list5;
        this.f5146a = i;
        this.f5147b = i2;
        this.f5148c = Collections.unmodifiableList(list);
        if (list2 == null) {
            list4 = Collections.emptyList();
        } else {
            list4 = Collections.unmodifiableList(list2);
        }
        this.f5149d = list4;
        if (list3 == null) {
            list5 = Collections.emptyList();
        } else {
            list5 = Collections.unmodifiableList(list3);
        }
        this.e = list5;
    }
}
