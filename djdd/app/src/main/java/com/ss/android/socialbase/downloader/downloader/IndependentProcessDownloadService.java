package com.ss.android.socialbase.downloader.downloader;

import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class IndependentProcessDownloadService extends DownloadService {

    /* renamed from: c  reason: collision with root package name */
    private static final String f5858c = IndependentProcessDownloadService.class.getSimpleName();

    static {
        StubApp.interface11(5981);
    }

    /* renamed from: ًٌٍٍَََُُُِِِّّْْٖٜٟٜٖٖٜ٘ٞٔٛٙٚٔٞٞٙٝٗٛٔٓٚ  reason: not valid java name and contains not printable characters */
    private static String m4998(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25710));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19590));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44762));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍََُُُّّّْْْْٕٖٟٜٟٕٕٕٕٜٜٜٟٜٗ٘ٝٙٚٝٛٚ  reason: not valid java name and contains not printable characters */
    private static int m4999(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1223120102);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.DownloadService, android.app.Service
    public void onCreate() {
        super.onCreate();
        b.a(this);
        this.f5853a = b.r();
        this.f5853a.a(new WeakReference(this));
    }
}
