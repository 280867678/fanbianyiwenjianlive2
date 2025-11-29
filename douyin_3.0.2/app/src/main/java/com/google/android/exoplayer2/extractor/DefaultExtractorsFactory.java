package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.flv.FlvExtractor;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.extractor.p164a.AmrExtractor;
import com.google.android.exoplayer2.extractor.p165b.OggExtractor;
import com.google.android.exoplayer2.extractor.p167d.WavExtractor;
import com.google.android.exoplayer2.extractor.p168ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.p168ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;
import java.lang.reflect.Constructor;

/* renamed from: com.google.android.exoplayer2.extractor.c */
/* loaded from: classes.dex */
public final class DefaultExtractorsFactory implements ExtractorsFactory {

    /* renamed from: a */
    private static final Constructor<? extends Extractor> f13973a;

    /* renamed from: b */
    private int f13974b;

    /* renamed from: c */
    private int f13975c;

    /* renamed from: d */
    private int f13976d;

    /* renamed from: e */
    private int f13977e;

    /* renamed from: f */
    private int f13978f = 1;

    /* renamed from: g */
    private int f13979g;

    static {
        Constructor<? extends Extractor> constructor;
        try {
            constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(Extractor.class).getConstructor(new Class[0]);
        } catch (ClassNotFoundException unused) {
            constructor = null;
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        f13973a = constructor;
    }

    /* renamed from: a */
    public synchronized DefaultExtractorsFactory m23159a(int i) {
        this.f13974b = i;
        return this;
    }

    /* renamed from: b */
    public synchronized DefaultExtractorsFactory m23158b(int i) {
        this.f13975c = i;
        return this;
    }

    /* renamed from: c */
    public synchronized DefaultExtractorsFactory m23157c(int i) {
        this.f13976d = i;
        return this;
    }

    /* renamed from: d */
    public synchronized DefaultExtractorsFactory m23156d(int i) {
        this.f13977e = i;
        return this;
    }

    /* renamed from: e */
    public synchronized DefaultExtractorsFactory m23155e(int i) {
        this.f13978f = i;
        return this;
    }

    /* renamed from: f */
    public synchronized DefaultExtractorsFactory m23154f(int i) {
        this.f13979g = i;
        return this;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* renamed from: a */
    public synchronized Extractor[] mo22803a() {
        Extractor[] eVarArr;
        eVarArr = new Extractor[f13973a == null ? 12 : 13];
        eVarArr[0] = new MatroskaExtractor(this.f13974b);
        eVarArr[1] = new FragmentedMp4Extractor(this.f13976d);
        eVarArr[2] = new Mp4Extractor(this.f13975c);
        eVarArr[3] = new Mp3Extractor(this.f13977e);
        eVarArr[4] = new AdtsExtractor();
        eVarArr[5] = new Ac3Extractor();
        eVarArr[6] = new TsExtractor(this.f13978f, this.f13979g);
        eVarArr[7] = new FlvExtractor();
        eVarArr[8] = new OggExtractor();
        eVarArr[9] = new PsExtractor();
        eVarArr[10] = new WavExtractor();
        eVarArr[11] = new AmrExtractor();
        if (f13973a != null) {
            try {
                eVarArr[12] = (Extractor) f13973a.newInstance(new Object[0]);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        }
        return eVarArr;
    }
}
