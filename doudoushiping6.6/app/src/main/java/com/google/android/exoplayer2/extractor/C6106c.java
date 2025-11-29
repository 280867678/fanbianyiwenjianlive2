package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.flv.C6183b;
import com.google.android.exoplayer2.extractor.mp4.C6215d;
import com.google.android.exoplayer2.extractor.mp4.C6221f;
import com.google.android.exoplayer2.extractor.p197a.C6089a;
import com.google.android.exoplayer2.extractor.p198b.C6098d;
import com.google.android.exoplayer2.extractor.p199c.C6108b;
import com.google.android.exoplayer2.extractor.p200d.C6120c;
import com.google.android.exoplayer2.extractor.p202f.C6141a;
import com.google.android.exoplayer2.extractor.p202f.C6144c;
import com.google.android.exoplayer2.extractor.p202f.C6165q;
import com.google.android.exoplayer2.extractor.p202f.C6172v;
import com.google.android.exoplayer2.extractor.p203g.C6188a;
import java.lang.reflect.Constructor;

/* renamed from: com.google.android.exoplayer2.extractor.c */
/* loaded from: classes4.dex */
public final class C6106c implements AbstractC6193h {

    /* renamed from: a */
    private static final Constructor<? extends AbstractC6138e> f18278a;

    /* renamed from: b */
    private int f18279b;

    /* renamed from: c */
    private int f18280c;

    /* renamed from: d */
    private int f18281d;

    /* renamed from: e */
    private int f18282e;

    /* renamed from: f */
    private int f18283f = 1;

    /* renamed from: g */
    private int f18284g;

    static {
        Constructor<? extends AbstractC6138e> constructor;
        try {
            constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(AbstractC6138e.class).getConstructor(new Class[0]);
        } catch (ClassNotFoundException unused) {
            constructor = null;
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        f18278a = constructor;
    }

    /* renamed from: a */
    public synchronized C6106c m50536a(int i) {
        this.f18279b = i;
        return this;
    }

    /* renamed from: b */
    public synchronized C6106c m50535b(int i) {
        this.f18280c = i;
        return this;
    }

    /* renamed from: c */
    public synchronized C6106c m50534c(int i) {
        this.f18281d = i;
        return this;
    }

    /* renamed from: d */
    public synchronized C6106c m50533d(int i) {
        this.f18282e = i;
        return this;
    }

    /* renamed from: e */
    public synchronized C6106c m50532e(int i) {
        this.f18283f = i;
        return this;
    }

    /* renamed from: f */
    public synchronized C6106c m50531f(int i) {
        this.f18284g = i;
        return this;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
    /* renamed from: a */
    public synchronized AbstractC6138e[] mo50174a() {
        AbstractC6138e[] eVarArr;
        eVarArr = new AbstractC6138e[f18278a == null ? 12 : 13];
        eVarArr[0] = new C6098d(this.f18279b);
        eVarArr[1] = new C6215d(this.f18281d);
        eVarArr[2] = new C6221f(this.f18280c);
        eVarArr[3] = new C6108b(this.f18282e);
        eVarArr[4] = new C6144c();
        eVarArr[5] = new C6141a();
        eVarArr[6] = new C6172v(this.f18283f, this.f18284g);
        eVarArr[7] = new C6183b();
        eVarArr[8] = new C6120c();
        eVarArr[9] = new C6165q();
        eVarArr[10] = new C6188a();
        eVarArr[11] = new C6089a();
        if (f18278a != null) {
            try {
                eVarArr[12] = f18278a.newInstance(new Object[0]);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        }
        return eVarArr;
    }
}
