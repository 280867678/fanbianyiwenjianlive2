package p067e.p170j.p171a.p172a.p179m0;

import java.lang.reflect.Constructor;
import p067e.p170j.p171a.p172a.p179m0.p180r.AmrExtractor;
import p067e.p170j.p171a.p172a.p179m0.p181s.FlvExtractor;
import p067e.p170j.p171a.p172a.p179m0.p182t.MatroskaExtractor;
import p067e.p170j.p171a.p172a.p179m0.p183u.Mp3Extractor;
import p067e.p170j.p171a.p172a.p179m0.p184v.FragmentedMp4Extractor;
import p067e.p170j.p171a.p172a.p179m0.p184v.Mp4Extractor;
import p067e.p170j.p171a.p172a.p179m0.p185w.OggExtractor;
import p067e.p170j.p171a.p172a.p179m0.p187y.Ac3Extractor;
import p067e.p170j.p171a.p172a.p179m0.p187y.AdtsExtractor;
import p067e.p170j.p171a.p172a.p179m0.p187y.PsExtractor;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsExtractor;
import p067e.p170j.p171a.p172a.p179m0.p188z.WavExtractor;

/* renamed from: e.j.a.a.m0.e */
/* loaded from: classes.dex */
public final class DefaultExtractorsFactory implements ExtractorsFactory {

    /* renamed from: j */
    public static final Constructor<? extends Extractor> f13845j;

    /* renamed from: a */
    public boolean f13846a;

    /* renamed from: b */
    public int f13847b;

    /* renamed from: c */
    public int f13848c;

    /* renamed from: d */
    public int f13849d;

    /* renamed from: e */
    public int f13850e;

    /* renamed from: f */
    public int f13851f;

    /* renamed from: g */
    public int f13852g;

    /* renamed from: h */
    public int f13853h = 1;

    /* renamed from: i */
    public int f13854i;

    static {
        Constructor<? extends Extractor> constructor;
        try {
            constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(Extractor.class).getConstructor(new Class[0]);
        } catch (ClassNotFoundException unused) {
            constructor = null;
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        f13845j = constructor;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorsFactory
    /* renamed from: a */
    public synchronized Extractor[] mo7806a() {
        Extractor[] gVarArr;
        gVarArr = new Extractor[f13845j == null ? 12 : 13];
        gVarArr[0] = new MatroskaExtractor(this.f13849d);
        int i = 1;
        gVarArr[1] = new FragmentedMp4Extractor(this.f13851f);
        gVarArr[2] = new Mp4Extractor(this.f13850e);
        gVarArr[3] = new Mp3Extractor(this.f13852g | (this.f13846a ? 1 : 0));
        gVarArr[4] = new AdtsExtractor(0L, this.f13847b | (this.f13846a ? 1 : 0));
        gVarArr[5] = new Ac3Extractor();
        gVarArr[6] = new TsExtractor(this.f13853h, this.f13854i);
        gVarArr[7] = new FlvExtractor();
        gVarArr[8] = new OggExtractor();
        gVarArr[9] = new PsExtractor();
        gVarArr[10] = new WavExtractor();
        int i2 = this.f13848c;
        if (!this.f13846a) {
            i = 0;
        }
        gVarArr[11] = new AmrExtractor(i | i2);
        if (f13845j != null) {
            try {
                gVarArr[12] = (Extractor) f13845j.newInstance(new Object[0]);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        }
        return gVarArr;
    }
}
