package com.google.android.exoplayer2.e0;

import java.io.IOException;

/* compiled from: ExtractorInput.java */
/* loaded from: classes.dex */
public interface f {
    long a();

    void a(int i) throws IOException, InterruptedException;

    <E extends Throwable> void a(long j, E e) throws Throwable;

    void a(byte[] bArr, int i, int i2) throws IOException, InterruptedException;

    boolean a(int i, boolean z) throws IOException, InterruptedException;

    boolean a(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException;

    int b(int i) throws IOException, InterruptedException;

    long b();

    boolean b(int i, boolean z) throws IOException, InterruptedException;

    boolean b(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException;

    void c();

    void c(int i) throws IOException, InterruptedException;

    long getPosition();

    int read(byte[] bArr, int i, int i2) throws IOException, InterruptedException;

    void readFully(byte[] bArr, int i, int i2) throws IOException, InterruptedException;
}
