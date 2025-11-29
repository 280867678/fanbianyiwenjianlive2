package com.bytedance.embedapplog;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface IOaidObserver {

    /* loaded from: classes.dex */
    public static final class Oaid {
        @Nullable
        public final String id;

        public Oaid(@Nullable String str) {
            this.id = str;
        }

        /* renamed from: ًًًٌٌٌٍٍٍٍََُُِّْْْٟٜٟٜٟٕٟٖٕٕٟٛٞٗ٘ٓٔٛٔٗٙ  reason: not valid java name and contains not printable characters */
        private static String m587(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24666));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 61182));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 12998));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٌٍَََُِِّّٖٕٟٕٜٜٟٜٕٝٓٝ٘ٚٝٔ٘ٗٓٗ٘ٝٙٛٓٗ  reason: not valid java name and contains not printable characters */
        private static int m588(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1596088468;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* renamed from: ًًًٌٌٍََُُِّّْٕٕٖٟٖٜٖٟٛٛٚٙٗٛٚٙٝٞٗٛٛٝٝٚٙٚ  reason: not valid java name and contains not printable characters */
    private static String m585(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31140));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48036));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9322));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍَُُِِِِِِّّّّٟٜٖٖٕٟٞٗٛٞٗٔٛ٘ٞٚٔٛ٘ٙٗٞٗ  reason: not valid java name and contains not printable characters */
    private static int m586(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2078793004;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @AnyThread
    void onOaidLoaded(@NonNull Oaid oaid);
}
