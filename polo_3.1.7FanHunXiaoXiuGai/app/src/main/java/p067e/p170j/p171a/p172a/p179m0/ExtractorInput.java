package p067e.p170j.p171a.p172a.p179m0;

import java.io.IOException;

/* renamed from: e.j.a.a.m0.h */
/* loaded from: classes.dex */
public interface ExtractorInput {
    /* renamed from: a */
    long mo8298a();

    /* renamed from: a */
    void mo8297a(int i) throws IOException, InterruptedException;

    /* renamed from: a */
    void mo8295a(byte[] bArr, int i, int i2) throws IOException, InterruptedException;

    /* renamed from: a */
    boolean mo8296a(int i, boolean z) throws IOException, InterruptedException;

    /* renamed from: a */
    boolean mo8294a(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException;

    /* renamed from: b */
    int mo8292b(int i) throws IOException, InterruptedException;

    /* renamed from: b */
    long mo8293b();

    /* renamed from: b */
    boolean mo8291b(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException;

    /* renamed from: c */
    void mo8290c();

    /* renamed from: c */
    void mo8289c(int i) throws IOException, InterruptedException;

    long getPosition();

    int read(byte[] bArr, int i, int i2) throws IOException, InterruptedException;

    void readFully(byte[] bArr, int i, int i2) throws IOException, InterruptedException;
}
