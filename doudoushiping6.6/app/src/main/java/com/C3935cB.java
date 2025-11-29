package com;

import android.graphics.Bitmap;
import android.util.Log;
import arm.a7;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* compiled from: ۖۖۖۖۢۢۖۖۢۖۢۖۖۖۢۖۖۢۢۖۢۢۖۖۢۢۢۢۖۖ */
/* renamed from: com.cB */
/* loaded from: classes6.dex */
public class C3935cB implements AbstractC3934cA {

    /* renamed from: a */
    public int[] f11592a;

    /* renamed from: c */
    public final AbstractC3946cM f11594c;

    /* renamed from: d */
    public ByteBuffer f11595d;

    /* renamed from: e */
    public byte[] f11596e;

    /* renamed from: f */
    public short[] f11597f;

    /* renamed from: g */
    public byte[] f11598g;

    /* renamed from: h */
    public byte[] f11599h;

    /* renamed from: i */
    public byte[] f11600i;

    /* renamed from: j */
    public int[] f11601j;

    /* renamed from: k */
    public int f11602k;

    /* renamed from: m */
    public Bitmap f11604m;

    /* renamed from: n */
    public boolean f11605n;

    /* renamed from: o */
    public int f11606o;

    /* renamed from: p */
    public int f11607p;

    /* renamed from: q */
    public int f11608q;

    /* renamed from: r */
    public int f11609r;

    /* renamed from: s */
    public Boolean f11610s;

    /* renamed from: b */
    public final int[] f11593b = new int[256];

    /* renamed from: t */
    public Bitmap.Config f11611t = Bitmap.Config.ARGB_8888;

    /* renamed from: l */
    public C3452av f11603l = new C3452av();

    public C3935cB(AbstractC3946cM cMVar, C3452av avVar, ByteBuffer byteBuffer, int i) {
        this.f11594c = cMVar;
        m57243a(avVar, byteBuffer, i);
    }

    @Override // com.AbstractC3934cA
    /* renamed from: a */
    public int mo57245a() {
        return this.f11602k;
    }

    @Override // com.AbstractC3934cA
    /* renamed from: a */
    public void mo57244a(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f11611t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* renamed from: a */
    public synchronized void m57243a(C3452av avVar, ByteBuffer byteBuffer, int i) {
        if (i > 0) {
            int highestOneBit = Integer.highestOneBit(i);
            this.f11606o = 0;
            this.f11603l = avVar;
            this.f11602k = -1;
            ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f11595d = asReadOnlyBuffer;
            asReadOnlyBuffer.position(0);
            this.f11595d.order(ByteOrder.LITTLE_ENDIAN);
            this.f11605n = false;
            Iterator<a7> it2 = avVar.f10312e.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().f49496g == 3) {
                        this.f11605n = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f11607p = highestOneBit;
            this.f11609r = avVar.f10313f / highestOneBit;
            this.f11608q = avVar.f10314g / highestOneBit;
            this.f11600i = ((C3947cN) this.f11594c).m57220a(avVar.f10313f * avVar.f10314g);
            AbstractC3946cM cMVar = this.f11594c;
            int i2 = this.f11609r * this.f11608q;
            AbstractC7969js jsVar = ((C3947cN) cMVar).f11623b;
            this.f11601j = jsVar == null ? new int[i2] : (int[]) jsVar.mo42131a(i2, int[].class);
        } else {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
    }

    @Override // com.AbstractC3934cA
    /* renamed from: b */
    public int mo57241b() {
        return this.f11603l.f10310c;
    }

    @Override // com.AbstractC3934cA
    /* renamed from: c */
    public int mo57240c() {
        return (this.f11601j.length * 4) + this.f11595d.limit() + this.f11600i.length;
    }

    @Override // com.AbstractC3934cA
    public void clear() {
        AbstractC7969js jsVar;
        AbstractC7969js jsVar2;
        AbstractC7969js jsVar3;
        this.f11603l = null;
        byte[] bArr = this.f11600i;
        if (!(bArr == null || (jsVar3 = ((C3947cN) this.f11594c).f11623b) == null)) {
            jsVar3.mo42128a((AbstractC7969js) bArr);
        }
        int[] iArr = this.f11601j;
        if (!(iArr == null || (jsVar2 = ((C3947cN) this.f11594c).f11623b) == null)) {
            jsVar2.mo42128a((AbstractC7969js) iArr);
        }
        Bitmap bitmap = this.f11604m;
        if (bitmap != null) {
            ((C3947cN) this.f11594c).f11622a.mo34249a(bitmap);
        }
        this.f11604m = null;
        this.f11595d = null;
        this.f11610s = null;
        byte[] bArr2 = this.f11596e;
        if (bArr2 != null && (jsVar = ((C3947cN) this.f11594c).f11623b) != null) {
            jsVar.mo42128a((AbstractC7969js) bArr2);
        }
    }

    @Override // com.AbstractC3934cA
    /* renamed from: d */
    public int mo57239d() {
        int i;
        C3452av avVar = this.f11603l;
        int i2 = avVar.f10310c;
        if (i2 <= 0 || (i = this.f11602k) < 0) {
            return 0;
        }
        if (i < 0 || i >= i2) {
            return -1;
        }
        return avVar.f10312e.get(i).f49498i;
    }

    @Override // com.AbstractC3934cA
    /* renamed from: e */
    public ByteBuffer mo57238e() {
        return this.f11595d;
    }

    @Override // com.AbstractC3934cA
    /* renamed from: f */
    public synchronized Bitmap mo57237f() {
        if (this.f11603l.f10310c <= 0 || this.f11602k < 0) {
            if (Log.isLoggable("d7", 3)) {
                int i = this.f11603l.f10310c;
            }
            this.f11606o = 1;
        }
        if (!(this.f11606o == 1 || this.f11606o == 2)) {
            this.f11606o = 0;
            if (this.f11596e == null) {
                this.f11596e = ((C3947cN) this.f11594c).m57220a(255);
            }
            C15957u uVar = (C15957u) this.f11603l.f10312e.get(this.f11602k);
            int i2 = this.f11602k - 1;
            C15957u uVar2 = i2 >= 0 ? (C15957u) this.f11603l.f10312e.get(i2) : null;
            int[] iArr = uVar.f49500k != null ? uVar.f49500k : this.f11603l.f10308a;
            this.f11592a = iArr;
            if (iArr == null) {
                Log.isLoggable("d7", 3);
                this.f11606o = 1;
                return null;
            }
            if (uVar.f49495f) {
                System.arraycopy(iArr, 0, this.f11593b, 0, iArr.length);
                int[] iArr2 = this.f11593b;
                this.f11592a = iArr2;
                iArr2[uVar.f49497h] = 0;
                if (uVar.f49496g == 2 && this.f11602k == 0) {
                    this.f11610s = true;
                }
            }
            return m57242a(uVar, uVar2);
        }
        Log.isLoggable("d7", 3);
        return null;
    }

    @Override // com.AbstractC3934cA
    /* renamed from: g */
    public void mo57236g() {
        this.f11602k = (this.f11602k + 1) % this.f11603l.f10310c;
    }

    @Override // com.AbstractC3934cA
    /* renamed from: h */
    public void mo57235h() {
        this.f11602k = -1;
    }

    /* renamed from: i */
    public final Bitmap m57234i() {
        Boolean bool = this.f11610s;
        Bitmap.Config config = (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f11611t;
        Bitmap b = ((C3947cN) this.f11594c).f11622a.mo34247b(this.f11609r, this.f11608q, config);
        b.setHasAlpha(true);
        return b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0045, code lost:
        if (r3.f10317j == r36.f49497h) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap m57242a(com.C15957u r36, com.C15957u r37) {
        /*
            Method dump skipped, instructions count: 1094
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C3935cB.m57242a(com.u, com.u):android.graphics.Bitmap");
    }
}
