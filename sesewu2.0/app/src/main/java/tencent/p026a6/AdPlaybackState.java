package tencent.p026a6;

import android.net.Uri;
import java.util.Arrays;
import tencent.p583s1.outline;
import tencent.p679v4.Bundleable;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.a6.b */
/* loaded from: classes.dex */
public final class AdPlaybackState {

    /* renamed from: g */
    public static final AdPlaybackState f5340g = new AdPlaybackState(null, new long[0], null, 0, -9223372036854775807L);

    /* renamed from: h */
    public static final Bundleable<AdPlaybackState> f5341h = C0846a.f5339a;

    /* renamed from: a */
    public final Object f5342a;

    /* renamed from: b */
    public final int f5343b;

    /* renamed from: c */
    public final long[] f5344c;

    /* renamed from: d */
    public final C0847a[] f5345d;

    /* renamed from: e */
    public final long f5346e;

    /* renamed from: f */
    public final long f5347f;

    /* compiled from: AdPlaybackState.java */
    /* renamed from: tencent.a6.b$a */
    /* loaded from: classes.dex */
    public static final class C0847a {

        /* renamed from: a */
        public final int f5348a;

        /* renamed from: b */
        public final Uri[] f5349b;

        /* renamed from: c */
        public final int[] f5350c;

        /* renamed from: d */
        public final long[] f5351d;

        public C0847a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        /* renamed from: a */
        public int m9912a(int i) {
            int i2 = i + 1;
            while (true) {
                int[] iArr = this.f5350c;
                if (i2 >= iArr.length || iArr[i2] == 0 || iArr[i2] == 1) {
                    break;
                }
                i2++;
            }
            return i2;
        }

        /* renamed from: b */
        public boolean m9911b() {
            return this.f5348a == -1 || m9912a(-1) < this.f5348a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0847a.class != obj.getClass()) {
                return false;
            }
            C0847a aVar = (C0847a) obj;
            return this.f5348a == aVar.f5348a && Arrays.equals(this.f5349b, aVar.f5349b) && Arrays.equals(this.f5350c, aVar.f5350c) && Arrays.equals(this.f5351d, aVar.f5351d);
        }

        public int hashCode() {
            int hashCode = Arrays.hashCode(this.f5350c);
            return Arrays.hashCode(this.f5351d) + ((hashCode + (((this.f5348a * 31) + Arrays.hashCode(this.f5349b)) * 31)) * 31);
        }

        public C0847a(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            C5817h0.m2460f(iArr.length == uriArr.length);
            this.f5348a = i;
            this.f5350c = iArr;
            this.f5349b = uriArr;
            this.f5351d = jArr;
        }
    }

    public AdPlaybackState(Object obj, long[] jArr, C0847a[] aVarArr, long j, long j2) {
        C5817h0.m2460f(aVarArr == null || aVarArr.length == jArr.length);
        this.f5342a = null;
        this.f5344c = jArr;
        this.f5346e = j;
        this.f5347f = j2;
        int length = jArr.length;
        this.f5343b = length;
        if (aVarArr == null) {
            aVarArr = new C0847a[length];
            for (int i = 0; i < this.f5343b; i++) {
                aVarArr[i] = new C0847a(-1, new int[0], new Uri[0], new long[0]);
            }
        }
        this.f5345d = aVarArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AdPlaybackState.class != obj.getClass()) {
            return false;
        }
        AdPlaybackState bVar = (AdPlaybackState) obj;
        return C6958m0.m628a(this.f5342a, bVar.f5342a) && this.f5343b == bVar.f5343b && this.f5346e == bVar.f5346e && this.f5347f == bVar.f5347f && Arrays.equals(this.f5344c, bVar.f5344c) && Arrays.equals(this.f5345d, bVar.f5345d);
    }

    public int hashCode() {
        int i = this.f5343b * 31;
        Object obj = this.f5342a;
        return ((Arrays.hashCode(this.f5344c) + ((((((i + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f5346e)) * 31) + ((int) this.f5347f)) * 31)) * 31) + Arrays.hashCode(this.f5345d);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AdPlaybackState(adsId=");
        T.append(this.f5342a);
        T.append(", adResumePositionUs=");
        T.append(this.f5346e);
        T.append(", adGroups=[");
        for (int i = 0; i < this.f5345d.length; i++) {
            T.append("adGroup(timeUs=");
            T.append(this.f5344c[i]);
            T.append(", ads=[");
            for (int i2 = 0; i2 < this.f5345d[i].f5350c.length; i2++) {
                T.append("ad(state=");
                int i3 = this.f5345d[i].f5350c[i2];
                if (i3 == 0) {
                    T.append('_');
                } else if (i3 == 1) {
                    T.append('R');
                } else if (i3 == 2) {
                    T.append('S');
                } else if (i3 == 3) {
                    T.append('P');
                } else if (i3 != 4) {
                    T.append('?');
                } else {
                    T.append('!');
                }
                T.append(", durationUs=");
                T.append(this.f5345d[i].f5351d[i2]);
                T.append(')');
                if (i2 < this.f5345d[i].f5350c.length - 1) {
                    T.append(", ");
                }
            }
            T.append("])");
            if (i < this.f5345d.length - 1) {
                T.append(", ");
            }
        }
        T.append("])");
        return T.toString();
    }
}
