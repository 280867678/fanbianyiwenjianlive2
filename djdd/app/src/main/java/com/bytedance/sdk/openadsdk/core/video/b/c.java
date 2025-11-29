package com.bytedance.sdk.openadsdk.core.video.b;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.FileDescriptor;

/* compiled from: IMediaPlayer.java */
/* loaded from: classes.dex */
public interface c {

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًٌَََِّٜٟٖٕٜٖٖٟٟٖٟٖٜٚ٘ٝٗٓٓٞٔٚٙ٘ٚٔٗٙٓٗٗٓ  reason: not valid java name and contains not printable characters */
        private static int m1565(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1622632236);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍُِِِِّْٕٟٕٜٕٖٛٗٛٝٚٝٙٓٝ٘ٔٔٝٗٝٛ٘ٙٓٓٓ  reason: not valid java name and contains not printable characters */
        private static String m1566(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 22250));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18628));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47397));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(c cVar, int i2);
    }

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ًًٌٍٍََََُِِِّْٕٜٖٜٜٕٟٕٜٖٓ٘ٛٝٔٞٗ٘ٔٝٓٛٞٔٞ  reason: not valid java name and contains not printable characters */
        private static String m1567(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 55212));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57284));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 39096));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍٍَُُُِِْْٟٟٟٖٜٟٕٖٖٖٗٓٙ٘٘ٝٔٛ٘ٗٓٚٗٞٗ  reason: not valid java name and contains not printable characters */
        private static int m1568(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1592242622);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(c cVar);
    }

    /* compiled from: IMediaPlayer.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.b.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0064c {
        /* renamed from: ًٌٌٍٍُُُِِّّّّْْٟٕٖٟٕٕٓٝٔٞٙ٘ٞٚٔٓٞٔٚ٘ٙٗٛٞ  reason: not valid java name and contains not printable characters */
        private static String m1569(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17922));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 16221));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36900));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًٌٌٍٍٍّْْٖٜٟٟٗٝٚٞٝٗٙٔٗٝٛٙٗٗٝٙٚٓ٘ٚٝٛٝ  reason: not valid java name and contains not printable characters */
        private static int m1570(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 770012167;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        boolean a(c cVar, int i2, int i3);
    }

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes.dex */
    public interface d {
        /* renamed from: ًٌٌٌٍٍٍَُِِّْٖٖٕٜٕٖٓٚٞٝٔٓٗٔٚٚٞٝٓٙٙٔٗٓٓٗٚ  reason: not valid java name and contains not printable characters */
        private static String m1571(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31719));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8384));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 38283));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍَََُُُِِّْٖٖٖٜٖٟٕٟٟٝٙٔٗ٘ٓ٘ٙٔٔٓٓٛٓٞٔ٘  reason: not valid java name and contains not printable characters */
        private static int m1572(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1817037247;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        boolean b(c cVar, int i2, int i3);
    }

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes.dex */
    public interface e {
        /* renamed from: ًٌٌٌٌٍٍََََُُِِّّْٟٜٜٟٜٟٟٖٓٙٛٗٓٚٙٙٔٔٙٚٚٝ  reason: not valid java name and contains not printable characters */
        private static int m1573(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1819170568;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًََُُِِِِِْٜٜٟٜٕٟٖٜٟٕٝٚٔٙٚٓٓٔٙٚٞٚ٘ٔٙٗٗٔٓ  reason: not valid java name and contains not printable characters */
        private static String m1574(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41161));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54116));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 57473));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void b(c cVar);
    }

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes.dex */
    public interface f {
        /* renamed from: ًًًًٌٌٌٍٍٍٍُِّّّْٕٖٕٟٜٖٔٗٛٝٝٝٙٔٚٛٞٓٔٙٛٗٚ  reason: not valid java name and contains not printable characters */
        private static String m1575(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17705));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14240));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7128));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍُِِّّّّْٕٖٕٖٖٖٛٚٛٔٛٙٛٝٗٔٓٙٓٝٔٓٗ٘ٝٗٔٙ  reason: not valid java name and contains not printable characters */
        private static int m1576(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1595108393);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void c(c cVar);
    }

    /* compiled from: IMediaPlayer.java */
    /* loaded from: classes.dex */
    public interface g {
        /* renamed from: ًًٌٌٍٍََُُُِِّْْْٕٜٖٖٜٚٙٗٙٛٔٗٔٗ٘٘٘ٙٙٔٓٙ٘  reason: not valid java name and contains not printable characters */
        private static String m1577(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 33516));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 56550));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 44729));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٌٍٍٍَّّْْْٜٕٜٖٖٟٞٗٛٝٙٝٗ٘ٓ٘ٝٝٙ٘ٛٝٔٝ  reason: not valid java name and contains not printable characters */
        private static int m1578(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-545822926);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(c cVar, int i2, int i3, int i4, int i5);
    }

    /* renamed from: ٍٍٍَُِِّْٕٕٟٟٖٜٕٔٔٓٞ٘ٔٞٗٙٞٓٓٝ٘ٛٓٝٔٔٔٓٙٛٙ  reason: not valid java name and contains not printable characters */
    private static String m1563(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58246));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18792));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60749));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٍٍََِِِِّّّّْْٖٖٟٜٕٜٟٖٛٚٞٓ٘ٚٚ٘ٗٝٚٛ  reason: not valid java name and contains not printable characters */
    private static int m1564(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1728878320);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void a(float f2, float f3) throws Throwable;

    void a(long j2) throws Throwable;

    @Deprecated
    void a(Context context, int i2) throws Throwable;

    void a(Surface surface) throws Throwable;

    void a(SurfaceHolder surfaceHolder) throws Throwable;

    void a(a aVar);

    void a(b bVar);

    void a(AbstractC0064c cVar);

    void a(d dVar);

    void a(e eVar);

    void a(f fVar);

    void a(g gVar);

    void a(FileDescriptor fileDescriptor) throws Throwable;

    void a(String str) throws Throwable;

    void a(boolean z) throws Throwable;

    void b(boolean z) throws Throwable;

    void f() throws Throwable;

    void g() throws Throwable;

    void h() throws Throwable;

    long i() throws Throwable;

    long j() throws Throwable;

    void k() throws Throwable;

    void l() throws Throwable;
}
