package com.google.android.exoplayer2.source.p204a;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;

/* renamed from: com.google.android.exoplayer2.source.a.a */
/* loaded from: classes4.dex */
public abstract class AbstractC6356a extends AbstractC6371l {

    /* renamed from: a */
    public final long f19910a;

    /* renamed from: k */
    private C6357b f19911k;

    /* renamed from: l */
    private int[] f19912l;

    public AbstractC6356a(AbstractC6782h hVar, C6785j jVar, Format format, int i, Object obj, long j, long j2, long j3, long j4) {
        super(hVar, jVar, format, i, obj, j, j2, j4);
        this.f19910a = j3;
    }

    /* renamed from: a */
    public void m49627a(C6357b bVar) {
        this.f19911k = bVar;
        this.f19912l = bVar.m49625a();
    }

    /* renamed from: a */
    public final int m49628a(int i) {
        return this.f19912l[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final C6357b m49626c() {
        return this.f19911k;
    }
}
