package com.google.android.exoplayer2.e0.q;

import com.blankj.utilcode.constant.TimeConstants;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.e;
import com.google.android.exoplayer2.e0.q.h;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: OpusReader.java */
/* loaded from: classes.dex */
final class g extends h {
    private static final int s = 3840;
    private static final int t = 48000;
    private static final int u = b0.d("Opus");
    private static final byte[] v = {79, 112, 117, 115, 72, 101, 97, 100};
    private boolean r;

    public static boolean b(q qVar) {
        int a2 = qVar.a();
        byte[] bArr = v;
        if (a2 < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        qVar.a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, v);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.e0.q.h
    public void a(boolean z) {
        super.a(z);
        if (z) {
            this.r = false;
        }
    }

    @Override // com.google.android.exoplayer2.e0.q.h
    protected long a(q qVar) {
        return b(a(qVar.f5683a));
    }

    @Override // com.google.android.exoplayer2.e0.q.h
    protected boolean a(q qVar, long j, h.b bVar) throws IOException, InterruptedException {
        boolean z = true;
        if (!this.r) {
            byte[] copyOf = Arrays.copyOf(qVar.f5683a, qVar.d());
            int i = copyOf[9] & 255;
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(copyOf);
            a(arrayList, ((copyOf[11] & 255) << 8) | (copyOf[10] & 255));
            a(arrayList, s);
            bVar.f4668a = Format.a(null, n.H, null, -1, -1, i, t, arrayList, null, 0, null);
            this.r = true;
            return true;
        }
        if (qVar.i() != u) {
            z = false;
        }
        qVar.e(0);
        return z;
    }

    private void a(List<byte[]> list, int i) {
        list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((i * C.h) / 48000).array());
    }

    private long a(byte[] bArr) {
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
        return i3 * (i4 >= 16 ? e.m << i5 : i4 >= 12 ? 10000 << (i5 & 1) : i5 == 3 ? TimeConstants.f3443c : 10000 << i5);
    }
}
