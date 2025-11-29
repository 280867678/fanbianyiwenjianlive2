package tencent.p277i5;

import java.util.ArrayDeque;
import tencent.p120d5.ExtractorInput;

/* renamed from: tencent.i5.b */
/* loaded from: classes.dex */
public final class DefaultEbmlReader implements EbmlReader {

    /* renamed from: a */
    public final byte[] f10643a = new byte[8];

    /* renamed from: b */
    public final ArrayDeque<C2373b> f10644b = new ArrayDeque<>();

    /* renamed from: c */
    public final VarintReader f10645c = new VarintReader();

    /* renamed from: d */
    public EbmlProcessor f10646d;

    /* renamed from: e */
    public int f10647e;

    /* renamed from: f */
    public int f10648f;

    /* renamed from: g */
    public long f10649g;

    /* compiled from: DefaultEbmlReader.java */
    /* renamed from: tencent.i5.b$b */
    /* loaded from: classes.dex */
    public static final class C2373b {

        /* renamed from: a */
        public final int f10650a;

        /* renamed from: b */
        public final long f10651b;

        public C2373b(int i, long j, C2372a aVar) {
            this.f10650a = i;
            this.f10651b = j;
        }
    }

    /* renamed from: a */
    public final long m8164a(ExtractorInput hVar, int i) {
        hVar.readFully(this.f10643a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.f10643a[i2] & 255);
        }
        return j;
    }
}
