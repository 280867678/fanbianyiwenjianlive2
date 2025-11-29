package p067e.p170j.p171a.p172a.p196r0.p201k0;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.luck.picture.lib.tools.PictureFileUtils;
import java.io.EOFException;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor;
import p067e.p170j.p171a.p172a.p179m0.p184v.FragmentedMp4Extractor;
import p067e.p170j.p171a.p172a.p179m0.p187y.Ac3Extractor;
import p067e.p170j.p171a.p172a.p179m0.p187y.AdtsExtractor;
import p067e.p170j.p171a.p172a.p179m0.p187y.DefaultTsPayloadReaderFactory;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsExtractor;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.r0.k0.e */
/* loaded from: classes.dex */
public final class DefaultHlsExtractorFactory implements HlsExtractorFactory {

    /* renamed from: b */
    public final int f15279b;

    public DefaultHlsExtractorFactory() {
        this(0);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p201k0.HlsExtractorFactory
    /* renamed from: a */
    public Pair<Extractor, Boolean> mo7301a(Extractor gVar, Uri uri, Format format, List<Format> list, DrmInitData drmInitData, TimestampAdjuster f0Var, Map<String, List<String>> map, ExtractorInput hVar) throws InterruptedException, IOException {
        if (gVar == null) {
            Extractor a = m7325a(uri, format, list, drmInitData, f0Var);
            hVar.mo8290c();
            if (m7323a(a, hVar)) {
                return m7324a(a);
            }
            if (!(a instanceof WebvttExtractor)) {
                WebvttExtractor pVar = new WebvttExtractor(format.f3241A, f0Var);
                if (m7323a(pVar, hVar)) {
                    return m7324a(pVar);
                }
            }
            if (!(a instanceof AdtsExtractor)) {
                AdtsExtractor gVar2 = new AdtsExtractor();
                if (m7323a(gVar2, hVar)) {
                    return m7324a(gVar2);
                }
            }
            if (!(a instanceof Ac3Extractor)) {
                Ac3Extractor eVar = new Ac3Extractor();
                if (m7323a(eVar, hVar)) {
                    return m7324a(eVar);
                }
            }
            if (!(a instanceof Mp3Extractor)) {
                Mp3Extractor eVar2 = new Mp3Extractor(0, 0L);
                if (m7323a(eVar2, hVar)) {
                    return m7324a(eVar2);
                }
            }
            if (!(a instanceof FragmentedMp4Extractor)) {
                FragmentedMp4Extractor gVar3 = new FragmentedMp4Extractor(0, f0Var, null, drmInitData, list != null ? list : Collections.emptyList());
                if (m7323a(gVar3, hVar)) {
                    return m7324a(gVar3);
                }
            }
            if (!(a instanceof TsExtractor)) {
                TsExtractor a2 = m7326a(this.f15279b, format, list, f0Var);
                if (m7323a(a2, hVar)) {
                    return m7324a(a2);
                }
            }
            return m7324a(a);
        } else if ((gVar instanceof TsExtractor) || (gVar instanceof FragmentedMp4Extractor)) {
            return m7324a(gVar);
        } else {
            if (gVar instanceof WebvttExtractor) {
                return m7324a(new WebvttExtractor(format.f3241A, f0Var));
            }
            if (gVar instanceof AdtsExtractor) {
                return m7324a(new AdtsExtractor());
            }
            if (gVar instanceof Ac3Extractor) {
                return m7324a(new Ac3Extractor());
            }
            if (gVar instanceof Mp3Extractor) {
                return m7324a(new Mp3Extractor());
            }
            throw new IllegalArgumentException("Unexpected previousExtractor type: " + gVar.getClass().getSimpleName());
        }
    }

    public DefaultHlsExtractorFactory(int i) {
        this.f15279b = i;
    }

    /* renamed from: a */
    public final Extractor m7325a(Uri uri, Format format, List<Format> list, DrmInitData drmInitData, TimestampAdjuster f0Var) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        if ("text/vtt".equals(format.f3250h) || lastPathSegment.endsWith(".webvtt") || lastPathSegment.endsWith(".vtt")) {
            return new WebvttExtractor(format.f3241A, f0Var);
        }
        if (lastPathSegment.endsWith(".aac")) {
            return new AdtsExtractor();
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return new Ac3Extractor();
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return new Mp3Extractor(0, 0L);
        }
        if (!lastPathSegment.endsWith(PictureFileUtils.POST_VIDEO) && !lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) && !lastPathSegment.startsWith(PictureFileUtils.POST_VIDEO, lastPathSegment.length() - 5) && !lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return m7326a(this.f15279b, format, list, f0Var);
        }
        if (list == null) {
            list = Collections.emptyList();
        }
        return new FragmentedMp4Extractor(0, f0Var, null, drmInitData, list);
    }

    /* renamed from: a */
    public static TsExtractor m7326a(int i, Format format, List<Format> list, TimestampAdjuster f0Var) {
        int i2 = i | 16;
        if (list != null) {
            i2 |= 32;
        } else {
            list = Collections.singletonList(Format.m19268a(null, "application/cea-608", 0, null));
        }
        String str = format.f3247e;
        if (!TextUtils.isEmpty(str)) {
            if (!"audio/mp4a-latm".equals(MimeTypes.m6173a(str))) {
                i2 |= 2;
            }
            if (!"video/avc".equals(MimeTypes.m6165i(str))) {
                i2 |= 4;
            }
        }
        return new TsExtractor(2, f0Var, new DefaultTsPayloadReaderFactory(i2, list));
    }

    /* renamed from: a */
    public static Pair<Extractor, Boolean> m7324a(Extractor gVar) {
        return new Pair<>(gVar, Boolean.valueOf((gVar instanceof AdtsExtractor) || (gVar instanceof Ac3Extractor) || (gVar instanceof Mp3Extractor)));
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static boolean m7323a(Extractor gVar, ExtractorInput hVar) throws InterruptedException, IOException {
        try {
            boolean a = gVar.mo7235a(hVar);
            hVar.mo8290c();
            return a;
        } catch (EOFException unused) {
            hVar.mo8290c();
            return false;
        } catch (Throwable th) {
            hVar.mo8290c();
            throw th;
        }
    }
}
