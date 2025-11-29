package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* loaded from: classes.dex */
public final class BundledExtractorsAdapter implements ProgressiveMediaExtractor {

    /* renamed from: a */
    public final ExtractorsFactory f16504a;
    @Nullable

    /* renamed from: b */
    public Extractor f16505b;
    @Nullable

    /* renamed from: c */
    public ExtractorInput f16506c;

    public BundledExtractorsAdapter(ExtractorsFactory extractorsFactory) {
        this.f16504a = extractorsFactory;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
        if (r6.getPosition() != r11) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
        if (r6.getPosition() != r11) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0071, code lost:
        r1 = false;
     */
    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo28125a(com.google.android.exoplayer2.upstream.DataReader r8, android.net.Uri r9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10, long r11, long r13, com.google.android.exoplayer2.extractor.ExtractorOutput r15) throws java.io.IOException {
        /*
            r7 = this;
            com.google.android.exoplayer2.extractor.DefaultExtractorInput r6 = new com.google.android.exoplayer2.extractor.DefaultExtractorInput
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.f16506c = r6
            com.google.android.exoplayer2.extractor.Extractor r8 = r7.f16505b
            if (r8 == 0) goto L10
            return
        L10:
            com.google.android.exoplayer2.extractor.ExtractorsFactory r8 = r7.f16504a
            com.google.android.exoplayer2.extractor.Extractor[] r8 = r8.mo29361a(r9, r10)
            int r10 = r8.length
            r13 = 0
            r14 = 1
            if (r10 != r14) goto L20
            r8 = r8[r13]
            r7.f16505b = r8
            goto L81
        L20:
            int r10 = r8.length
            r0 = 0
        L22:
            if (r0 >= r10) goto L7d
            r1 = r8[r0]
            boolean r2 = r1.mo27316a(r6)     // Catch: java.lang.Throwable -> L4f java.io.EOFException -> L64
            if (r2 == 0) goto L42
            r7.f16505b = r1     // Catch: java.lang.Throwable -> L4f java.io.EOFException -> L64
            com.google.android.exoplayer2.extractor.Extractor r10 = r7.f16505b
            if (r10 != 0) goto L3a
            long r0 = r6.getPosition()
            int r10 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r10 != 0) goto L3b
        L3a:
            r13 = 1
        L3b:
            com.google.android.exoplayer2.util.Assertions.m25710b(r13)
            r6.mo29319e()
            goto L7d
        L42:
            com.google.android.exoplayer2.extractor.Extractor r1 = r7.f16505b
            if (r1 != 0) goto L73
            long r1 = r6.getPosition()
            int r3 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r3 != 0) goto L71
            goto L73
        L4f:
            r8 = move-exception
            com.google.android.exoplayer2.extractor.Extractor r9 = r7.f16505b
            if (r9 != 0) goto L5c
            long r9 = r6.getPosition()
            int r15 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r15 != 0) goto L5d
        L5c:
            r13 = 1
        L5d:
            com.google.android.exoplayer2.util.Assertions.m25710b(r13)
            r6.mo29319e()
            throw r8
        L64:
            com.google.android.exoplayer2.extractor.Extractor r1 = r7.f16505b
            if (r1 != 0) goto L73
            long r1 = r6.getPosition()
            int r3 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r3 != 0) goto L71
            goto L73
        L71:
            r1 = 0
            goto L74
        L73:
            r1 = 1
        L74:
            com.google.android.exoplayer2.util.Assertions.m25710b(r1)
            r6.mo29319e()
            int r0 = r0 + 1
            goto L22
        L7d:
            com.google.android.exoplayer2.extractor.Extractor r10 = r7.f16505b
            if (r10 == 0) goto L87
        L81:
            com.google.android.exoplayer2.extractor.Extractor r8 = r7.f16505b
            r8.mo27314a(r15)
            return
        L87:
            com.google.android.exoplayer2.source.UnrecognizedInputFormatException r10 = new com.google.android.exoplayer2.source.UnrecognizedInputFormatException
            java.lang.String r8 = com.google.android.exoplayer2.util.Util.m25287b(r8)
            java.lang.String r11 = java.lang.String.valueOf(r8)
            int r11 = r11.length()
            int r11 = r11 + 58
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r11)
            java.lang.String r11 = "None of the available extractors ("
            r12.append(r11)
            r12.append(r8)
            java.lang.String r8 = ") could read the stream."
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            com.google.android.exoplayer2.util.Assertions.m25717a(r9)
            android.net.Uri r9 = (android.net.Uri) r9
            r10.<init>(r8, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.BundledExtractorsAdapter.mo28125a(com.google.android.exoplayer2.upstream.DataReader, android.net.Uri, java.util.Map, long, long, com.google.android.exoplayer2.extractor.ExtractorOutput):void");
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* renamed from: b */
    public long mo28124b() {
        ExtractorInput extractorInput = this.f16506c;
        if (extractorInput != null) {
            return extractorInput.getPosition();
        }
        return -1L;
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    public void release() {
        Extractor extractor = this.f16505b;
        if (extractor != null) {
            extractor.release();
            this.f16505b = null;
        }
        this.f16506c = null;
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* renamed from: a */
    public void mo28128a() {
        Extractor extractor = this.f16505b;
        if (extractor instanceof Mp3Extractor) {
            ((Mp3Extractor) extractor).m29143b();
        }
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* renamed from: a */
    public void mo28127a(long j, long j2) {
        Extractor extractor = this.f16505b;
        Assertions.m25717a(extractor);
        extractor.mo27317a(j, j2);
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* renamed from: a */
    public int mo28126a(PositionHolder positionHolder) throws IOException {
        Extractor extractor = this.f16505b;
        Assertions.m25717a(extractor);
        ExtractorInput extractorInput = this.f16506c;
        Assertions.m25717a(extractorInput);
        return extractor.mo27315a(extractorInput, positionHolder);
    }
}
