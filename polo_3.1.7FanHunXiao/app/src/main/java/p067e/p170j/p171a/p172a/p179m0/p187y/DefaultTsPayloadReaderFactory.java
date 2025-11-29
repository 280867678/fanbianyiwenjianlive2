package p067e.p170j.p171a.p172a.p179m0.p187y;

import android.support.p004v7.widget.RecyclerView;
import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p205s0.p206l.Cea708InitializationData;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.i */
/* loaded from: classes.dex */
public final class DefaultTsPayloadReaderFactory implements TsPayloadReader.AbstractC4462c {

    /* renamed from: a */
    public final int f14581a;

    /* renamed from: b */
    public final List<Format> f14582b;

    public DefaultTsPayloadReaderFactory(int i) {
        this(i, Collections.singletonList(Format.m19268a(null, "application/cea-608", 0, null)));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader.AbstractC4462c
    /* renamed from: a */
    public SparseArray<TsPayloadReader> mo7905a() {
        return new SparseArray<>();
    }

    /* renamed from: b */
    public final UserDataReader m7901b(TsPayloadReader.C4461b bVar) {
        return new UserDataReader(m7900c(bVar));
    }

    /* renamed from: c */
    public final List<Format> m7900c(TsPayloadReader.C4461b bVar) {
        int i;
        String str;
        if (m7904a(32)) {
            return this.f14582b;
        }
        ParsableByteArray vVar = new ParsableByteArray(bVar.f14525d);
        List<Format> list = this.f14582b;
        while (vVar.m6129a() > 0) {
            int u = vVar.m6098u();
            int c = vVar.m6120c() + vVar.m6098u();
            if (u == 134) {
                list = new ArrayList<>();
                int u2 = vVar.m6098u() & 31;
                for (int i2 = 0; i2 < u2; i2++) {
                    String b = vVar.m6121b(3);
                    int u3 = vVar.m6098u();
                    boolean z = true;
                    boolean z2 = (u3 & 128) != 0;
                    if (z2) {
                        i = u3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte u4 = (byte) vVar.m6098u();
                    vVar.m6113f(1);
                    List<byte[]> list2 = null;
                    if (z2) {
                        if ((u4 & 64) == 0) {
                            z = false;
                        }
                        list2 = Cea708InitializationData.m6885a(z);
                    }
                    list.add(Format.m19260a(null, str, null, -1, 0, b, i, null, RecyclerView.FOREVER_NS, list2));
                }
            }
            vVar.m6115e(c);
        }
        return list;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader.AbstractC4462c
    /* renamed from: a */
    public TsPayloadReader mo7903a(int i, TsPayloadReader.C4461b bVar) {
        if (i == 2) {
            return new PesReader(new H262Reader(m7901b(bVar)));
        }
        if (i == 3 || i == 4) {
            return new PesReader(new MpegAudioReader(bVar.f14523b));
        }
        if (i != 15) {
            if (i != 17) {
                if (i == 21) {
                    return new PesReader(new Id3Reader());
                }
                if (i != 27) {
                    if (i == 36) {
                        return new PesReader(new H265Reader(m7902a(bVar)));
                    }
                    if (i == 89) {
                        return new PesReader(new DvbSubtitleReader(bVar.f14524c));
                    }
                    if (i != 138) {
                        if (i != 129) {
                            if (i != 130) {
                                if (i != 134) {
                                    if (i != 135) {
                                        return null;
                                    }
                                } else if (m7904a(16)) {
                                    return null;
                                } else {
                                    return new SectionReader(new SpliceInfoSectionReader());
                                }
                            }
                        }
                        return new PesReader(new Ac3Reader(bVar.f14523b));
                    }
                    return new PesReader(new DtsReader(bVar.f14523b));
                } else if (m7904a(4)) {
                    return null;
                } else {
                    return new PesReader(new H264Reader(m7902a(bVar), m7904a(1), m7904a(8)));
                }
            } else if (m7904a(2)) {
                return null;
            } else {
                return new PesReader(new LatmReader(bVar.f14523b));
            }
        } else if (m7904a(2)) {
            return null;
        } else {
            return new PesReader(new AdtsReader(false, bVar.f14523b));
        }
    }

    public DefaultTsPayloadReaderFactory(int i, List<Format> list) {
        this.f14581a = i;
        this.f14582b = list;
    }

    /* renamed from: a */
    public final SeiReader m7902a(TsPayloadReader.C4461b bVar) {
        return new SeiReader(m7900c(bVar));
    }

    /* renamed from: a */
    public final boolean m7904a(int i) {
        return (i & this.f14581a) != 0;
    }
}
