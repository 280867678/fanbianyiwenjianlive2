package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import com.bytedance.sdk.openadsdk.core.video.b.d;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import java.util.Map;

/* compiled from: INativeVideoController.java */
/* loaded from: classes.dex */
public interface c {

    /* compiled from: INativeVideoController.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًٌٌٌٌَُِّْْٜٖٖٖٜٕٓٗٙٛ٘ٙٗٛٓٗٗ٘ٛٙ٘٘ٓٞٞٝٛٛ  reason: not valid java name and contains not printable characters */
        private static int m1621(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1180279458;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٌٍَََََُُُِّّّْٖٕٟٖٕٖٜٟٕٟٜٗٔ٘ٔٔٗٔٛٓٛٓ  reason: not valid java name and contains not printable characters */
        private static String m1622(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61237));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 12850));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59680));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void a(long j2, int i2);

        void a(long j2, long j3);

        void b(long j2, int i2);
    }

    /* compiled from: INativeVideoController.java */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ًًٌٍُُِِّّّْْْْْْْٖٟٟٜٖٟٟٖٕٙٛٝٗٙٞٔٝ٘٘ٔٚٞ  reason: not valid java name and contains not printable characters */
        private static String m1623(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20913));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30537));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 57870));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًًٌٌٌٍٍََِْٖٖٟٕٟٜٖٕٟٛٔٝ٘ٝ٘ٛٗٙٛ٘ٚٝٓٓٔ  reason: not valid java name and contains not printable characters */
        private static int m1624(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-104517508);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(long j2, long j3);

        void a_();

        void c();

        void d();

        void e();
    }

    /* compiled from: INativeVideoController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0066c {
        /* renamed from: ًًًٍٍَََُُِِِّّٖٜٖٖٜٖٚٛٔٙٔٓٚٝٞٞٛٓٗٓٞٛٝٙ٘  reason: not valid java name and contains not printable characters */
        private static int m1625(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1138708940;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍَََُِِّْْٟٟٜٕٜٜٖٟٜٝٔٞٝٛٔٔٙٝٙٞٛٓٚٗٚٗٚٛ  reason: not valid java name and contains not printable characters */
        private static String m1626(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26506));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8803));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36511));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(int i2, int i3);

        void f();
    }

    /* renamed from: ًًٌٌٌٍٍَََُِّْْْٖٜٜٕٜٜٟٜٗٗٝٝٚٙٔٚٓٗٙ٘٘ٙٓٗ  reason: not valid java name and contains not printable characters */
    private static String m1619(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 6370));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34340));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29914));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍٍٍََُِّّّٜٜٜٟٕٞٞٚٔٗٙ٘ٚ٘ٛٙٝ٘ٔٓٔٙٓٙٗٛ  reason: not valid java name and contains not printable characters */
    private static int m1620(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1307125803);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void a(long j2);

    void a(a aVar);

    void a(AbstractC0066c cVar);

    void a(e eVar);

    void a(Map<String, Object> map);

    void a(boolean z);

    boolean a(String str, String str2, int i2, int i3, List<String> list, String str3, long j2, boolean z);

    void b(long j2);

    void b(boolean z);

    void c(long j2);

    void c(boolean z);

    void d(boolean z);

    void e(boolean z);

    void f(boolean z);

    void h();

    void i();

    void j();

    void k();

    void l();

    long m();

    long n();

    long o();

    long p();

    int q();

    long r();

    boolean s();

    d t();

    h u();

    boolean v();

    boolean w();
}
