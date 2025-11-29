package com.bytedance.sdk.openadsdk.downloadnew.core;

import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ITTDownloadAdapter.java */
/* loaded from: classes.dex */
public interface a {

    /* compiled from: ITTDownloadAdapter.java */
    /* renamed from: com.bytedance.sdk.openadsdk.downloadnew.core.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0070a {
        /* renamed from: ًٍََِّْْْْٖٟٖٕٕٖٖٜٕٕٟٜٜٕٜٕٙٓٓٝٞٓ٘ٚ٘ٝ٘ٓٛٙ  reason: not valid java name and contains not printable characters */
        private static int m2033(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1113687840;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ََََِْْٕٖٕٖٟٕٕٟٖٕٟٕٙٛٙٓٓٝٚٗٙٞٛٙٛٗٔٙٝٛٛٞٞ  reason: not valid java name and contains not printable characters */
        private static String m2034(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 36365));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52365));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 52847));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        boolean a(int i2, k kVar, String str, String str2, Object obj);
    }

    /* renamed from: ًًًٌَُُُُِِِّْْٕٟٜٟٜٕٟٜٜٔٛٛٗٞٔٙ٘ٚٞٚٙٔٚٛٛ  reason: not valid java name and contains not printable characters */
    private static int m2031(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1091975513);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍََََُِِِّّّٖٟٜٕٕٜٜٕٖٜٗٝٚٗٚٚٓٚٓٔٛٙٗٝ  reason: not valid java name and contains not printable characters */
    private static String m2032(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19359));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34413));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19334));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void a();

    void a(int i2, AbstractC0070a aVar);

    void a(Activity activity);

    void a(View view);

    void a(TTAppDownloadListener tTAppDownloadListener);

    void a(TTAppDownloadListener tTAppDownloadListener, boolean z);

    boolean a(boolean z);

    void b();

    boolean b(boolean z);

    void c();

    void d();

    boolean e();

    void f();

    void g();

    void h();

    boolean i();

    boolean j();

    boolean k();
}
