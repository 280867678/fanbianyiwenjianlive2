package tencent.p120d5;

import java.util.Arrays;
import tencent.p679v4.Format;
import tencent.p712w6.DataReader;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.d5.t */
/* loaded from: classes.dex */
public interface TrackOutput {

    /* compiled from: TrackOutput.java */
    /* renamed from: tencent.d5.t$a */
    /* loaded from: classes.dex */
    public static final class C1492a {

        /* renamed from: a */
        public final int f7297a;

        /* renamed from: b */
        public final byte[] f7298b;

        /* renamed from: c */
        public final int f7299c;

        /* renamed from: d */
        public final int f7300d;

        public C1492a(int i, byte[] bArr, int i2, int i3) {
            this.f7297a = i;
            this.f7298b = bArr;
            this.f7299c = i2;
            this.f7300d = i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C1492a.class != obj.getClass()) {
                return false;
            }
            C1492a aVar = (C1492a) obj;
            return this.f7297a == aVar.f7297a && this.f7299c == aVar.f7299c && this.f7300d == aVar.f7300d && Arrays.equals(this.f7298b, aVar.f7298b);
        }

        public int hashCode() {
            return ((((Arrays.hashCode(this.f7298b) + (this.f7297a * 31)) * 31) + this.f7299c) * 31) + this.f7300d;
        }
    }

    /* renamed from: a */
    default void m9212a(ParsableByteArray b0Var, int i) {
        mo296e(b0Var, i, 0);
    }

    /* renamed from: b */
    int mo299b(DataReader hVar, int i, boolean z, int i2);

    /* renamed from: c */
    void mo298c(long j, int i, int i2, int i3, C1492a aVar);

    /* renamed from: d */
    void mo297d(Format y0Var);

    /* renamed from: e */
    void mo296e(ParsableByteArray b0Var, int i, int i2);

    /* renamed from: f */
    default int m9211f(DataReader hVar, int i, boolean z) {
        return mo299b(hVar, i, z, 0);
    }
}
