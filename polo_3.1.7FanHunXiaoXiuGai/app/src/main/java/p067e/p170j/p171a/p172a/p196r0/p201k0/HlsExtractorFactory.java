package p067e.p170j.p171a.p172a.p196r0.p201k0;

import android.net.Uri;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.r0.k0.h */
/* loaded from: classes.dex */
public interface HlsExtractorFactory {

    /* renamed from: a */
    public static final HlsExtractorFactory f15306a = new DefaultHlsExtractorFactory();

    /* renamed from: a */
    Pair<Extractor, Boolean> mo7301a(Extractor gVar, Uri uri, Format format, List<Format> list, DrmInitData drmInitData, TimestampAdjuster f0Var, Map<String, List<String>> map, ExtractorInput hVar) throws InterruptedException, IOException;
}
