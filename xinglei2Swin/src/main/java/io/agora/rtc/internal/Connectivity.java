package io.agora.rtc.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

class Connectivity {
    public static final int Network_2G = 3;
    public static final int Network_3G = 4;
    public static final int Network_4G = 5;
    public static final int Network_DISCONNECTED = 0;
    public static final int Network_LAN = 1;
    public static final int Network_SubType_WIFI_2P4G = 100;
    public static final int Network_SubType_WIFI_5G = 101;
    public static final int Network_UNKNOWN = -1;
    public static final int Network_WIFI = 2;

    public static boolean isConnectionFast(int i, int i2) {
        if (i == 1) {
            return true;
        }
        if (i == 0) {
            switch (i2) {
                case 1:
                case 2:
                    break;
                case 3:
                    return true;
                case 4:
                    return false;
                case 5:
                case 6:
                    return true;
                case 7:
                    return false;
                case 8:
                case 9:
                case 10:
                    return true;
                case 11:
                    return false;
                case 12:
                case 13:
                case 14:
                case 15:
                    return true;
                default:
                    return false;
            }
        }
        return false;
    }

    Connectivity() {
    }

    public static NetworkInfo getNetworkInfo(Context context) {
        if (context == null) {
            return null;
        }
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    public static boolean isConnected(Context context) {
        context = getNetworkInfo(context);
        return (context == null || context.isConnected() == null) ? null : true;
    }

    public static boolean isConnectedWifi(Context context) {
        context = getNetworkInfo(context);
        if (context != null && context.isConnected() && context.getType() == 1) {
            return true;
        }
        return false;
    }

    public static boolean isConnectedMobile(Context context) {
        context = getNetworkInfo(context);
        return (context != null && context.isConnected() && context.getType() == null) ? true : null;
    }

    public static boolean isConnectedFast(Context context) {
        context = getNetworkInfo(context);
        return (context == null || !context.isConnected() || isConnectionFast(context.getType(), context.getSubtype()) == null) ? null : true;
    }

    public static int getNetworkType(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnected()) {
            return 0;
        }
        int type = networkInfo.getType();
        if (type == 1) {
            return 2;
        }
        if (type != 0) {
            return -1;
        }
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 3;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 4;
            case 13:
                return 5;
            default:
                return -1;
        }
    }

    public static int getNetworkType(Context context) {
        return getNetworkType(getNetworkInfo(context));
    }

    public static java.util.ArrayList<java.lang.String> getDnsList() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        r1 = "android.os.SystemProperties";	 Catch:{ Exception -> 0x004d }
        r1 = java.lang.Class.forName(r1);	 Catch:{ Exception -> 0x004d }
        r2 = "get";	 Catch:{ Exception -> 0x004d }
        r3 = 1;	 Catch:{ Exception -> 0x004d }
        r4 = new java.lang.Class[r3];	 Catch:{ Exception -> 0x004d }
        r5 = java.lang.String.class;	 Catch:{ Exception -> 0x004d }
        r6 = 0;	 Catch:{ Exception -> 0x004d }
        r4[r6] = r5;	 Catch:{ Exception -> 0x004d }
        r1 = r1.getMethod(r2, r4);	 Catch:{ Exception -> 0x004d }
        r2 = new java.util.ArrayList;	 Catch:{ Exception -> 0x004d }
        r2.<init>();	 Catch:{ Exception -> 0x004d }
        r4 = "net.dns1";	 Catch:{ Exception -> 0x004d }
        r5 = "net.dns2";	 Catch:{ Exception -> 0x004d }
        r7 = "net.dns3";	 Catch:{ Exception -> 0x004d }
        r8 = "net.dns4";	 Catch:{ Exception -> 0x004d }
        r4 = new java.lang.String[]{r4, r5, r7, r8};	 Catch:{ Exception -> 0x004d }
        r5 = r4.length;	 Catch:{ Exception -> 0x004d }
        r7 = 0;	 Catch:{ Exception -> 0x004d }
    L_0x0028:
        if (r7 >= r5) goto L_0x004c;	 Catch:{ Exception -> 0x004d }
    L_0x002a:
        r8 = r4[r7];	 Catch:{ Exception -> 0x004d }
        r9 = new java.lang.Object[r3];	 Catch:{ Exception -> 0x004d }
        r9[r6] = r8;	 Catch:{ Exception -> 0x004d }
        r8 = r1.invoke(r0, r9);	 Catch:{ Exception -> 0x004d }
        r8 = (java.lang.String) r8;	 Catch:{ Exception -> 0x004d }
        if (r8 == 0) goto L_0x0049;	 Catch:{ Exception -> 0x004d }
    L_0x0038:
        r9 = "";	 Catch:{ Exception -> 0x004d }
        r9 = r9.equals(r8);	 Catch:{ Exception -> 0x004d }
        if (r9 != 0) goto L_0x0049;	 Catch:{ Exception -> 0x004d }
    L_0x0040:
        r9 = r2.contains(r8);	 Catch:{ Exception -> 0x004d }
        if (r9 != 0) goto L_0x0049;	 Catch:{ Exception -> 0x004d }
    L_0x0046:
        r2.add(r8);	 Catch:{ Exception -> 0x004d }
    L_0x0049:
        r7 = r7 + 1;
        goto L_0x0028;
    L_0x004c:
        return r2;
    L_0x004d:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.Connectivity.getDnsList():java.util.ArrayList<java.lang.String>");
    }
}
