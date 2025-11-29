package com.google.android.exoplayer2.extractor;

import java.io.IOException;

/* loaded from: classes.dex */
public class ForwardingExtractorInput implements ExtractorInput {

    /* renamed from: a */
    public final ExtractorInput f15079a;

    public ForwardingExtractorInput(ExtractorInput extractorInput) {
        this.f15079a = extractorInput;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public int mo29325a(byte[] bArr, int i, int i2) throws IOException {
        return this.f15079a.mo29325a(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public boolean mo29321b(byte[] bArr, int i, int i2, boolean z) throws IOException {
        return this.f15079a.mo29321b(bArr, i, i2, z);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: c */
    public void mo29320c(int i) throws IOException {
        this.f15079a.mo29320c(i);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: e */
    public void mo29319e() {
        this.f15079a.mo29319e();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: f */
    public long mo29237f() {
        return this.f15079a.mo29237f();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getLength() {
        return this.f15079a.getLength();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getPosition() {
        return this.f15079a.getPosition();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput, com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return this.f15079a.read(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.f15079a.readFully(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public boolean mo29324a(byte[] bArr, int i, int i2, boolean z) throws IOException {
        return this.f15079a.mo29324a(bArr, i, i2, z);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public int mo29323b(int i) throws IOException {
        return this.f15079a.mo29323b(i);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public boolean mo29326a(int i, boolean z) throws IOException {
        return this.f15079a.mo29326a(i, z);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public void mo29322b(byte[] bArr, int i, int i2) throws IOException {
        this.f15079a.mo29322b(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public void mo29327a(int i) throws IOException {
        this.f15079a.mo29327a(i);
    }
}
