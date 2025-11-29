package org.fourthline.cling.model;

import com.seven.movie.common.utils.IOUtils;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes11.dex */
public class ModelUtil {
    public static final boolean ANDROID_EMULATOR;
    public static final boolean ANDROID_RUNTIME;

    /* JADX WARN: Can't wrap try/catch for region: R(12:2|17|3|(8:5|7|19|8|(1:10)|12|13|14)|6|7|19|8|(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
        if ("sdk".equals(r0) != false) goto L_0x004a;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0042 A[Catch: Exception -> 0x004b, TRY_LEAVE, TryCatch #1 {Exception -> 0x004b, blocks: (B:8:0x0022, B:10:0x0042), top: B:19:0x0022 }] */
    static {
        /*
            java.lang.String r0 = "android.os.Build"
            r1 = 1
            r2 = 0
            r3 = 0
            java.lang.Thread r4 = java.lang.Thread.currentThread()     // Catch: Exception -> 0x001f
            java.lang.ClassLoader r4 = r4.getContextClassLoader()     // Catch: Exception -> 0x001f
            java.lang.Class r4 = r4.loadClass(r0)     // Catch: Exception -> 0x001f
            java.lang.String r5 = "ID"
            java.lang.reflect.Field r4 = r4.getField(r5)     // Catch: Exception -> 0x001f
            java.lang.Object r4 = r4.get(r2)     // Catch: Exception -> 0x001f
            if (r4 == 0) goto L_0x001f
            r4 = 1
            goto L_0x0020
        L_0x001f:
            r4 = 0
        L_0x0020:
            org.fourthline.cling.model.ModelUtil.ANDROID_RUNTIME = r4
            java.lang.Thread r4 = java.lang.Thread.currentThread()     // Catch: Exception -> 0x004b
            java.lang.ClassLoader r4 = r4.getContextClassLoader()     // Catch: Exception -> 0x004b
            java.lang.Class r0 = r4.loadClass(r0)     // Catch: Exception -> 0x004b
            java.lang.String r4 = "PRODUCT"
            java.lang.reflect.Field r0 = r0.getField(r4)     // Catch: Exception -> 0x004b
            java.lang.Object r0 = r0.get(r2)     // Catch: Exception -> 0x004b
            java.lang.String r0 = (java.lang.String) r0     // Catch: Exception -> 0x004b
            java.lang.String r2 = "google_sdk"
            boolean r2 = r2.equals(r0)     // Catch: Exception -> 0x004b
            if (r2 != 0) goto L_0x004a
            java.lang.String r2 = "sdk"
            boolean r0 = r2.equals(r0)     // Catch: Exception -> 0x004b
            if (r0 == 0) goto L_0x004b
        L_0x004a:
            r3 = 1
        L_0x004b:
            org.fourthline.cling.model.ModelUtil.ANDROID_EMULATOR = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.ModelUtil.<clinit>():void");
    }

    public static boolean isStringConvertibleType(Set<Class> set, Class cls) {
        if (cls.isEnum()) {
            return true;
        }
        for (Class cls2 : set) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isValidUDAName(String str) {
        return ANDROID_RUNTIME ? (str == null || str.length() == 0) ? false : true : str != null && str.length() != 0 && !str.toLowerCase(Locale.ROOT).startsWith("xml") && str.matches(Constants.REGEX_UDA_NAME);
    }

    public static InetAddress getInetAddressByName(String str) {
        try {
            return InetAddress.getByName(str);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String toCommaSeparatedList(Object[] objArr) {
        return toCommaSeparatedList(objArr, true, false);
    }

    public static String toCommaSeparatedList(Object[] objArr, boolean z, boolean z2) {
        if (objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            String replaceAll = obj.toString().replaceAll("\\\\", "\\\\\\\\");
            if (z) {
                replaceAll = replaceAll.replaceAll(",", "\\\\,");
            }
            if (z2) {
                replaceAll = replaceAll.replaceAll("\"", "\\\"");
            }
            sb.append(replaceAll);
            sb.append(",");
        }
        if (sb.length() > 1) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public static String[] fromCommaSeparatedList(String str) {
        return fromCommaSeparatedList(str, true);
    }

    public static String[] fromCommaSeparatedList(String str, boolean z) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (z) {
            str = str.replaceAll("\\\\,", "XXX1122334455XXX");
        }
        String[] split = str.split(",");
        for (int i = 0; i < split.length; i++) {
            split[i] = split[i].replaceAll("XXX1122334455XXX", ",");
            split[i] = split[i].replaceAll("\\\\\\\\", "\\\\");
        }
        return split;
    }

    public static String toTimeString(long j) {
        long j2 = j / 3600;
        long j3 = j % 3600;
        long j4 = j3 / 60;
        long j5 = j3 % 60;
        StringBuilder sb = new StringBuilder();
        String str = "0";
        sb.append(j2 < 10 ? str : "");
        sb.append(j2);
        sb.append(":");
        sb.append(j4 < 10 ? str : "");
        sb.append(j4);
        sb.append(":");
        if (j5 >= 10) {
            str = "";
        }
        sb.append(str);
        sb.append(j5);
        return sb.toString();
    }

    public static long fromTimeString(String str) {
        if (str.lastIndexOf(".") != -1) {
            str = str.substring(0, str.lastIndexOf("."));
        }
        String[] split = str.split(":");
        if (split.length == 3) {
            return (Long.parseLong(split[0]) * 3600) + (Long.parseLong(split[1]) * 60) + Long.parseLong(split[2]);
        }
        throw new IllegalArgumentException("Can't parse time string: " + str);
    }

    public static String commaToNewline(String str) {
        StringBuilder sb = new StringBuilder();
        for (String str2 : str.split(",")) {
            sb.append(str2);
            sb.append(",");
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (sb.length() > 2) {
            sb.deleteCharAt(sb.length() - 2);
        }
        return sb.toString();
    }

    public static String getLocalHostName(boolean z) {
        try {
            String hostName = InetAddress.getLocalHost().getHostName();
            return (!z && hostName.indexOf(".") != -1) ? hostName.substring(0, hostName.indexOf(".")) : hostName;
        } catch (Exception unused) {
            return "UNKNOWN HOST";
        }
    }

    public static byte[] getFirstNetworkInterfaceHardwareAddress() {
        try {
            Iterator it2 = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it2.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it2.next();
                if (!networkInterface.isLoopback() && networkInterface.isUp() && networkInterface.getHardwareAddress() != null) {
                    return networkInterface.getHardwareAddress();
                }
            }
            throw new RuntimeException("Could not discover first network interface hardware address");
        } catch (Exception unused) {
            throw new RuntimeException("Could not discover first network interface hardware address");
        }
    }
}
