package com.bytedance.sdk.openadsdk.multipro.aidl.b;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ICommonDialogListener;
import com.bytedance.sdk.openadsdk.utils.g;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: CommonDialogListenerImpl.java */
/* loaded from: classes.dex */
public class a extends ICommonDialogListener.Stub {

    /* renamed from: a  reason: collision with root package name */
    private Handler f3385a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    private g.a f3386b;

    public a(g.a aVar) {
        this.f3386b = aVar;
    }

    /* renamed from: ًٌٌٌٌٍُُِّّْٜٟٖٟٕٕٜٖٜٖ٘ٙٝٞٙ٘ٚٛٔٝٔٚٝٛٞٛٛ٘  reason: not valid java name and contains not printable characters */
    private static String m2317(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63544));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54434));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46900));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًًٌٌٌََََُِِّّْٜٜٟٜٕٝٚٗٛٝٝ٘٘ٗ٘ٙٙٛٛ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m2318(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1385863547;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.ICommonDialogListener
    public void onDialogBtnNo() throws RemoteException {
        s.b(m2317("\uf87b퓍띙ﾒ\uf857퓌띰ﾖ\uf859퓎띛ﾘ\uf874퓋띇ﾋ\uf85d퓌띑ﾍ\uf871퓏띄ﾓ").intern(), m2317("\uf87b퓍띙ﾒ\uf857퓌띰ﾖ\uf859퓎띛ﾘ\uf874퓋띇ﾋ\uf85d퓌띑ﾍ\uf871퓏띄ﾓ\uf802풂띛ﾑ\uf87c퓋띕ﾓ\uf857퓅띶ﾋ\uf856퓬띛").intern());
        a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.a.2
            /* renamed from: ًًٌٍٍََُِِِّّٖٟٟٟٖٟٕٕٖٙٚٝٛٛ٘ٚٝٞٝٙٙٛٓٗٔٚٛ  reason: not valid java name and contains not printable characters */
            private static int m2321(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 23205965;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٍٍَِٜٟٖٖٖٕٟٕٜٟٟٖٖٜٕٛٞٓٗٙٓٗٝٙٙٚٚٓٞٙٛٛ٘ٞٔ  reason: not valid java name and contains not printable characters */
            private static String m2322(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 31797));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 9281));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 1553));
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
                if (a.this.f3386b != null) {
                    a.this.f3386b.b();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.ICommonDialogListener
    public void onDialogBtnYes() throws RemoteException {
        s.b(m2317("\uf87b퓍띙ﾒ\uf857퓌띰ﾖ\uf859퓎띛ﾘ\uf874퓋띇ﾋ\uf85d퓌띑ﾍ\uf871퓏띄ﾓ").intern(), m2317("\uf87b퓍띙ﾒ\uf857퓌띰ﾖ\uf859퓎띛ﾘ\uf874퓋띇ﾋ\uf85d퓌띑ﾍ\uf871퓏띄ﾓ\uf802풂띛ﾑ\uf87c퓋띕ﾓ\uf857퓅띶ﾋ\uf856퓻띑ﾌ").intern());
        a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.a.1
            /* renamed from: ًٌٍٍٍٍَُُِِِّّْْٜٜٟٕٟٖٜٕٕٞٗٚٝ٘ٗ٘ٚٙ٘ٞٚٛٗٔ  reason: not valid java name and contains not printable characters */
            private static String m2319(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 48637));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 61216));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 58828));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٍٍٍٍٍٍٍِِِّْْْٜٖٜٜٖ٘ٚٝٚٔٓٛٙٔٝٞٔ٘ٗٗٙٗ  reason: not valid java name and contains not printable characters */
            private static int m2320(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 915233074;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f3386b != null) {
                    a.this.f3386b.a();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.ICommonDialogListener
    public void onDialogCancel() throws RemoteException {
        s.b(m2317("\uf87b퓍띙ﾒ\uf857퓌띰ﾖ\uf859퓎띛ﾘ\uf874퓋띇ﾋ\uf85d퓌띑ﾍ\uf871퓏띄ﾓ").intern(), m2317("\uf87b퓍띙ﾒ\uf857퓌띰ﾖ\uf859퓎띛ﾘ\uf874퓋띇ﾋ\uf85d퓌띑ﾍ\uf871퓏띄ﾓ\uf802풂띛ﾑ\uf87c퓋띕ﾓ\uf857퓅띷ﾞ\uf856퓁띑ﾓ").intern());
        a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.a.3
            /* renamed from: ًًٌٌٌٌٍٍُُِّّّّْْْٜٖٕٖٕٖٖٔٓٞٓٚٝٓٛٔٔ٘ٚٔٗٚ  reason: not valid java name and contains not printable characters */
            private static int m2323(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1933806755;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٍَََُُُِِِِِِْْٕٜٕٜٜٖٕٙٗٝٚٞٝٞٝٓٓٔٛٗ  reason: not valid java name and contains not printable characters */
            private static String m2324(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 6476));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 14398));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 4833));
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
                if (a.this.f3386b != null) {
                    a.this.f3386b.c();
                }
            }
        });
    }

    private void a(Runnable runnable) {
        this.f3385a.post(runnable);
    }
}
