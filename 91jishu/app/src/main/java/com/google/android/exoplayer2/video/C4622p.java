package com.google.android.exoplayer2.video;

import android.view.Surface;
import p063c.p118i.p119a.p120a.p141j2.C2090r;
import p063c.p118i.p119a.p120a.p141j2.C2091s;

/* renamed from: com.google.android.exoplayer2.video.p */
/* loaded from: classes.dex */
public class C4622p extends C2090r {

    /* renamed from: c */
    public final int f17733c;

    /* renamed from: d */
    public final boolean f17734d;

    public C4622p(Throwable th, C2091s c2091s, Surface surface) {
        super(th, c2091s);
        this.f17733c = System.identityHashCode(surface);
        this.f17734d = surface == null || surface.isValid();
    }
}
