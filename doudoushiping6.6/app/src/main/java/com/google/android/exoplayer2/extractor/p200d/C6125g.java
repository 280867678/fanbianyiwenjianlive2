package com.google.android.exoplayer2.extractor.p200d;

import com.blankj.utilcode.p116a.C3550e;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.p200d.AbstractC6126h;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.d.g */
/* loaded from: classes4.dex */
final class C6125g extends AbstractC6126h {

    /* renamed from: a */
    private static final int f18384a = 3840;

    /* renamed from: b */
    private static final int f18385b = 48000;

    /* renamed from: c */
    private static final int f18386c = C6812ad.m47729h("Opus");

    /* renamed from: d */
    private static final byte[] f18387d = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: e */
    private boolean f18388e;

    /* renamed from: a */
    public static boolean m50492a(C6836r rVar) {
        int b = rVar.m47599b();
        byte[] bArr = f18387d;
        if (b < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        rVar.m47600a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, f18387d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6126h
    /* renamed from: a */
    public void mo50466a(boolean z) {
        super.mo50466a(z);
        if (z) {
            this.f18388e = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6126h
    /* renamed from: b */
    protected long mo50465b(C6836r rVar) {
        return m50484b(m50490a(rVar.f22633a));
    }

    @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6126h
    /* renamed from: a */
    protected boolean mo50467a(C6836r rVar, long j, AbstractC6126h.C6128a aVar) throws IOException, InterruptedException {
        boolean z = true;
        if (!this.f18388e) {
            byte[] copyOf = Arrays.copyOf(rVar.f22633a, rVar.m47597c());
            int i = copyOf[9] & 255;
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(copyOf);
            m50491a(arrayList, ((copyOf[11] & 255) << 8) | (copyOf[10] & 255));
            m50491a(arrayList, f18384a);
            aVar.f18406a = Format.m51130a(null, C6828n.f22541H, null, -1, -1, i, 48000, arrayList, null, 0, null);
            this.f18388e = true;
            return true;
        }
        if (rVar.m47577s() != f18386c) {
            z = false;
        }
        rVar.m47596c(0);
        return z;
    }

    /* renamed from: a */
    private void m50491a(List<byte[]> list, int i) {
        list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((i * C6011c.f17780h) / 48000).array());
    }

    /* renamed from: a */
    private long m50490a(byte[] bArr) {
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
        return i3 * (i4 >= 16 ? 2500 << i5 : i4 >= 12 ? 10000 << (i5 & 1) : i5 == 3 ? C3550e.f10643c : 10000 << i5);
    }
}
