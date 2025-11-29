package com.security.sdk;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.security.sdk.p090a.C2741a;
import com.security.sdk.p092c.C2748b;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.util.UUID;

/* renamed from: com.security.sdk.c */
public class C2746c {

    /* renamed from: a */
    private static String f1842a;

    /* renamed from: b */
    private static String f1843b;

    /* renamed from: c */
    private static String f1844c;

    /* renamed from: d */
    private static String f1845d;

    /* renamed from: e */
    private static String f1846e;

    /* renamed from: f */
    private static String f1847f;

    /* renamed from: g */
    private static String f1848g;

    /* renamed from: a */
    public static String m2130a() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth1");
            if (byName == null) {
                byName = NetworkInterface.getByName("wlan0");
            }
            if (byName == null) {
                f1845d = "02:00:00:00:00:00";
            } else {
                byte[] hardwareAddress = byName.getHardwareAddress();
                int length = hardwareAddress.length;
                for (int i = 0; i < length; i++) {
                    stringBuffer.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                }
                if (stringBuffer.length() > 0) {
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                }
                f1845d = stringBuffer.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
            f1845d = "02:00:00:00:00:00";
        }
        return f1845d;
    }

    /* renamed from: a */
    public static String m2131a(Context context) {
        try {
            String str = "35" + (Build.BOARD.length() % 10) + (Build.BRAND.length() % 10) + (Build.CPU_ABI.length() % 10) + (Build.DEVICE.length() % 10) + (Build.DISPLAY.length() % 10) + (Build.HOST.length() % 10) + (Build.ID.length() % 10) + (Build.MANUFACTURER.length() % 10) + (Build.MODEL.length() % 10) + (Build.PRODUCT.length() % 10) + (Build.TAGS.length() % 10) + (Build.TYPE.length() % 10) + (Build.USER.length() % 10);
            try {
                f1842a = new UUID((long) str.hashCode(), (long) Build.class.getField("SERIAL").get(null).toString().hashCode()).toString();
            } catch (Exception e) {
                e.printStackTrace();
                f1842a = new UUID((long) str.hashCode(), (long) Settings.System.getString(context.getContentResolver(), "android_id").hashCode()).toString();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return f1842a;
    }

    /* renamed from: b */
    public static String m2132b() {
        Object invoke;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        try {
            Field declaredField = BluetoothAdapter.class.getDeclaredField("mService");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(defaultAdapter);
            if (obj == null) {
                return null;
            }
            Method method = obj.getClass().getMethod("getAddress", new Class[0]);
            if (!(method == null || (invoke = method.invoke(obj, new Object[0])) == null)) {
                f1847f = invoke.toString();
            }
            return f1847f;
        } catch (Exception unused) {
            f1847f = "02:00:00:00:00:00";
        }
    }

    /* renamed from: b */
    public static String m2133b(Context context) {
        try {
            f1843b = Build.VERSION.SDK_INT >= 23 ? context.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0 ? ((TelephonyManager) context.getSystemService("phone")).getDeviceId() : "0" : ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f1843b;
    }

    /* renamed from: c */
    public static String m2134c(Context context) {
        try {
            f1844c = Build.VERSION.SDK_INT >= 23 ? context.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0 ? ((TelephonyManager) context.getSystemService("phone")).getSubscriberId() : "0" : ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f1843b;
    }

    /* renamed from: d */
    public static String m2135d(Context context) {
        try {
            f1846e = Settings.System.getString(context.getContentResolver(), "android_id");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f1846e;
    }

    /* renamed from: e */
    public static String m2136e(Context context) {
        try {
            int b = C2748b.m2140b(context);
            if (b != 0) {
                if (b == 1) {
                    try {
                        f1848g = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo().toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (b == 2 || b == 3 || b == 4) {
                    C2741a aVar = new C2741a();
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    String networkOperator = telephonyManager.getNetworkOperator();
                    aVar.mo39956c(networkOperator.substring(0, 3));
                    aVar.mo39958d(networkOperator.substring(3));
                    if (Build.VERSION.SDK_INT >= 23) {
                        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            aVar.mo39952a("0");
                            aVar.mo39954b("0");
                        } else if (telephonyManager.getPhoneType() == 2) {
                            try {
                                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) telephonyManager.getCellLocation();
                                aVar.mo39952a(cdmaCellLocation.getBaseStationId() + "");
                                aVar.mo39954b(cdmaCellLocation.getNetworkId() + "");
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } else if (telephonyManager.getPhoneType() == 1) {
                            try {
                                GsmCellLocation gsmCellLocation = (GsmCellLocation) telephonyManager.getCellLocation();
                                if (gsmCellLocation != null) {
                                    aVar.mo39952a(gsmCellLocation.getCid() + "");
                                    aVar.mo39954b(gsmCellLocation.getLac() + "");
                                }
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                                f1848g = aVar.mo39959e();
                                return f1848g;
                            }
                        }
                    }
                    f1848g = aVar.mo39959e();
                }
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return f1848g;
    }
}
