package e.j.a.a.m0;

import java.io.IOException;

/* compiled from: ExtractorInput.java */
/* loaded from: classes.dex */
public interface h {
    long a();

    void a(int i2) throws IOException, InterruptedException;

    void a(byte[] bArr, int i2, int i3) throws IOException, InterruptedException;

    boolean a(int i2, boolean z) throws IOException, InterruptedException;

    boolean a(byte[] bArr, int i2, int i3, boolean z) throws IOException, InterruptedException;

    int b(int i2) throws IOException, InterruptedException;

    long b();

    boolean b(byte[] bArr, int i2, int i3, boolean z) throws IOException, InterruptedException;

    void c();

    void c(int i2) throws IOException, InterruptedException;

    long getPosition();

    int read(byte[] bArr, int i2, int i3) throws IOException, InterruptedException;

    void readFully(byte[] bArr, int i2, int i3) throws IOException, InterruptedException;
}
