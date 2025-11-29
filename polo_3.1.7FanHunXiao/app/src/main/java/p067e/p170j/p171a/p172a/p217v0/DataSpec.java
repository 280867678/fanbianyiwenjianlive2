package p067e.p170j.p171a.p172a.p217v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.v0.l */
/* loaded from: classes.dex */
public final class DataSpec {

    /* renamed from: a */
    public final Uri f16295a;

    /* renamed from: b */
    public final int f16296b;
    @Nullable

    /* renamed from: c */
    public final byte[] f16297c;

    /* renamed from: d */
    public final long f16298d;

    /* renamed from: e */
    public final long f16299e;

    /* renamed from: f */
    public final long f16300f;
    @Nullable

    /* renamed from: g */
    public final String f16301g;

    /* renamed from: h */
    public final int f16302h;

    public DataSpec(Uri uri, int i) {
        this(uri, 0L, -1L, null, i);
    }

    /* renamed from: b */
    public static String m6458b(int i) {
        if (i == 1) {
            return "GET";
        }
        if (i == 2) {
            return "POST";
        }
        if (i == 3) {
            return "HEAD";
        }
        throw new AssertionError(i);
    }

    /* renamed from: a */
    public boolean m6461a(int i) {
        return (this.f16302h & i) == i;
    }

    public String toString() {
        return "DataSpec[" + m6462a() + ConstantUtils.PLACEHOLDER_STR_ONE + this.f16295a + ", " + Arrays.toString(this.f16297c) + ", " + this.f16298d + ", " + this.f16299e + ", " + this.f16300f + ", " + this.f16301g + ", " + this.f16302h + "]";
    }

    public DataSpec(Uri uri, long j, long j2, @Nullable String str) {
        this(uri, j, j, j2, str, 0);
    }

    /* renamed from: a */
    public final String m6462a() {
        return m6458b(this.f16296b);
    }

    public DataSpec(Uri uri, long j, long j2, @Nullable String str, int i) {
        this(uri, j, j, j2, str, i);
    }

    /* renamed from: a */
    public DataSpec m6460a(long j) {
        long j2 = this.f16300f;
        long j3 = -1;
        if (j2 != -1) {
            j3 = j2 - j;
        }
        return m6459a(j, j3);
    }

    public DataSpec(Uri uri, long j, long j2, long j3, @Nullable String str, int i) {
        this(uri, null, j, j2, j3, str, i);
    }

    /* renamed from: a */
    public DataSpec m6459a(long j, long j2) {
        if (j == 0 && this.f16300f == j2) {
            return this;
        }
        return new DataSpec(this.f16295a, this.f16296b, this.f16297c, this.f16298d + j, this.f16299e + j, j2, this.f16301g, this.f16302h);
    }

    public DataSpec(Uri uri, @Nullable byte[] bArr, long j, long j2, long j3, @Nullable String str, int i) {
        this(uri, bArr != null ? 2 : 1, bArr, j, j2, j3, str, i);
    }

    public DataSpec(Uri uri, int i, @Nullable byte[] bArr, long j, long j2, long j3, @Nullable String str, int i2) {
        byte[] bArr2 = bArr;
        boolean z = true;
        Assertions.m6343a(j >= 0);
        Assertions.m6343a(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        Assertions.m6343a(z);
        this.f16295a = uri;
        this.f16296b = i;
        this.f16297c = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f16298d = j;
        this.f16299e = j2;
        this.f16300f = j3;
        this.f16301g = str;
        this.f16302h = i2;
    }
}
