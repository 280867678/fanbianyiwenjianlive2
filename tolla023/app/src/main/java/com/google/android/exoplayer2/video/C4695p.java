package com.google.android.exoplayer2.video;

import android.view.Surface;
import p063c.p120j.p121a.p122a.p143j2.C2114r;
import p063c.p120j.p121a.p122a.p143j2.C2115s;

/* renamed from: com.google.android.exoplayer2.video.p */
/* loaded from: classes.dex */
public class C4695p extends C2114r {

    /* renamed from: c */
    public final int f17906c;

    /* renamed from: d */
    public final boolean f17907d;

    public C4695p(Throwable th, C2115s c2115s, Surface surface) {
        super(th, c2115s);
        this.f17906c = System.identityHashCode(surface);
        this.f17907d = surface == null || surface.isValid();
    }
}
