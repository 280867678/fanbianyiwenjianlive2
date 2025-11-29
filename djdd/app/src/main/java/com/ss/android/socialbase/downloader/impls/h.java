package com.ss.android.socialbase.downloader.impls;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.DownloadService;
import com.ss.android.socialbase.downloader.downloader.a;

/* compiled from: DefaultDownloadServiceHandler.java */
/* loaded from: classes.dex */
public class h extends a {

    /* renamed from: e  reason: collision with root package name */
    private static final String f6018e = "h";

    /* renamed from: ًٌٌٌٍٍٍََُّّّْْٟٕٖٟٕٖٜٓٗٓٗٞٗٙٞٛٗٔٚٗٗٚٞٓٔ  reason: not valid java name and contains not printable characters */
    private static String m5114(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56503));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 33477));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21506));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍٍٍََُُُِِِِّّْْْٖٟٝٚٔٞٓٛ٘ٗٙٝٓٝٛٙٞٙٝ  reason: not valid java name and contains not printable characters */
    private static int m5115(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1595957230);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a
    public void a(Context context, ServiceConnection serviceConnection) {
        try {
            context.startService(new Intent(context, DownloadService.class));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public void a(Intent intent, int i2, int i3) {
        if (d.k.a.d.a.e.a.a()) {
            d.k.a.d.a.e.a.b(f6018e, m5114("\udcd8芫呑ﾋ\udcd6芷呶ﾼ\udcd8芨呯ﾞ\udcd9芡").intern());
        }
        this.f5862c = true;
        b();
    }
}
