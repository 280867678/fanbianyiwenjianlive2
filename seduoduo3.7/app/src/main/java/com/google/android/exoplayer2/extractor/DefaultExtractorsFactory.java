package com.google.android.exoplayer2.extractor;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.extractor.flac.FlacExtractor;
import com.google.android.exoplayer2.extractor.flv.FlvExtractor;
import com.google.android.exoplayer2.extractor.jpeg.JpegExtractor;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.extractor.ogg.OggExtractor;
import com.google.android.exoplayer2.extractor.p337ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.p337ts.Ac4Extractor;
import com.google.android.exoplayer2.extractor.p337ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.p337ts.PsExtractor;
import com.google.android.exoplayer2.extractor.p337ts.TsExtractor;
import com.google.android.exoplayer2.extractor.wav.WavExtractor;
import com.google.android.exoplayer2.util.FileTypes;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class DefaultExtractorsFactory implements ExtractorsFactory {

    /* renamed from: a */
    public static final int[] f15045a = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};
    @Nullable

    /* renamed from: b */
    public static final Constructor<? extends Extractor> f15046b;

    /* renamed from: c */
    public boolean f15047c;

    /* renamed from: d */
    public int f15048d;

    /* renamed from: e */
    public int f15049e;

    /* renamed from: f */
    public int f15050f;

    /* renamed from: g */
    public int f15051g;

    /* renamed from: h */
    public int f15052h;

    /* renamed from: i */
    public int f15053i;

    /* renamed from: j */
    public int f15054j;

    /* renamed from: l */
    public int f15056l;

    /* renamed from: k */
    public int f15055k = 1;

    /* renamed from: m */
    public int f15057m = 112800;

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
        f15046b = constructor;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* renamed from: a */
    public synchronized Extractor[] mo29362a() {
        return mo29361a(Uri.EMPTY, new HashMap());
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* renamed from: a */
    public synchronized Extractor[] mo29361a(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        int[] iArr;
        arrayList = new ArrayList(14);
        int a = FileTypes.m25631a(map);
        if (a != -1) {
            m29367a(a, arrayList);
        }
        int a2 = FileTypes.m25633a(uri);
        if (!(a2 == -1 || a2 == a)) {
            m29367a(a2, arrayList);
        }
        for (int i : f15045a) {
            if (!(i == a || i == a2)) {
                m29367a(i, arrayList);
            }
        }
        return (Extractor[]) arrayList.toArray(new Extractor[arrayList.size()]);
    }

    /* renamed from: a */
    public final void m29367a(int i, List<Extractor> list) {
        switch (i) {
            case 0:
                list.add(new Ac3Extractor());
                return;
            case 1:
                list.add(new Ac4Extractor());
                return;
            case 2:
                list.add(new AdtsExtractor(this.f15048d | (this.f15047c ? 1 : 0)));
                return;
            case 3:
                list.add(new AmrExtractor(this.f15049e | (this.f15047c ? 1 : 0)));
                return;
            case 4:
                Constructor<? extends Extractor> constructor = f15046b;
                if (constructor != null) {
                    try {
                        list.add(constructor.newInstance(Integer.valueOf(this.f15050f)));
                        return;
                    } catch (Exception e) {
                        throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
                    }
                } else {
                    list.add(new FlacExtractor(this.f15050f));
                    return;
                }
            case 5:
                list.add(new FlvExtractor());
                return;
            case 6:
                list.add(new MatroskaExtractor(this.f15051g));
                return;
            case 7:
                list.add(new Mp3Extractor(this.f15054j | (this.f15047c ? 1 : 0)));
                return;
            case 8:
                list.add(new FragmentedMp4Extractor(this.f15053i));
                list.add(new Mp4Extractor(this.f15052h));
                return;
            case 9:
                list.add(new OggExtractor());
                return;
            case 10:
                list.add(new PsExtractor());
                return;
            case 11:
                list.add(new TsExtractor(this.f15055k, this.f15056l, this.f15057m));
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
