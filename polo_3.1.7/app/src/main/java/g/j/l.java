package g.j;

import g.f.t;
import java.util.NoSuchElementException;

/* compiled from: ProgressionIterators.kt */
/* loaded from: classes2.dex */
public final class l extends t {

    /* renamed from: b  reason: collision with root package name */
    public final long f14622b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f14623c;

    /* renamed from: d  reason: collision with root package name */
    public long f14624d;

    /* renamed from: e  reason: collision with root package name */
    public final long f14625e;

    public l(long j, long j2, long j3) {
        this.f14625e = j3;
        this.f14622b = j2;
        boolean z = true;
        int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (this.f14625e <= 0 ? i2 < 0 : i2 > 0) {
            z = false;
        }
        this.f14623c = z;
        this.f14624d = !this.f14623c ? this.f14622b : j;
    }

    @Override // g.f.t
    public long a() {
        long j = this.f14624d;
        if (j != this.f14622b) {
            this.f14624d = this.f14625e + j;
        } else if (this.f14623c) {
            this.f14623c = false;
        } else {
            throw new NoSuchElementException();
        }
        return j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f14623c;
    }
}
