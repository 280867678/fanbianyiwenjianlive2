package com.bytedance.sdk.openadsdk.multipro.aidl.b;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: FullScreenVideoListenerImpl.java */
/* loaded from: classes.dex */
public class c extends IFullScreenVideoAdInteractionListener.Stub {

    /* renamed from: a  reason: collision with root package name */
    private TTFullScreenVideoAd.FullScreenVideoAdInteractionListener f3395a;

    /* renamed from: b  reason: collision with root package name */
    private Handler f3396b = new Handler(Looper.getMainLooper());

    public c(TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener) {
        this.f3395a = fullScreenVideoAdInteractionListener;
    }

    private Handler b() {
        Handler handler = this.f3396b;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.f3396b = handler2;
        return handler2;
    }

    /* renamed from: ًٍَََُُِِْٕٟٖٕٕٟٜٟٟٖٕٞٙٙٔٞٚٞٚٞٔٗٔ٘ٗٔٚٙٞٙ  reason: not valid java name and contains not printable characters */
    private static int m2331(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1404678730;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًَُِِِّّّْٜٜٖٜٕٖٕٕٖٟٙ٘ٗٞٝٛٝٗٛٙٓٝٝٝٛٔٓ٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m2332(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59813));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 23853));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 35557));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdClose() throws RemoteException {
        b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.c.3
            /* renamed from: ًًٌٌٌٍٍََُِِّّّّْْٕٕٕٕٟٖٕٟٓٓٙٓٗٝ٘٘ٔٞٝٔٗ٘  reason: not valid java name and contains not printable characters */
            private static int m2337(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1866678582;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٍََََُُِّّْْٟٖٟٟٕٖٜٕٕٟٕٜٝٛٞٔٚٗ٘ٞٙٓ٘ٚٙٔ  reason: not valid java name and contains not printable characters */
            private static String m2338(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 50117));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 30214));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 40775));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f3395a != null) {
                    c.this.f3395a.onAdClose();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdShow() throws RemoteException {
        b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.c.1
            /* renamed from: ٌٌٌٌٍٍََُُُُُّّْٕٖٜٜٟٔٔٛ٘ٝٙٝٛٔٔ٘ٔٞٗ٘ٓٝٞٗ  reason: not valid java name and contains not printable characters */
            private static int m2333(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1696332413);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٌٍٍٍَََََُِِّّْْٕٟٜٕٟٕٕٖٟٖ٘ٓٔٓٓٓٓٗٞ  reason: not valid java name and contains not printable characters */
            private static String m2334(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 45444));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 56394));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 9861));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f3395a != null) {
                    c.this.f3395a.onAdShow();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.c.2
            /* renamed from: ًًٍٍََُِّّّّْٕٜٕٜٕٖٟٕٝٞٙٔٝٔٚٝٛٞٔٗٛٞٞٓٗٗٗ  reason: not valid java name and contains not printable characters */
            private static int m2335(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1667760244);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍَُُِِّْٖٟٜٜٖٕٜٖٖٝٛٓٚ٘ٗٗٚٗٛٚٛٙٚٔٗٞٓ  reason: not valid java name and contains not printable characters */
            private static String m2336(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 47124));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 15224));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 62480));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f3395a != null) {
                    c.this.f3395a.onAdVideoBarClick();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onDestroy() throws RemoteException {
        a();
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onSkippedVideo() throws RemoteException {
        b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.c.5
            /* renamed from: ًًٌٌٍٍَُِِّّّْْٜٖٖٟٖٟٜٔٓٞٗٙٝٛ٘ٚٗٙٔ٘ٙٙٝ٘٘  reason: not valid java name and contains not printable characters */
            private static String m2341(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 39573));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 46148));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 29963));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٌِِِّْْٖٖٟٕٕٖٜٗٙٞٙٛٞٞ٘ٙ٘ٔٔٓٞٛٛٝٚٝٞٚ  reason: not valid java name and contains not printable characters */
            private static int m2342(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1801039570;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f3395a != null) {
                    c.this.f3395a.onSkippedVideo();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onVideoComplete() throws RemoteException {
        b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.c.4
            /* renamed from: ًٍَََّّٕٜٜٖٕٟٞٚ٘٘٘٘ٓٝ٘ٞٛٞٝٚٙٛٗٔٙ٘ٞٞٓٔٔٗٓ  reason: not valid java name and contains not printable characters */
            private static String m2339(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 58635));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 1695));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 29509));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٌٍٍٍَََُُُّّّْْٖٕٕٟٟٕٜٟٖ٘ٞٙٝ٘ٚ٘ٓٝٗٝٝٔ  reason: not valid java name and contains not printable characters */
            private static int m2340(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1530112174);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f3395a != null) {
                    c.this.f3395a.onVideoComplete();
                }
            }
        });
    }

    private void a() {
        this.f3395a = null;
        this.f3396b = null;
    }
}
