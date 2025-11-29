package com.google.android.exoplayer2.extractor.p188ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory */
/* loaded from: classes.dex */
public final class DefaultTsPayloadReaderFactory implements TsPayloadReader.AbstractC2562c {

    /* renamed from: a */
    public static final int f16783a = 1;

    /* renamed from: b */
    public static final int f16784b = 2;

    /* renamed from: c */
    public static final int f16785c = 4;

    /* renamed from: d */
    public static final int f16786d = 8;

    /* renamed from: e */
    public static final int f16787e = 16;

    /* renamed from: f */
    public static final int f16788f = 32;

    /* renamed from: g */
    private static final int f16789g = 134;

    /* renamed from: h */
    private final int f16790h;

    /* renamed from: i */
    private final List<Format> f16791i;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory$Flags */
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    public DefaultTsPayloadReaderFactory() {
        this(0);
    }

    public DefaultTsPayloadReaderFactory(int i) {
        this(i, Collections.emptyList());
    }

    public DefaultTsPayloadReaderFactory(int i, List<Format> list) {
        this.f16790h = i;
        if (!m25481a(32) && list.isEmpty()) {
            list = Collections.singletonList(Format.m26374a(null, MimeTypes.f20437W, 0, null));
        }
        this.f16791i = list;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader.AbstractC2562c
    /* renamed from: a */
    public SparseArray<TsPayloadReader> mo25376a() {
        return new SparseArray<>();
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader.AbstractC2562c
    /* renamed from: a */
    public TsPayloadReader mo25375a(int i, TsPayloadReader.C2561b bVar) {
        switch (i) {
            case 2:
                return new PesReader(new H262Reader());
            case 3:
            case 4:
                return new PesReader(new MpegAudioReader(bVar.f17172b));
            case 15:
                if (m25481a(2)) {
                    return null;
                }
                return new PesReader(new AdtsReader(false, bVar.f17172b));
            case 17:
                if (m25481a(2)) {
                    return null;
                }
                return new PesReader(new LatmReader(bVar.f17172b));
            case 21:
                return new PesReader(new Id3Reader());
            case 27:
                if (m25481a(4)) {
                    return null;
                }
                return new PesReader(new H264Reader(m25480a(bVar), m25481a(1), m25481a(8)));
            case 36:
                return new PesReader(new H265Reader(m25480a(bVar)));
            case 89:
                return new PesReader(new DvbSubtitleReader(bVar.f17173c));
            case TsExtractor.f16804l /* 129 */:
            case TsExtractor.f16807o /* 135 */:
                return new PesReader(new Ac3Reader(bVar.f17172b));
            case TsExtractor.f16806n /* 130 */:
            case TsExtractor.f16805m /* 138 */:
                return new PesReader(new DtsReader(bVar.f17172b));
            case 134:
                if (m25481a(16)) {
                    return null;
                }
                return new SectionReader(new SpliceInfoSectionReader());
            default:
                return null;
        }
    }

    /* renamed from: a */
    private SeiReader m25480a(TsPayloadReader.C2561b bVar) {
        int i;
        String str;
        if (m25481a(32)) {
            return new SeiReader(this.f16791i);
        }
        ParsableByteArray qVar = new ParsableByteArray(bVar.f17174d);
        List<Format> list = this.f16791i;
        while (qVar.m22778b() > 0) {
            int h = qVar.m22767h();
            int d = qVar.m22774d() + qVar.m22767h();
            if (h == 134) {
                list = new ArrayList<>();
                int h2 = qVar.m22767h() & 31;
                for (int i2 = 0; i2 < h2; i2++) {
                    String e = qVar.m22771e(3);
                    int h3 = qVar.m22767h();
                    if ((h3 & 128) != 0) {
                        str = MimeTypes.f20438X;
                        i = h3 & 63;
                    } else {
                        str = MimeTypes.f20437W;
                        i = 1;
                    }
                    list.add(Format.m26364a((String) null, str, (String) null, -1, 0, e, i, (DrmInitData) null));
                    qVar.m22773d(2);
                }
            }
            qVar.m22775c(d);
        }
        return new SeiReader(list);
    }

    /* renamed from: a */
    private boolean m25481a(int i) {
        return (i & this.f16790h) != 0;
    }
}
