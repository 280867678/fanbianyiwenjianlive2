package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
interface EbmlReaderOutput {

    /* renamed from: a */
    public static final int f16132a = 0;

    /* renamed from: b */
    public static final int f16133b = 1;

    /* renamed from: c */
    public static final int f16134c = 2;

    /* renamed from: d */
    public static final int f16135d = 3;

    /* renamed from: e */
    public static final int f16136e = 4;

    /* renamed from: f */
    public static final int f16137f = 5;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ElementType {
    }

    /* renamed from: a */
    int mo25659a(int i);

    /* renamed from: a */
    void mo25658a(int i, double d) throws ParserException;

    /* renamed from: a */
    void mo25657a(int i, int i2, ExtractorInput fVar) throws IOException, InterruptedException;

    /* renamed from: a */
    void mo25656a(int i, long j) throws ParserException;

    /* renamed from: a */
    void mo25655a(int i, long j, long j2) throws ParserException;

    /* renamed from: a */
    void mo25654a(int i, String str) throws ParserException;

    /* renamed from: b */
    boolean mo25653b(int i);

    /* renamed from: c */
    void mo25652c(int i) throws ParserException;
}
