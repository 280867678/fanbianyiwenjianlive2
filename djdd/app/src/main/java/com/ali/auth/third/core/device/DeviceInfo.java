package com.ali.auth.third.core.device;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.service.MemberExecutorService;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.ReflectionUtils;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class DeviceInfo {
    public static String deviceId;

    private static void a(final Context context) {
        Runnable runnable;
        MemberExecutorService memberExecutorService;
        Class<?> loadClassQuietly = ReflectionUtils.loadClassQuietly(m48("谫퓋\uaac6\uffd1谼퓅ꪅﾊ谼퓀ꫂﾛ豺풊\uaacfﾚ谾퓍\uaac8ﾚ豦퓱\uaaffﾻ谭퓒ꫂﾜ谭").intern());
        String str = null;
        String intern = m48("谌퓁ꫝﾖ谫퓁ꫢﾑ谮퓋").intern();
        if (loadClassQuietly != null) {
            try {
                Object invoke = loadClassQuietly.getMethod(m48("谯퓁꫟ﾪ谼퓀ꫂﾛ").intern(), Context.class).invoke(null, context);
                if (invoke == null) {
                    SDKLogger.e(intern, m48("谯퓁꫟\uffdf谽퓐\uaacfﾖ谬풄\uaac5ﾊ谤퓈").intern());
                } else {
                    str = (String) invoke;
                }
            } catch (Exception unused) {
                SDKLogger.e(intern, m48("谯퓁꫟\uffdf谽퓐\uaacfﾖ谬풄\uaaceﾍ谺퓋\uaad9").intern());
            }
        }
        if (str == null) {
            memberExecutorService = KernelContext.executorService;
            runnable = new Runnable() { // from class: com.ali.auth.third.core.device.DeviceInfo.1
                /* renamed from: ًًًٌٍٍٍَََُُُِِِّّْٖٟٕٖٜٔٚٔٝٔٓٞٗٔٚٝ٘ٚٚٞٛ  reason: not valid java name and contains not printable characters */
                private static int m50(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1103404798);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌََََُُِِّّّّْٜٟٟٜٜٜٜٜٜٖٜٚٗٔٔٝٓٝٞٝٓٓٙٙ  reason: not valid java name and contains not printable characters */
                private static String m51(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 58168));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 17916));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 32006));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DeviceInfo.deviceId = context.getSharedPreferences(m51("\ue359䖉絲ﾗ\ue367䖏絢ﾔ\ue367䖘絣ﾉ\ue351䖟絣").intern(), 0).getString(m51("\ue35c䖙絰ﾖ\ue35b䖙絏ﾛ").intern(), "");
                        String intern2 = m51("\ue37c䖙絰ﾖ\ue35b䖙絏ﾑ\ue35e䖓").intern();
                        SDKLogger.e(intern2, m51("\ue37c䖙絰ﾖ\ue35b䖙絏ﾑ\ue35e䖓紨ﾛ\ue35d䖊絯ﾜ\ue35d䖵絢\uffdf\ue305䗜").intern() + DeviceInfo.deviceId);
                    } catch (Throwable unused2) {
                    }
                }
            };
        } else {
            deviceId = str;
            SDKLogger.e(intern, m48("谽퓐\uaacfﾖ谬풄ꪖ\uffdf").intern() + str);
            memberExecutorService = KernelContext.executorService;
            runnable = new Runnable() { // from class: com.ali.auth.third.core.device.DeviceInfo.2
                /* renamed from: ًٌٌٍٍٍَََُُِِِِِِّٜٖٟٟٜٟٜٕٖٟٟٓٓٚٚٝٗٛٝٔٛٝ  reason: not valid java name and contains not printable characters */
                private static String m52(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 21355));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 43998));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 2201));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًٌٌٍٍََُِّّْْٜٖٟٟٜٜٖٖ٘٘ٔٓٓٔٛٛٞٝٞ٘ٝ٘ٚٗٚ  reason: not valid java name and contains not printable characters */
                private static int m53(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1045965671);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        SharedPreferences.Editor edit = context.getSharedPreferences(m52("匊\uabab࣭ﾗ匴\uabadࣽﾔ匴\uabbaࣼﾉ匂\uabbdࣼ").intern(), 0).edit();
                        edit.putString(m52("匏\uabbb࣯ﾖ匈\uabbb\u08d0ﾛ").intern(), DeviceInfo.deviceId);
                        edit.apply();
                    } catch (Throwable unused2) {
                    }
                }
            };
        }
        memberExecutorService.postTask(runnable);
    }

    public static void init(Context context) {
        if (TextUtils.isEmpty(deviceId)) {
            a(context);
        }
    }

    /* renamed from: ًٍَََُُُِّْْٟٕٕٜٟٕٖٟٗٝٝٚٚٗ٘ٛ٘ٗٝٗٙٓٝٝٙٛٔٝ  reason: not valid java name and contains not printable characters */
    private static String m48(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35912));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54436));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43691));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍٍَُِِّّّٕٟٖٖٕٜٟٟٖٝٚٛٔٗٓٗٛٗٗٞٚ٘ٗٛٛٗٝ  reason: not valid java name and contains not printable characters */
    private static int m49(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1882221014;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
