package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public interface EbmlProcessor {

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ElementType {
    }

    /* renamed from: a */
    void mo29188a(int i) throws ParserException;

    /* renamed from: a */
    void mo29187a(int i, double d) throws ParserException;

    /* renamed from: a */
    void mo29186a(int i, int i2, ExtractorInput extractorInput) throws IOException;

    /* renamed from: a */
    void mo29185a(int i, long j) throws ParserException;

    /* renamed from: a */
    void mo29184a(int i, long j, long j2) throws ParserException;

    /* renamed from: a */
    void mo29183a(int i, String str) throws ParserException;

    /* renamed from: b */
    int mo29182b(int i);

    /* renamed from: c */
    boolean mo29181c(int i);
}
