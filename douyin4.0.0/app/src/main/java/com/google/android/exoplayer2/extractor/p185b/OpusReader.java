package com.google.android.exoplayer2.extractor.p185b;

import com.blankj.utilcode.constant.TimeConstants;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.p185b.StreamReader;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.b.g */
/* loaded from: classes.dex */
final class OpusReader extends StreamReader {

    /* renamed from: a */
    private static final int f15938a = 3840;

    /* renamed from: b */
    private static final int f15939b = 48000;

    /* renamed from: c */
    private static final int f15940c = C2855ab.m22906h("Opus");

    /* renamed from: d */
    private static final byte[] f15941d = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: e */
    private boolean f15942e;

    /* renamed from: a */
    public static boolean m25786a(ParsableByteArray qVar) {
        int b = qVar.m22778b();
        byte[] bArr = f15941d;
        if (b < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        qVar.m22779a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, f15941d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.extractor.p185b.StreamReader
    /* renamed from: a */
    public void mo25760a(boolean z) {
        super.mo25760a(z);
        if (z) {
            this.f15942e = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p185b.StreamReader
    /* renamed from: b */
    protected long mo25759b(ParsableByteArray qVar) {
        return m25778b(m25784a(qVar.f20508a));
    }

    @Override // com.google.android.exoplayer2.extractor.p185b.StreamReader
    /* renamed from: a */
    protected boolean mo25761a(ParsableByteArray qVar, long j, StreamReader.C2509a aVar) throws IOException, InterruptedException {
        boolean z = true;
        if (!this.f15942e) {
            byte[] copyOf = Arrays.copyOf(qVar.f20508a, qVar.m22776c());
            int i = copyOf[9] & 255;
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(copyOf);
            m25785a(arrayList, ((copyOf[11] & 255) << 8) | (copyOf[10] & 255));
            m25785a(arrayList, f15938a);
            aVar.f15960a = Format.m26365a(null, MimeTypes.f20422H, null, -1, -1, i, f15939b, arrayList, null, 0, null);
            this.f15942e = true;
            return true;
        }
        if (qVar.m22756s() != f15940c) {
            z = false;
        }
        qVar.m22775c(0);
        return z;
    }

    /* renamed from: a */
    private void m25785a(List<byte[]> list, int i) {
        list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((i * C2423C.f15174h) / 48000).array());
    }

    /* renamed from: a */
    private long m25784a(byte[] bArr) {
        int i;
        int i2 = bArr[0] & 255;
        switch (i2 & 3) {
            case 0:
                i = 1;
                break;
            case 1:
            case 2:
                i = 2;
                break;
            default:
                i = bArr[1] & 63;
                break;
        }
        int i3 = i2 >> 3;
        int i4 = i3 & 3;
        return i * (i3 >= 16 ? DefaultLoadControl.f17183c << i4 : i3 >= 12 ? 10000 << (i4 & 1) : i4 == 3 ? TimeConstants.f12254c : 10000 << i4);
    }
}
