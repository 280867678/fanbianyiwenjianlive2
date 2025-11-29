package tencent.p120d5;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tencent.p525q5.Metadata;
import tencent.p618t5.PictureFrame;
import tencent.p618t5.VorbisComment;
import tencent.p679v4.Format;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableBitArray;

/* renamed from: tencent.d5.m */
/* loaded from: classes.dex */
public final class FlacStreamMetadata {

    /* renamed from: a */
    public final int f7267a;

    /* renamed from: b */
    public final int f7268b;

    /* renamed from: c */
    public final int f7269c;

    /* renamed from: d */
    public final int f7270d;

    /* renamed from: e */
    public final int f7271e;

    /* renamed from: f */
    public final int f7272f;

    /* renamed from: g */
    public final int f7273g;

    /* renamed from: h */
    public final int f7274h;

    /* renamed from: i */
    public final int f7275i;

    /* renamed from: j */
    public final long f7276j;

    /* renamed from: k */
    public final C1489a f7277k;

    /* renamed from: l */
    public final Metadata f7278l;

    /* compiled from: FlacStreamMetadata.java */
    /* renamed from: tencent.d5.m$a */
    /* loaded from: classes.dex */
    public static class C1489a {

        /* renamed from: a */
        public final long[] f7279a;

        /* renamed from: b */
        public final long[] f7280b;

        public C1489a(long[] jArr, long[] jArr2) {
            this.f7279a = jArr;
            this.f7280b = jArr2;
        }
    }

    public FlacStreamMetadata(byte[] bArr, int i) {
        ParsableBitArray a0Var = new ParsableBitArray(bArr);
        a0Var.m740l(i * 8);
        this.f7267a = a0Var.m745g(16);
        this.f7268b = a0Var.m745g(16);
        this.f7269c = a0Var.m745g(24);
        this.f7270d = a0Var.m745g(24);
        int g = a0Var.m745g(20);
        this.f7271e = g;
        this.f7272f = m9216h(g);
        this.f7273g = a0Var.m745g(3) + 1;
        int g2 = a0Var.m745g(5) + 1;
        this.f7274h = g2;
        this.f7275i = m9221c(g2);
        this.f7276j = (C6958m0.m629X(a0Var.m745g(4)) << 32) | C6958m0.m629X(a0Var.m745g(32));
        this.f7277k = null;
        this.f7278l = null;
    }

    /* renamed from: a */
    public static Metadata m9223a(List<String> list, List<PictureFrame> list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            String[] S = C6958m0.m634S(str, "=");
            if (S.length != 2) {
                String valueOf = String.valueOf(str);
                Log.w("FlacStreamMetadata", valueOf.length() != 0 ? "Failed to parse Vorbis comment: ".concat(valueOf) : new String("Failed to parse Vorbis comment: "));
            } else {
                arrayList.add(new VorbisComment(S[0], S[1]));
            }
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* renamed from: c */
    public static int m9221c(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    /* renamed from: h */
    public static int m9216h(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    /* renamed from: b */
    public FlacStreamMetadata m9222b(C1489a aVar) {
        return new FlacStreamMetadata(this.f7267a, this.f7268b, this.f7269c, this.f7270d, this.f7271e, this.f7273g, this.f7274h, this.f7276j, aVar, this.f7278l);
    }

    /* renamed from: d */
    public long m9220d() {
        long j = this.f7276j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / this.f7271e;
    }

    /* renamed from: e */
    public Format m9219e(byte[] bArr, Metadata aVar) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.f7270d;
        if (i <= 0) {
            i = -1;
        }
        Metadata aVar2 = this.f7278l;
        if (aVar2 != null) {
            aVar = aVar2.m4719b(aVar);
        }
        Format.C5784b bVar = new Format.C5784b();
        bVar.f22234k = "audio/flac";
        bVar.f22235l = i;
        bVar.f22247x = this.f7273g;
        bVar.f22248y = this.f7271e;
        bVar.f22236m = Collections.singletonList(bArr);
        bVar.f22232i = aVar;
        return bVar.m2579a();
    }

    /* renamed from: f */
    public Metadata m9218f(Metadata aVar) {
        Metadata aVar2 = this.f7278l;
        return aVar2 == null ? aVar : aVar2.m4719b(aVar);
    }

    /* renamed from: g */
    public long m9217g(long j) {
        return C6958m0.m619j((j * this.f7271e) / 1000000, 0L, this.f7276j - 1);
    }

    public FlacStreamMetadata(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, C1489a aVar, Metadata aVar2) {
        this.f7267a = i;
        this.f7268b = i2;
        this.f7269c = i3;
        this.f7270d = i4;
        this.f7271e = i5;
        this.f7272f = m9216h(i5);
        this.f7273g = i6;
        this.f7274h = i7;
        this.f7275i = m9221c(i7);
        this.f7276j = j;
        this.f7277k = aVar;
        this.f7278l = aVar2;
    }
}
