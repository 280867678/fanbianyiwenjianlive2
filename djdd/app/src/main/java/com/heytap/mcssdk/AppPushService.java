package com.heytap.mcssdk;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.heytap.mcssdk.h.a;
import com.heytap.mcssdk.n.b;
import com.heytap.mcssdk.n.h;
import com.heytap.mcssdk.o.e;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

/* loaded from: classes.dex */
public class AppPushService extends Service implements a {
    /* renamed from: ًًًٌٌٍٍَُُُّْْْٜٟٟٟٜٕٟٔٙٓٞٗٓٗٚٝٓ٘ٔٓٛٙٔٔٝ  reason: not valid java name and contains not printable characters */
    private static String m4325(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29747));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5589));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10600));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٍٍَََُِّّّّّْٟٕٖٜٕٜٖٚ٘ٙٙٓٙٗٚٙٓٚٙٚٙٓٞٙ  reason: not valid java name and contains not printable characters */
    private static int m4326(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-675995803);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.heytap.mcssdk.h.a
    public void a(Context context, com.heytap.mcssdk.n.a aVar) {
    }

    @Override // com.heytap.mcssdk.h.a
    public void a(Context context, b bVar) {
        e.a(m4325("瑞ᖶ⤛ﾌ瑗ᖾ⥅ﾏ瑁ᖺ⤋ﾚ瑀ᖦ⤥ﾚ瑀ᖦ⤉ﾘ瑖ᗯ").intern() + bVar.g());
        b.a(StubApp.getOrigApplicationContext(getApplicationContext()), bVar, a.w());
    }

    @Override // com.heytap.mcssdk.h.a
    public void a(Context context, h hVar) {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        b.a(StubApp.getOrigApplicationContext(getApplicationContext()), intent, this);
        return super.onStartCommand(intent, i2, i3);
    }
}
