package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.mkv.c */
/* loaded from: classes.dex */
final class Sniffer {

    /* renamed from: a */
    private static final int f14376a = 1024;

    /* renamed from: b */
    private static final int f14377b = 440786851;

    /* renamed from: c */
    private final ParsableByteArray f14378c = new ParsableByteArray(8);

    /* renamed from: d */
    private int f14379d;

    /* renamed from: a */
    public boolean m23045a(ExtractorInput fVar) throws IOException, InterruptedException {
        long b;
        int i;
        long d = fVar.mo23125d();
        long j = 1024;
        int i2 = (d > (-1L) ? 1 : (d == (-1L) ? 0 : -1));
        if (i2 != 0 && d <= 1024) {
            j = d;
        }
        int i3 = (int) j;
        fVar.mo23126c(this.f14378c.f18482a, 0, 4);
        long q = this.f14378c.m20173q();
        this.f14379d = 4;
        while (q != 440786851) {
            int i4 = this.f14379d + 1;
            this.f14379d = i4;
            if (i4 == i3) {
                return false;
            }
            fVar.mo23126c(this.f14378c.f18482a, 0, 1);
            q = ((q << 8) & (-256)) | (this.f14378c.f18482a[0] & 255);
        }
        long b2 = m23044b(fVar);
        long j2 = this.f14379d;
        if (b2 == Long.MIN_VALUE || (i2 != 0 && j2 + b2 >= d)) {
            return false;
        }
        while (true) {
            int i5 = this.f14379d;
            long j3 = j2 + b2;
            if (i5 >= j3) {
                return ((long) i5) == j3;
            }
            if (m23044b(fVar) != Long.MIN_VALUE && (b = m23044b(fVar)) >= 0 && b <= 2147483647L) {
                if (i != 0) {
                    int i6 = (int) b;
                    fVar.mo23127c(i6);
                    this.f14379d += i6;
                }
            }
        }
    }

    /* renamed from: b */
    private long m23044b(ExtractorInput fVar) throws IOException, InterruptedException {
        int i = 0;
        fVar.mo23126c(this.f14378c.f18482a, 0, 1);
        int i2 = this.f14378c.f18482a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        fVar.mo23126c(this.f14378c.f18482a, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f14378c.f18482a[i] & 255) + (i5 << 8);
        }
        this.f14379d += i4 + 1;
        return i5;
    }
}
