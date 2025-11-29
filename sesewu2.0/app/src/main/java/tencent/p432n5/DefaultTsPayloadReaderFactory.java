package tencent.p432n5;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tencent.p060b9.C1048c;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.RegularImmutableList;
import tencent.p432n5.TsPayloadReader;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.n5.l */
/* loaded from: classes.dex */
public final class DefaultTsPayloadReaderFactory implements TsPayloadReader.AbstractC3399c {

    /* renamed from: a */
    public final int f14450a;

    /* renamed from: b */
    public final List<Format> f14451b;

    public DefaultTsPayloadReaderFactory(int i) {
        AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
        ImmutableList<Object> rVar = RegularImmutableList.f6711e;
        this.f14450a = i;
        this.f14451b = rVar;
    }

    @Override // tencent.p432n5.TsPayloadReader.AbstractC3399c
    /* renamed from: a */
    public SparseArray<TsPayloadReader> mo6860a() {
        return new SparseArray<>();
    }

    @Override // tencent.p432n5.TsPayloadReader.AbstractC3399c
    /* renamed from: b */
    public TsPayloadReader mo6859b(int i, TsPayloadReader.C3398b bVar) {
        if (i == 2) {
            return new PesReader(new H262Reader(new UserDataReader(m6858c(bVar))));
        }
        if (i == 3 || i == 4) {
            return new PesReader(new MpegAudioReader(bVar.f14408b));
        }
        if (i == 21) {
            return new PesReader(new Id3Reader());
        }
        if (i != 27) {
            if (i == 36) {
                return new PesReader(new H265Reader(new SeiReader(m6858c(bVar))));
            }
            if (i == 89) {
                return new PesReader(new DvbSubtitleReader(bVar.f14409c));
            }
            if (i != 138) {
                if (i == 172) {
                    return new PesReader(new Ac4Reader(bVar.f14408b));
                }
                if (i == 257) {
                    return new SectionReader(new PassthroughSectionPayloadReader("application/vnd.dvb.ait"));
                }
                if (i != 129) {
                    if (i != 130) {
                        if (i != 134) {
                            if (i != 135) {
                                switch (i) {
                                    case 15:
                                        if (m6857d(2)) {
                                            return null;
                                        }
                                        return new PesReader(new AdtsReader(false, bVar.f14408b));
                                    case 16:
                                        return new PesReader(new H263Reader(new UserDataReader(m6858c(bVar))));
                                    case 17:
                                        if (m6857d(2)) {
                                            return null;
                                        }
                                        return new PesReader(new LatmReader(bVar.f14408b));
                                    default:
                                        return null;
                                }
                            }
                        } else if (m6857d(16)) {
                            return null;
                        } else {
                            return new SectionReader(new PassthroughSectionPayloadReader("application/x-scte35"));
                        }
                    } else if (!m6857d(64)) {
                        return null;
                    }
                }
                return new PesReader(new Ac3Reader(bVar.f14408b));
            }
            return new PesReader(new DtsReader(bVar.f14408b));
        } else if (m6857d(4)) {
            return null;
        } else {
            return new PesReader(new H264Reader(new SeiReader(m6858c(bVar)), m6857d(1), m6857d(8)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* renamed from: c */
    public final List<Format> m6858c(TsPayloadReader.C3398b bVar) {
        String str;
        int i;
        if (m6857d(32)) {
            return this.f14451b;
        }
        byte[] bArr = bVar.f14410d;
        int length = bArr.length;
        int i2 = 0;
        ArrayList arrayList = this.f14451b;
        while (length - i2 > 0) {
            int i3 = i2 + 1;
            int i4 = bArr[i2] & 255;
            int i5 = i3 + 1;
            int i6 = (bArr[i3] & 255) + i5;
            boolean z = true;
            if (i4 == 134) {
                arrayList = new ArrayList();
                int i7 = i5 + 1;
                int i8 = bArr[i5] & 255 & 31;
                int i9 = 0;
                while (i9 < i8) {
                    String str2 = new String(bArr, i7, 3, C1048c.f5976c);
                    int i10 = i7 + 3;
                    int i11 = i10 + 1;
                    int i12 = bArr[i10] & 255;
                    boolean z2 = (i12 & RecyclerView.AbstractC0155d0.FLAG_IGNORE) != 0;
                    if (z2) {
                        i = i12 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    int i13 = i11 + 1;
                    byte b = (byte) (bArr[i11] & 255);
                    int i14 = i13 + 1;
                    C5817h0.m2460f(i14 >= 0 && i14 <= length);
                    List<byte[]> list = null;
                    if (z2) {
                        list = Collections.singletonList((b & 64) != 0 ? new byte[]{1} : new byte[]{0});
                    }
                    Format.C5784b bVar2 = new Format.C5784b();
                    bVar2.f22234k = str;
                    bVar2.f22226c = str2;
                    bVar2.f22222C = i;
                    bVar2.f22236m = list;
                    arrayList.add(bVar2.m2579a());
                    i9++;
                    i7 = i14;
                }
            }
            if (i6 < 0 || i6 > length) {
                z = false;
            }
            C5817h0.m2460f(z);
            i2 = i6;
            arrayList = arrayList;
        }
        return arrayList;
    }

    /* renamed from: d */
    public final boolean m6857d(int i) {
        return (i & this.f14450a) != 0;
    }

    public DefaultTsPayloadReaderFactory(int i, List<Format> list) {
        this.f14450a = i;
        this.f14451b = list;
    }
}
