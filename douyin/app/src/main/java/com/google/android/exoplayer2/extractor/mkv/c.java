package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;

/* compiled from: Sniffer.java */
/* loaded from: classes.dex */
final class c {

    /* renamed from: c  reason: collision with root package name */
    private static final int f4734c = 1024;

    /* renamed from: d  reason: collision with root package name */
    private static final int f4735d = 440786851;

    /* renamed from: a  reason: collision with root package name */
    private final q f4736a = new q(8);

    /* renamed from: b  reason: collision with root package name */
    private int f4737b;

    private long b(f fVar) throws IOException, InterruptedException {
        int i = 0;
        fVar.a(this.f4736a.f5683a, 0, 1);
        int i2 = this.f4736a.f5683a[0] & 255;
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
        fVar.a(this.f4736a.f5683a, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f4736a.f5683a[i] & 255) + (i5 << 8);
        }
        this.f4737b += i4 + 1;
        return i5;
    }

    public boolean a(f fVar) throws IOException, InterruptedException {
        long b2;
        int i;
        long a2 = fVar.a();
        long j = 1024;
        int i2 = (a2 > (-1L) ? 1 : (a2 == (-1L) ? 0 : -1));
        if (i2 != 0 && a2 <= 1024) {
            j = a2;
        }
        int i3 = (int) j;
        fVar.a(this.f4736a.f5683a, 0, 4);
        long z = this.f4736a.z();
        this.f4737b = 4;
        while (z != 440786851) {
            int i4 = this.f4737b + 1;
            this.f4737b = i4;
            if (i4 == i3) {
                return false;
            }
            fVar.a(this.f4736a.f5683a, 0, 1);
            z = ((z << 8) & (-256)) | (this.f4736a.f5683a[0] & 255);
        }
        long b3 = b(fVar);
        long j2 = this.f4737b;
        if (b3 == Long.MIN_VALUE || (i2 != 0 && j2 + b3 >= a2)) {
            return false;
        }
        while (true) {
            int i5 = this.f4737b;
            long j3 = j2 + b3;
            if (i5 >= j3) {
                return ((long) i5) == j3;
            }
            if (b(fVar) != Long.MIN_VALUE && (b2 = b(fVar)) >= 0 && b2 <= 2147483647L) {
                if (i != 0) {
                    int i6 = (int) b2;
                    fVar.a(i6);
                    this.f4737b += i6;
                }
            }
        }
    }
}
