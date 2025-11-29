package com.google.android.exoplayer2.source.dash.p205a;

import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.a */
/* loaded from: classes4.dex */
public class C6406a {

    /* renamed from: a */
    public static final int f20109a = -1;

    /* renamed from: b */
    public final int f20110b;

    /* renamed from: c */
    public final int f20111c;

    /* renamed from: d */
    public final List<AbstractC6414h> f20112d;

    /* renamed from: e */
    public final List<C6410d> f20113e;

    /* renamed from: f */
    public final List<C6410d> f20114f;

    public C6406a(int i, int i2, List<AbstractC6414h> list, List<C6410d> list2, List<C6410d> list3) {
        List<C6410d> list4;
        List<C6410d> list5;
        this.f20110b = i;
        this.f20111c = i2;
        this.f20112d = Collections.unmodifiableList(list);
        if (list2 == null) {
            list4 = Collections.emptyList();
        } else {
            list4 = Collections.unmodifiableList(list2);
        }
        this.f20113e = list4;
        if (list3 == null) {
            list5 = Collections.emptyList();
        } else {
            list5 = Collections.unmodifiableList(list3);
        }
        this.f20114f = list5;
    }
}
