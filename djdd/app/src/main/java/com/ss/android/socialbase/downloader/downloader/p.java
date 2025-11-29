package com.ss.android.socialbase.downloader.downloader;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.DownloadService;
import com.ss.android.socialbase.downloader.f.d;
import java.lang.ref.WeakReference;

/* compiled from: IDownloadServiceHandler.java */
/* loaded from: classes.dex */
public interface p<T extends DownloadService> {
    /* renamed from: ًٌٌََََُُِِّّّّّْْْٕٕٜٜٕٕٕٛٗ٘٘ٚٙ٘ٗ٘ٛٓٓ٘ٓ  reason: not valid java name and contains not printable characters */
    private static String m5046(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5604));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13215));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15689));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍََُُِّّّّٕٖٜٜٖٖٕٕٖٗٞٙٚٞٔٛٝٝٞٝٙٝٝٙٗٔ  reason: not valid java name and contains not printable characters */
    private static int m5047(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 639284376;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    IBinder a(Intent intent);

    void a();

    void a(int i2);

    void a(int i2, Notification notification);

    void a(Intent intent, int i2, int i3);

    void a(o oVar);

    void a(d dVar);

    void a(WeakReference<T> weakReference);

    void a(boolean z);

    void b(d dVar);

    void c();
}
