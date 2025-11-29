package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* loaded from: classes.dex */
public final class Sniffer {

    /* renamed from: a */
    public final ParsableByteArray f15345a = new ParsableByteArray(8);

    /* renamed from: b */
    public int f15346b;

    /* renamed from: a */
    public final long m29163a(ExtractorInput extractorInput) throws IOException {
        int i = 0;
        extractorInput.mo29322b(this.f15345a.m25506c(), 0, 1);
        int i2 = this.f15345a.m25506c()[0] & 255;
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
        extractorInput.mo29322b(this.f15345a.m25506c(), 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f15345a.m25506c()[i] & 255) + (i5 << 8);
        }
        this.f15346b += i4 + 1;
        return i5;
    }

    /* renamed from: b */
    public boolean m29162b(ExtractorInput extractorInput) throws IOException {
        long a;
        int i;
        long length = extractorInput.getLength();
        long j = 1024;
        int i2 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        if (i2 != 0 && length <= 1024) {
            j = length;
        }
        int i3 = (int) j;
        extractorInput.mo29322b(this.f15345a.m25506c(), 0, 4);
        long y = this.f15345a.m25479y();
        this.f15346b = 4;
        while (y != 440786851) {
            int i4 = this.f15346b + 1;
            this.f15346b = i4;
            if (i4 == i3) {
                return false;
            }
            extractorInput.mo29322b(this.f15345a.m25506c(), 0, 1);
            y = ((y << 8) & (-256)) | (this.f15345a.m25506c()[0] & 255);
        }
        long a2 = m29163a(extractorInput);
        long j2 = this.f15346b;
        if (a2 == Long.MIN_VALUE || (i2 != 0 && j2 + a2 >= length)) {
            return false;
        }
        while (true) {
            int i5 = this.f15346b;
            long j3 = j2 + a2;
            if (i5 >= j3) {
                return ((long) i5) == j3;
            }
            if (m29163a(extractorInput) != Long.MIN_VALUE && (a = m29163a(extractorInput)) >= 0 && a <= 2147483647L) {
                if (i != 0) {
                    int i6 = (int) a;
                    extractorInput.mo29327a(i6);
                    this.f15346b += i6;
                }
            }
        }
    }
}
