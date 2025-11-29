package com.google.android.exoplayer2.video;

import android.view.Surface;
import p063c.p118i.p119a.p120a.p141j2.C2072r;
import p063c.p118i.p119a.p120a.p141j2.C2073s;

/* renamed from: com.google.android.exoplayer2.video.p */
/* loaded from: classes.dex */
public class C4600p extends C2072r {

    /* renamed from: c */
    public final int f17720c;

    /* renamed from: d */
    public final boolean f17721d;

    public C4600p(Throwable th, C2073s c2073s, Surface surface) {
        super(th, c2073s);
        this.f17720c = System.identityHashCode(surface);
        this.f17721d = surface == null || surface.isValid();
    }
}
