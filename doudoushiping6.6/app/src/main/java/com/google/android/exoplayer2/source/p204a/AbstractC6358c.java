package com.google.android.exoplayer2.source.p204a;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.source.a.c */
/* loaded from: classes4.dex */
public abstract class AbstractC6358c implements Loader.AbstractC6741c {

    /* renamed from: b */
    public final C6785j f19916b;

    /* renamed from: c */
    public final int f19917c;

    /* renamed from: d */
    public final Format f19918d;

    /* renamed from: e */
    public final int f19919e;
    @AbstractC0209ag

    /* renamed from: f */
    public final Object f19920f;

    /* renamed from: g */
    public final long f19921g;

    /* renamed from: h */
    public final long f19922h;

    /* renamed from: i */
    protected final AbstractC6782h f19923i;

    /* renamed from: e */
    public abstract long mo49197e();

    public AbstractC6358c(AbstractC6782h hVar, C6785j jVar, int i, Format format, int i2, @AbstractC0209ag Object obj, long j, long j2) {
        this.f19923i = (AbstractC6782h) C6808a.m47828a(hVar);
        this.f19916b = (C6785j) C6808a.m47828a(jVar);
        this.f19917c = i;
        this.f19918d = format;
        this.f19919e = i2;
        this.f19920f = obj;
        this.f19921g = j;
        this.f19922h = j2;
    }

    /* renamed from: d */
    public final long m49623d() {
        return this.f19922h - this.f19921g;
    }
}
