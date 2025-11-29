package com.bytedance.sdk.openadsdk;

import com.pgl.sys.ces.out.ISdkLite;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class TTAdConstant {
    public static final int FALLBACK_TYPE_DOWNLOAD = 2;
    public static final int FALLBACK_TYPE_LANDING_PAGE = 1;
    public static final int HORIZONTAL = 2;
    public static final int IMAGE_MODE_GROUP_IMG = 4;
    public static final int IMAGE_MODE_LARGE_IMG = 3;
    public static final int IMAGE_MODE_SMALL_IMG = 2;
    public static final int IMAGE_MODE_UNKNOWN = -1;
    public static final int IMAGE_MODE_VERTICAL_IMG = 16;
    public static final int IMAGE_MODE_VIDEO = 5;
    public static final int IMAGE_MODE_VIDEO_VERTICAL = 15;
    public static final int INTERACTION_TYPE_BROWSER = 2;
    public static final int INTERACTION_TYPE_DIAL = 5;
    public static final int INTERACTION_TYPE_DOWNLOAD = 4;
    public static final int INTERACTION_TYPE_LANDING_PAGE = 3;
    public static final int INTERACTION_TYPE_UNKNOWN = -1;
    public static final String MULTI_PROCESS_DATA = "multi_process_data";
    public static final String MULTI_PROCESS_MATERIALMETA = "multi_process_materialmeta";
    public static final int NETWORK_STATE_2G = 2;
    public static final int NETWORK_STATE_3G = 3;
    public static final int NETWORK_STATE_4G = 5;
    public static final int NETWORK_STATE_MOBILE = 1;
    public static final int NETWORK_STATE_WIFI = 4;
    public static final String TAG = "TT_AD_SDK";
    public static final int TITLE_BAR_THEME_DARK = 1;
    public static final int TITLE_BAR_THEME_LIGHT = 0;
    public static final int TITLE_BAR_THEME_NO_TITLE_BAR = -1;
    public static final int VERTICAL = 1;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface NATIVE_AD_TYPE {
        /* renamed from: ًٌٌٌٍََََُُِِِِّّٜٖٜٟٟٟٜٖٖٓٙٛٚٓٝٙٞٔٗ٘ٝٙٚ  reason: not valid java name and contains not printable characters */
        private static int m797(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1314135851);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍََُُِّْْٟٕٟٕٖٟٜٕٚٝٝٛٔٞٚٝٗٓٓٛٝٔٗٓٚٚ  reason: not valid java name and contains not printable characters */
        private static String m798(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13820));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 20519));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 46588));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface NETWORK_STATE {
        /* renamed from: ًٍٍٍٍَُُِِِّّٟٟٖٟٖٖٛٛٚٛٞٚ٘ٔٚٗٗٛ٘ٗٛٝٞٓٙٔٙ  reason: not valid java name and contains not printable characters */
        private static String m799(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58722));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 22880));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 49769));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍَُُُُِِِْْْٜٕٕٟٕٖٟٕٕٟٖٟٝ٘ٝٔٞٚٞٚ٘٘ٗٛٓٗ  reason: not valid java name and contains not printable characters */
        private static int m800(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1492200794;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ORIENTATION_STATE {
        /* renamed from: ًًًًََُُُِّْٕٟٜٕٕٕٖٜٓٔ٘ٗٔٗٞٝٓٚٞٓٙٛٓٞٝٝٚٚ  reason: not valid java name and contains not printable characters */
        private static int m801(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1069477305;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍَُُِّْٜٖٜٕٟٟٕٟٟٟٜٝٔٚٝٞ٘ٔٓٗٞٝٙٛٚٗٗٙٝ  reason: not valid java name and contains not printable characters */
        private static String m802(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56408));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5637));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43872));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* loaded from: classes.dex */
    public enum RitScenes {
        CUSTOMIZE_SCENES(m803("픋㕕ᘅﾋ픇㕍ᘟﾅ픍㕿ᘅﾜ픍㕎ᘓﾌ").intern()),
        HOME_OPEN_BONUS(m803("픀㕏ᘛﾚ픷㕏ᘆﾚ픆㕿ᘔﾐ픆㕕ᘅ").intern()),
        HOME_SVIP_BONUS(m803("픀㕏ᘛﾚ픷㕓ᘀﾖ픘㕿ᘔﾐ픆㕕ᘅ").intern()),
        HOME_GET_PROPS(m803("픀㕏ᘛﾚ픷㕇ᘓﾋ픷㕐ᘄﾐ픘㕓").intern()),
        HOME_TRY_PROPS(m803("픀㕏ᘛﾚ픷㕔ᘄﾆ픷㕐ᘄﾐ픘㕓").intern()),
        HOME_GET_BONUS(m803("픀㕏ᘛﾚ픷㕇ᘓﾋ픷㕂ᘙﾑ픝㕓").intern()),
        HOME_GIFT_BONUS(m803("픀㕏ᘛﾚ픷㕇ᘟﾙ픜㕿ᘔﾐ픆㕕ᘅ").intern()),
        GAME_START_BONUS(m803("픏㕁ᘛﾚ픷㕓ᘂﾞ픚㕔ᘩﾝ픇㕎ᘃﾌ").intern()),
        GAME_REDUCE_WAITING(m803("픏㕅ᘛﾚ픷㕒ᘓﾛ픝㕃ᘓﾠ픟㕁ᘟﾋ픁㕎ᘑ").intern()),
        GAME_MORE_OPPORTUNITIES(m803("픏㕁ᘛﾚ픷㕍ᘙﾍ픍㕿ᘙﾏ픘㕏ᘄﾋ픝㕎ᘟﾋ픁㕅ᘅ").intern()),
        GAME_FINISH_REWARDS(m803("픏㕁ᘛﾚ픷㕆ᘟﾑ픁㕓ᘞﾠ픚㕅ᘁﾞ픚㕄ᘅ").intern()),
        GAME_GIFT_BONUS(m803("픏㕁ᘛﾚ픷㕇ᘟﾙ픜㕿ᘔﾐ픆㕕ᘅ").intern());
        

        /* renamed from: a  reason: collision with root package name */
        final String f1548a;

        RitScenes(String str) {
            this.f1548a = str;
        }

        /* renamed from: ٌٌٍٍََُِِِِّْْْٖٖٟٟٖٕٟٓٗٓ٘ٛٙ٘ٛٗٞٞٞ٘ٔٞ٘ٓٝ  reason: not valid java name and contains not printable characters */
        private static String m803(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54632));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13600));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 5750));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍٍَُِِِّّّْْٖٜٖٖٖٜٕٓٔ٘ٓٛٝٔٔ٘ٙٛٞٙٓٗٝ  reason: not valid java name and contains not printable characters */
        private static int m804(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1501147179);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public String getScenesName() {
            return this.f1548a;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TITLE_BAR_THEME {
        /* renamed from: ًًًًٍََُُُِِّْْْْٜٟٟٜٖٖٖٖٝٗ٘ٛٙ٘ٚٓٓٛٙٚٞٔٚ  reason: not valid java name and contains not printable characters */
        private static int m805(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 564650825;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًًٌٌٍٍَِّّْْْٟٖٟٖٖٜٕٜٝٓٙٓٓٗٙٛٞٓٛٚٞٚٓ  reason: not valid java name and contains not printable characters */
        private static String m806(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56251));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49197));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2071));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* renamed from: ًًًٌٌٍٍََُُُُِِّّْٟٖٔٔ٘ٝٝٞٓٛٚٝٓٙٞٝٓٛٛٛٗٛ  reason: not valid java name and contains not printable characters */
    private static int m795(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 264253747;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌُُُِّّّّْْٕٜٖٕٙٝٔٛٞٗٗٛٛٝٝ٘ٛٚٓٞ٘٘ٗ٘ٝ  reason: not valid java name and contains not printable characters */
    private static String m796(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52346));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 26274));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62360));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
