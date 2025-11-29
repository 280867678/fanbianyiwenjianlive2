package e.j.a.a.m0.w;

import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtilityOptions;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.w.i;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: OpusReader.java */
/* loaded from: classes.dex */
public final class h extends i {
    public static final int o = i0.b("Opus");
    public static final byte[] p = {79, 112, 117, 115, 72, 101, 97, 100};
    public boolean n;

    public static boolean b(v vVar) {
        int a2 = vVar.a();
        byte[] bArr = p;
        if (a2 < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        vVar.a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, p);
    }

    @Override // e.j.a.a.m0.w.i
    public void a(boolean z) {
        super.a(z);
        if (z) {
            this.n = false;
        }
    }

    @Override // e.j.a.a.m0.w.i
    public long a(v vVar) {
        return b(a(vVar.f10906a));
    }

    @Override // e.j.a.a.m0.w.i
    public boolean a(v vVar, long j, i.b bVar) {
        boolean z = true;
        if (!this.n) {
            byte[] copyOf = Arrays.copyOf(vVar.f10906a, vVar.d());
            int i2 = copyOf[9] & Constants.UNKNOWN;
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(copyOf);
            a(arrayList, ((copyOf[11] & Constants.UNKNOWN) << 8) | (copyOf[10] & Constants.UNKNOWN));
            a(arrayList, 3840);
            bVar.f9516a = Format.a((String) null, "audio/opus", (String) null, -1, -1, i2, 48000, arrayList, (DrmInitData) null, 0, (String) null);
            this.n = true;
            return true;
        }
        if (vVar.i() != o) {
            z = false;
        }
        vVar.e(0);
        return z;
    }

    public final void a(List<byte[]> list, int i2) {
        list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((i2 * 1000000000) / 48000).array());
    }

    public final long a(byte[] bArr) {
        int i2 = bArr[0] & Constants.UNKNOWN;
        int i3 = i2 & 3;
        int i4 = 2;
        if (i3 == 0) {
            i4 = 1;
        } else if (!(i3 == 1 || i3 == 2)) {
            i4 = bArr[1] & 63;
        }
        int i5 = i2 >> 3;
        int i6 = i5 & 3;
        return i4 * (i5 >= 16 ? 2500 << i6 : i5 >= 12 ? 10000 << (i6 & 1) : i6 == 3 ? TransferUtilityOptions.MILLIS_IN_MINUTE : 10000 << i6);
    }
}
