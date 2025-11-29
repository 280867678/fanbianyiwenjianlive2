package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.extractor.ogg.StreamReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import de.robv.android.xposed.callbacks.XCallback;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class OpusReader extends StreamReader {

    /* renamed from: n */
    public static final byte[] f15604n = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: o */
    public boolean f15605o;

    /* renamed from: b */
    public static boolean m28946b(ParsableByteArray parsableByteArray) {
        int a = parsableByteArray.m25516a();
        byte[] bArr = f15604n;
        if (a < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        parsableByteArray.m25509a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, f15604n);
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* renamed from: a */
    public void mo28928a(boolean z) {
        super.mo28928a(z);
        if (z) {
            this.f15605o = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* renamed from: a */
    public long mo28931a(ParsableByteArray parsableByteArray) {
        return m28939b(m28947a(parsableByteArray.m25506c()));
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* renamed from: a */
    public boolean mo28929a(ParsableByteArray parsableByteArray, long j, StreamReader.SetupData setupData) {
        boolean z = true;
        if (!this.f15605o) {
            byte[] copyOf = Arrays.copyOf(parsableByteArray.m25506c(), parsableByteArray.m25502e());
            int b = OpusUtil.m29665b(copyOf);
            setupData.f15619a = new Format.Builder().m30504f("audio/opus").m30515c(b).m30491m(48000).m30521a(OpusUtil.m29667a(copyOf)).m30531a();
            this.f15605o = true;
            return true;
        }
        Assertions.m25717a(setupData.f15619a);
        if (parsableByteArray.m25494j() != 1332770163) {
            z = false;
        }
        parsableByteArray.m25499f(0);
        return z;
    }

    /* renamed from: a */
    public final long m28947a(byte[] bArr) {
        int i = bArr[0] & 255;
        int i2 = i & 3;
        int i3 = 2;
        if (i2 == 0) {
            i3 = 1;
        } else if (!(i2 == 1 || i2 == 2)) {
            i3 = bArr[1] & 63;
        }
        int i4 = i >> 3;
        int i5 = i4 & 3;
        return i3 * (i4 >= 16 ? 2500 << i5 : i4 >= 12 ? XCallback.PRIORITY_HIGHEST << (i5 & 1) : i5 == 3 ? 60000 : XCallback.PRIORITY_HIGHEST << i5);
    }
}
