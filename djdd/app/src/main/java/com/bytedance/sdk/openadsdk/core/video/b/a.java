package com.bytedance.sdk.openadsdk.core.video.b;

import com.bytedance.sdk.openadsdk.core.video.b.c;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: AbstractMediaPlayer.java */
/* loaded from: classes.dex */
public abstract class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private c.e f2440a;

    /* renamed from: b  reason: collision with root package name */
    private c.b f2441b;

    /* renamed from: c  reason: collision with root package name */
    private c.a f2442c;

    /* renamed from: d  reason: collision with root package name */
    private c.f f2443d;

    /* renamed from: e  reason: collision with root package name */
    private c.g f2444e;

    /* renamed from: f  reason: collision with root package name */
    private c.AbstractC0064c f2445f;

    /* renamed from: g  reason: collision with root package name */
    private c.d f2446g;

    /* renamed from: ًٌَََُِِِّْْْْْٟٕٜٖٜٖٕٝٓٗٙٗٓٗٚٓٙٚٓٓ٘ٔٚ٘ٔ  reason: not valid java name and contains not printable characters */
    private static int m1557(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1421551699;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍَُِِِّْٜٕٜٟٖٕٜٕٜٜ٘ٗٞٞٞ٘ٙٙٔٗٙٔٞٚٗٞ٘ٗ  reason: not valid java name and contains not printable characters */
    private static String m1558(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 47089));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46746));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16375));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public final void a(c.e eVar) {
        this.f2440a = eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void b() {
        try {
            if (this.f2440a != null) {
                this.f2440a.b(this);
            }
        } catch (Throwable th) {
            s.c(m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅").intern(), m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅\uffd1랟뛵㾃ﾖ랗뛣㾸ﾑ랡뛨㾒ﾏ랐뛨㾒ﾛ럑뛿㾅ﾍ랞뛨㿍\uffdf").intern(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void c() {
        try {
            if (this.f2441b != null) {
                this.f2441b.a(this);
            }
        } catch (Throwable th) {
            s.c(m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅").intern(), m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅\uffd1랟뛵㾃ﾖ랗뛣㾸ﾑ랲뛵㾚ﾏ랝뛿㾃ﾖ랞뛴㿗ﾚ랃뛨㾘ﾍ럋뚺").intern(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void d() {
        try {
            if (this.f2443d != null) {
                this.f2443d.c(this);
            }
        } catch (Throwable th) {
            s.c(m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅").intern(), m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅\uffd1랟뛵㾃ﾖ랗뛣㾸ﾑ랢뛿㾒ﾔ랲뛵㾚ﾏ랝뛿㾃ﾚ럑뛿㾅ﾍ랞뛨㿍\uffdf").intern(), th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public final void a(c.b bVar) {
        this.f2441b = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public final void a(c.a aVar) {
        this.f2442c = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public final void a(c.f fVar) {
        this.f2443d = fVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean b(int i2, int i3) {
        try {
            if (this.f2446g != null) {
                return this.f2446g.b(this, i2, i3);
            }
            return false;
        } catch (Throwable th) {
            s.c(m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅").intern(), m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅\uffd1랟뛵㾃ﾖ랗뛣㾸ﾑ랸뛴㾑ﾐ럑뛿㾅ﾍ랞뛨㿍\uffdf").intern(), th);
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public final void a(c.AbstractC0064c cVar) {
        this.f2445f = cVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public final void a(c.d dVar) {
        this.f2446g = dVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.b.c
    public final void a(c.g gVar) {
        this.f2444e = gVar;
    }

    public void a() {
        this.f2440a = null;
        this.f2442c = null;
        this.f2441b = null;
        this.f2443d = null;
        this.f2444e = null;
        this.f2445f = null;
        this.f2446g = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(int i2) {
        try {
            if (this.f2442c != null) {
                this.f2442c.a(this, i2);
            }
        } catch (Throwable th) {
            s.c(m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅").intern(), m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅\uffd1랟뛵㾃ﾖ랗뛣㾸ﾑ랳뛯㾑ﾙ랔뛨㾞ﾑ랖뛏㾇ﾛ랐뛮㾒\uffdf랔뛨㾅ﾐ랃뚠㿗").intern(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(int i2, int i3, int i4, int i5) {
        try {
            if (this.f2444e != null) {
                this.f2444e.a(this, i2, i3, i4, i5);
            }
        } catch (Throwable th) {
            s.c(m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅").intern(), m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅\uffd1랟뛵㾃ﾖ랗뛣㾸ﾑ랧뛳㾓ﾚ랞뛉㾞ﾅ랔뛙㾟ﾞ랟뛽㾒ﾛ럑뛿㾅ﾍ랞뛨㿍\uffdf").intern(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean a(int i2, int i3) {
        try {
            if (this.f2445f != null) {
                return this.f2445f.a(this, i2, i3);
            }
            return false;
        } catch (Throwable th) {
            s.c(m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅").intern(), m1558("랰뛸㾄ﾋ랃뛻㾔ﾋ랼뛿㾓ﾖ랐뛊㾛ﾞ랈뛿㾅\uffd1랟뛵㾃ﾖ랗뛣㾸ﾑ랴뛨㾅ﾐ랃뚺㾒ﾍ랃뛵㾅ￅ럑").intern(), th);
            return false;
        }
    }
}
