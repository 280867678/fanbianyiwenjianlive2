package com.google.android.exoplayer2.video;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class AvcConfig {

    /* renamed from: a */
    public final List<byte[]> f19592a;

    /* renamed from: b */
    public final int f19593b;

    /* renamed from: c */
    public final int f19594c;

    /* renamed from: d */
    public final int f19595d;

    /* renamed from: e */
    public final float f19596e;
    @Nullable

    /* renamed from: f */
    public final String f19597f;

    public AvcConfig(List<byte[]> list, int i, int i2, int i3, float f, @Nullable String str) {
        this.f19592a = list;
        this.f19593b = i;
        this.f19594c = i2;
        this.f19595d = i3;
        this.f19596e = f;
        this.f19597f = str;
    }

    /* renamed from: a */
    public static byte[] m25253a(ParsableByteArray parsableByteArray) {
        int C = parsableByteArray.m25518C();
        int d = parsableByteArray.m25504d();
        parsableByteArray.m25497g(C);
        return CodecSpecificDataUtil.m25696a(parsableByteArray.m25506c(), d, C);
    }

    /* renamed from: b */
    public static AvcConfig m25252b(ParsableByteArray parsableByteArray) throws ParserException {
        float f;
        int i;
        try {
            parsableByteArray.m25497g(4);
            int w = (parsableByteArray.m25481w() & 3) + 1;
            if (w != 3) {
                ArrayList arrayList = new ArrayList();
                int w2 = parsableByteArray.m25481w() & 31;
                for (int i2 = 0; i2 < w2; i2++) {
                    arrayList.add(m25253a(parsableByteArray));
                }
                int w3 = parsableByteArray.m25481w();
                for (int i3 = 0; i3 < w3; i3++) {
                    arrayList.add(m25253a(parsableByteArray));
                }
                String str = null;
                int i4 = -1;
                if (w2 > 0) {
                    NalUnitUtil.SpsData c = NalUnitUtil.m25552c((byte[]) arrayList.get(0), w, ((byte[]) arrayList.get(0)).length);
                    int i5 = c.f19506e;
                    int i6 = c.f19507f;
                    float f2 = c.f19508g;
                    str = CodecSpecificDataUtil.m25702a(c.f19502a, c.f19503b, c.f19504c);
                    i4 = i5;
                    i = i6;
                    f = f2;
                } else {
                    i = -1;
                    f = 1.0f;
                }
                return new AvcConfig(arrayList, w, i4, i, f, str);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing AVC config", e);
        }
    }
}
