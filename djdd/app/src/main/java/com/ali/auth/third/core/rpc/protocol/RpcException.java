package com.ali.auth.third.core.rpc.protocol;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class RpcException extends RuntimeException {
    private static final long serialVersionUID = -2875437994101380406L;
    private int mCode;
    private String mMsg;

    /* loaded from: classes.dex */
    public interface ErrorCode {
        public static final int ANTI_REFRESH = 401;
        public static final int API_UNAUTHORIZED = 408;
        public static final int CLIENT_DESERIALIZER_ERROR = 10;
        public static final int CLIENT_NETWORK_ERROR = 7;
        public static final int EXPIRED_REQUEST = 402;
        public static final int ILLEGEL_SIGN = 403;
        public static final int LIMIT_ERROR = 400;
        public static final int OK = 1000;
        public static final int SESSION_INVALID = 407;
        public static final int SYSTEM_ERROR = 406;

        /* renamed from: ًٌٍٍٍٍََُِِّّْْٖٜٜٕٓٓٔٓٔ٘ٛٙٝٓٓٓٚٓٞٞٔٚٔٗٗ  reason: not valid java name and contains not printable characters */
        private static String m132(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 2821));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25802));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20735));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌََََِّّْٟٖٕٖٜٟٜٖٜٕٜٜٟٛٛٔٗٛٗٗٗٙٝٛٙ٘  reason: not valid java name and contains not printable characters */
        private static int m133(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-835983216);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    public RpcException(Integer num, String str) {
        super(a(num, str));
        this.mCode = num.intValue();
        this.mMsg = str;
    }

    public RpcException(Integer num, Throwable th) {
        super(th);
        this.mCode = num.intValue();
    }

    public RpcException(String str) {
        super(str);
        this.mCode = 0;
        this.mMsg = str;
    }

    protected static String a(Integer num, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(m131("侠詥蛨ﾺ侊詖蛎ﾏ來詜蛄ﾑ俈訕").intern());
        if (num != null) {
            sb.append(m131("侩").intern());
            sb.append(num);
            sb.append(m131("侯").intern());
        }
        sb.append(m131("俒訏蚋").intern());
        if (str != null) {
            sb.append(str);
        }
        return sb.toString();
    }

    public static boolean isNetworkError(int i2) {
        return i2 == 7;
    }

    public static boolean isSystemError(int i2) {
        if (i2 != 7) {
            return i2 >= 400 && i2 <= 408;
        }
        return true;
    }

    /* renamed from: ًًًًٌٌٌٌٌٍٍُُِّّّٜٟٜٔٔٞٞٛٔ٘ٝٗٚٓٞٚٚٙٛ٘ٞٞٚ  reason: not valid java name and contains not printable characters */
    private static int m130(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1784057116);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَََُُِِّّْٖٕٟٜٜٖٕٕٔٝٔٙٚ٘ٞٔٞ٘ٝٝٚ٘ٙٚٞٙ  reason: not valid java name and contains not printable characters */
    private static String m131(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20466));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35381));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34475));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public int getCode() {
        return this.mCode;
    }

    public String getMsg() {
        return this.mMsg;
    }
}
