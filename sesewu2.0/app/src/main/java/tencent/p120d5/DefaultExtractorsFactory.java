package tencent.p120d5;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tencent.p152e5.AmrExtractor;
import tencent.p184f5.FlacExtractor;
import tencent.p215g5.FlvExtractor;
import tencent.p246h5.JpegExtractor;
import tencent.p277i5.MatroskaExtractor;
import tencent.p308j5.Mp3Extractor;
import tencent.p339k5.FragmentedMp4Extractor;
import tencent.p339k5.Mp4Extractor;
import tencent.p370l5.OggExtractor;
import tencent.p432n5.Ac3Extractor;
import tencent.p432n5.Ac4Extractor;
import tencent.p432n5.AdtsExtractor;
import tencent.p432n5.DefaultTsPayloadReaderFactory;
import tencent.p432n5.PsExtractor;
import tencent.p432n5.TsExtractor;
import tencent.p463o5.WavExtractor;
import tencent.p681v6.C5817h0;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.d5.e */
/* loaded from: classes.dex */
public final class DefaultExtractorsFactory implements ExtractorsFactory {

    /* renamed from: a */
    public static final int[] f7260a = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};

    /* renamed from: b */
    public static final Constructor<? extends Extractor> f7261b;

    static {
        Constructor<? extends Extractor> constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(Extractor.class).getConstructor(Integer.TYPE);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        f7261b = constructor;
    }

    @Override // tencent.p120d5.ExtractorsFactory
    /* renamed from: a */
    public synchronized Extractor[] mo6426a() {
        return mo9228b(Uri.EMPTY, new HashMap());
    }

    @Override // tencent.p120d5.ExtractorsFactory
    /* renamed from: b */
    public synchronized Extractor[] mo9228b(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        int[] iArr;
        arrayList = new ArrayList(14);
        int M = C5817h0.m2503M(map);
        if (M != -1) {
            m9229c(M, arrayList);
        }
        int N = C5817h0.m2501N(uri);
        if (!(N == -1 || N == M)) {
            m9229c(N, arrayList);
        }
        for (int i : f7260a) {
            if (!(i == M || i == N)) {
                m9229c(i, arrayList);
            }
        }
        return (Extractor[]) arrayList.toArray(new Extractor[arrayList.size()]);
    }

    /* renamed from: c */
    public final void m9229c(int i, List<Extractor> list) {
        switch (i) {
            case 0:
                list.add(new Ac3Extractor());
                return;
            case 1:
                list.add(new Ac4Extractor());
                return;
            case 2:
                list.add(new AdtsExtractor(0));
                return;
            case 3:
                list.add(new AmrExtractor(0));
                return;
            case 4:
                Constructor<? extends Extractor> constructor = f7261b;
                if (constructor != null) {
                    try {
                        list.add(constructor.newInstance(0));
                        return;
                    } catch (Exception e) {
                        throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
                    }
                } else {
                    list.add(new FlacExtractor(0));
                    return;
                }
            case 5:
                list.add(new FlvExtractor());
                return;
            case 6:
                list.add(new MatroskaExtractor(0));
                return;
            case 7:
                list.add(new Mp3Extractor(0, -9223372036854775807L));
                return;
            case 8:
                list.add(new FragmentedMp4Extractor(0, null, null, Collections.emptyList()));
                list.add(new Mp4Extractor(0));
                return;
            case 9:
                list.add(new OggExtractor());
                return;
            case 10:
                list.add(new PsExtractor());
                return;
            case 11:
                list.add(new TsExtractor(1, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(0), 112800));
                return;
            case 12:
                list.add(new WavExtractor());
                return;
            case 13:
            default:
                return;
            case 14:
                list.add(new JpegExtractor());
                return;
        }
    }
}
