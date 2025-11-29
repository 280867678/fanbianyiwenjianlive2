package com.google.android.exoplayer2.extractor;

import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.e */
/* loaded from: classes.dex */
public interface Extractor {

    /* renamed from: a */
    public static final int f14018a = 0;

    /* renamed from: b */
    public static final int f14019b = 1;

    /* renamed from: c */
    public static final int f14020c = -1;

    /* renamed from: a */
    int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException;

    /* renamed from: a */
    void mo21708a(long j, long j2);

    /* renamed from: a */
    void mo21705a(ExtractorOutput gVar);

    /* renamed from: a */
    boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException;

    /* renamed from: c */
    void mo21704c();
}
