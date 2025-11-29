package com.ali.auth.third.login.a;

import com.ali.auth.third.core.service.CredentialService;
import com.ali.auth.third.core.service.RpcService;
import com.ali.auth.third.core.service.StorageService;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f1041a = "a";

    /* renamed from: b  reason: collision with root package name */
    public static CredentialService f1042b;

    /* renamed from: c  reason: collision with root package name */
    public static StorageService f1043c;

    /* renamed from: d  reason: collision with root package name */
    public static RpcService f1044d;

    /* renamed from: e  reason: collision with root package name */
    public static ExecutorService f1045e;

    /* renamed from: ًًٌٌٌٌٍٍٍُِّّْٕٖٖٟٖٖٜ٘٘ٛٗٙٛٓٛ٘ٞٞٝٓٓٚٙٛٓٛ  reason: not valid java name and contains not printable characters */
    private static String m258(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2132));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43553));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50745));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍٍٍََُُِِِّّّّّْٜٟٟٖ٘ٓٚٔٙٛٚٚٞٗٝٔ٘ٔ٘٘  reason: not valid java name and contains not printable characters */
    private static int m259(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 719329912;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
