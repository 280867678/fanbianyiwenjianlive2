package com.duoduo.util.r0;

import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: CacheMgr.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b  reason: collision with root package name */
    private static b f4969b = new b();

    /* renamed from: a  reason: collision with root package name */
    private c f4970a = new c();

    /* compiled from: CacheMgr.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًٌٍََََََُُُِِّْٜٕٜٕٟٕٕٜٙٙ٘ٔٛٔٔٚ٘ٓٙ٘ٓٓ  reason: not valid java name and contains not printable characters */
        private static String m4071(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3802));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21089));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1534));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٌَُُِّْْْٖٟٖٕٜٕٔٙٝٛ٘ٝٓٚ٘ٓٛٞ٘٘ٚٔٗٞٙ  reason: not valid java name and contains not printable characters */
        private static int m4072(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-546101213);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(String[] strArr, long[] jArr);
    }

    public static b c() {
        return f4969b;
    }

    /* renamed from: ًًٌٌٌٍٍٍٍٍٍٍَّّْٟٕٕٖٖٖٙ٘ٓٚٓٝٛٗ٘ٞٞٗ٘ٚٙٝٝٞ  reason: not valid java name and contains not printable characters */
    private static int m4069(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1379920471);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍَََُِِّْٖٜٕٖٔٛٚٝٓٝٚٓٙٛٗٚٗ٘ٔٚٗٔٝٚٗٚٗ  reason: not valid java name and contains not printable characters */
    private static String m4070(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4413));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1790));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53628));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public synchronized void a(String str, int i2, int i3, String str2, String str3) {
        this.f4970a.a(str, i2, i3, str2, str3);
    }

    public synchronized String b(String str, int i2, int i3, String str2, String str3) {
        return this.f4970a.b(str, i2, i3, str2, str3);
    }

    public boolean d(String str, String str2) {
        return this.f4970a.d(str, str2);
    }

    public boolean e(String str, String str2) {
        return this.f4970a.e(str, str2);
    }

    public synchronized String f(String str, String str2) {
        return this.f4970a.f(str, str2);
    }

    public synchronized byte[] g(String str, String str2) {
        return this.f4970a.g(str, str2);
    }

    public t b(String str, String str2) {
        return this.f4970a.b(str, str2);
    }

    public String c(String str, String str2) {
        return this.f4970a.c(str, str2);
    }

    public synchronized void a(String str, int i2, int i3, String str2, byte[] bArr) {
        this.f4970a.a(str, i2, i3, str2, bArr);
    }

    public synchronized void b() {
        com.duoduo.util.v0.a.a(m4070("ᅾڟ턟ﾗᅘڳ턛ﾍ").intern(), m4070("ᅦڝ턐ﾚᅜڐ턿ﾞᅉڛ턛ﾐᅏڇ턡\uffdfᅞڒ턙ﾞᅓ۞턝ﾓᅑ۞턟ﾞᅉڛ턛ﾐᅏڇ").intern());
        this.f4970a.b();
    }

    public synchronized void a(String str, String str2) {
        this.f4970a.a(str, str2);
    }

    public synchronized void a(String str) {
        String intern = m4070("ᅾڟ턟ﾗᅘڳ턛ﾍ").intern();
        com.duoduo.util.v0.a.a(intern, m4070("ᅦڝ턐ﾚᅜڐ턿ﾞᅉڛ턛ﾐᅏڇ턡\uffdfᅞڒ턙ﾞᅓ۞").intern() + str);
        this.f4970a.a(str);
    }

    public void a() {
        this.f4970a.a();
    }
}
