package com.security.sdk;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.security.sdk.p319a.C11563a;
import com.security.sdk.p321c.C11570b;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.socialize.net.utils.C16443b;
import com.wilbur.clingdemo.p436a.C16597c;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.util.UUID;

/* renamed from: com.security.sdk.c */
/* loaded from: classes3.dex */
public class C11568c {

    /* renamed from: a */
    private static String f39697a;

    /* renamed from: b */
    private static String f39698b;

    /* renamed from: c */
    private static String f39699c;

    /* renamed from: d */
    private static String f39700d;

    /* renamed from: e */
    private static String f39701e;

    /* renamed from: f */
    private static String f39702f;

    /* renamed from: g */
    private static String f39703g;

    /* renamed from: a */
    public static String m33191a() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth1");
            if (byName == null) {
                byName = NetworkInterface.getByName(C16597c.f52142a);
            }
            if (byName == null) {
                f39700d = "02:00:00:00:00:00";
            } else {
                byte[] hardwareAddress = byName.getHardwareAddress();
                int length = hardwareAddress.length;
                for (int i = 0; i < length; i++) {
                    stringBuffer.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                }
                if (stringBuffer.length() > 0) {
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                }
                f39700d = stringBuffer.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
            f39700d = "02:00:00:00:00:00";
        }
        return f39700d;
    }

    /* renamed from: a */
    public static String m33190a(Context context) {
        try {
            String str = "35" + (Build.BOARD.length() % 10) + (Build.BRAND.length() % 10) + (Build.CPU_ABI.length() % 10) + (Build.DEVICE.length() % 10) + (Build.DISPLAY.length() % 10) + (Build.HOST.length() % 10) + (Build.ID.length() % 10) + (Build.MANUFACTURER.length() % 10) + (Build.MODEL.length() % 10) + (Build.PRODUCT.length() % 10) + (Build.TAGS.length() % 10) + (Build.TYPE.length() % 10) + (Build.USER.length() % 10);
            try {
                f39697a = new UUID(str.hashCode(), Build.class.getField("SERIAL").get(null).toString().hashCode()).toString();
            } catch (Exception e) {
                e.printStackTrace();
                f39697a = new UUID(str.hashCode(), Settings.System.getString(context.getContentResolver(), C16443b.f51489a).hashCode()).toString();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return f39697a;
    }

    /* renamed from: b */
    public static String m33189b() {
        Object obj;
        Object invoke;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        try {
            Field declaredField = BluetoothAdapter.class.getDeclaredField("mService");
            declaredField.setAccessible(true);
            obj = declaredField.get(defaultAdapter);
        } catch (Exception unused) {
            f39702f = "02:00:00:00:00:00";
        }
        if (obj == null) {
            return null;
        }
        Method method = obj.getClass().getMethod("getAddress", new Class[0]);
        if (!(method == null || (invoke = method.invoke(obj, new Object[0])) == null)) {
            f39702f = invoke.toString();
        }
        return f39702f;
    }

    /* renamed from: b */
    public static String m33188b(Context context) {
        try {
            f39698b = Build.VERSION.SDK_INT >= 23 ? context.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0 ? ((TelephonyManager) context.getSystemService("phone")).getDeviceId() : "0" : ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f39698b;
    }

    /* renamed from: c */
    public static String m33187c(Context context) {
        try {
            f39699c = Build.VERSION.SDK_INT >= 23 ? context.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0 ? ((TelephonyManager) context.getSystemService("phone")).getSubscriberId() : "0" : ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f39698b;
    }

    /* renamed from: d */
    public static String m33186d(Context context) {
        try {
            f39701e = Settings.System.getString(context.getContentResolver(), C16443b.f51489a);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f39701e;
    }

    /* renamed from: e */
    public static String m33185e(Context context) {
        try {
            int b = C11570b.m33181b(context);
            if (b != 0) {
                if (b == 1) {
                    try {
                        f39703g = ((WifiManager) context.getSystemService(AopConstants.WIFI)).getConnectionInfo().toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (b == 2 || b == 3 || b == 4) {
                    C11563a aVar = new C11563a();
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    String networkOperator = telephonyManager.getNetworkOperator();
                    aVar.m33219c(networkOperator.substring(0, 3));
                    aVar.m33217d(networkOperator.substring(3));
                    if (Build.VERSION.SDK_INT >= 23) {
                        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            aVar.m33223a("0");
                            aVar.m33221b("0");
                        } else if (telephonyManager.getPhoneType() == 2) {
                            try {
                                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) telephonyManager.getCellLocation();
                                aVar.m33223a(cdmaCellLocation.getBaseStationId() + "");
                                aVar.m33221b(cdmaCellLocation.getNetworkId() + "");
                            } catch (Exception e2) {
                                e = e2;
                                e.printStackTrace();
                                f39703g = aVar.m33216e();
                                return f39703g;
                            }
                        } else if (telephonyManager.getPhoneType() == 1) {
                            try {
                                GsmCellLocation gsmCellLocation = (GsmCellLocation) telephonyManager.getCellLocation();
                                if (gsmCellLocation != null) {
                                    aVar.m33223a(gsmCellLocation.getCid() + "");
                                    aVar.m33221b(gsmCellLocation.getLac() + "");
                                }
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                                f39703g = aVar.m33216e();
                                return f39703g;
                            }
                        }
                    }
                    f39703g = aVar.m33216e();
                }
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return f39703g;
    }
}
