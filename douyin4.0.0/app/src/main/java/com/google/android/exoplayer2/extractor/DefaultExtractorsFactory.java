package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.flv.FlvExtractor;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.extractor.p184a.AmrExtractor;
import com.google.android.exoplayer2.extractor.p185b.OggExtractor;
import com.google.android.exoplayer2.extractor.p187d.WavExtractor;
import com.google.android.exoplayer2.extractor.p188ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.p188ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import java.lang.reflect.Constructor;

/* renamed from: com.google.android.exoplayer2.extractor.c */
/* loaded from: classes.dex */
public final class DefaultExtractorsFactory implements ExtractorsFactory {

    /* renamed from: a */
    private static final Constructor<? extends Extractor> f15999a;

    /* renamed from: b */
    private int f16000b;

    /* renamed from: c */
    private int f16001c;

    /* renamed from: d */
    private int f16002d;

    /* renamed from: e */
    private int f16003e;

    /* renamed from: f */
    private int f16004f = 1;

    /* renamed from: g */
    private int f16005g;

    static {
        Constructor<? extends Extractor> constructor;
        try {
            constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(Extractor.class).getConstructor(new Class[0]);
        } catch (ClassNotFoundException unused) {
            constructor = null;
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        f15999a = constructor;
    }

    /* renamed from: a */
    public synchronized DefaultExtractorsFactory m25744a(int i) {
        this.f16000b = i;
        return this;
    }

    /* renamed from: b */
    public synchronized DefaultExtractorsFactory m25743b(int i) {
        this.f16001c = i;
        return this;
    }

    /* renamed from: c */
    public synchronized DefaultExtractorsFactory m25742c(int i) {
        this.f16002d = i;
        return this;
    }

    /* renamed from: d */
    public synchronized DefaultExtractorsFactory m25741d(int i) {
        this.f16003e = i;
        return this;
    }

    /* renamed from: e */
    public synchronized DefaultExtractorsFactory m25740e(int i) {
        this.f16004f = i;
        return this;
    }

    /* renamed from: f */
    public synchronized DefaultExtractorsFactory m25739f(int i) {
        this.f16005g = i;
        return this;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* renamed from: a */
    public synchronized Extractor[] mo25388a() {
        Extractor[] eVarArr;
        eVarArr = new Extractor[f15999a == null ? 12 : 13];
        eVarArr[0] = new MatroskaExtractor(this.f16000b);
        eVarArr[1] = new FragmentedMp4Extractor(this.f16002d);
        eVarArr[2] = new Mp4Extractor(this.f16001c);
        eVarArr[3] = new Mp3Extractor(this.f16003e);
        eVarArr[4] = new AdtsExtractor();
        eVarArr[5] = new Ac3Extractor();
        eVarArr[6] = new TsExtractor(this.f16004f, this.f16005g);
        eVarArr[7] = new FlvExtractor();
        eVarArr[8] = new OggExtractor();
        eVarArr[9] = new PsExtractor();
        eVarArr[10] = new WavExtractor();
        eVarArr[11] = new AmrExtractor();
        if (f15999a != null) {
            try {
                eVarArr[12] = (Extractor) f15999a.newInstance(new Object[0]);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        }
        return eVarArr;
    }
}
