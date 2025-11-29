package com.kwad.sdk.pngencrypt;

import java.util.Arrays;
import java.util.zip.Inflater;

/* loaded from: classes6.dex */
public final class j extends DeflatedChunksSet {
    protected byte[] g;
    protected byte[] h;
    protected final k i;
    protected final e j;
    final p k;
    protected int[] l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.sdk.pngencrypt.j$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3682a;

        static {
            int[] iArr = new int[FilterType.values().length];
            f3682a = iArr;
            try {
                iArr[FilterType.FILTER_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3682a[FilterType.FILTER_SUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3682a[FilterType.FILTER_UP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3682a[FilterType.FILTER_AVERAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3682a[FilterType.FILTER_PAETH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public j(String str, boolean z, k kVar, e eVar) {
        this(str, z, kVar, eVar, null, null);
    }

    private j(String str, boolean z, k kVar, e eVar, Inflater inflater, byte[] bArr) {
        super(str, z, (eVar != null ? eVar.g() : kVar.k) + 1, kVar.k + 1, null, null);
        this.l = new int[5];
        this.i = kVar;
        this.j = eVar;
        this.k = new p(kVar, eVar);
        com.kwad.sdk.core.d.b.a("PNG_ENCRYPT", "Creating IDAT set ");
    }

    private void b(int i) {
        byte[] bArr = this.g;
        if (bArr == null || bArr.length < this.f3659a.length) {
            this.g = new byte[this.f3659a.length];
            this.h = new byte[this.f3659a.length];
        }
        if (this.k.j == 0) {
            Arrays.fill(this.g, (byte) 0);
        }
        byte[] bArr2 = this.g;
        this.g = this.h;
        this.h = bArr2;
        byte b2 = this.f3659a[0];
        if (!FilterType.isValidStandard(b2)) {
            throw new PngjException("Filter type " + ((int) b2) + " invalid");
        }
        FilterType byVal = FilterType.getByVal(b2);
        int[] iArr = this.l;
        iArr[b2] = iArr[b2] + 1;
        this.g[0] = this.f3659a[0];
        int i2 = AnonymousClass1.f3682a[byVal.ordinal()];
        if (i2 == 1) {
            d(i);
        } else if (i2 == 2) {
            f(i);
        } else if (i2 == 3) {
            g(i);
        } else if (i2 == 4) {
            c(i);
        } else if (i2 == 5) {
            e(i);
        } else {
            throw new PngjException("Filter type " + ((int) b2) + " not implemented");
        }
    }

    private void c(int i) {
        int i2 = 1;
        int i3 = 1 - this.i.j;
        while (i2 <= i) {
            this.g[i2] = (byte) (this.f3659a[i2] + (((i3 > 0 ? this.g[i3] & 255 : 0) + (this.h[i2] & 255)) / 2));
            i2++;
            i3++;
        }
    }

    private void d(int i) {
        for (int i2 = 1; i2 <= i; i2++) {
            this.g[i2] = this.f3659a[i2];
        }
    }

    private void e(int i) {
        int i2 = 1;
        int i3 = 1 - this.i.j;
        while (i2 <= i) {
            int i4 = 0;
            int i5 = i3 > 0 ? this.g[i3] & 255 : 0;
            if (i3 > 0) {
                i4 = this.h[i3] & 255;
            }
            this.g[i2] = (byte) (this.f3659a[i2] + n.a(i5, this.h[i2] & 255, i4));
            i2++;
            i3++;
        }
    }

    private void f(int i) {
        for (int i2 = 1; i2 <= this.i.j; i2++) {
            this.g[i2] = this.f3659a[i2];
        }
        int i3 = this.i.j + 1;
        int i4 = 1;
        while (i3 <= i) {
            this.g[i3] = (byte) (this.f3659a[i3] + this.g[i4]);
            i3++;
            i4++;
        }
    }

    private void g(int i) {
        for (int i2 = 1; i2 <= i; i2++) {
            this.g[i2] = (byte) (this.f3659a[i2] + this.h[i2]);
        }
    }

    private void h() {
        b(this.k.m);
    }

    private int i() {
        int g;
        e eVar = this.j;
        int i = 0;
        if (eVar == null) {
            if (g() < this.i.f3684b - 1) {
                g = this.i.k;
                i = g + 1;
            }
        } else if (eVar.a()) {
            g = this.j.g();
            i = g + 1;
        }
        if (!this.c) {
            a(i);
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kwad.sdk.pngencrypt.DeflatedChunksSet
    public final void a() {
        super.a();
        this.k.a(g());
        h();
        p pVar = this.k;
        pVar.a(this.g, pVar.m + 1);
    }

    @Override // com.kwad.sdk.pngencrypt.DeflatedChunksSet
    protected final int b() {
        return i();
    }

    @Override // com.kwad.sdk.pngencrypt.DeflatedChunksSet
    public final void e() {
        super.e();
        this.g = null;
        this.h = null;
    }
}
