package tencent.p149e2;

import android.graphics.Bitmap;
import android.util.Log;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import tencent.p149e2.GifDecoder;
import tencent.p336k2.ArrayPool;
import tencent.p646u2.GifBitmapProvider;

/* renamed from: tencent.e2.e */
/* loaded from: classes.dex */
public class StandardGifDecoder implements GifDecoder {

    /* renamed from: u */
    public static final String f8180u = "e";

    /* renamed from: a */
    public int[] f8181a;

    /* renamed from: c */
    public final GifDecoder.AbstractC1687a f8183c;

    /* renamed from: d */
    public ByteBuffer f8184d;

    /* renamed from: e */
    public byte[] f8185e;

    /* renamed from: f */
    public short[] f8186f;

    /* renamed from: g */
    public byte[] f8187g;

    /* renamed from: h */
    public byte[] f8188h;

    /* renamed from: i */
    public byte[] f8189i;

    /* renamed from: j */
    public int[] f8190j;

    /* renamed from: k */
    public int f8191k;

    /* renamed from: l */
    public GifHeader f8192l;

    /* renamed from: m */
    public Bitmap f8193m;

    /* renamed from: n */
    public boolean f8194n;

    /* renamed from: o */
    public int f8195o;

    /* renamed from: p */
    public int f8196p;

    /* renamed from: q */
    public int f8197q;

    /* renamed from: r */
    public int f8198r;

    /* renamed from: s */
    public Boolean f8199s;

    /* renamed from: b */
    public final int[] f8182b = new int[256];

    /* renamed from: t */
    public Bitmap.Config f8200t = Bitmap.Config.ARGB_8888;

    public StandardGifDecoder(GifDecoder.AbstractC1687a aVar, GifHeader cVar, ByteBuffer byteBuffer, int i) {
        int[] iArr;
        this.f8183c = aVar;
        this.f8192l = new GifHeader();
        synchronized (this) {
            if (i > 0) {
                int highestOneBit = Integer.highestOneBit(i);
                this.f8195o = 0;
                this.f8192l = cVar;
                this.f8191k = -1;
                ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f8184d = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                this.f8184d.order(ByteOrder.LITTLE_ENDIAN);
                this.f8194n = false;
                Iterator<GifFrame> it = cVar.f8169e.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().f8160g == 3) {
                            this.f8194n = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                this.f8196p = highestOneBit;
                int i2 = cVar.f8170f;
                this.f8198r = i2 / highestOneBit;
                int i3 = cVar.f8171g;
                this.f8197q = i3 / highestOneBit;
                this.f8189i = ((GifBitmapProvider) this.f8183c).m3152a(i2 * i3);
                GifDecoder.AbstractC1687a aVar2 = this.f8183c;
                int i4 = this.f8198r * this.f8197q;
                ArrayPool bVar = ((GifBitmapProvider) aVar2).f20987b;
                if (bVar == null) {
                    iArr = new int[i4];
                } else {
                    iArr = (int[]) bVar.mo7537e(i4, int[].class);
                }
                this.f8190j = iArr;
            } else {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
        }
    }

    @Override // tencent.p149e2.GifDecoder
    /* renamed from: a */
    public int mo8962a() {
        return this.f8191k;
    }

    @Override // tencent.p149e2.GifDecoder
    /* renamed from: b */
    public synchronized Bitmap mo8961b() {
        if (this.f8192l.f8167c <= 0 || this.f8191k < 0) {
            String str = f8180u;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.f8192l.f8167c + ", framePointer=" + this.f8191k);
            }
            this.f8195o = 1;
        }
        int i = this.f8195o;
        if (!(i == 1 || i == 2)) {
            this.f8195o = 0;
            if (this.f8185e == null) {
                this.f8185e = ((GifBitmapProvider) this.f8183c).m3152a(NeuQuant.maxnetpos);
            }
            GifFrame bVar = this.f8192l.f8169e.get(this.f8191k);
            int i2 = this.f8191k - 1;
            GifFrame bVar2 = i2 >= 0 ? this.f8192l.f8169e.get(i2) : null;
            int[] iArr = bVar.f8164k;
            if (iArr == null) {
                iArr = this.f8192l.f8165a;
            }
            this.f8181a = iArr;
            if (iArr == null) {
                String str2 = f8180u;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.f8191k);
                }
                this.f8195o = 1;
                return null;
            }
            if (bVar.f8159f) {
                System.arraycopy(iArr, 0, this.f8182b, 0, iArr.length);
                int[] iArr2 = this.f8182b;
                this.f8181a = iArr2;
                iArr2[bVar.f8161h] = 0;
                if (bVar.f8160g == 2 && this.f8191k == 0) {
                    this.f8199s = Boolean.TRUE;
                }
            }
            return m8953j(bVar, bVar2);
        }
        String str3 = f8180u;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.f8195o);
        }
        return null;
    }

    @Override // tencent.p149e2.GifDecoder
    /* renamed from: c */
    public void mo8960c() {
        this.f8191k = (this.f8191k + 1) % this.f8192l.f8167c;
    }

    @Override // tencent.p149e2.GifDecoder
    public void clear() {
        ArrayPool bVar;
        ArrayPool bVar2;
        ArrayPool bVar3;
        this.f8192l = null;
        byte[] bArr = this.f8189i;
        if (!(bArr == null || (bVar3 = ((GifBitmapProvider) this.f8183c).f20987b) == null)) {
            bVar3.mo7538d(bArr);
        }
        int[] iArr = this.f8190j;
        if (!(iArr == null || (bVar2 = ((GifBitmapProvider) this.f8183c).f20987b) == null)) {
            bVar2.mo7538d(iArr);
        }
        Bitmap bitmap = this.f8193m;
        if (bitmap != null) {
            ((GifBitmapProvider) this.f8183c).f20986a.mo4750e(bitmap);
        }
        this.f8193m = null;
        this.f8184d = null;
        this.f8199s = null;
        byte[] bArr2 = this.f8185e;
        if (bArr2 != null && (bVar = ((GifBitmapProvider) this.f8183c).f20987b) != null) {
            bVar.mo7538d(bArr2);
        }
    }

    @Override // tencent.p149e2.GifDecoder
    /* renamed from: d */
    public int mo8959d() {
        return this.f8192l.f8167c;
    }

    @Override // tencent.p149e2.GifDecoder
    /* renamed from: e */
    public int mo8958e() {
        int i;
        GifHeader cVar = this.f8192l;
        int i2 = cVar.f8167c;
        if (i2 <= 0 || (i = this.f8191k) < 0) {
            return 0;
        }
        if (i < 0 || i >= i2) {
            return -1;
        }
        return cVar.f8169e.get(i).f8162i;
    }

    @Override // tencent.p149e2.GifDecoder
    /* renamed from: f */
    public int mo8957f() {
        return (this.f8190j.length * 4) + this.f8184d.limit() + this.f8189i.length;
    }

    @Override // tencent.p149e2.GifDecoder
    /* renamed from: g */
    public ByteBuffer mo8956g() {
        return this.f8184d;
    }

    /* renamed from: h */
    public final Bitmap m8955h() {
        Boolean bool = this.f8199s;
        Bitmap.Config config = (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f8200t;
        Bitmap c = ((GifBitmapProvider) this.f8183c).f20986a.mo7528c(this.f8198r, this.f8197q, config);
        c.setHasAlpha(true);
        return c;
    }

    /* renamed from: i */
    public void m8954i(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f8200t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0045, code lost:
        if (r3.f8174j == r36.f8161h) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap m8953j(tencent.p149e2.GifFrame r36, tencent.p149e2.GifFrame r37) {
        /*
            Method dump skipped, instructions count: 1079
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p149e2.StandardGifDecoder.m8953j(tencent.e2.b, tencent.e2.b):android.graphics.Bitmap");
    }
}
