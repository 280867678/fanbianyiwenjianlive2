package com.google.android.exoplayer2.extractor;

import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.e */
/* loaded from: classes.dex */
public interface Extractor {

    /* renamed from: a */
    public static final int f16044a = 0;

    /* renamed from: b */
    public static final int f16045b = 1;

    /* renamed from: c */
    public static final int f16046c = -1;

    /* renamed from: a */
    int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException;

    /* renamed from: a */
    void mo24293a(long j, long j2);

    /* renamed from: a */
    void mo24290a(ExtractorOutput gVar);

    /* renamed from: a */
    boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException;

    /* renamed from: c */
    void mo24289c();
}
