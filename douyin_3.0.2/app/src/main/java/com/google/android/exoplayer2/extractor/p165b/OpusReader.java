package com.google.android.exoplayer2.extractor.p165b;

import com.blankj.utilcode.constant.TimeConstants;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.p165b.StreamReader;
import com.google.android.exoplayer2.util.C2493ab;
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
    private static final int f13912a = 3840;

    /* renamed from: b */
    private static final int f13913b = 48000;

    /* renamed from: c */
    private static final int f13914c = C2493ab.m20321h("Opus");

    /* renamed from: d */
    private static final byte[] f13915d = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: e */
    private boolean f13916e;

    /* renamed from: a */
    public static boolean m23201a(ParsableByteArray qVar) {
        int b = qVar.m20193b();
        byte[] bArr = f13915d;
        if (b < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        qVar.m20194a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, f13915d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.extractor.p165b.StreamReader
    /* renamed from: a */
    public void mo23175a(boolean z) {
        super.mo23175a(z);
        if (z) {
            this.f13916e = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p165b.StreamReader
    /* renamed from: b */
    protected long mo23174b(ParsableByteArray qVar) {
        return m23193b(m23199a(qVar.f18482a));
    }

    @Override // com.google.android.exoplayer2.extractor.p165b.StreamReader
    /* renamed from: a */
    protected boolean mo23176a(ParsableByteArray qVar, long j, StreamReader.C2147a aVar) throws IOException, InterruptedException {
        boolean z = true;
        if (!this.f13916e) {
            byte[] copyOf = Arrays.copyOf(qVar.f18482a, qVar.m20191c());
            int i = copyOf[9] & 255;
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(copyOf);
            m23200a(arrayList, ((copyOf[11] & 255) << 8) | (copyOf[10] & 255));
            m23200a(arrayList, f13912a);
            aVar.f13934a = Format.m23780a(null, MimeTypes.f18396H, null, -1, -1, i, f13913b, arrayList, null, 0, null);
            this.f13916e = true;
            return true;
        }
        if (qVar.m20171s() != f13914c) {
            z = false;
        }
        qVar.m20190c(0);
        return z;
    }

    /* renamed from: a */
    private void m23200a(List<byte[]> list, int i) {
        list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((i * C2061C.f13148h) / 48000).array());
    }

    /* renamed from: a */
    private long m23199a(byte[] bArr) {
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
        return i * (i3 >= 16 ? DefaultLoadControl.f15157c << i4 : i3 >= 12 ? 10000 << (i4 & 1) : i4 == 3 ? TimeConstants.f10729c : 10000 << i4);
    }
}
