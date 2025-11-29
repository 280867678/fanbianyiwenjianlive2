package com.google.android.exoplayer2.video;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.ParsableNalUnitBitArray;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class HevcConfig {
    @Nullable

    /* renamed from: a */
    public final List<byte[]> f19665a;

    /* renamed from: b */
    public final int f19666b;
    @Nullable

    /* renamed from: c */
    public final String f19667c;

    public HevcConfig(@Nullable List<byte[]> list, int i, @Nullable String str) {
        this.f19665a = list;
        this.f19666b = i;
        this.f19667c = str;
    }

    /* renamed from: a */
    public static HevcConfig m25191a(ParsableByteArray parsableByteArray) throws ParserException {
        try {
            parsableByteArray.m25497g(21);
            int w = parsableByteArray.m25481w() & 3;
            int w2 = parsableByteArray.m25481w();
            int d = parsableByteArray.m25504d();
            int i = 0;
            int i2 = 0;
            while (i < w2) {
                parsableByteArray.m25497g(1);
                int C = parsableByteArray.m25518C();
                int i3 = i2;
                for (int i4 = 0; i4 < C; i4++) {
                    int C2 = parsableByteArray.m25518C();
                    i3 += C2 + 4;
                    parsableByteArray.m25497g(C2);
                }
                i++;
                i2 = i3;
            }
            parsableByteArray.m25499f(d);
            byte[] bArr = new byte[i2];
            int i5 = 0;
            String str = null;
            int i6 = 0;
            while (i5 < w2) {
                int w3 = parsableByteArray.m25481w() & 127;
                int C3 = parsableByteArray.m25518C();
                int i7 = i6;
                String str2 = str;
                for (int i8 = 0; i8 < C3; i8++) {
                    int C4 = parsableByteArray.m25518C();
                    System.arraycopy(NalUnitUtil.f19495a, 0, bArr, i7, NalUnitUtil.f19495a.length);
                    int length = i7 + NalUnitUtil.f19495a.length;
                    System.arraycopy(parsableByteArray.m25506c(), parsableByteArray.m25504d(), bArr, length, C4);
                    if (w3 == 33 && i8 == 0) {
                        str2 = CodecSpecificDataUtil.m25701a(new ParsableNalUnitBitArray(bArr, length, length + C4));
                    }
                    i7 = length + C4;
                    parsableByteArray.m25497g(C4);
                }
                i5++;
                str = str2;
                i6 = i7;
            }
            return new HevcConfig(i2 == 0 ? null : Collections.singletonList(bArr), w + 1, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing HEVC config", e);
        }
    }
}
