package tencent.p712w6;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.w6.m */
/* loaded from: classes.dex */
public final class DataSpec {

    /* renamed from: a */
    public final Uri f23474a;

    /* renamed from: b */
    public final long f23475b;

    /* renamed from: c */
    public final int f23476c;

    /* renamed from: d */
    public final byte[] f23477d;

    /* renamed from: e */
    public final Map<String, String> f23478e;

    /* renamed from: f */
    public final long f23479f;

    /* renamed from: g */
    public final long f23480g;

    /* renamed from: h */
    public final String f23481h;

    /* renamed from: i */
    public final int f23482i;

    /* renamed from: j */
    public final Object f23483j;

    /* compiled from: DataSpec.java */
    /* renamed from: tencent.w6.m$b */
    /* loaded from: classes.dex */
    public static final class C6130b {

        /* renamed from: a */
        public Uri f23484a;

        /* renamed from: b */
        public long f23485b;

        /* renamed from: c */
        public int f23486c;

        /* renamed from: d */
        public byte[] f23487d;

        /* renamed from: e */
        public Map<String, String> f23488e;

        /* renamed from: f */
        public long f23489f;

        /* renamed from: g */
        public long f23490g;

        /* renamed from: h */
        public String f23491h;

        /* renamed from: i */
        public int f23492i;

        /* renamed from: j */
        public Object f23493j;

        public C6130b(DataSpec mVar, C6129a aVar) {
            this.f23484a = mVar.f23474a;
            this.f23485b = mVar.f23475b;
            this.f23486c = mVar.f23476c;
            this.f23487d = mVar.f23477d;
            this.f23488e = mVar.f23478e;
            this.f23489f = mVar.f23479f;
            this.f23490g = mVar.f23480g;
            this.f23491h = mVar.f23481h;
            this.f23492i = mVar.f23482i;
            this.f23493j = mVar.f23483j;
        }

        /* renamed from: a */
        public DataSpec m1879a() {
            C5817h0.m2416w(this.f23484a, "The uri must be set.");
            return new DataSpec(this.f23484a, this.f23485b, this.f23486c, this.f23487d, this.f23488e, this.f23489f, this.f23490g, this.f23491h, this.f23492i, this.f23493j);
        }
    }

    public DataSpec(Uri uri) {
        this(uri, 0L, -1L);
    }

    /* renamed from: b */
    public static String m1883b(int i) {
        if (i == 1) {
            return "GET";
        }
        if (i == 2) {
            return "POST";
        }
        if (i == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public C6130b m1884a() {
        return new C6130b(this, null);
    }

    /* renamed from: c */
    public boolean m1882c(int i) {
        return (this.f23482i & i) == i;
    }

    /* renamed from: d */
    public DataSpec m1881d(long j) {
        long j2 = this.f23480g;
        long j3 = -1;
        if (j2 != -1) {
            j3 = j2 - j;
        }
        return m1880e(j, j3);
    }

    /* renamed from: e */
    public DataSpec m1880e(long j, long j2) {
        if (j == 0 && this.f23480g == j2) {
            return this;
        }
        return new DataSpec(this.f23474a, this.f23475b, this.f23476c, this.f23477d, this.f23478e, this.f23479f + j, j2, this.f23481h, this.f23482i, this.f23483j);
    }

    public String toString() {
        String b = m1883b(this.f23476c);
        String valueOf = String.valueOf(this.f23474a);
        long j = this.f23479f;
        long j2 = this.f23480g;
        String str = this.f23481h;
        int i = this.f23482i;
        StringBuilder R = outline.m3648R(outline.m3657I(str, valueOf.length() + b.length() + 70), "DataSpec[", b, " ", valueOf);
        R.append(", ");
        R.append(j);
        R.append(", ");
        R.append(j2);
        R.append(", ");
        R.append(str);
        R.append(", ");
        R.append(i);
        R.append("]");
        return R.toString();
    }

    public DataSpec(Uri uri, long j, long j2) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j, j2, null, 0, null);
    }

    public DataSpec(Uri uri, long j, int i, byte[] bArr, Map<String, String> map, long j2, long j3, String str, int i2, Object obj) {
        byte[] bArr2 = bArr;
        boolean z = true;
        C5817h0.m2460f(j + j2 >= 0);
        C5817h0.m2460f(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        C5817h0.m2460f(z);
        this.f23474a = uri;
        this.f23475b = j;
        this.f23476c = i;
        this.f23477d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f23478e = Collections.unmodifiableMap(new HashMap(map));
        this.f23479f = j2;
        this.f23480g = j3;
        this.f23481h = str;
        this.f23482i = i2;
        this.f23483j = obj;
    }
}
