package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* loaded from: classes.dex */
public final class Sniffer {

    /* renamed from: a */
    public static final int[] f15522a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* renamed from: a */
    public static boolean m28985a(ExtractorInput extractorInput) throws IOException {
        return m28983a(extractorInput, true, false);
    }

    /* renamed from: a */
    public static boolean m28984a(ExtractorInput extractorInput, boolean z) throws IOException {
        return m28983a(extractorInput, false, z);
    }

    /* renamed from: a */
    public static boolean m28983a(ExtractorInput extractorInput, boolean z, boolean z2) throws IOException {
        boolean z3;
        boolean z4;
        boolean z5;
        long length = extractorInput.getLength();
        long j = 4096;
        long j2 = -1;
        int i = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        if (i != 0 && length <= 4096) {
            j = length;
        }
        int i2 = (int) j;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        boolean z6 = false;
        int i3 = 0;
        boolean z7 = false;
        while (i3 < i2) {
            parsableByteArray.m25503d(8);
            byte[] c = parsableByteArray.m25506c();
            int i4 = z6 ? 1 : 0;
            int i5 = z6 ? 1 : 0;
            int i6 = z6 ? 1 : 0;
            int i7 = z6 ? 1 : 0;
            if (!extractorInput.mo29324a(c, i4, 8, true)) {
                break;
            }
            long y = parsableByteArray.m25479y();
            int j3 = parsableByteArray.m25494j();
            int i8 = 16;
            if (y == 1) {
                extractorInput.mo29322b(parsableByteArray.m25506c(), 8, 8);
                parsableByteArray.m25501e(16);
                y = parsableByteArray.m25485s();
            } else {
                if (y == 0) {
                    long length2 = extractorInput.getLength();
                    if (length2 != j2) {
                        y = (length2 - extractorInput.mo29237f()) + 8;
                    }
                }
                i8 = 8;
            }
            long j4 = i8;
            if (y < j4) {
                return z6;
            }
            i3 += i8;
            if (j3 == 1836019574) {
                i2 += (int) y;
                if (i != 0 && i2 > length) {
                    i2 = (int) length;
                }
                j2 = -1;
            } else if (j3 == 1836019558 || j3 == 1836475768) {
                z3 = false;
                z4 = true;
                break;
            } else {
                int i9 = i2;
                long j5 = y;
                if ((i3 + y) - j4 >= i9) {
                    break;
                }
                int i10 = (int) (j5 - j4);
                i3 += i10;
                if (j3 == 1718909296) {
                    if (i10 < 8) {
                        return false;
                    }
                    parsableByteArray.m25503d(i10);
                    extractorInput.mo29322b(parsableByteArray.m25506c(), 0, i10);
                    int i11 = i10 / 4;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= i11) {
                            z5 = z7;
                            break;
                        }
                        z5 = true;
                        if (i12 == 1) {
                            parsableByteArray.m25497g(4);
                        } else if (m28986a(parsableByteArray.m25494j(), z2)) {
                            break;
                        }
                        i12++;
                    }
                    if (!z5) {
                        return false;
                    }
                    z7 = z5;
                } else if (i10 != 0) {
                    extractorInput.mo29327a(i10);
                }
                i2 = i9;
                j2 = -1;
                z6 = false;
            }
        }
        z3 = false;
        z4 = false;
        if (!z7 || z != z4) {
            return z3;
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m28986a(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : f15522a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
