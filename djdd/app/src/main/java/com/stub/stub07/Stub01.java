package com.stub.stub07;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class Stub01 extends BroadcastReceiver {
    public static final int NETWORK_STATUS_MOBILE = 2;
    public static final int NETWORK_STATUS_NOT_CONNECTED = 0;
    public static final int NETWORK_STATUS_WIFI = 1;
    public static final int TYPE_MOBILE = 2;
    public static final int TYPE_NOT_CONNECTED = 0;
    public static final int TYPE_WIFI = 1;
    private static final int mJC = 16;
    private int lastStatus = 0;
    private static boolean isFirst = true;
    private static Stub01 mInstance = new Stub01();
    private static String JG_REPORT_REASON_CONN_CHANGE = m5150("\u1ca7").intern();
    private static final Handler handler = new Handler();
    private static final StubMessage MESSAGE = new StubMessage(null);

    /* renamed from: com.stub.stub07.Stub01$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ًٌٍَُُُِِّّّْٖٟٟٜٟٗٚٚٝٚٚٓٔٓ٘٘ٔٚٓٓٛ٘٘ٗٔٔٔ  reason: not valid java name and contains not printable characters */
        private static int m5152(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 536715480;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍٍَُُُِّْٖٖٜٟٜٖٕٕٞٛٗٝٝٞٔٗٚٙٓٛ٘٘ٔٓٓ  reason: not valid java name and contains not printable characters */
        private static String m5153(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35951));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 34280));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43074));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    public static native void mark1(String str);

    /* renamed from: ًٌٌٍٍٍَُُُُُُِّّّّْٖٖٕٕٜٕٔٔٝٔٔٛٞٗٙٚٗٞٓٛٓ  reason: not valid java name and contains not printable characters */
    private static String m5150(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7314));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63298));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18048));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌُُُِِّّْْْْٕٜٖٟٟٖٕ٘ٛٔٔٙٞ٘ٚٙٝٙٔٚٚٛٗٓ٘ٓ  reason: not valid java name and contains not printable characters */
    private static int m5151(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-756235021);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static Stub01 getInstance() {
        if (mInstance != null) {
            return mInstance;
        }
        mInstance = new Stub01();
        return mInstance;
    }

    private static int getConnectivityStatus(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(m5150("ᳱ\uf72d䛮ﾑ\u1cf7\uf721䛴ﾖ᳤\uf72b䛴ﾆ").intern())).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            if (activeNetworkInfo.getType() == 1) {
                return 1;
            }
            if (activeNetworkInfo.getType() == 0) {
                return 2;
            }
        }
        return 0;
    }

    private static int getConnectivityStatusString(Context context) {
        int connectivityStatus = getConnectivityStatus(context);
        if (connectivityStatus == 1) {
            return 1;
        }
        if (connectivityStatus == 2 || connectivityStatus == 0) {
            return 2;
        }
        return connectivityStatus == 0 ? 0 : 0;
    }

    public void handleException(Thread thread, Throwable th, boolean z, int i2) {
        try {
            Class<?> cls = Class.forName(m5150("ᳱ\uf72d䛭\uffd1᳣\uf72b䛨ﾐ\u1cfd\uf76c䛢ﾊᳵ\uf730䛥ﾏ\u1cfd\uf730䛴\uffd1᳑\uf730䛡ﾌ\u1cfa\uf710䛥ﾏ\u1cfd\uf730䛴").intern());
            Class<?> cls2 = Class.forName(m5150("ᳱ\uf72d䛭\uffd1᳣\uf72b䛨ﾐ\u1cfd\uf76c䛢ﾊᳵ\uf730䛥ﾏ\u1cfd\uf730䛴\uffd1\u1cf8\uf723䛶ﾞᳱ\uf730䛡ﾌ\u1cfa\uf76c䛅ﾇᳱ\uf727䛰ﾋ\u1cfb\uf72d䛮ﾷᳳ\uf72c䛤ﾓ\u1cf7\uf710䛥ﾏ\u1cfd\uf730䛴ﾚ᳠").intern());
            Object invoke = cls.getDeclaredMethod(m5150("ᳵ\uf727䛴ﾺᳪ\uf721䛥ﾏ᳦\uf72b䛯ﾑ᳚\uf723䛮ﾛ\u1cfe\uf727䛲ﾶ\u1cfc\uf731䛴ﾞ\u1cfc\uf721䛥").intern(), new Class[0]).invoke(null, new Object[0]);
            if (invoke != null) {
                cls2.getDeclaredMethod(m5150("᳧\uf72c䛣ﾞ᳧\uf725䛨ﾋ᳗\uf73a䛣ﾚ᳢\uf736䛩ﾐ\u1cfc").intern(), Thread.class, Throwable.class, Boolean.TYPE, Integer.TYPE).invoke(invoke, thread, th, Boolean.valueOf(z), Integer.valueOf(i2));
            }
        } catch (Exception e2) {
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (isFirst) {
            isFirst = false;
            return;
        }
        try {
            int connectivityStatusString = getConnectivityStatusString(context);
            if (m5150("ᳳ\uf72c䛤ﾍ\u1cfd\uf72b䛤\uffd1\u1cfc\uf727䛴\uffd1ᳱ\uf72d䛮ﾑ\u1cbc\uf701䛏ﾱ᳜\uf707䛃ﾫ᳛\uf714䛉ﾫ\u1ccb\uf71d䛃ﾷ᳓\uf70c䛇ﾺ").intern().equals(intent.getAction())) {
                if (this.lastStatus != connectivityStatusString) {
                    if (connectivityStatusString == 0) {
                        handler.postDelayed(MESSAGE, 500L);
                    } else if (connectivityStatusString == 2) {
                        handler.postDelayed(MESSAGE, 500L);
                    } else if (connectivityStatusString == 1) {
                        handler.postDelayed(MESSAGE, 500L);
                    }
                }
                this.lastStatus = connectivityStatusString;
            }
        } catch (Throwable th) {
            handleException(Thread.currentThread(), th, true, 16);
        }
    }

    /* loaded from: classes.dex */
    private static class StubMessage implements Runnable {
        /* renamed from: ًٌٌٍٍٍَََُُُِّّّّْْٕٕٕٖٟٜٜٕٟٙٓٚٛٚٚٚٛٚٞ٘٘  reason: not valid java name and contains not printable characters */
        private static int m5154(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 189196973;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌٌٍٍٍَِِِّْْْٜٕٖٖٖٟٖٕٟٜٗٙٗٛٝٔٙٗٚٛٓٙٚ  reason: not valid java name and contains not printable characters */
        private static String m5155(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 64600));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 39780));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11915));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        private StubMessage() {
        }

        /* synthetic */ StubMessage(AnonymousClass1 r1) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            Stub01.mark1(Stub01.JG_REPORT_REASON_CONN_CHANGE);
        }
    }
}
