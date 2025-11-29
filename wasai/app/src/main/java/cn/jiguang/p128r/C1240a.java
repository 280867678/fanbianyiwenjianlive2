package cn.jiguang.p128r;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import cn.jiguang.p085ar.C0972a;
import com.tencent.openqq.protocol.imsdk.im_common;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import java.lang.reflect.Field;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: cn.jiguang.r.a */
/* loaded from: classes.dex */
public class C1240a {
    /* renamed from: a */
    public static int m19046a(BluetoothDevice bluetoothDevice) {
        BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
        if (bluetoothClass != null) {
            int majorDeviceClass = bluetoothClass.getMajorDeviceClass();
            if (majorDeviceClass == 256) {
                return 1;
            }
            if (majorDeviceClass == 512) {
                return 2;
            }
            if (majorDeviceClass == 1280) {
                return 3;
            }
            if (majorDeviceClass == 1536) {
                return 4;
            }
            if (majorDeviceClass == 1792) {
                return 5;
            }
            if (majorDeviceClass == 2048) {
                return 6;
            }
            if (majorDeviceClass == 2304) {
                return 7;
            }
        }
        if (bluetoothClass != null) {
            if (m19047a(bluetoothClass, 0)) {
                return 8;
            }
            if (m19047a(bluetoothClass, 1) || m19047a(bluetoothClass, 6)) {
                return 9;
            }
            if (m19047a(bluetoothClass, 2)) {
                return 10;
            }
            if (m19047a(bluetoothClass, 3)) {
                return 11;
            }
            if (m19047a(bluetoothClass, 4) || m19047a(bluetoothClass, 5)) {
                return 12;
            }
        }
        return bluetoothClass.getDeviceClass();
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public static String m19045a(Context context) {
        String str = "02:00:00:00:00:00";
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (Build.VERSION.SDK_INT < 23 || Build.VERSION.SDK_INT > 26) {
                str = defaultAdapter.getAddress();
            } else {
                Field declaredField = defaultAdapter.getClass().getDeclaredField("mService");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(defaultAdapter);
                if (obj != null) {
                    str = (String) obj.getClass().getMethod("getAddress", new Class[0]).invoke(obj, new Object[0]);
                }
            }
        } catch (Throwable th) {
            C0972a.m20675e("JBtHelper", "get bt ma fail. error is " + th.getMessage());
        }
        return str;
    }

    /* renamed from: a */
    public static boolean m19047a(BluetoothClass bluetoothClass, int i) {
        int deviceClass;
        int deviceClass2;
        int deviceClass3;
        if (i == 1) {
            return bluetoothClass.hasService(NTLMConstants.FLAG_TARGET_TYPE_SHARE) || (deviceClass3 = bluetoothClass.getDeviceClass()) == 1044 || deviceClass3 == 1048 || deviceClass3 == 1056 || deviceClass3 == 1064;
        }
        if (i == 6) {
            return bluetoothClass.hasService(NTLMConstants.FLAG_NEGOTIATE_NTLM2) || (deviceClass2 = bluetoothClass.getDeviceClass()) == 1060 || deviceClass2 == 1064 || deviceClass2 == 1068;
        }
        if (i == 0) {
            return bluetoothClass.hasService(NTLMConstants.FLAG_TARGET_TYPE_SHARE) || (deviceClass = bluetoothClass.getDeviceClass()) == 1028 || deviceClass == 1032 || deviceClass == 1056;
        }
        if (i == 2) {
            if (bluetoothClass.hasService(NTLMConstants.FLAG_UNIDENTIFIED_4)) {
                return true;
            }
            switch (bluetoothClass.getDeviceClass()) {
                case 256:
                case MessageInfo.MSG_TYPE_GROUP_QUITE /* 260 */:
                case 264:
                case 268:
                case 272:
                case 276:
                case 280:
                case 512:
                case im_common.GRP_PUBGROUP /* 516 */:
                case im_common.BU_FRIEND /* 520 */:
                case 524:
                case 528:
                case 532:
                    return true;
                default:
                    return false;
            }
        } else if (i == 3) {
            return (bluetoothClass.getDeviceClass() & 1280) == 1280;
        } else {
            if (i == 4 || i == 5) {
                return bluetoothClass.hasService(131072) || (bluetoothClass.getDeviceClass() & 768) == 768;
            }
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m19044b(Context context) {
        LocationManager locationManager;
        boolean z;
        try {
            locationManager = (LocationManager) context.getSystemService("location");
        } catch (Throwable unused) {
        }
        if (!locationManager.isProviderEnabled("gps") && !locationManager.isProviderEnabled("passive")) {
            z = false;
            return !z || locationManager.isProviderEnabled("network");
        }
        z = true;
        if (!z) {
        }
    }
}
