package p067e.p170j.p171a.p172a.p179m0.p185w;

import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferUtilityOptions;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.w.h */
/* loaded from: classes.dex */
public final class OpusReader extends StreamReader {

    /* renamed from: o */
    public static final int f14422o = C4643i0.m6238b("Opus");

    /* renamed from: p */
    public static final byte[] f14423p = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: n */
    public boolean f14424n;

    /* renamed from: b */
    public static boolean m8015b(ParsableByteArray vVar) {
        int a = vVar.m6129a();
        byte[] bArr = f14423p;
        if (a < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        vVar.m6123a(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, f14423p);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader
    /* renamed from: a */
    public void mo7994a(boolean z) {
        super.mo7994a(z);
        if (z) {
            this.f14424n = false;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader
    /* renamed from: a */
    public long mo7997a(ParsableByteArray vVar) {
        return m8009b(m8016a(vVar.f16474a));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader
    /* renamed from: a */
    public boolean mo7995a(ParsableByteArray vVar, long j, StreamReader.C4446b bVar) {
        boolean z = true;
        if (!this.f14424n) {
            byte[] copyOf = Arrays.copyOf(vVar.f16474a, vVar.m6118d());
            int i = copyOf[9] & Constants.UNKNOWN;
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(copyOf);
            m8017a(arrayList, ((copyOf[11] & Constants.UNKNOWN) << 8) | (copyOf[10] & Constants.UNKNOWN));
            m8017a(arrayList, 3840);
            bVar.f14438a = Format.m19261a((String) null, "audio/opus", (String) null, -1, -1, i, 48000, arrayList, (DrmInitData) null, 0, (String) null);
            this.f14424n = true;
            return true;
        }
        if (vVar.m6110i() != f14422o) {
            z = false;
        }
        vVar.m6115e(0);
        return z;
    }

    /* renamed from: a */
    public final void m8017a(List<byte[]> list, int i) {
        list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((i * 1000000000) / 48000).array());
    }

    /* renamed from: a */
    public final long m8016a(byte[] bArr) {
        int i = bArr[0] & Constants.UNKNOWN;
        int i2 = i & 3;
        int i3 = 2;
        if (i2 == 0) {
            i3 = 1;
        } else if (!(i2 == 1 || i2 == 2)) {
            i3 = bArr[1] & 63;
        }
        int i4 = i >> 3;
        int i5 = i4 & 3;
        return i3 * (i4 >= 16 ? 2500 << i5 : i4 >= 12 ? 10000 << (i5 & 1) : i5 == 3 ? TransferUtilityOptions.MILLIS_IN_MINUTE : 10000 << i5);
    }
}
