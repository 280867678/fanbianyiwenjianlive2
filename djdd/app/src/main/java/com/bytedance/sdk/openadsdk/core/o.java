package com.bytedance.sdk.openadsdk.core;

import android.graphics.Bitmap;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.c.h;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.p;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import org.json.JSONObject;

/* compiled from: NetApi.java */
/* loaded from: classes.dex */
public interface o<T> {

    /* compiled from: NetApi.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًًٌٌٍٍَََُِِّّْْْٜٕٟٟٟٜٖٗٝٗٚٞٔٓٛٞ٘ٓٛٚ٘  reason: not valid java name and contains not printable characters */
        private static int m1505(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1108160245);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍٍٍَِّّْْٜٕٟٟٟٜٟٟٕٖٜٟٖٝٝٛٗٗٝٓٗ٘ٗٙ٘ٔٗ  reason: not valid java name and contains not printable characters */
        private static String m1506(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62386));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32415));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18485));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(boolean z, long j2, long j3);
    }

    /* compiled from: NetApi.java */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ًًٌٌٌٌَُُُُِِِّْْٖٖٜٟٖٟٕٛ٘ٗٓٝٔٓٛٔٛٙٞٞٓٔٗ  reason: not valid java name and contains not printable characters */
        private static int m1507(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1502481450;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌٍَُُُُِِِْٜٟٟٟٜٖٖٔٝٝٞٞٛٙٙٓٔ٘ٞٔٞ٘ٚٙٞ  reason: not valid java name and contains not printable characters */
        private static String m1508(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32678));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 28580));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26183));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(int i2, String str);

        void a(com.bytedance.sdk.openadsdk.core.e.a aVar);
    }

    /* compiled from: NetApi.java */
    /* loaded from: classes.dex */
    public interface c {
        /* renamed from: ًٌٌٌٌٌٍَُِِِِّْٜٜٜٕٗٙٔٔٙٚٙٓٞٙٓ٘ٔٝٝٚٝٞٔٚٝ  reason: not valid java name and contains not printable characters */
        private static String m1509(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 151));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4941));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56871));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍَََُُُِِّّّْْْٟٕٕٟ٘ٞٓٞٞ٘ٗٙٙ٘ٝٞ٘ٔٛٚ٘  reason: not valid java name and contains not printable characters */
        private static int m1510(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1522714534;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(int i2, String str);

        void a(p.c cVar);
    }

    /* renamed from: ًٌٌٌٍٍٍٍَُُُُُِّْْْْْٟٜٖٞٛٓٔٛٓٝ٘ٙٗٔٔٔٗٚٗ  reason: not valid java name and contains not printable characters */
    private static int m1503(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2100872066);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍٍَُّّّّْْْْْْٟٜٕٖٟٖٟٗٛٚٛٞٗٓٚٝٚٙٗٝٓٗ  reason: not valid java name and contains not printable characters */
    private static String m1504(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24232));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 50594));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33719));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    h a(List<T> list);

    h a(JSONObject jSONObject);

    com.bytedance.sdk.openadsdk.core.e.o a();

    void a(int i2, String str, String str2, Bitmap bitmap);

    void a(AdSlot adSlot, l lVar, int i2, b bVar);

    void a(k kVar, List<FilterWord> list);

    void a(String str, String str2, a aVar);

    void a(JSONObject jSONObject, c cVar);

    boolean a(JSONObject jSONObject, int i2);
}
