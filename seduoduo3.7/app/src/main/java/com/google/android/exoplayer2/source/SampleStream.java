package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public interface SampleStream {

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ReadDataResult {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ReadFlags {
    }

    /* renamed from: a */
    int mo27157a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i);

    /* renamed from: a */
    void mo27158a() throws IOException;

    /* renamed from: b */
    boolean mo27156b();

    /* renamed from: d */
    int mo27155d(long j);
}
