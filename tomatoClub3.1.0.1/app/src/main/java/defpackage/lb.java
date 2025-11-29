package defpackage;

import java.io.IOException;

/* compiled from: ExtractorInput.java */
/* renamed from: lb  reason: default package */
/* loaded from: classes.dex */
public interface lb {
    long a();

    void a(int i) throws IOException, InterruptedException;

    void a(byte[] bArr, int i, int i2) throws IOException, InterruptedException;

    boolean a(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException;

    int b(int i) throws IOException, InterruptedException;

    long b();

    boolean b(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException;

    void c();

    void c(int i) throws IOException, InterruptedException;

    long getPosition();

    int read(byte[] bArr, int i, int i2) throws IOException, InterruptedException;

    void readFully(byte[] bArr, int i, int i2) throws IOException, InterruptedException;
}
