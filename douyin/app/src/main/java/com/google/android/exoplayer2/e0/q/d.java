package com.google.android.exoplayer2.e0.q;

import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: OggPacket.java */
/* loaded from: classes.dex */
final class d {

    /* renamed from: a  reason: collision with root package name */
    private final e f4656a = new e();

    /* renamed from: b  reason: collision with root package name */
    private final q f4657b = new q(new byte[e.n], 0);

    /* renamed from: c  reason: collision with root package name */
    private int f4658c = -1;

    /* renamed from: d  reason: collision with root package name */
    private int f4659d;
    private boolean e;

    public boolean a(f fVar) throws IOException, InterruptedException {
        int i;
        a.b(fVar != null);
        if (this.e) {
            this.e = false;
            this.f4657b.F();
        }
        while (!this.e) {
            if (this.f4658c < 0) {
                if (!this.f4656a.a(fVar, true)) {
                    return false;
                }
                e eVar = this.f4656a;
                int i2 = eVar.h;
                if ((eVar.f4661b & 1) == 1 && this.f4657b.d() == 0) {
                    i2 += a(0);
                    i = this.f4659d + 0;
                } else {
                    i = 0;
                }
                fVar.c(i2);
                this.f4658c = i;
            }
            int a2 = a(this.f4658c);
            int i3 = this.f4658c + this.f4659d;
            if (a2 > 0) {
                if (this.f4657b.b() < this.f4657b.d() + a2) {
                    q qVar = this.f4657b;
                    qVar.f5683a = Arrays.copyOf(qVar.f5683a, qVar.d() + a2);
                }
                q qVar2 = this.f4657b;
                fVar.readFully(qVar2.f5683a, qVar2.d(), a2);
                q qVar3 = this.f4657b;
                qVar3.d(qVar3.d() + a2);
                this.e = this.f4656a.j[i3 + (-1)] != 255;
            }
            if (i3 == this.f4656a.g) {
                i3 = -1;
            }
            this.f4658c = i3;
        }
        return true;
    }

    public q b() {
        return this.f4657b;
    }

    public void c() {
        this.f4656a.a();
        this.f4657b.F();
        this.f4658c = -1;
        this.e = false;
    }

    public void d() {
        q qVar = this.f4657b;
        byte[] bArr = qVar.f5683a;
        if (bArr.length != 65025) {
            qVar.f5683a = Arrays.copyOf(bArr, Math.max((int) e.n, qVar.d()));
        }
    }

    public e a() {
        return this.f4656a;
    }

    private int a(int i) {
        int i2;
        int i3 = 0;
        this.f4659d = 0;
        do {
            int i4 = this.f4659d;
            int i5 = i + i4;
            e eVar = this.f4656a;
            if (i5 >= eVar.g) {
                break;
            }
            int[] iArr = eVar.j;
            this.f4659d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }
}
