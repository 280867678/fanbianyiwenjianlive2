package com.bytedance.sdk.openadsdk.multipro.aidl.b;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ITTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TTAppDownloadListenerImpl.java */
/* loaded from: classes.dex */
public class e extends ITTAppDownloadListener.Stub {

    /* renamed from: a  reason: collision with root package name */
    private TTAppDownloadListener f3414a;

    /* renamed from: b  reason: collision with root package name */
    private Handler f3415b = new Handler(Looper.getMainLooper());

    public e(TTAppDownloadListener tTAppDownloadListener) {
        this.f3414a = tTAppDownloadListener;
    }

    private Handler b() {
        Handler handler = this.f3415b;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.f3415b = handler2;
        return handler2;
    }

    /* renamed from: ًٌٌٍٍٍٍََُِِّّْْْْٖٜٖٖٟٟٜٜٖٖٙٚ٘ٙٞٙٗٚٔٛ٘٘  reason: not valid java name and contains not printable characters */
    private static String m2359(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13709));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64132));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 7693));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍََُُِِِّّّْْٟٜٟٖٟٝ٘٘ٚٛٙ٘ٚٝٞٔٚٗٓٞ٘ٝٗٝ  reason: not valid java name and contains not printable characters */
    private static int m2360(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2027966109;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.ITTAppDownloadListener
    public void onDownloadActive(final long j2, final long j3, final String str, final String str2) throws RemoteException {
        if (this.f3414a != null) {
            b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.e.2
                /* renamed from: ٌٍَََََََََُُِِِّْْْٕٜٜٜٕٞٛٛ٘ٝٗٝ٘٘ٓٓٓٓٞٚ  reason: not valid java name and contains not printable characters */
                private static String m2363(String str3) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str3.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 19499));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 35498));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 4695));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٌٌٍٍٍََُُِِّْْٟٖٟٟٖٟٜٟٙٚٙٔٓٔ٘ٛٓٞٛٝٞٓٗ  reason: not valid java name and contains not printable characters */
                private static int m2364(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 753867622;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    e.this.f3414a.onDownloadActive(j2, j3, str, str2);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ITTAppDownloadListener
    public void onDownloadFailed(final long j2, final long j3, final String str, final String str2) throws RemoteException {
        if (this.f3414a != null) {
            b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.e.4
                /* renamed from: ٌٍُُُّّّْْْْٟٕٜٕٕٟ٘ٔٗٝ٘ٚٗٗٙٓٗٗٛٛٝٛٚٞٛٝٗٛ  reason: not valid java name and contains not printable characters */
                private static int m2367(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-30662234);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ٌٍٍٍٍٍٍُُّّّّٟٟٖٕٖٜٟٟٟ٘ٓ٘٘ٝٝٔٛٙٔٚٞٛٙٗٓٗٛ  reason: not valid java name and contains not printable characters */
                private static String m2368(String str3) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str3.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 63732));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 44961));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 10252));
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
                    e.this.f3414a.onDownloadFailed(j2, j3, str, str2);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ITTAppDownloadListener
    public void onDownloadFinished(final long j2, final String str, final String str2) throws RemoteException {
        if (this.f3414a != null) {
            b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.e.5
                /* renamed from: ًٌٌٍٍَََُُُِِّّْٜٟٖٖٖٕٛٞٙ٘ٚٙٔٝٝٝٝٞ٘ٓٞٛٙ٘  reason: not valid java name and contains not printable characters */
                private static int m2369(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 693666584;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٌَّّّّْٖٕٟٟٖٟٕٟٖٝٛ٘ٚٚ٘٘٘ٔٚٙٝٚٛٞ٘ٙٗ٘٘ٔٓٔ  reason: not valid java name and contains not printable characters */
                private static String m2370(String str3) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str3.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 50914));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 30524));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 62630));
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
                    e.this.f3414a.onDownloadFinished(j2, str, str2);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ITTAppDownloadListener
    public void onDownloadPaused(final long j2, final long j3, final String str, final String str2) throws RemoteException {
        if (this.f3414a != null) {
            b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.e.3
                /* renamed from: ًٌٍٍُُِِِّّّْْْٕٟٟٟٖٟٟٕٕٖٖٛٗٛٛٔٞٝٚٞٛٔٚٚٓ  reason: not valid java name and contains not printable characters */
                private static String m2365(String str3) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str3.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 59468));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 29660));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 53416));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًٌٌٌٍٍٍُُِِّّّٟٜٖٜٕٕٚٞٚٛ٘ٓٔٛ٘ٛٔٛٛٔٚٚٛٛ  reason: not valid java name and contains not printable characters */
                private static int m2366(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1841835675;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    e.this.f3414a.onDownloadPaused(j2, j3, str, str2);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ITTAppDownloadListener
    public void onIdle() throws RemoteException {
        if (this.f3414a != null) {
            b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.e.1
                /* renamed from: ًًٌٌٌٌٍٍٍَُُِْْْٖٜٟٕٟٖٕ٘ٛٓٞٗٙٝٓٔٗٓ٘ٞٔٗٛٓ  reason: not valid java name and contains not printable characters */
                private static int m2361(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 69597881;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًٌٌٌٌٍَََُُّّْْْْٜٟٖٟ٘ٚٝٛٔٛٗ٘ٙ٘ٚٛ٘ٙٝٝٗ  reason: not valid java name and contains not printable characters */
                private static String m2362(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 22121));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 16924));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 10875));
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
                    e.this.f3414a.onIdle();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ITTAppDownloadListener
    public void onInstalled(final String str, final String str2) throws RemoteException {
        if (this.f3414a != null) {
            b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.e.6
                /* renamed from: ًًًًًًٌٌٍٍٍٍَُُِِْْٜٕٟٟٜٖٛٚٓٝٝ٘ٔٛٓٓٙٗٛٝ٘  reason: not valid java name and contains not printable characters */
                private static String m2371(String str3) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str3.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 46871));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 24583));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 53828));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٍَََِّْْٜٜٟٖٜٜٔٚٚٛٗٞٙٛٛٝٓٛٚٞٙٓٔٔٚٛٝ٘ٓٚ  reason: not valid java name and contains not printable characters */
                private static int m2372(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 913056038;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    e.this.f3414a.onInstalled(str, str2);
                }
            });
        }
    }

    public void a() {
        this.f3414a = null;
        this.f3415b = null;
    }
}
