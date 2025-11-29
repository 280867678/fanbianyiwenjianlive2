package com.github.mjdev.libaums.e.i;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: Fat32BootSector.java */
/* loaded from: classes.dex */
class c {
    private static final int l = 11;
    private static final int m = 13;
    private static final int n = 14;
    private static final int o = 16;
    private static final int p = 32;
    private static final int q = 36;
    private static final int r = 40;
    private static final int s = 44;
    private static final int t = 48;
    private static final int u = 48;

    /* renamed from: a  reason: collision with root package name */
    private short f5222a;

    /* renamed from: b  reason: collision with root package name */
    private short f5223b;

    /* renamed from: c  reason: collision with root package name */
    private short f5224c;

    /* renamed from: d  reason: collision with root package name */
    private byte f5225d;

    /* renamed from: e  reason: collision with root package name */
    private long f5226e;

    /* renamed from: f  reason: collision with root package name */
    private long f5227f;

    /* renamed from: g  reason: collision with root package name */
    private long f5228g;

    /* renamed from: h  reason: collision with root package name */
    private short f5229h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f5230i;

    /* renamed from: j  reason: collision with root package name */
    private byte f5231j;

    /* renamed from: k  reason: collision with root package name */
    private String f5232k;

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c a(ByteBuffer byteBuffer) {
        c cVar = new c();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        cVar.f5222a = byteBuffer.getShort(11);
        cVar.f5223b = (short) (byteBuffer.get(13) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
        cVar.f5224c = byteBuffer.getShort(14);
        cVar.f5225d = byteBuffer.get(16);
        cVar.f5226e = byteBuffer.getInt(32) & 4294967295L;
        cVar.f5227f = byteBuffer.getInt(36) & 4294967295L;
        cVar.f5228g = byteBuffer.getInt(44) & 4294967295L;
        cVar.f5229h = byteBuffer.getShort(48);
        byte b2 = (byte) byteBuffer.getShort(40);
        cVar.f5230i = (b2 & 128) == 0;
        cVar.f5231j = (byte) (b2 & 7);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 11; i2++) {
            byte b3 = byteBuffer.get(i2 + 48);
            if (b3 == 0) {
                break;
            }
            sb.append((char) b3);
        }
        cVar.f5232k = sb.toString();
        return cVar;
    }

    /* renamed from: ًًًٌٌٍٍٍُُِِِِّّّْٜٖٖٜٖٜٖٕٟٜٕٗٚٚٓٝٙٔٝٞٛٔ  reason: not valid java name and contains not printable characters */
    private static String m4269(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31397));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61482));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17119));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٌٍٍٍٍٍٍَُُِِِّٜٕٜٜٙٓٚٞٞٛٙٝٚٙٝٔٗٝٛٙٔٝ٘  reason: not valid java name and contains not printable characters */
    private static int m4270(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1058070823);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public short b() {
        return this.f5222a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long c() {
        return a(0) + (d() * i() * b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte d() {
        return this.f5225d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public short e() {
        return this.f5229h;
    }

    short f() {
        return this.f5224c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long g() {
        return this.f5228g;
    }

    short h() {
        return this.f5223b;
    }

    long i() {
        return this.f5227f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long j() {
        return this.f5226e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte k() {
        return this.f5231j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String l() {
        return this.f5232k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean m() {
        return this.f5230i;
    }

    public String toString() {
        return m4269("竣\uf04b䊫ￌ窗\uf068䊰ﾐ竑\uf079䊺ﾜ竑\uf045䊭ﾄ竇\uf053䊫ﾚ竖\uf07a䊺ﾍ競\uf04f䊼ﾋ竊\uf058䋢").intern() + ((int) this.f5222a) + m4269("窉\uf00a䊬ﾚ竆\uf05e䊰ﾍ竖\uf07a䊺ﾍ竦\uf046䊪ﾌ竑\uf04f䊭ￂ").intern() + ((int) this.f5223b) + m4269("窉\uf00a䊭ﾚ竖\uf04f䊭ﾉ竀\uf04e䊌ﾚ竆\uf05e䊰ﾍ竖\uf017").intern() + ((int) this.f5224c) + m4269("窉\uf00a䊹ﾞ竑\uf069䊰ﾊ立\uf05e䋢").intern() + ((int) this.f5225d) + m4269("窉\uf00a䊫ﾐ竑\uf04b䊳ﾱ竐\uf047䊽ﾚ竗\uf065䊹ﾬ竀\uf049䊫ﾐ竗\uf059䋢").intern() + this.f5226e + m4269("窉\uf00a䊬ﾚ竆\uf05e䊰ﾍ竖\uf07a䊺ﾍ竣\uf04b䊫ￂ").intern() + this.f5227f + m4269("窉\uf00a䊭ﾐ竊\uf05e䊛ﾖ竗\uf079䊫ﾞ竗\uf05e䊜ﾓ竐\uf059䊫ﾚ竗\uf017").intern() + this.f5228g + m4269("窉\uf00a䊹ﾌ竬\uf044䊹ﾐ競\uf05e䊾ﾍ竑\uf079䊺ﾜ竑\uf045䊭ￂ").intern() + ((int) this.f5229h) + m4269("窉\uf00a䊹ﾞ竑\uf067䊶ﾍ竗\uf045䊭ﾚ竁\uf017").intern() + this.f5230i + m4269("窉\uf00a䊩ﾞ竉\uf043䊻ﾹ竄\uf05e䋢").intern() + ((int) this.f5231j) + m4269("窉\uf00a䊩ﾐ竉\uf05f䊲ﾚ竩\uf04b䊽ﾚ竉\uf017䋸").intern() + this.f5232k + "'}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a() {
        return this.f5223b * this.f5222a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long a(int i2) {
        return b() * (f() + (i2 * i()));
    }
}
