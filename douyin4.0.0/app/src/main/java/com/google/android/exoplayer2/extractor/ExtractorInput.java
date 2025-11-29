package com.google.android.exoplayer2.extractor;

import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.f */
/* loaded from: classes.dex */
public interface ExtractorInput {
    /* renamed from: a */
    int mo25723a(int i) throws IOException, InterruptedException;

    /* renamed from: a */
    int mo25720a(byte[] bArr, int i, int i2) throws IOException, InterruptedException;

    /* renamed from: a */
    void mo25724a();

    /* renamed from: a */
    <E extends Throwable> void mo25721a(long j, E e) throws Throwable;

    /* renamed from: a */
    boolean mo25722a(int i, boolean z) throws IOException, InterruptedException;

    /* renamed from: a */
    boolean mo25719a(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException;

    /* renamed from: b */
    long mo25718b();

    /* renamed from: b */
    void mo25717b(int i) throws IOException, InterruptedException;

    /* renamed from: b */
    void mo25715b(byte[] bArr, int i, int i2) throws IOException, InterruptedException;

    /* renamed from: b */
    boolean mo25716b(int i, boolean z) throws IOException, InterruptedException;

    /* renamed from: b */
    boolean mo25714b(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException;

    /* renamed from: c */
    long mo25713c();

    /* renamed from: c */
    void mo25712c(int i) throws IOException, InterruptedException;

    /* renamed from: c */
    void mo25711c(byte[] bArr, int i, int i2) throws IOException, InterruptedException;

    /* renamed from: d */
    long mo25710d();
}
