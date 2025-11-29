package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
interface EbmlReaderOutput {

    /* renamed from: a */
    public static final int f14106a = 0;

    /* renamed from: b */
    public static final int f14107b = 1;

    /* renamed from: c */
    public static final int f14108c = 2;

    /* renamed from: d */
    public static final int f14109d = 3;

    /* renamed from: e */
    public static final int f14110e = 4;

    /* renamed from: f */
    public static final int f14111f = 5;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ElementType {
    }

    /* renamed from: a */
    int mo23074a(int i);

    /* renamed from: a */
    void mo23073a(int i, double d) throws ParserException;

    /* renamed from: a */
    void mo23072a(int i, int i2, ExtractorInput fVar) throws IOException, InterruptedException;

    /* renamed from: a */
    void mo23071a(int i, long j) throws ParserException;

    /* renamed from: a */
    void mo23070a(int i, long j, long j2) throws ParserException;

    /* renamed from: a */
    void mo23069a(int i, String str) throws ParserException;

    /* renamed from: b */
    boolean mo23068b(int i);

    /* renamed from: c */
    void mo23067c(int i) throws ParserException;
}
