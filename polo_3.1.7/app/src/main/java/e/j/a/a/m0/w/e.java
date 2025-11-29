package e.j.a.a.m0.w;

import e.j.a.a.m0.h;
import e.j.a.a.w0.v;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: OggPacket.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final f f9493a = new f();

    /* renamed from: b  reason: collision with root package name */
    public final v f9494b = new v(new byte[65025], 0);

    /* renamed from: c  reason: collision with root package name */
    public int f9495c = -1;

    /* renamed from: d  reason: collision with root package name */
    public int f9496d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f9497e;

    public boolean a(h hVar) throws IOException, InterruptedException {
        int i2;
        e.j.a.a.w0.e.b(hVar != null);
        if (this.f9497e) {
            this.f9497e = false;
            this.f9494b.C();
        }
        while (!this.f9497e) {
            if (this.f9495c < 0) {
                if (!this.f9493a.a(hVar, true)) {
                    return false;
                }
                f fVar = this.f9493a;
                int i3 = fVar.f9503e;
                if ((fVar.f9500b & 1) == 1 && this.f9494b.d() == 0) {
                    i3 += a(0);
                    i2 = this.f9496d + 0;
                } else {
                    i2 = 0;
                }
                hVar.c(i3);
                this.f9495c = i2;
            }
            int a2 = a(this.f9495c);
            int i4 = this.f9495c + this.f9496d;
            if (a2 > 0) {
                if (this.f9494b.b() < this.f9494b.d() + a2) {
                    v vVar = this.f9494b;
                    vVar.f10906a = Arrays.copyOf(vVar.f10906a, vVar.d() + a2);
                }
                v vVar2 = this.f9494b;
                hVar.readFully(vVar2.f10906a, vVar2.d(), a2);
                v vVar3 = this.f9494b;
                vVar3.d(vVar3.d() + a2);
                this.f9497e = this.f9493a.f9505g[i4 + (-1)] != 255;
            }
            if (i4 == this.f9493a.f9502d) {
                i4 = -1;
            }
            this.f9495c = i4;
        }
        return true;
    }

    public v b() {
        return this.f9494b;
    }

    public void c() {
        this.f9493a.a();
        this.f9494b.C();
        this.f9495c = -1;
        this.f9497e = false;
    }

    public void d() {
        v vVar = this.f9494b;
        byte[] bArr = vVar.f10906a;
        if (bArr.length != 65025) {
            vVar.f10906a = Arrays.copyOf(bArr, Math.max(65025, vVar.d()));
        }
    }

    public f a() {
        return this.f9493a;
    }

    public final int a(int i2) {
        int i3;
        int i4 = 0;
        this.f9496d = 0;
        do {
            int i5 = this.f9496d;
            int i6 = i2 + i5;
            f fVar = this.f9493a;
            if (i6 >= fVar.f9502d) {
                break;
            }
            int[] iArr = fVar.f9505g;
            this.f9496d = i5 + 1;
            i3 = iArr[i5 + i2];
            i4 += i3;
        } while (i3 == 255);
        return i4;
    }
}
