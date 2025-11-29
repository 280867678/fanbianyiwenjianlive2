package com.google.android.exoplayer2.extractor.p168ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory */
/* loaded from: classes.dex */
public final class DefaultTsPayloadReaderFactory implements TsPayloadReader.AbstractC2200c {

    /* renamed from: a */
    public static final int f14757a = 1;

    /* renamed from: b */
    public static final int f14758b = 2;

    /* renamed from: c */
    public static final int f14759c = 4;

    /* renamed from: d */
    public static final int f14760d = 8;

    /* renamed from: e */
    public static final int f14761e = 16;

    /* renamed from: f */
    public static final int f14762f = 32;

    /* renamed from: g */
    private static final int f14763g = 134;

    /* renamed from: h */
    private final int f14764h;

    /* renamed from: i */
    private final List<Format> f14765i;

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
        this.f14764h = i;
        if (!m22896a(32) && list.isEmpty()) {
            list = Collections.singletonList(Format.m23789a(null, MimeTypes.f18411W, 0, null));
        }
        this.f14765i = list;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader.AbstractC2200c
    /* renamed from: a */
    public SparseArray<TsPayloadReader> mo22791a() {
        return new SparseArray<>();
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader.AbstractC2200c
    /* renamed from: a */
    public TsPayloadReader mo22790a(int i, TsPayloadReader.C2199b bVar) {
        switch (i) {
            case 2:
                return new PesReader(new H262Reader());
            case 3:
            case 4:
                return new PesReader(new MpegAudioReader(bVar.f15146b));
            case 15:
                if (m22896a(2)) {
                    return null;
                }
                return new PesReader(new AdtsReader(false, bVar.f15146b));
            case 17:
                if (m22896a(2)) {
                    return null;
                }
                return new PesReader(new LatmReader(bVar.f15146b));
            case 21:
                return new PesReader(new Id3Reader());
            case 27:
                if (m22896a(4)) {
                    return null;
                }
                return new PesReader(new H264Reader(m22895a(bVar), m22896a(1), m22896a(8)));
            case 36:
                return new PesReader(new H265Reader(m22895a(bVar)));
            case 89:
                return new PesReader(new DvbSubtitleReader(bVar.f15147c));
            case TsExtractor.f14778l /* 129 */:
            case TsExtractor.f14781o /* 135 */:
                return new PesReader(new Ac3Reader(bVar.f15146b));
            case TsExtractor.f14780n /* 130 */:
            case TsExtractor.f14779m /* 138 */:
                return new PesReader(new DtsReader(bVar.f15146b));
            case 134:
                if (m22896a(16)) {
                    return null;
                }
                return new SectionReader(new SpliceInfoSectionReader());
            default:
                return null;
        }
    }

    /* renamed from: a */
    private SeiReader m22895a(TsPayloadReader.C2199b bVar) {
        int i;
        String str;
        if (m22896a(32)) {
            return new SeiReader(this.f14765i);
        }
        ParsableByteArray qVar = new ParsableByteArray(bVar.f15148d);
        List<Format> list = this.f14765i;
        while (qVar.m20193b() > 0) {
            int h = qVar.m20182h();
            int d = qVar.m20189d() + qVar.m20182h();
            if (h == 134) {
                list = new ArrayList<>();
                int h2 = qVar.m20182h() & 31;
                for (int i2 = 0; i2 < h2; i2++) {
                    String e = qVar.m20186e(3);
                    int h3 = qVar.m20182h();
                    if ((h3 & 128) != 0) {
                        str = MimeTypes.f18412X;
                        i = h3 & 63;
                    } else {
                        str = MimeTypes.f18411W;
                        i = 1;
                    }
                    list.add(Format.m23779a((String) null, str, (String) null, -1, 0, e, i, (DrmInitData) null));
                    qVar.m20188d(2);
                }
            }
            qVar.m20190c(d);
        }
        return new SeiReader(list);
    }

    /* renamed from: a */
    private boolean m22896a(int i) {
        return (i & this.f14764h) != 0;
    }
}
