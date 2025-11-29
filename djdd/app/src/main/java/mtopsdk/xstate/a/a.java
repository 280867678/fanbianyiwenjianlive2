package mtopsdk.xstate.a;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import f.b.c.e;
import f.c.j.d;
import java.util.Locale;
import mtopsdk.xstate.b;

/* compiled from: NetworkStateReceiver.java */
/* loaded from: classes.dex */
public final class a extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private static ConnectivityManager f12977a = null;

    /* renamed from: b  reason: collision with root package name */
    private static WifiManager f12978b = null;

    /* renamed from: c  reason: collision with root package name */
    private static volatile String f12979c = "";

    /* renamed from: d  reason: collision with root package name */
    private static volatile String f12980d = "";

    /* renamed from: e  reason: collision with root package name */
    private static volatile String f12981e = "unknown";

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(3)
    public final void a(Context context) {
        NetworkInfo networkInfo;
        mtopsdk.xstate.a aVar;
        String str;
        if (context != null) {
            WifiInfo wifiInfo = null;
            try {
                if (f12977a == null) {
                    f12977a = (ConnectivityManager) context.getSystemService("connectivity");
                }
                networkInfo = f12977a.getActiveNetworkInfo();
            } catch (Throwable th) {
                e.a("mtopsdk.NetworkStateReceiver", "getNetworkInfo error.", th);
                networkInfo = null;
            }
            if (networkInfo == null || !networkInfo.isConnected()) {
                if (e.a(e.a.InfoEnable)) {
                    e.c("mtopsdk.NetworkStateReceiver", "[updateNetworkStatus]no network");
                }
                b.c("nq", mtopsdk.xstate.a.NET_NO.a());
                b.c("netType", mtopsdk.xstate.a.NET_NO.a());
                return;
            }
            int type = networkInfo.getType();
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.NetworkStateReceiver", "[updateNetworkStatus] NetworkInfo isConnected=" + networkInfo.isConnected() + ", isAvailable=" + networkInfo.isAvailable() + ", type=" + a(type));
            }
            if (type == 0) {
                int subtype = networkInfo.getSubtype();
                switch (subtype) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        aVar = mtopsdk.xstate.a.NET_2G;
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        aVar = mtopsdk.xstate.a.NET_3G;
                        break;
                    case 13:
                        aVar = mtopsdk.xstate.a.NET_4G;
                        break;
                    default:
                        aVar = mtopsdk.xstate.a.NET_UNKONWN;
                        break;
                }
                if (e.a(e.a.DebugEnable)) {
                    e.a("mtopsdk.NetworkStateReceiver", "[updateNetworkStatus]Mobile network," + aVar.a());
                }
                String extraInfo = networkInfo.getExtraInfo();
                String str2 = "unknown";
                if (!TextUtils.isEmpty(extraInfo)) {
                    String lowerCase = extraInfo.toLowerCase(Locale.US);
                    if (lowerCase.contains("cmwap")) {
                        str2 = "cmwap";
                    } else if (lowerCase.contains("uniwap")) {
                        str2 = "uniwap";
                    } else if (lowerCase.contains("3gwap")) {
                        str2 = "3gwap";
                    } else if (lowerCase.contains("ctwap")) {
                        str2 = "ctwap";
                    } else if (lowerCase.contains("cmnet")) {
                        str2 = "cmnet";
                    } else if (lowerCase.contains("uninet")) {
                        str2 = "uninet";
                    } else if (lowerCase.contains("3gnet")) {
                        str2 = "3gnet";
                    } else if (lowerCase.contains("ctnet")) {
                        str2 = "ctnet";
                    }
                }
                f12981e = str2;
                b.c("nq", aVar.a());
                switch (subtype) {
                    case 1:
                        str = "GPRS";
                        break;
                    case 2:
                        str = "EDGE";
                        break;
                    case 3:
                        str = "UMTS";
                        break;
                    case 4:
                        str = "CDMA";
                        break;
                    case 5:
                        str = "CDMA - EvDo rev. 0";
                        break;
                    case 6:
                        str = "CDMA - EvDo rev. A";
                        break;
                    case 7:
                        str = "CDMA - 1xRTT";
                        break;
                    case 8:
                        str = "HSDPA";
                        break;
                    case 9:
                        str = "HSUPA";
                        break;
                    case 10:
                        str = "HSPA";
                        break;
                    case 11:
                        str = "iDEN";
                        break;
                    case 12:
                        str = "CDMA - EvDo rev. B";
                        break;
                    case 13:
                        str = "LTE";
                        break;
                    case 14:
                        str = "CDMA - eHRPD";
                        break;
                    case 15:
                        str = "HSPA+";
                        break;
                    default:
                        str = "UNKNOWN";
                        break;
                }
                b.c("netType", str);
            } else if (type == 1) {
                try {
                    if (f12978b == null) {
                        f12978b = (WifiManager) context.getSystemService("wifi");
                    }
                    wifiInfo = f12978b.getConnectionInfo();
                } catch (Throwable th2) {
                    e.a("mtopsdk.NetworkStateReceiver", "[updateNetworkStatus]getWifiInfo error.", th2);
                }
                if (wifiInfo != null) {
                    f12980d = wifiInfo.getBSSID();
                    f12979c = wifiInfo.getSSID();
                }
                if (e.a(e.a.InfoEnable)) {
                    e.c("mtopsdk.NetworkStateReceiver", "[updateNetworkStatus]WIFI network.ssid= " + f12979c + ", bssid=" + f12980d);
                }
                b.c("nq", mtopsdk.xstate.a.NET_WIFI.a());
                b.c("netType", mtopsdk.xstate.a.NET_WIFI.a());
            } else if (type != 9) {
                String a2 = a(type);
                b.c("nq", a2);
                b.c("netType", a2);
            } else {
                b.c("nq", mtopsdk.xstate.a.NET_ETHERNET.a());
                b.c("netType", mtopsdk.xstate.a.NET_ETHERNET.a());
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (e.a(e.a.InfoEnable)) {
            e.c("mtopsdk.NetworkStateReceiver", "[onReceive] networkStateReceiver onReceive");
        }
        d.a(new b(this, context));
    }

    private static String a(int i2) {
        switch (i2) {
            case 0:
                return "MOBILE";
            case 1:
                return "WIFI";
            case 2:
                return "MOBILE_MMS";
            case 3:
                return "MOBILE_SUPL";
            case 4:
                return "MOBILE_DUN";
            case 5:
                return "MOBILE_HIPRI";
            case 6:
                return "WIMAX";
            case 7:
                return "BLUETOOTH";
            case 8:
                return "DUMMY";
            case 9:
                return "ETHERNET";
            case 10:
                return "MOBILE_FOTA";
            case 11:
                return "MOBILE_IMS";
            case 12:
                return "MOBILE_CBS";
            case 13:
                return "WIFI_P2P";
            case 14:
                return "MOBILE_IA";
            case 15:
                return "MOBILE_EMERGENCY";
            case 16:
                return "PROXY";
            case 17:
                return "VPN";
            default:
                return Integer.toString(i2);
        }
    }
}
