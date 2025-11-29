package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.f;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
interface EbmlReaderOutput {

    /* renamed from: a  reason: collision with root package name */
    public static final int f4715a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f4716b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f4717c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f4718d = 3;
    public static final int e = 4;
    public static final int f = 5;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ElementType {
    }

    void a(int i) throws ParserException;

    void a(int i, double d2) throws ParserException;

    void a(int i, int i2, f fVar) throws IOException, InterruptedException;

    void a(int i, long j) throws ParserException;

    void a(int i, long j, long j2) throws ParserException;

    void a(int i, String str) throws ParserException;

    int b(int i);

    boolean c(int i);
}
