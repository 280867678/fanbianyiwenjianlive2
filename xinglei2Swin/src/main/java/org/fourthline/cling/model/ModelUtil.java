package org.fourthline.cling.model;

import com.seven.movie.common.utils.IOUtils;
import java.net.InetAddress;
import java.util.Locale;
import java.util.Set;

public class ModelUtil {
    public static final boolean ANDROID_EMULATOR;
    public static final boolean ANDROID_RUNTIME;

    static {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "android.os.Build";
        r1 = 1;
        r2 = 0;
        r3 = 0;
        r4 = java.lang.Thread.currentThread();	 Catch:{ Exception -> 0x001f }
        r4 = r4.getContextClassLoader();	 Catch:{ Exception -> 0x001f }
        r4 = r4.loadClass(r0);	 Catch:{ Exception -> 0x001f }
        r5 = "ID";	 Catch:{ Exception -> 0x001f }
        r4 = r4.getField(r5);	 Catch:{ Exception -> 0x001f }
        r4 = r4.get(r2);	 Catch:{ Exception -> 0x001f }
        if (r4 == 0) goto L_0x001f;
    L_0x001d:
        r4 = 1;
        goto L_0x0020;
    L_0x001f:
        r4 = 0;
    L_0x0020:
        ANDROID_RUNTIME = r4;
        r4 = java.lang.Thread.currentThread();	 Catch:{ Exception -> 0x004b }
        r4 = r4.getContextClassLoader();	 Catch:{ Exception -> 0x004b }
        r0 = r4.loadClass(r0);	 Catch:{ Exception -> 0x004b }
        r4 = "PRODUCT";	 Catch:{ Exception -> 0x004b }
        r0 = r0.getField(r4);	 Catch:{ Exception -> 0x004b }
        r0 = r0.get(r2);	 Catch:{ Exception -> 0x004b }
        r0 = (java.lang.String) r0;	 Catch:{ Exception -> 0x004b }
        r2 = "google_sdk";	 Catch:{ Exception -> 0x004b }
        r2 = r2.equals(r0);	 Catch:{ Exception -> 0x004b }
        if (r2 != 0) goto L_0x004a;	 Catch:{ Exception -> 0x004b }
    L_0x0042:
        r2 = "sdk";	 Catch:{ Exception -> 0x004b }
        r0 = r2.equals(r0);	 Catch:{ Exception -> 0x004b }
        if (r0 == 0) goto L_0x004b;
    L_0x004a:
        r3 = 1;
    L_0x004b:
        ANDROID_EMULATOR = r3;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.ModelUtil.<clinit>():void");
    }

    public static boolean isStringConvertibleType(Set<Class> set, Class cls) {
        if (cls.isEnum()) {
            return true;
        }
        for (Class isAssignableFrom : set) {
            if (isAssignableFrom.isAssignableFrom(cls)) {
                return true;
            }
        }
        return null;
    }

    public static boolean isValidUDAName(String str) {
        boolean z = true;
        if (ANDROID_RUNTIME) {
            if (str == null || str.length() == null) {
                z = false;
            }
            return z;
        }
        if (str == null || str.length() == 0 || str.toLowerCase(Locale.ROOT).startsWith("xml") || str.matches(Constants.REGEX_UDA_NAME) == null) {
            z = false;
        }
        return z;
    }

    public static InetAddress getInetAddressByName(String str) {
        try {
            return InetAddress.getByName(str);
        } catch (String str2) {
            throw new RuntimeException(str2);
        }
    }

    public static String toCommaSeparatedList(Object[] objArr) {
        return toCommaSeparatedList(objArr, true, false);
    }

    public static String toCommaSeparatedList(Object[] objArr, boolean z, boolean z2) {
        if (objArr == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (Object obj : objArr) {
            String replaceAll = obj.toString().replaceAll("\\\\", "\\\\\\\\");
            String str = ",";
            if (z) {
                replaceAll = replaceAll.replaceAll(str, "\\\\,");
            }
            if (z2) {
                replaceAll = replaceAll.replaceAll("\"", "\\\"");
            }
            stringBuilder.append(replaceAll);
            stringBuilder.append(str);
        }
        if (stringBuilder.length() > 1) {
            stringBuilder.deleteCharAt(stringBuilder.length() - 1);
        }
        return stringBuilder.toString();
    }

    public static String[] fromCommaSeparatedList(String str) {
        return fromCommaSeparatedList(str, true);
    }

    public static String[] fromCommaSeparatedList(String str, boolean z) {
        if (str != null) {
            if (str.length() != 0) {
                String str2 = "XXX1122334455XXX";
                if (z) {
                    str = str.replaceAll("\\\\,", str2);
                }
                z = ",";
                str = str.split(z);
                for (int i = 0; i < str.length; i++) {
                    str[i] = str[i].replaceAll(str2, z);
                    str[i] = str[i].replaceAll("\\\\\\\\", "\\\\");
                }
                return str;
            }
        }
        return null;
    }

    public static String toTimeString(long j) {
        long j2 = j / 3600;
        j %= 3600;
        long j3 = j / 60;
        j %= 60;
        StringBuilder stringBuilder = new StringBuilder();
        String str = "0";
        String str2 = "";
        stringBuilder.append(j2 < 10 ? str : str2);
        stringBuilder.append(j2);
        String str3 = ":";
        stringBuilder.append(str3);
        stringBuilder.append(j3 < 10 ? str : str2);
        stringBuilder.append(j3);
        stringBuilder.append(str3);
        if (j >= 10) {
            str = str2;
        }
        stringBuilder.append(str);
        stringBuilder.append(j);
        return stringBuilder.toString();
    }

    public static long fromTimeString(String str) {
        String str2 = ".";
        if (str.lastIndexOf(str2) != -1) {
            str = str.substring(0, str.lastIndexOf(str2));
        }
        String[] split = str.split(":");
        if (split.length == 3) {
            return ((Long.parseLong(split[0]) * 3600) + (Long.parseLong(split[1]) * 60)) + Long.parseLong(split[2]);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can't parse time string: ");
        stringBuilder.append(str);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public static String commaToNewline(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        String str2 = ",";
        for (String append : str.split(str2)) {
            stringBuilder.append(append);
            stringBuilder.append(str2);
            stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (stringBuilder.length() > 2) {
            stringBuilder.deleteCharAt(stringBuilder.length() - 2);
        }
        return stringBuilder.toString();
    }

    public static java.lang.String getLocalHostName(boolean r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = ".";
        r1 = java.net.InetAddress.getLocalHost();	 Catch:{ Exception -> 0x001e }
        r1 = r1.getHostName();	 Catch:{ Exception -> 0x001e }
        if (r3 == 0) goto L_0x000d;	 Catch:{ Exception -> 0x001e }
    L_0x000c:
        goto L_0x001d;	 Catch:{ Exception -> 0x001e }
    L_0x000d:
        r3 = r1.indexOf(r0);	 Catch:{ Exception -> 0x001e }
        r2 = -1;	 Catch:{ Exception -> 0x001e }
        if (r3 == r2) goto L_0x001d;	 Catch:{ Exception -> 0x001e }
    L_0x0014:
        r3 = 0;	 Catch:{ Exception -> 0x001e }
        r0 = r1.indexOf(r0);	 Catch:{ Exception -> 0x001e }
        r1 = r1.substring(r3, r0);	 Catch:{ Exception -> 0x001e }
    L_0x001d:
        return r1;
    L_0x001e:
        r3 = "UNKNOWN HOST";
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.ModelUtil.getLocalHostName(boolean):java.lang.String");
    }

    public static byte[] getFirstNetworkInterfaceHardwareAddress() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "Could not discover first network interface hardware address";
        r1 = java.net.NetworkInterface.getNetworkInterfaces();	 Catch:{ Exception -> 0x0037 }
        r1 = java.util.Collections.list(r1);	 Catch:{ Exception -> 0x0037 }
        r1 = r1.iterator();	 Catch:{ Exception -> 0x0037 }
    L_0x000e:
        r2 = r1.hasNext();	 Catch:{ Exception -> 0x0037 }
        if (r2 == 0) goto L_0x0031;	 Catch:{ Exception -> 0x0037 }
    L_0x0014:
        r2 = r1.next();	 Catch:{ Exception -> 0x0037 }
        r2 = (java.net.NetworkInterface) r2;	 Catch:{ Exception -> 0x0037 }
        r3 = r2.isLoopback();	 Catch:{ Exception -> 0x0037 }
        if (r3 != 0) goto L_0x000e;	 Catch:{ Exception -> 0x0037 }
    L_0x0020:
        r3 = r2.isUp();	 Catch:{ Exception -> 0x0037 }
        if (r3 == 0) goto L_0x000e;	 Catch:{ Exception -> 0x0037 }
    L_0x0026:
        r3 = r2.getHardwareAddress();	 Catch:{ Exception -> 0x0037 }
        if (r3 == 0) goto L_0x000e;	 Catch:{ Exception -> 0x0037 }
    L_0x002c:
        r0 = r2.getHardwareAddress();	 Catch:{ Exception -> 0x0037 }
        return r0;
    L_0x0031:
        r1 = new java.lang.RuntimeException;
        r1.<init>(r0);
        throw r1;
    L_0x0037:
        r1 = new java.lang.RuntimeException;
        r1.<init>(r0);
        goto L_0x003e;
    L_0x003d:
        throw r1;
    L_0x003e:
        goto L_0x003d;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.ModelUtil.getFirstNetworkInterfaceHardwareAddress():byte[]");
    }
}
