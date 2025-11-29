package e.j.a.a.r0.j0;

import com.google.android.exoplayer2.Format;
import e.j.a.a.o;
import e.j.a.a.o0.f.b;
import e.j.a.a.r0.d0;
import e.j.a.a.r0.j0.k.e;
import e.j.a.a.w0.i0;
import java.io.IOException;

/* compiled from: EventSampleStream.java */
/* loaded from: classes.dex */
public final class i implements d0 {

    /* renamed from: b  reason: collision with root package name */
    public final Format f10030b;

    /* renamed from: d  reason: collision with root package name */
    public long[] f10032d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f10033e;

    /* renamed from: f  reason: collision with root package name */
    public e f10034f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f10035g;

    /* renamed from: h  reason: collision with root package name */
    public int f10036h;

    /* renamed from: c  reason: collision with root package name */
    public final b f10031c = new b();

    /* renamed from: i  reason: collision with root package name */
    public long f10037i = -9223372036854775807L;

    public i(e eVar, Format format, boolean z) {
        this.f10030b = format;
        this.f10034f = eVar;
        this.f10032d = eVar.f10082b;
        a(eVar, z);
    }

    @Override // e.j.a.a.r0.d0
    public void a() throws IOException {
    }

    public void a(e eVar, boolean z) {
        int i2 = this.f10036h;
        long j = i2 == 0 ? -9223372036854775807L : this.f10032d[i2 - 1];
        this.f10033e = z;
        this.f10034f = eVar;
        this.f10032d = eVar.f10082b;
        long j2 = this.f10037i;
        if (j2 != -9223372036854775807L) {
            a(j2);
        } else if (j != -9223372036854775807L) {
            this.f10036h = i0.a(this.f10032d, j, false, false);
        }
    }

    public String b() {
        return this.f10034f.a();
    }

    @Override // e.j.a.a.r0.d0
    public int d(long j) {
        int max = Math.max(this.f10036h, i0.a(this.f10032d, j, true, false));
        int i2 = max - this.f10036h;
        this.f10036h = max;
        return i2;
    }

    @Override // e.j.a.a.r0.d0
    public boolean isReady() {
        return true;
    }

    public void a(long j) {
        boolean z = false;
        this.f10036h = i0.a(this.f10032d, j, true, false);
        if (this.f10033e && this.f10036h == this.f10032d.length) {
            z = true;
        }
        if (!z) {
            j = -9223372036854775807L;
        }
        this.f10037i = j;
    }

    @Override // e.j.a.a.r0.d0
    public int a(o oVar, e.j.a.a.j0.e eVar, boolean z) {
        if (z || !this.f10035g) {
            oVar.f9797a = this.f10030b;
            this.f10035g = true;
            return -5;
        }
        int i2 = this.f10036h;
        if (i2 != this.f10032d.length) {
            this.f10036h = i2 + 1;
            b bVar = this.f10031c;
            e eVar2 = this.f10034f;
            byte[] a2 = bVar.a(eVar2.f10081a[i2], eVar2.f10085e);
            if (a2 == null) {
                return -3;
            }
            eVar.g(a2.length);
            eVar.e(1);
            eVar.f9096d.put(a2);
            eVar.f9097e = this.f10032d[i2];
            return -4;
        } else if (this.f10033e) {
            return -3;
        } else {
            eVar.e(4);
            return -4;
        }
    }
}
