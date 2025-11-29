package com.google.android.exoplayer2.extractor;

import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.f */
/* loaded from: classes.dex */
public interface ExtractorInput {
    /* renamed from: a */
    int mo23138a(int i) throws IOException, InterruptedException;

    /* renamed from: a */
    int mo23135a(byte[] bArr, int i, int i2) throws IOException, InterruptedException;

    /* renamed from: a */
    void mo23139a();

    /* renamed from: a */
    <E extends Throwable> void mo23136a(long j, E e) throws Throwable;

    /* renamed from: a */
    boolean mo23137a(int i, boolean z) throws IOException, InterruptedException;

    /* renamed from: a */
    boolean mo23134a(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException;

    /* renamed from: b */
    long mo23133b();

    /* renamed from: b */
    void mo23132b(int i) throws IOException, InterruptedException;

    /* renamed from: b */
    void mo23130b(byte[] bArr, int i, int i2) throws IOException, InterruptedException;

    /* renamed from: b */
    boolean mo23131b(int i, boolean z) throws IOException, InterruptedException;

    /* renamed from: b */
    boolean mo23129b(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException;

    /* renamed from: c */
    long mo23128c();

    /* renamed from: c */
    void mo23127c(int i) throws IOException, InterruptedException;

    /* renamed from: c */
    void mo23126c(byte[] bArr, int i, int i2) throws IOException, InterruptedException;

    /* renamed from: d */
    long mo23125d();
}
