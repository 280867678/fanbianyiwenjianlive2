package e.j.a.a.r0.h0;

import android.net.Uri;
import e.j.a.a.w0.e;
import java.util.Arrays;

/* compiled from: AdPlaybackState.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: f  reason: collision with root package name */
    public static final a f9907f = new a(new long[0]);

    /* renamed from: a  reason: collision with root package name */
    public final int f9908a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f9909b;

    /* renamed from: c  reason: collision with root package name */
    public final C0099a[] f9910c;

    /* renamed from: d  reason: collision with root package name */
    public final long f9911d;

    /* renamed from: e  reason: collision with root package name */
    public final long f9912e;

    /* compiled from: AdPlaybackState.java */
    /* renamed from: e.j.a.a.r0.h0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0099a {

        /* renamed from: a  reason: collision with root package name */
        public final int f9913a;

        /* renamed from: b  reason: collision with root package name */
        public final Uri[] f9914b;

        /* renamed from: c  reason: collision with root package name */
        public final int[] f9915c;

        /* renamed from: d  reason: collision with root package name */
        public final long[] f9916d;

        public C0099a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        public int a() {
            return a(-1);
        }

        public boolean b() {
            return this.f9913a == -1 || a() < this.f9913a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0099a.class != obj.getClass()) {
                return false;
            }
            C0099a aVar = (C0099a) obj;
            return this.f9913a == aVar.f9913a && Arrays.equals(this.f9914b, aVar.f9914b) && Arrays.equals(this.f9915c, aVar.f9915c) && Arrays.equals(this.f9916d, aVar.f9916d);
        }

        public int hashCode() {
            return (((((this.f9913a * 31) + Arrays.hashCode(this.f9914b)) * 31) + Arrays.hashCode(this.f9915c)) * 31) + Arrays.hashCode(this.f9916d);
        }

        public C0099a(int i2, int[] iArr, Uri[] uriArr, long[] jArr) {
            e.a(iArr.length == uriArr.length);
            this.f9913a = i2;
            this.f9915c = iArr;
            this.f9914b = uriArr;
            this.f9916d = jArr;
        }

        public int a(int i2) {
            int i3 = i2 + 1;
            while (true) {
                int[] iArr = this.f9915c;
                if (i3 >= iArr.length || iArr[i3] == 0 || iArr[i3] == 1) {
                    break;
                }
                i3++;
            }
            return i3;
        }
    }

    public a(long... jArr) {
        int length = jArr.length;
        this.f9908a = length;
        this.f9909b = Arrays.copyOf(jArr, length);
        this.f9910c = new C0099a[length];
        for (int i2 = 0; i2 < length; i2++) {
            this.f9910c[i2] = new C0099a();
        }
        this.f9911d = 0L;
        this.f9912e = -9223372036854775807L;
    }

    public int a(long j) {
        int i2 = 0;
        while (true) {
            long[] jArr = this.f9909b;
            if (i2 >= jArr.length || jArr[i2] == Long.MIN_VALUE || (j < jArr[i2] && this.f9910c[i2].b())) {
                break;
            }
            i2++;
        }
        if (i2 < this.f9909b.length) {
            return i2;
        }
        return -1;
    }

    public int b(long j) {
        int length = this.f9909b.length - 1;
        while (length >= 0 && a(j, length)) {
            length--;
        }
        if (length < 0 || !this.f9910c[length].b()) {
            return -1;
        }
        return length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9908a == aVar.f9908a && this.f9911d == aVar.f9911d && this.f9912e == aVar.f9912e && Arrays.equals(this.f9909b, aVar.f9909b) && Arrays.equals(this.f9910c, aVar.f9910c);
    }

    public int hashCode() {
        return (((((((this.f9908a * 31) + ((int) this.f9911d)) * 31) + ((int) this.f9912e)) * 31) + Arrays.hashCode(this.f9909b)) * 31) + Arrays.hashCode(this.f9910c);
    }

    public final boolean a(long j, int i2) {
        long j2 = this.f9909b[i2];
        if (j2 != Long.MIN_VALUE) {
            return j < j2;
        }
        long j3 = this.f9912e;
        return j3 == -9223372036854775807L || j < j3;
    }
}
