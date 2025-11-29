package com.bytedance.sdk.openadsdk.multipro.aidl.b;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import com.bytedance.sdk.openadsdk.utils.h;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: CommonPermissionListenerImpl.java */
/* loaded from: classes.dex */
public class b extends ICommonPermissionListener.Stub {

    /* renamed from: a  reason: collision with root package name */
    private Handler f3390a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    private h.a f3391b;

    public b(h.a aVar) {
        this.f3391b = aVar;
    }

    /* renamed from: ٍٍٍٍَُُُِّّّّْْٖٟٖٜٕٓ٘٘ٔٛٚٞٛ٘ٛٝٝٛٙٙٗٙٞٔٙ  reason: not valid java name and contains not printable characters */
    private static String m2325(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48595));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61090));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57778));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌَُُُّْٖٟٟٜٜٖٕٕٟٜٝٝٔٛٗٗٝٛٛٚٝٔٞٔٞٙٝ٘ٓ  reason: not valid java name and contains not printable characters */
    private static int m2326(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1187007339);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.ICommonPermissionListener
    public void onDenied(final String str) throws RemoteException {
        a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.b.2
            /* renamed from: ًٌٍٍَُِّّْْْْٖٜٟٟٕٕٟٟٜٓٛٙٙٗٞٝٗٔٓٛٙٙٚٔ٘ٚٗ  reason: not valid java name and contains not printable characters */
            private static int m2329(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 24717347;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌَُُُُُْٖٜٟٜٟٕٖٜٖٜٕٓٙٝٛٙ٘ٗٚٗٝٞٓٗٝٔٛٚ  reason: not valid java name and contains not printable characters */
            private static String m2330(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 4955));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 25094));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 53948));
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
                if (b.this.f3391b != null) {
                    b.this.f3391b.a(str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.ICommonPermissionListener
    public void onGranted() throws RemoteException {
        a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.b.1
            /* renamed from: ًًًٌٌََََُُُُِِِّْْٜٖٜٟٕٖٜٝٛٗٚ٘ٚٗٞ٘ٔٝٛٗٓ  reason: not valid java name and contains not printable characters */
            private static int m2327(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1667819673);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٍََُُِّّْٖٜٟٜٜٕٜٖٕٕٟٟٓٞٗٓٙٚٙٙٓٗٞٞٛٛٓٚ  reason: not valid java name and contains not printable characters */
            private static String m2328(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 59445));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 54020));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 14219));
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
                if (b.this.f3391b != null) {
                    b.this.f3391b.a();
                }
            }
        });
    }

    private void a(Runnable runnable) {
        if (this.f3390a == null) {
            this.f3390a = new Handler(Looper.getMainLooper());
        }
        this.f3390a.post(runnable);
    }
}
