package com.bytedance.sdk.openadsdk.multipro.aidl.b;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: RewardVideoListenerImpl.java */
/* loaded from: classes.dex */
public class d extends IRewardAdInteractionListener.Stub {

    /* renamed from: a  reason: collision with root package name */
    private TTRewardVideoAd.RewardAdInteractionListener f3402a;

    /* renamed from: b  reason: collision with root package name */
    private Handler f3403b = new Handler(Looper.getMainLooper());

    public d(TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        this.f3402a = rewardAdInteractionListener;
    }

    private Handler b() {
        Handler handler = this.f3403b;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.f3403b = handler2;
        return handler2;
    }

    /* renamed from: ًٌٍَِِْْْْٜٕٜٟٖٖٔٙٔ٘ٙٞٛٙٗ٘ٛٛٛ٘ٝٓٞٞٔٙٝٓٛٗ  reason: not valid java name and contains not printable characters */
    private static String m2343(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50338));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43561));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 56743));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍُُِِّّْٟٟٜٟٜٖٔٛ٘ٔٛ٘ٝٙٝٛ٘ٞٝٔٛٓٔٗٗٔٗ  reason: not valid java name and contains not printable characters */
    private static int m2344(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1131385625);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdClose() throws RemoteException {
        b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.d.3
            /* renamed from: ًًًٍٍٍُُُُُِِِِِّّّٖٖٖٕٖٚٗٛٗٞٙٙ٘٘ٙٝٞٝٛٔٞ  reason: not valid java name and contains not printable characters */
            private static int m2349(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 955395853;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌََِِِِّْْٟٖٖٜٕٜٜٕٕٖٕٕ٘ٓٙ٘ٚٝٚٓٛٓ٘ٚٓٚٞٔ  reason: not valid java name and contains not printable characters */
            private static String m2350(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 63990));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 58408));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 5154));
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
                if (d.this.f3402a != null) {
                    d.this.f3402a.onAdClose();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdShow() throws RemoteException {
        b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.d.1
            /* renamed from: ًٍٍََُِّّّّّْْْْْْْٖٕٟٟٜٟٟٕٔٝٓٝٝٓٞٞٚٗٞٓٔ  reason: not valid java name and contains not printable characters */
            private static String m2345(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 63011));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 4255));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 5573));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًٌٌٌٍٍٍٍٍٍََُِْٕٟٜٜٟٜٕٟ٘ٓٙٗٙٗٓٔٙٛ٘ٝٗٓ  reason: not valid java name and contains not printable characters */
            private static int m2346(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 70249355;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f3402a != null) {
                    d.this.f3402a.onAdShow();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.d.2
            /* renamed from: ٌٌٍٍٍٍٍِِّْْٟٕٕٟٖٖٝٚٚٙٚٚٙٓ٘ٙٝٛٚٔٔٙٓٗٝٙٞٔ  reason: not valid java name and contains not printable characters */
            private static String m2347(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 24242));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 12645));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 9252));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٍٍَِّّّْْٖٕٕٕٟٟٖٗٙٛٝٚ٘٘ٝٙٝٓٗٞ٘ٓٗٙ٘ٙٙٛ  reason: not valid java name and contains not printable characters */
            private static int m2348(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 92409086;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f3402a != null) {
                    d.this.f3402a.onAdVideoBarClick();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onDestroy() throws RemoteException {
        a();
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onRewardVerify(final boolean z, final int i2, final String str) throws RemoteException {
        b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.d.7
            /* renamed from: ًٌٌٌٌٌٌٌٍٍََُِِّّْٟٕٟٟٕ٘ٓٙٙٗٚٔٔٞٚٛٝٗٚٔٙٗ  reason: not valid java name and contains not printable characters */
            private static int m2357(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ 859762852;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٌٌٌٍٍٍَََِِٖٟٜٟٖٖٙٝ٘ٔ٘٘ٛٚ٘ٗٔٛٙٔٔٔٚ٘ٞٞٙٓ  reason: not valid java name and contains not printable characters */
            private static String m2358(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 26187));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 30305));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 25743));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f3402a != null) {
                    d.this.f3402a.onRewardVerify(z, i2, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onSkippedVideo() throws RemoteException {
        b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.d.6
            /* renamed from: ًًًًٍُُِِّْْْْْٕٕٟٜٖٟٖٕٛٛٓٗٗ٘ٚٗ٘ٓ٘ٓ٘ٗٞٙ٘  reason: not valid java name and contains not printable characters */
            private static String m2355(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 56508));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 6598));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 7353));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٌٌَُُِِّّّّْْْْٜٟٖٜٜٕٜٟٜ٘ٗٚٙٓٝٚٞٓٗٚٙٔ  reason: not valid java name and contains not printable characters */
            private static int m2356(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 751814863;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f3402a != null) {
                    d.this.f3402a.onSkippedVideo();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onVideoComplete() throws RemoteException {
        b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.d.4
            /* renamed from: ًٌٌٌٍٍٍٍَََُُِِّْٕٜٜٜٕٟٜٟٛٚٛٙٞٔٓٓٙٛٞٝٙ٘٘  reason: not valid java name and contains not printable characters */
            private static String m2351(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 54947));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 16519));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 28687));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٍٍٍٍٍَََُِِِّْْٟٜٖٜٟٖٖٜٟٓٓٓٛٛٗٛٛٝ٘ٔٓٗٔ  reason: not valid java name and contains not printable characters */
            private static int m2352(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1269766740);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f3402a != null) {
                    d.this.f3402a.onVideoComplete();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onVideoError() throws RemoteException {
        b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.d.5
            /* renamed from: ًٍٍََُِِِّّّْْٟٕٖٜٟٟٖٖٜٜٛٓ٘ٞ٘ٚٙٛ٘٘٘ٗٔٗٗٓ  reason: not valid java name and contains not printable characters */
            private static String m2353(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 13260));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 31071));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 49659));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٍٍَُّّْْٕٟٜٟٕٟٕٕٜٕٙٚٞٛٞٛٛٓٓٓٙٝٔٛٝٛٞٛٚ  reason: not valid java name and contains not printable characters */
            private static int m2354(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-779393585);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f3402a != null) {
                    d.this.f3402a.onVideoError();
                }
            }
        });
    }

    private void a() {
        this.f3402a = null;
        this.f3403b = null;
    }
}
