package d.b.a.p;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.k;
import android.graphics.Bitmap;
import android.util.Log;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.heytap.mcssdk.n.d;
import d.b.a.p.a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: StandardGifDecoder.java */
/* loaded from: classes.dex */
public class e implements a {
    private static final int A = 255;
    @k
    private static final int B = 0;
    private static final String v = "e";
    private static final int w = 4096;
    private static final int x = -1;
    private static final int y = -1;
    private static final int z = 4;
    @k

    /* renamed from: a  reason: collision with root package name */
    private int[] f6393a;
    @k

    /* renamed from: b  reason: collision with root package name */
    private final int[] f6394b;

    /* renamed from: c  reason: collision with root package name */
    private final a.AbstractC0164a f6395c;

    /* renamed from: d  reason: collision with root package name */
    private ByteBuffer f6396d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f6397e;

    /* renamed from: f  reason: collision with root package name */
    private d f6398f;

    /* renamed from: g  reason: collision with root package name */
    private short[] f6399g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f6400h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f6401i;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f6402j;
    @k

    /* renamed from: k  reason: collision with root package name */
    private int[] f6403k;
    private int l;
    private c m;
    private Bitmap n;
    private boolean o;
    private int p;
    private int q;
    private int r;
    private int s;
    @h0
    private Boolean t;
    @g0
    private Bitmap.Config u;

    public e(@g0 a.AbstractC0164a aVar, c cVar, ByteBuffer byteBuffer) {
        this(aVar, cVar, byteBuffer, 1);
    }

    @g0
    private d m() {
        if (this.f6398f == null) {
            this.f6398f = new d();
        }
        return this.f6398f;
    }

    private Bitmap n() {
        Boolean bool = this.t;
        Bitmap a2 = this.f6395c.a(this.s, this.r, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.u);
        a2.setHasAlpha(true);
        return a2;
    }

    private int o() {
        int p = p();
        if (p <= 0) {
            return p;
        }
        ByteBuffer byteBuffer = this.f6396d;
        byteBuffer.get(this.f6397e, 0, Math.min(p, byteBuffer.remaining()));
        return p;
    }

    private int p() {
        return this.f6396d.get() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
    }

    @Override // d.b.a.p.a
    public int a(int i2) {
        if (i2 >= 0) {
            c cVar = this.m;
            if (i2 < cVar.f6373c) {
                return cVar.f6375e.get(i2).f6368i;
            }
        }
        return -1;
    }

    @Override // d.b.a.p.a
    public void b() {
        this.l = (this.l + 1) % this.m.f6373c;
    }

    @Override // d.b.a.p.a
    public int c() {
        return this.m.f6373c;
    }

    @Override // d.b.a.p.a
    public void clear() {
        this.m = null;
        byte[] bArr = this.f6402j;
        if (bArr != null) {
            this.f6395c.a(bArr);
        }
        int[] iArr = this.f6403k;
        if (iArr != null) {
            this.f6395c.a(iArr);
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            this.f6395c.a(bitmap);
        }
        this.n = null;
        this.f6396d = null;
        this.t = null;
        byte[] bArr2 = this.f6397e;
        if (bArr2 != null) {
            this.f6395c.a(bArr2);
        }
    }

    @Override // d.b.a.p.a
    public int d() {
        int i2;
        if (this.m.f6373c <= 0 || (i2 = this.l) < 0) {
            return 0;
        }
        return a(i2);
    }

    @Override // d.b.a.p.a
    @g0
    public ByteBuffer e() {
        return this.f6396d;
    }

    @Override // d.b.a.p.a
    public void f() {
        this.l = -1;
    }

    @Override // d.b.a.p.a
    public int g() {
        return this.l;
    }

    @Override // d.b.a.p.a
    public int getHeight() {
        return this.m.f6377g;
    }

    @Override // d.b.a.p.a
    public int getWidth() {
        return this.m.f6376f;
    }

    @Override // d.b.a.p.a
    public int h() {
        return this.m.m;
    }

    @Override // d.b.a.p.a
    public int i() {
        return this.p;
    }

    @Override // d.b.a.p.a
    public int j() {
        return this.f6396d.limit() + this.f6402j.length + (this.f6403k.length * 4);
    }

    @Override // d.b.a.p.a
    public int k() {
        int i2 = this.m.m;
        if (i2 == -1) {
            return 1;
        }
        if (i2 == 0) {
            return 0;
        }
        return i2 + 1;
    }

    @Override // d.b.a.p.a
    @Deprecated
    public int l() {
        int i2 = this.m.m;
        if (i2 == -1) {
            return 1;
        }
        return i2;
    }

    @Override // d.b.a.p.a
    public synchronized int read(@h0 byte[] bArr) {
        this.m = m().a(bArr).c();
        if (bArr != null) {
            a(this.m, bArr);
        }
        return this.p;
    }

    public e(@g0 a.AbstractC0164a aVar, c cVar, ByteBuffer byteBuffer, int i2) {
        this(aVar);
        a(cVar, byteBuffer, i2);
    }

    private void b(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.f6403k;
        int i2 = bVar2.f6363d;
        int i3 = bVar2.f6361b;
        int i4 = bVar2.f6362c;
        int i5 = bVar2.f6360a;
        boolean z2 = this.l == 0;
        int i6 = this.s;
        byte[] bArr = this.f6402j;
        int[] iArr2 = this.f6393a;
        int i7 = 0;
        byte b2 = -1;
        while (i7 < i2) {
            int i8 = (i7 + i3) * i6;
            int i9 = i8 + i5;
            int i10 = i9 + i4;
            int i11 = i8 + i6;
            if (i11 < i10) {
                i10 = i11;
            }
            int i12 = bVar2.f6362c * i7;
            for (int i13 = i9; i13 < i10; i13++) {
                byte b3 = bArr[i12];
                int i14 = b3 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
                if (i14 != b2) {
                    int i15 = iArr2[i14];
                    if (i15 != 0) {
                        iArr[i13] = i15;
                    } else {
                        b2 = b3;
                    }
                }
                i12++;
            }
            i7++;
            bVar2 = bVar;
        }
        this.t = Boolean.valueOf(this.t == null && z2 && b2 != -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(b bVar) {
        int i2;
        int i3;
        short s;
        e eVar = this;
        if (bVar != null) {
            eVar.f6396d.position(bVar.f6369j);
        }
        if (bVar == null) {
            c cVar = eVar.m;
            i2 = cVar.f6376f;
            i3 = cVar.f6377g;
        } else {
            i2 = bVar.f6362c;
            i3 = bVar.f6363d;
        }
        int i4 = i2 * i3;
        byte[] bArr = eVar.f6402j;
        if (bArr == null || bArr.length < i4) {
            eVar.f6402j = eVar.f6395c.b(i4);
        }
        byte[] bArr2 = eVar.f6402j;
        if (eVar.f6399g == null) {
            eVar.f6399g = new short[4096];
        }
        short[] sArr = eVar.f6399g;
        if (eVar.f6400h == null) {
            eVar.f6400h = new byte[4096];
        }
        byte[] bArr3 = eVar.f6400h;
        if (eVar.f6401i == null) {
            eVar.f6401i = new byte[d.MESSAGE_NOTIFICATION];
        }
        byte[] bArr4 = eVar.f6401i;
        int p = p();
        int i5 = 1 << p;
        int i6 = i5 + 1;
        int i7 = i5 + 2;
        int i8 = p + 1;
        int i9 = (1 << i8) - 1;
        int i10 = 0;
        for (int i11 = 0; i11 < i5; i11++) {
            sArr[i11] = 0;
            bArr3[i11] = (byte) i11;
        }
        byte[] bArr5 = eVar.f6397e;
        int i12 = i8;
        int i13 = i7;
        int i14 = i9;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = -1;
        int i21 = 0;
        int i22 = 0;
        while (true) {
            if (i10 >= i4) {
                break;
            }
            if (i15 == 0) {
                i15 = o();
                if (i15 <= 0) {
                    eVar.p = 3;
                    break;
                }
                i18 = 0;
            }
            i17 += (bArr5[i18] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << i16;
            int i23 = i16 + 8;
            i18++;
            i15--;
            int i24 = i19;
            int i25 = i10;
            while (true) {
                if (i23 < i12) {
                    i12 = i12;
                    i21 = i21;
                    i10 = i25;
                    i19 = i24;
                    i16 = i23;
                    i13 = i13;
                    i20 = i20;
                    eVar = this;
                    break;
                }
                int i26 = i17 & i14;
                i17 >>= i12;
                i23 -= i12;
                if (i26 == i5) {
                    i12 = i8;
                    i13 = i7;
                    i14 = i9;
                    i20 = -1;
                } else if (i26 == i6) {
                    i16 = i23;
                    i12 = i12;
                    i10 = i25;
                    i19 = i24;
                    i13 = i13;
                    i21 = i21;
                    i20 = i20;
                    break;
                } else if (i20 == -1) {
                    bArr2[i24] = bArr3[i26];
                    i24++;
                    i25++;
                    eVar = this;
                    i20 = i26;
                    i21 = i20;
                } else {
                    i13 = i13;
                    if (i26 >= i13) {
                        bArr4[i22] = (byte) i21;
                        i22++;
                        s = i20;
                    } else {
                        s = i26;
                    }
                    while (s >= i5) {
                        bArr4[i22] = bArr3[s];
                        i22++;
                        s = sArr[s];
                    }
                    int i27 = bArr3[s] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
                    byte b2 = (byte) i27;
                    bArr2[i24] = b2;
                    while (true) {
                        i24++;
                        i25++;
                        if (i22 <= 0) {
                            break;
                        }
                        i22--;
                        bArr2[i24] = bArr4[i22];
                    }
                    if (i13 < 4096) {
                        sArr[i13] = (short) i20;
                        bArr3[i13] = b2;
                        i13++;
                        if ((i13 & i14) == 0 && i13 < 4096) {
                            i12++;
                            i14 += i13;
                        }
                    }
                    i20 = i26;
                    i23 = i23;
                    i8 = i8;
                    i21 = i27;
                    eVar = this;
                }
            }
        }
        Arrays.fill(bArr2, i19, i4, (byte) 0);
    }

    @Override // d.b.a.p.a
    @h0
    public synchronized Bitmap a() {
        if (this.m.f6373c <= 0 || this.l < 0) {
            if (Log.isLoggable(v, 3)) {
                String str = v;
                Log.d(str, "Unable to decode frame, frameCount=" + this.m.f6373c + ", framePointer=" + this.l);
            }
            this.p = 1;
        }
        if (!(this.p == 1 || this.p == 2)) {
            this.p = 0;
            if (this.f6397e == null) {
                this.f6397e = this.f6395c.b(255);
            }
            b bVar = this.m.f6375e.get(this.l);
            int i2 = this.l - 1;
            b bVar2 = i2 >= 0 ? this.m.f6375e.get(i2) : null;
            this.f6393a = bVar.f6370k != null ? bVar.f6370k : this.m.f6371a;
            if (this.f6393a == null) {
                if (Log.isLoggable(v, 3)) {
                    String str2 = v;
                    Log.d(str2, "No valid color table found for frame #" + this.l);
                }
                this.p = 1;
                return null;
            }
            if (bVar.f6365f) {
                System.arraycopy(this.f6393a, 0, this.f6394b, 0, this.f6393a.length);
                this.f6393a = this.f6394b;
                this.f6393a[bVar.f6367h] = 0;
            }
            return a(bVar, bVar2);
        }
        if (Log.isLoggable(v, 3)) {
            String str3 = v;
            Log.d(str3, "Unable to decode frame, status=" + this.p);
        }
        return null;
    }

    public e(@g0 a.AbstractC0164a aVar) {
        this.f6394b = new int[256];
        this.u = Bitmap.Config.ARGB_8888;
        this.f6395c = aVar;
        this.m = new c();
    }

    @Override // d.b.a.p.a
    public int a(@h0 InputStream inputStream, int i2) {
        if (inputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i2 > 0 ? i2 + 4096 : 16384);
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = inputStream.read(bArr, 0, bArr.length);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byteArrayOutputStream.flush();
                read(byteArrayOutputStream.toByteArray());
            } catch (IOException e2) {
                Log.w(v, "Error reading data from stream", e2);
            }
        } else {
            this.p = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e3) {
                Log.w(v, "Error closing stream", e3);
            }
        }
        return this.p;
    }

    @Override // d.b.a.p.a
    public synchronized void a(@g0 c cVar, @g0 byte[] bArr) {
        a(cVar, ByteBuffer.wrap(bArr));
    }

    @Override // d.b.a.p.a
    public synchronized void a(@g0 c cVar, @g0 ByteBuffer byteBuffer) {
        a(cVar, byteBuffer, 1);
    }

    @Override // d.b.a.p.a
    public synchronized void a(@g0 c cVar, @g0 ByteBuffer byteBuffer, int i2) {
        if (i2 > 0) {
            int highestOneBit = Integer.highestOneBit(i2);
            this.p = 0;
            this.m = cVar;
            this.l = -1;
            this.f6396d = byteBuffer.asReadOnlyBuffer();
            this.f6396d.position(0);
            this.f6396d.order(ByteOrder.LITTLE_ENDIAN);
            this.o = false;
            Iterator<b> it = cVar.f6375e.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().f6366g == 3) {
                        this.o = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.q = highestOneBit;
            this.s = cVar.f6376f / highestOneBit;
            this.r = cVar.f6377g / highestOneBit;
            this.f6402j = this.f6395c.b(cVar.f6376f * cVar.f6377g);
            this.f6403k = this.f6395c.a(this.s * this.r);
        } else {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i2);
        }
    }

    @Override // d.b.a.p.a
    public void a(@g0 Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.u = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    private Bitmap a(b bVar, b bVar2) {
        int i2;
        int i3;
        Bitmap bitmap;
        int[] iArr = this.f6403k;
        int i4 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.n;
            if (bitmap2 != null) {
                this.f6395c.a(bitmap2);
            }
            this.n = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f6366g == 3 && this.n == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i3 = bVar2.f6366g) > 0) {
            if (i3 == 2) {
                if (!bVar.f6365f) {
                    c cVar = this.m;
                    i4 = cVar.l;
                    if (bVar.f6370k == null || cVar.f6380j != bVar.f6367h) {
                    }
                } else if (this.l == 0) {
                    this.t = true;
                }
                int i5 = bVar2.f6363d;
                int i6 = this.q;
                int i7 = i5 / i6;
                int i8 = bVar2.f6361b / i6;
                int i9 = bVar2.f6362c / i6;
                int i10 = bVar2.f6360a / i6;
                int i11 = this.s;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i4;
                    }
                    i12 += this.s;
                }
            } else if (i3 == 3 && (bitmap = this.n) != null) {
                int i16 = this.s;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.r);
            }
        }
        c(bVar);
        if (bVar.f6364e || this.q != 1) {
            a(bVar);
        } else {
            b(bVar);
        }
        if (this.o && ((i2 = bVar.f6366g) == 0 || i2 == 1)) {
            if (this.n == null) {
                this.n = n();
            }
            Bitmap bitmap3 = this.n;
            int i17 = this.s;
            bitmap3.setPixels(iArr, 0, i17, 0, 0, i17, this.r);
        }
        Bitmap n = n();
        int i18 = this.s;
        n.setPixels(iArr, 0, i18, 0, 0, i18, this.r);
        return n;
    }

    private void a(b bVar) {
        int[] iArr = this.f6403k;
        int i2 = bVar.f6363d;
        int i3 = this.q;
        int i4 = i2 / i3;
        int i5 = bVar.f6361b / i3;
        int i6 = bVar.f6362c / i3;
        int i7 = bVar.f6360a / i3;
        Boolean bool = true;
        boolean z2 = this.l == 0;
        int i8 = this.q;
        int i9 = this.s;
        int i10 = this.r;
        byte[] bArr = this.f6402j;
        int[] iArr2 = this.f6393a;
        Boolean bool2 = this.t;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1;
        int i14 = 8;
        while (i11 < i4) {
            if (bVar.f6364e) {
                if (i12 >= i4) {
                    i4 = i4;
                    i13++;
                    if (i13 == 2) {
                        i12 = 4;
                    } else if (i13 == 3) {
                        i12 = 2;
                        i14 = 4;
                    } else if (i13 == 4) {
                        i12 = 1;
                        i14 = 2;
                    }
                } else {
                    i4 = i4;
                    i13 = i13;
                }
                i12 += i14;
            } else {
                i4 = i4;
                i12 = i12;
                i12 = i11;
            }
            int i15 = i12 + i5;
            boolean z3 = i8 == 1;
            if (i15 < i10) {
                int i16 = i15 * i9;
                int i17 = i16 + i7;
                int i18 = i17 + i6;
                int i19 = i16 + i9;
                if (i19 < i18) {
                    i18 = i19;
                }
                i5 = i5;
                int i20 = i11 * i8 * bVar.f6362c;
                if (z3) {
                    int i21 = i17;
                    while (i21 < i18) {
                        int i22 = iArr2[bArr[i20] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT];
                        if (i22 != 0) {
                            iArr[i21] = i22;
                        } else if (z2 && bool2 == null) {
                            bool2 = bool;
                        }
                        i20 += i8;
                        i21++;
                        i6 = i6;
                    }
                } else {
                    i6 = i6;
                    int i23 = ((i18 - i17) * i8) + i20;
                    int i24 = i17;
                    while (i24 < i18) {
                        int a2 = a(i20, i23, bVar.f6362c);
                        if (a2 != 0) {
                            iArr[i24] = a2;
                        } else if (z2 && bool2 == null) {
                            bool2 = bool;
                        }
                        i20 += i8;
                        i24++;
                        i18 = i18;
                    }
                    i11++;
                    bool = bool;
                }
            } else {
                i5 = i5;
            }
            i11++;
            bool = bool;
        }
        if (this.t == null) {
            this.t = Boolean.valueOf(bool2 == null ? false : bool2.booleanValue());
        }
    }

    @k
    private int a(int i2, int i3, int i4) {
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = i2; i10 < this.q + i2; i10++) {
            byte[] bArr = this.f6402j;
            if (i10 >= bArr.length || i10 >= i3) {
                break;
            }
            int i11 = this.f6393a[bArr[i10] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT];
            if (i11 != 0) {
                i5 += (i11 >> 24) & 255;
                i6 += (i11 >> 16) & 255;
                i7 += (i11 >> 8) & 255;
                i8 += i11 & 255;
                i9++;
            }
        }
        int i12 = i2 + i4;
        for (int i13 = i12; i13 < this.q + i12; i13++) {
            byte[] bArr2 = this.f6402j;
            if (i13 >= bArr2.length || i13 >= i3) {
                break;
            }
            int i14 = this.f6393a[bArr2[i13] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT];
            if (i14 != 0) {
                i5 += (i14 >> 24) & 255;
                i6 += (i14 >> 16) & 255;
                i7 += (i14 >> 8) & 255;
                i8 += i14 & 255;
                i9++;
            }
        }
        if (i9 == 0) {
            return 0;
        }
        return ((i5 / i9) << 24) | ((i6 / i9) << 16) | ((i7 / i9) << 8) | (i8 / i9);
    }
}
