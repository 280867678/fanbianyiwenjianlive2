package e.j.a.a.m0.y;

import android.support.v4.view.InputDeviceCompat;
import e.j.a.a.m0.i;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;

/* compiled from: SectionReader.java */
/* loaded from: classes.dex */
public final class y implements e0 {

    /* renamed from: a  reason: collision with root package name */
    public final x f9762a;

    /* renamed from: b  reason: collision with root package name */
    public final v f9763b = new v(32);

    /* renamed from: c  reason: collision with root package name */
    public int f9764c;

    /* renamed from: d  reason: collision with root package name */
    public int f9765d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f9766e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f9767f;

    public y(x xVar) {
        this.f9762a = xVar;
    }

    @Override // e.j.a.a.m0.y.e0
    public void a(f0 f0Var, i iVar, e0.d dVar) {
        this.f9762a.a(f0Var, iVar, dVar);
        this.f9767f = true;
    }

    @Override // e.j.a.a.m0.y.e0
    public void a() {
        this.f9767f = true;
    }

    @Override // e.j.a.a.m0.y.e0
    public void a(v vVar, int i2) {
        boolean z = (i2 & 1) != 0;
        int u = z ? vVar.u() + vVar.c() : -1;
        if (this.f9767f) {
            if (z) {
                this.f9767f = false;
                vVar.e(u);
                this.f9765d = 0;
            } else {
                return;
            }
        }
        while (vVar.a() > 0) {
            int i3 = this.f9765d;
            if (i3 < 3) {
                if (i3 == 0) {
                    int u2 = vVar.u();
                    vVar.e(vVar.c() - 1);
                    if (u2 == 255) {
                        this.f9767f = true;
                        return;
                    }
                }
                int min = Math.min(vVar.a(), 3 - this.f9765d);
                vVar.a(this.f9763b.f10906a, this.f9765d, min);
                this.f9765d += min;
                if (this.f9765d == 3) {
                    this.f9763b.c(3);
                    this.f9763b.f(1);
                    int u3 = this.f9763b.u();
                    int u4 = this.f9763b.u();
                    this.f9766e = (u3 & 128) != 0;
                    this.f9764c = (((u3 & 15) << 8) | u4) + 3;
                    int b2 = this.f9763b.b();
                    int i4 = this.f9764c;
                    if (b2 < i4) {
                        v vVar2 = this.f9763b;
                        byte[] bArr = vVar2.f10906a;
                        vVar2.c(Math.min((int) InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(i4, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.f9763b.f10906a, 0, 3);
                    }
                }
            } else {
                int min2 = Math.min(vVar.a(), this.f9764c - this.f9765d);
                vVar.a(this.f9763b.f10906a, this.f9765d, min2);
                this.f9765d += min2;
                int i5 = this.f9765d;
                int i6 = this.f9764c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.f9766e) {
                        this.f9763b.c(i6);
                    } else if (i0.a(this.f9763b.f10906a, 0, i6, -1) != 0) {
                        this.f9767f = true;
                        return;
                    } else {
                        this.f9763b.c(this.f9764c - 4);
                    }
                    this.f9762a.a(this.f9763b);
                    this.f9765d = 0;
                }
            }
        }
    }
}
