package com.github.mjdev.libaums.g;

import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.os.Build;
import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: UsbCommunicationFactory.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5299a = "d";

    /* renamed from: b  reason: collision with root package name */
    private static a f5300b = a.DEVICE_CONNECTION_SYNC;

    /* compiled from: UsbCommunicationFactory.java */
    /* loaded from: classes.dex */
    public enum a {
        USB_REQUEST_ASYNC,
        DEVICE_CONNECTION_SYNC;

        /* renamed from: ًٌُُُِِِّْْٖٖٟٟٖٜٜٜٓٔٗٞٛٓٚٙٚٞٗٓٝ٘ٚ٘ٛٞٚٗٙ  reason: not valid java name and contains not printable characters */
        private static String m4321(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23427));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 22720));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10743));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٌٍَََُُُِّّْْْٖٜٟٕٖٖٜٚٛ٘ٚ٘٘ٓٞٔٚ٘ٝٞٝٞٗ  reason: not valid java name and contains not printable characters */
        private static int m4322(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-5335880);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    public static c a(UsbDeviceConnection usbDeviceConnection, UsbEndpoint usbEndpoint, UsbEndpoint usbEndpoint2) {
        if (f5300b != a.DEVICE_CONNECTION_SYNC) {
            return new e(usbDeviceConnection, usbEndpoint, usbEndpoint2);
        }
        if (Build.VERSION.SDK_INT >= 18) {
            return new b(usbDeviceConnection, usbEndpoint, usbEndpoint2);
        }
        Log.i(f5299a, m4319("㩃\ue271㎃ﾑ㩑\ue222㎝ﾐ㩄\ue269㎋ﾍ㩙\ue277㎄ﾛ㨖\ue277㎙ﾝ㨖\ue261㎅ﾒ㩛\ue277㎄ﾖ㩕\ue263㎞ﾖ㩙\ue26c").intern());
        return new com.github.mjdev.libaums.g.a(usbDeviceConnection, usbEndpoint, usbEndpoint2);
    }

    /* renamed from: ًًٍٍٍٍٍَُِِّّّْٟٜٖٟٟٕٓٚٚٗٛٝ٘ٙٞٚٞٝٞٓٙٗٛٛ٘  reason: not valid java name and contains not printable characters */
    private static String m4319(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14902));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57858));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13290));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍٍَُُِْْْْٟٕٕٜٜٜٕٟٖٙٓٗٓٛٗٔٓ٘ٛ٘ٞٓٞٓٚٓ٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m4320(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 442468808;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(a aVar) {
        f5300b = aVar;
    }
}
