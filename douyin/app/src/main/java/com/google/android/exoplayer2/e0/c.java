package com.google.android.exoplayer2.e0;

import com.google.android.exoplayer2.extractor.flv.b;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.extractor.ts.a;
import com.google.android.exoplayer2.extractor.ts.p;
import java.lang.reflect.Constructor;

/* compiled from: DefaultExtractorsFactory.java */
/* loaded from: classes.dex */
public final class c implements h {
    private static final Constructor<? extends e> g;

    /* renamed from: a  reason: collision with root package name */
    private int f4624a;

    /* renamed from: b  reason: collision with root package name */
    private int f4625b;

    /* renamed from: c  reason: collision with root package name */
    private int f4626c;

    /* renamed from: d  reason: collision with root package name */
    private int f4627d;
    private int e = 1;
    private int f;

    static {
        Constructor<? extends e> constructor;
        try {
            constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(e.class).getConstructor(new Class[0]);
        } catch (ClassNotFoundException unused) {
            constructor = null;
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        g = constructor;
    }

    public synchronized c a(int i) {
        this.f4626c = i;
        return this;
    }

    public synchronized c b(int i) {
        this.f4624a = i;
        return this;
    }

    public synchronized c c(int i) {
        this.f4627d = i;
        return this;
    }

    public synchronized c d(int i) {
        this.f4625b = i;
        return this;
    }

    public synchronized c e(int i) {
        this.f = i;
        return this;
    }

    public synchronized c f(int i) {
        this.e = i;
        return this;
    }

    @Override // com.google.android.exoplayer2.e0.h
    public synchronized e[] a() {
        e[] eVarArr;
        eVarArr = new e[g == null ? 12 : 13];
        eVarArr[0] = new MatroskaExtractor(this.f4624a);
        eVarArr[1] = new FragmentedMp4Extractor(this.f4626c);
        eVarArr[2] = new Mp4Extractor(this.f4625b);
        eVarArr[3] = new Mp3Extractor(this.f4627d);
        eVarArr[4] = new com.google.android.exoplayer2.extractor.ts.c();
        eVarArr[5] = new a();
        eVarArr[6] = new TsExtractor(this.e, this.f);
        eVarArr[7] = new b();
        eVarArr[8] = new com.google.android.exoplayer2.e0.q.c();
        eVarArr[9] = new p();
        eVarArr[10] = new com.google.android.exoplayer2.e0.s.a();
        eVarArr[11] = new com.google.android.exoplayer2.e0.p.a();
        if (g != null) {
            try {
                eVarArr[12] = (e) g.newInstance(new Object[0]);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        }
        return eVarArr;
    }
}
