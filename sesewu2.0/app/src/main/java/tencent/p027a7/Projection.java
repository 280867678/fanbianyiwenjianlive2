package tencent.p027a7;

import tencent.p681v6.C5817h0;

/* renamed from: tencent.a7.h */
/* loaded from: classes.dex */
public final class Projection {

    /* renamed from: a */
    public final C0852a f5372a;

    /* renamed from: b */
    public final C0852a f5373b;

    /* renamed from: c */
    public final int f5374c;

    /* renamed from: d */
    public final boolean f5375d;

    /* compiled from: Projection.java */
    /* renamed from: tencent.a7.h$a */
    /* loaded from: classes.dex */
    public static final class C0852a {

        /* renamed from: a */
        public final C0853b[] f5376a;

        public C0852a(C0853b... bVarArr) {
            this.f5376a = bVarArr;
        }
    }

    /* compiled from: Projection.java */
    /* renamed from: tencent.a7.h$b */
    /* loaded from: classes.dex */
    public static final class C0853b {

        /* renamed from: a */
        public final int f5377a;

        /* renamed from: b */
        public final int f5378b;

        /* renamed from: c */
        public final float[] f5379c;

        /* renamed from: d */
        public final float[] f5380d;

        public C0853b(int i, float[] fArr, float[] fArr2, int i2) {
            this.f5377a = i;
            C5817h0.m2460f(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f5379c = fArr;
            this.f5380d = fArr2;
            this.f5378b = i2;
        }
    }

    public Projection(C0852a aVar, int i) {
        this.f5372a = aVar;
        this.f5373b = aVar;
        this.f5374c = i;
        this.f5375d = aVar == aVar;
    }

    public Projection(C0852a aVar, C0852a aVar2, int i) {
        this.f5372a = aVar;
        this.f5373b = aVar2;
        this.f5374c = i;
        this.f5375d = aVar == aVar2;
    }
}
