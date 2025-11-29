package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;
import p013c.p017b.p018a.p019a.p024e.TrackOutput;

/* loaded from: classes.dex */
public final class DummyTrackOutput implements TrackOutput {

    /* renamed from: a */
    public final byte[] f15058a = new byte[4096];

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public /* synthetic */ int mo27490a(DataReader dataReader, int i, boolean z) throws IOException {
        return TrackOutput.m35958a(this, dataReader, i, z);
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public int mo27489a(DataReader dataReader, int i, boolean z, int i2) throws IOException {
        int read = dataReader.read(this.f15058a, 0, Math.min(this.f15058a.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public void mo27486a(long j, int i, int i2, int i3, @Nullable TrackOutput.CryptoData cryptoData) {
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public void mo27492a(Format format) {
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public /* synthetic */ void mo27488a(ParsableByteArray parsableByteArray, int i) {
        p013c.p017b.p018a.p019a.p024e.TrackOutput.m35957a(this, parsableByteArray, i);
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public void mo27487a(ParsableByteArray parsableByteArray, int i, int i2) {
        parsableByteArray.m25497g(i);
    }
}
