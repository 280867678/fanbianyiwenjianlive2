package com.google.android.exoplayer2.extractor;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public interface Extractor {

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ReadResult {
    }

    /* renamed from: a */
    int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException;

    /* renamed from: a */
    void mo27317a(long j, long j2);

    /* renamed from: a */
    void mo27314a(ExtractorOutput extractorOutput);

    /* renamed from: a */
    boolean mo27316a(ExtractorInput extractorInput) throws IOException;

    void release();
}
