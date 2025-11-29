package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.upstream.DataReader;
import java.io.IOException;

/* loaded from: classes.dex */
public interface ExtractorInput extends DataReader {
    /* renamed from: a */
    int mo29325a(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: a */
    void mo29327a(int i) throws IOException;

    /* renamed from: a */
    boolean mo29326a(int i, boolean z) throws IOException;

    /* renamed from: a */
    boolean mo29324a(byte[] bArr, int i, int i2, boolean z) throws IOException;

    /* renamed from: b */
    int mo29323b(int i) throws IOException;

    /* renamed from: b */
    void mo29322b(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: b */
    boolean mo29321b(byte[] bArr, int i, int i2, boolean z) throws IOException;

    /* renamed from: c */
    void mo29320c(int i) throws IOException;

    /* renamed from: e */
    void mo29319e();

    /* renamed from: f */
    long mo29237f();

    long getLength();

    long getPosition();

    @Override // com.google.android.exoplayer2.upstream.DataReader
    int read(byte[] bArr, int i, int i2) throws IOException;

    void readFully(byte[] bArr, int i, int i2) throws IOException;
}
