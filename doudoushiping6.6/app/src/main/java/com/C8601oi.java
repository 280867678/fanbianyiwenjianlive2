package com;

import arm.rl;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: ۢۢۖۖۖۖۖۢۖۢۢۢۖۢۖۢۢۢۖۢۖۢۢۖۖۖۖۢۖۖ */
/* renamed from: com.oi */
/* loaded from: classes6.dex */
public final class C8601oi {

    /* renamed from: b */
    public final AbstractC2609al f27727b;

    /* renamed from: c */
    public final int f27728c;

    /* renamed from: d */
    public int f27729d;

    /* renamed from: a */
    public final List<rl> f27726a = new ArrayList();

    /* renamed from: e */
    public C8564ny[] f27730e = new C8564ny[8];

    /* renamed from: f */
    public int f27731f = 7;

    /* renamed from: g */
    public int f27732g = 0;

    /* renamed from: h */
    public int f27733h = 0;

    public C8601oi(int i, AbstractC2608ak akVar) {
        this.f27728c = i;
        this.f27729d = i;
        this.f27727b = C5200ge.m52359a(akVar);
    }

    /* renamed from: a */
    public final int m42060a(int i) {
        return this.f27731f + 1 + i;
    }

    /* renamed from: a */
    public final void m42061a() {
        Arrays.fill(this.f27730e, (Object) null);
        this.f27731f = this.f27730e.length - 1;
        this.f27732g = 0;
        this.f27733h = 0;
    }

    /* renamed from: a */
    public final void m42058a(int i, C8564ny nyVar) {
        this.f27726a.add(nyVar);
        int i2 = nyVar.f27630c;
        if (i != -1) {
            i2 -= this.f27730e[(this.f27731f + 1) + i].f27630c;
        }
        int i3 = this.f27729d;
        if (i2 > i3) {
            m42061a();
            return;
        }
        int b = m42056b((this.f27733h + i2) - i3);
        if (i == -1) {
            int i4 = this.f27732g + 1;
            C8564ny[] nyVarArr = this.f27730e;
            if (i4 > nyVarArr.length) {
                C8564ny[] nyVarArr2 = new C8564ny[nyVarArr.length * 2];
                System.arraycopy(nyVarArr, 0, nyVarArr2, nyVarArr.length, nyVarArr.length);
                this.f27731f = this.f27730e.length - 1;
                this.f27730e = nyVarArr2;
            }
            int i5 = this.f27731f;
            this.f27731f = i5 - 1;
            this.f27730e[i5] = nyVar;
            this.f27732g++;
        } else {
            this.f27730e[this.f27731f + 1 + i + b + i] = nyVar;
        }
        this.f27733h += i2;
    }

    /* renamed from: b */
    public final int m42056b(int i) {
        int i2 = 0;
        if (i > 0) {
            int length = this.f27730e.length;
            while (true) {
                length--;
                if (length < this.f27731f || i <= 0) {
                    break;
                }
                C8564ny[] nyVarArr = this.f27730e;
                i -= nyVarArr[length].f27630c;
                this.f27733h -= nyVarArr[length].f27630c;
                this.f27732g--;
                i2++;
            }
            C8564ny[] nyVarArr2 = this.f27730e;
            int i3 = this.f27731f;
            System.arraycopy(nyVarArr2, i3 + 1, nyVarArr2, i3 + 1 + i2, this.f27732g);
            this.f27731f += i2;
        }
        return i2;
    }

    /* renamed from: b */
    public C3492bg m42057b() {
        int readByte = this.f27727b.readByte() & 255;
        boolean z = (readByte & 128) == 128;
        int a = m42059a(readByte, 127);
        if (!z) {
            return this.f27727b.mo26137c(a);
        }
        C4379dS dSVar = C4379dS.f12839d;
        byte[] d = this.f27727b.mo26135d(a);
        if (dSVar != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C4378dR dRVar = dSVar.f12840a;
            int i = 0;
            int i2 = 0;
            for (byte b : d) {
                i = (i << 8) | (b & 255);
                i2 += 8;
                while (i2 >= 8) {
                    int i3 = i2 - 8;
                    dRVar = dRVar.f12834a[(i >>> i3) & 255];
                    if (dRVar.f12834a == null) {
                        byteArrayOutputStream.write(dRVar.f12835b);
                        i2 -= dRVar.f12836c;
                        dRVar = dSVar.f12840a;
                    } else {
                        i2 = i3;
                    }
                }
            }
            while (i2 > 0) {
                C4378dR dRVar2 = dRVar.f12834a[(i << (8 - i2)) & 255];
                if (dRVar2.f12834a != null || dRVar2.f12836c > i2) {
                    break;
                }
                byteArrayOutputStream.write(dRVar2.f12835b);
                i2 -= dRVar2.f12836c;
                dRVar = dSVar.f12840a;
            }
            return C3492bg.m60315of(byteArrayOutputStream.toByteArray());
        }
        throw null;
    }

    /* renamed from: c */
    public final C3492bg m42055c(int i) {
        boolean z = true;
        if (i < 0 || i > C8603ok.f27743a.length - 1) {
            z = false;
        }
        return (z ? C8603ok.f27743a[i] : this.f27730e[m42060a(i - C8603ok.f27743a.length)]).f27628a;
    }

    /* renamed from: a */
    public int m42059a(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            int readByte = this.f27727b.readByte() & 255;
            if ((readByte & 128) == 0) {
                return i2 + (readByte << i4);
            }
            i2 += (readByte & 127) << i4;
            i4 += 7;
        }
    }
}
