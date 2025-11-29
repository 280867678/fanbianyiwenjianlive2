package e.j.a.a.v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.slzhibo.library.utils.ConstantUtils;
import e.j.a.a.w0.e;
import java.util.Arrays;

/* compiled from: DataSpec.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f10750a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10751b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f10752c;

    /* renamed from: d  reason: collision with root package name */
    public final long f10753d;

    /* renamed from: e  reason: collision with root package name */
    public final long f10754e;

    /* renamed from: f  reason: collision with root package name */
    public final long f10755f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public final String f10756g;

    /* renamed from: h  reason: collision with root package name */
    public final int f10757h;

    public l(Uri uri, int i2) {
        this(uri, 0L, -1L, null, i2);
    }

    public static String b(int i2) {
        if (i2 == 1) {
            return "GET";
        }
        if (i2 == 2) {
            return "POST";
        }
        if (i2 == 3) {
            return "HEAD";
        }
        throw new AssertionError(i2);
    }

    public boolean a(int i2) {
        return (this.f10757h & i2) == i2;
    }

    public String toString() {
        return "DataSpec[" + a() + ConstantUtils.PLACEHOLDER_STR_ONE + this.f10750a + ", " + Arrays.toString(this.f10752c) + ", " + this.f10753d + ", " + this.f10754e + ", " + this.f10755f + ", " + this.f10756g + ", " + this.f10757h + "]";
    }

    public l(Uri uri, long j, long j2, @Nullable String str) {
        this(uri, j, j, j2, str, 0);
    }

    public final String a() {
        return b(this.f10751b);
    }

    public l(Uri uri, long j, long j2, @Nullable String str, int i2) {
        this(uri, j, j, j2, str, i2);
    }

    public l a(long j) {
        long j2 = this.f10755f;
        long j3 = -1;
        if (j2 != -1) {
            j3 = j2 - j;
        }
        return a(j, j3);
    }

    public l(Uri uri, long j, long j2, long j3, @Nullable String str, int i2) {
        this(uri, null, j, j2, j3, str, i2);
    }

    public l a(long j, long j2) {
        if (j == 0 && this.f10755f == j2) {
            return this;
        }
        return new l(this.f10750a, this.f10751b, this.f10752c, this.f10753d + j, this.f10754e + j, j2, this.f10756g, this.f10757h);
    }

    public l(Uri uri, @Nullable byte[] bArr, long j, long j2, long j3, @Nullable String str, int i2) {
        this(uri, bArr != null ? 2 : 1, bArr, j, j2, j3, str, i2);
    }

    public l(Uri uri, int i2, @Nullable byte[] bArr, long j, long j2, long j3, @Nullable String str, int i3) {
        byte[] bArr2 = bArr;
        boolean z = true;
        e.a(j >= 0);
        e.a(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        e.a(z);
        this.f10750a = uri;
        this.f10751b = i2;
        this.f10752c = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f10753d = j;
        this.f10754e = j2;
        this.f10755f = j3;
        this.f10756g = str;
        this.f10757h = i3;
    }
}
