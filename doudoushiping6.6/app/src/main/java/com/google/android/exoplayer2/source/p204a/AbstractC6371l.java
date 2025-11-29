package com.google.android.exoplayer2.source.p204a;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.source.a.l */
/* loaded from: classes4.dex */
public abstract class AbstractC6371l extends AbstractC6358c {

    /* renamed from: j */
    public final long f19981j;

    /* renamed from: g */
    public abstract boolean mo49196g();

    public AbstractC6371l(AbstractC6782h hVar, C6785j jVar, Format format, int i, Object obj, long j, long j2, long j3) {
        super(hVar, jVar, 1, format, i, obj, j, j2);
        C6808a.m47828a(format);
        this.f19981j = j3;
    }

    /* renamed from: f */
    public long mo49585f() {
        long j = this.f19981j;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }
}
