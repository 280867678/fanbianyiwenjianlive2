package com.google.android.exoplayer2.extractor.p198b;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.extractor.b.c */
/* loaded from: classes4.dex */
interface AbstractC6096c {

    /* renamed from: a */
    public static final int f18015a = 0;

    /* renamed from: b */
    public static final int f18016b = 1;

    /* renamed from: c */
    public static final int f18017c = 2;

    /* renamed from: d */
    public static final int f18018d = 3;

    /* renamed from: e */
    public static final int f18019e = 4;

    /* renamed from: f */
    public static final int f18020f = 5;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.b.c$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6097a {
    }

    /* renamed from: a */
    int mo50563a(int i);

    /* renamed from: a */
    void mo50562a(int i, double d) throws ParserException;

    /* renamed from: a */
    void mo50561a(int i, int i2, AbstractC6140f fVar) throws IOException, InterruptedException;

    /* renamed from: a */
    void mo50560a(int i, long j) throws ParserException;

    /* renamed from: a */
    void mo50559a(int i, long j, long j2) throws ParserException;

    /* renamed from: a */
    void mo50558a(int i, String str) throws ParserException;

    /* renamed from: b */
    boolean mo50557b(int i);

    /* renamed from: c */
    void mo50556c(int i) throws ParserException;
}
