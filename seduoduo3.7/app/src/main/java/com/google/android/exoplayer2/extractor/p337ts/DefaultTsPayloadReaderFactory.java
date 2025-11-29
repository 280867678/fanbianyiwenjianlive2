package com.google.android.exoplayer2.extractor.p337ts;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory */
/* loaded from: classes.dex */
public final class DefaultTsPayloadReaderFactory implements TsPayloadReader.Factory {

    /* renamed from: a */
    public final int f15707a;

    /* renamed from: b */
    public final List<Format> f15708b;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory$Flags */
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    public DefaultTsPayloadReaderFactory() {
        this(0);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader.Factory
    /* renamed from: a */
    public SparseArray<TsPayloadReader> mo28747a() {
        return new SparseArray<>();
    }

    /* renamed from: b */
    public final UserDataReader m28887b(TsPayloadReader.EsInfo esInfo) {
        return new UserDataReader(m28886c(esInfo));
    }

    /* renamed from: c */
    public final List<Format> m28886c(TsPayloadReader.EsInfo esInfo) {
        String str;
        int i;
        if (m28889a(32)) {
            return this.f15708b;
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(esInfo.f15991d);
        List<Format> list = this.f15708b;
        while (parsableByteArray.m25516a() > 0) {
            int w = parsableByteArray.m25481w();
            int d = parsableByteArray.m25504d() + parsableByteArray.m25481w();
            if (w == 134) {
                list = new ArrayList<>();
                int w2 = parsableByteArray.m25481w() & 31;
                for (int i2 = 0; i2 < w2; i2++) {
                    String c = parsableByteArray.m25505c(3);
                    int w3 = parsableByteArray.m25481w();
                    boolean z = true;
                    boolean z2 = (w3 & 128) != 0;
                    if (z2) {
                        i = w3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte w4 = (byte) parsableByteArray.m25481w();
                    parsableByteArray.m25497g(1);
                    List<byte[]> list2 = null;
                    if (z2) {
                        if ((w4 & 64) == 0) {
                            z = false;
                        }
                        list2 = CodecSpecificDataUtil.m25699a(z);
                    }
                    list.add(new Format.Builder().m30504f(str).m30507e(c).m30529a(i).m30521a(list2).m30531a());
                }
            }
            parsableByteArray.m25499f(d);
        }
        return list;
    }

    public DefaultTsPayloadReaderFactory(int i) {
        this(i, ImmutableList.m18412o());
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader.Factory
    @Nullable
    /* renamed from: a */
    public TsPayloadReader mo28746a(int i, TsPayloadReader.EsInfo esInfo) {
        if (i == 2) {
            return new PesReader(new H262Reader(m28887b(esInfo)));
        }
        if (i == 3 || i == 4) {
            return new PesReader(new MpegAudioReader(esInfo.f15989b));
        }
        if (i == 21) {
            return new PesReader(new Id3Reader());
        }
        if (i != 27) {
            if (i == 36) {
                return new PesReader(new H265Reader(m28888a(esInfo)));
            }
            if (i == 89) {
                return new PesReader(new DvbSubtitleReader(esInfo.f15990c));
            }
            if (i != 138) {
                if (i == 172) {
                    return new PesReader(new Ac4Reader(esInfo.f15989b));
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
                                        if (m28889a(2)) {
                                            return null;
                                        }
                                        return new PesReader(new AdtsReader(false, esInfo.f15989b));
                                    case 16:
                                        return new PesReader(new H263Reader(m28887b(esInfo)));
                                    case 17:
                                        if (m28889a(2)) {
                                            return null;
                                        }
                                        return new PesReader(new LatmReader(esInfo.f15989b));
                                    default:
                                        return null;
                                }
                            }
                        } else if (m28889a(16)) {
                            return null;
                        } else {
                            return new SectionReader(new PassthroughSectionPayloadReader("application/x-scte35"));
                        }
                    } else if (!m28889a(64)) {
                        return null;
                    }
                }
                return new PesReader(new Ac3Reader(esInfo.f15989b));
            }
            return new PesReader(new DtsReader(esInfo.f15989b));
        } else if (m28889a(4)) {
            return null;
        } else {
            return new PesReader(new H264Reader(m28888a(esInfo), m28889a(1), m28889a(8)));
        }
    }

    public DefaultTsPayloadReaderFactory(int i, List<Format> list) {
        this.f15707a = i;
        this.f15708b = list;
    }

    /* renamed from: a */
    public final SeiReader m28888a(TsPayloadReader.EsInfo esInfo) {
        return new SeiReader(m28886c(esInfo));
    }

    /* renamed from: a */
    public final boolean m28889a(int i) {
        return (i & this.f15707a) != 0;
    }
}
