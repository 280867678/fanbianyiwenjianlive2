package defpackage;

import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.o;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: OggPacket.java */
/* renamed from: jc  reason: default package */
/* loaded from: classes.dex */
final class jc {
    private final kc a = new kc();
    private final o b = new o(new byte[65025], 0);
    private int c = -1;
    private int d;
    private boolean e;

    public boolean a(lb lbVar) throws IOException, InterruptedException {
        int i;
        a.b(lbVar != null);
        if (this.e) {
            this.e = false;
            this.b.A();
        }
        while (!this.e) {
            if (this.c < 0) {
                if (!this.a.a(lbVar, true)) {
                    return false;
                }
                kc kcVar = this.a;
                int i2 = kcVar.e;
                if ((kcVar.b & 1) == 1 && this.b.d() == 0) {
                    i2 += a(0);
                    i = this.d + 0;
                } else {
                    i = 0;
                }
                lbVar.c(i2);
                this.c = i;
            }
            int a = a(this.c);
            int i3 = this.c + this.d;
            if (a > 0) {
                if (this.b.b() < this.b.d() + a) {
                    o oVar = this.b;
                    oVar.a = Arrays.copyOf(oVar.a, oVar.d() + a);
                }
                o oVar2 = this.b;
                lbVar.readFully(oVar2.a, oVar2.d(), a);
                o oVar3 = this.b;
                oVar3.d(oVar3.d() + a);
                this.e = this.a.g[i3 + (-1)] != 255;
            }
            if (i3 == this.a.d) {
                i3 = -1;
            }
            this.c = i3;
        }
        return true;
    }

    public o b() {
        return this.b;
    }

    public void c() {
        this.a.a();
        this.b.A();
        this.c = -1;
        this.e = false;
    }

    public void d() {
        o oVar = this.b;
        byte[] bArr = oVar.a;
        if (bArr.length != 65025) {
            oVar.a = Arrays.copyOf(bArr, Math.max(65025, oVar.d()));
        }
    }

    public kc a() {
        return this.a;
    }

    private int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            kc kcVar = this.a;
            if (i5 >= kcVar.d) {
                break;
            }
            int[] iArr = kcVar.g;
            this.d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }
}
