package com.security.sdk;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.security.sdk.a.a;
import com.security.sdk.c.b;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.util.UUID;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static String f654a;

    /* renamed from: b  reason: collision with root package name */
    private static String f655b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;
    private static String g;

    public static String a() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth1");
            if (byName == null) {
                byName = NetworkInterface.getByName("wlan0");
            }
            if (byName == null) {
                d = "02:00:00:00:00:00";
            } else {
                byte[] hardwareAddress = byName.getHardwareAddress();
                int length = hardwareAddress.length;
                for (int i = 0; i < length; i++) {
                    stringBuffer.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                }
                if (stringBuffer.length() > 0) {
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                }
                d = stringBuffer.toString();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            d = "02:00:00:00:00:00";
        }
        return d;
    }

    public static String a(Context context) {
        try {
            String str = "35" + (Build.BOARD.length() % 10) + (Build.BRAND.length() % 10) + (Build.CPU_ABI.length() % 10) + (Build.DEVICE.length() % 10) + (Build.DISPLAY.length() % 10) + (Build.HOST.length() % 10) + (Build.ID.length() % 10) + (Build.MANUFACTURER.length() % 10) + (Build.MODEL.length() % 10) + (Build.PRODUCT.length() % 10) + (Build.TAGS.length() % 10) + (Build.TYPE.length() % 10) + (Build.USER.length() % 10);
            try {
                f654a = new UUID(str.hashCode(), Build.class.getField("SERIAL").get(null).toString().hashCode()).toString();
            } catch (Exception e2) {
                e2.printStackTrace();
                f654a = new UUID(str.hashCode(), Settings.System.getString(context.getContentResolver(), "android_id").hashCode()).toString();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return f654a;
    }

    public static String b() {
        Object obj;
        Object invoke;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        try {
            Field declaredField = BluetoothAdapter.class.getDeclaredField("mService");
            declaredField.setAccessible(true);
            obj = declaredField.get(defaultAdapter);
        } catch (Exception unused) {
            f = "02:00:00:00:00:00";
        }
        if (obj == null) {
            return null;
        }
        Method method = obj.getClass().getMethod("getAddress", new Class[0]);
        if (!(method == null || (invoke = method.invoke(obj, new Object[0])) == null)) {
            f = invoke.toString();
        }
        return f;
    }

    public static String b(Context context) {
        try {
            f655b = Build.VERSION.SDK_INT >= 23 ? context.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0 ? ((TelephonyManager) context.getSystemService("phone")).getDeviceId() : "0" : ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return f655b;
    }

    public static String c(Context context) {
        try {
            c = Build.VERSION.SDK_INT >= 23 ? context.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0 ? ((TelephonyManager) context.getSystemService("phone")).getSubscriberId() : "0" : ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return f655b;
    }

    public static String d(Context context) {
        try {
            e = Settings.System.getString(context.getContentResolver(), "android_id");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return e;
    }

    public static String e(Context context) {
        try {
            int b2 = b.b(context);
            if (b2 != 0) {
                if (b2 == 1) {
                    try {
                        g = ((WifiManager) context.getSystemService(AopConstants.WIFI)).getConnectionInfo().toString();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else if (b2 == 2 || b2 == 3 || b2 == 4) {
                    a aVar = new a();
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    String networkOperator = telephonyManager.getNetworkOperator();
                    aVar.c(networkOperator.substring(0, 3));
                    aVar.d(networkOperator.substring(3));
                    if (Build.VERSION.SDK_INT >= 23) {
                        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            aVar.a("0");
                            aVar.b("0");
                        } else if (telephonyManager.getPhoneType() == 2) {
                            try {
                                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) telephonyManager.getCellLocation();
                                aVar.a(cdmaCellLocation.getBaseStationId() + "");
                                aVar.b(cdmaCellLocation.getNetworkId() + "");
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                                g = aVar.e();
                                return g;
                            }
                        } else if (telephonyManager.getPhoneType() == 1) {
                            try {
                                GsmCellLocation gsmCellLocation = (GsmCellLocation) telephonyManager.getCellLocation();
                                if (gsmCellLocation != null) {
                                    aVar.a(gsmCellLocation.getCid() + "");
                                    aVar.b(gsmCellLocation.getLac() + "");
                                }
                            } catch (Exception e4) {
                                e = e4;
                                e.printStackTrace();
                                g = aVar.e();
                                return g;
                            }
                        }
                    }
                    g = aVar.e();
                }
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        return g;
    }
}
