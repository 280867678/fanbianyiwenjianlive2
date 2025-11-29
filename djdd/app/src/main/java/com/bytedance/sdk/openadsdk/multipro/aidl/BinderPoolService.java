package com.bytedance.sdk.openadsdk.multipro.aidl;

import a.b.a.h0;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.b;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.c;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.d;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.e;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.f;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class BinderPoolService extends Service {

    /* renamed from: a  reason: collision with root package name */
    private Binder f3364a = new a();

    /* loaded from: classes.dex */
    public static class a extends IBinderPool.Stub {
        /* renamed from: ًٌٍٍََُِِّّّْٜٜٜٜٖٓٛٞٝٛٚ٘ٔٞٚٛٓٗٞٓٝٞٓٞٝٛٓ  reason: not valid java name and contains not printable characters */
        private static int m2299(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1606138816);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٍََِّّّْٟٖٟٖٖٜٜٖٖٓ٘ٛٗٝٚ٘٘ٙٝ٘ٛٚٔٚٛٚٗ  reason: not valid java name and contains not printable characters */
        private static String m2300(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 2086));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43423));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 49040));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.bytedance.sdk.openadsdk.IBinderPool
        public IBinder queryBinder(int i2) throws RemoteException {
            s.c(m2300("\u086b\ua9ea뿼ﾋࡏꧏ뿢ﾐࡅ\ua9fa뿣ﾌ").intern(), m2300("ࡗ\ua9ea뿵ﾍ\u085f\ua9dd뿹ﾑࡂ\ua9fa뿢\uffd1ࠈꦱ뾾\uffd1ࠈꦱ뾾\uffd1ࠈꦱ뿲ﾖࡈ\ua9fb뿵ﾍ\u0865\ua9f0뿴ﾚࠛ").intern() + i2);
            if (i2 == 0) {
                return f.a();
            }
            if (i2 == 1) {
                return e.a();
            }
            if (i2 == 2) {
                return c.a();
            }
            if (i2 == 3) {
                return b.a();
            }
            if (i2 != 4) {
                return null;
            }
            return d.a();
        }
    }

    /* renamed from: ًًًٍٍٍََِّّّْٕٜٟٟٖٜٜٟٖٟٛٚٞٓٔٗٗٙٗٞٝ٘ٞٚٔٔ٘  reason: not valid java name and contains not printable characters */
    private static String m2297(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17796));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8545));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 65416));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌََُِّْْْٖٕٖٜٕٜٖٜٟٕٗ٘ٓٗٛ٘ٓٔٛٙٔٗٚٝٙٞٛٔ٘  reason: not valid java name and contains not printable characters */
    private static int m2298(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-5007290);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.Service
    @h0
    public IBinder onBind(Intent intent) {
        s.b(m2297("䗉℔￤ﾋ䗭ℱ\ufffaﾐ䗧℄\ufffbﾌ").intern(), m2297("䗆℈￦ﾛ䗡ℓ\uffd8ﾐ䗫ℍￛﾚ䗶℗￡ﾜ䗡⅁\uffe7ﾑ䗆℈￦ﾛ䖤⅀ﾨ").intern());
        return this.f3364a;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        s.b(m2297("䗉℔￤ﾋ䗭ℱ\ufffaﾐ䗧℄\ufffbﾌ").intern(), m2297("䗆℈￦ﾛ䗡ℓ\uffd8ﾐ䗫ℍￛﾚ䗶℗￡ﾜ䗡⅁￠ﾞ䗷⅁￪ﾚ䗡ℏﾨﾜ䗶℄￩ﾋ䗡℅ﾨ\uffde䖤").intern());
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        s.b(m2297("䗉℔￤ﾋ䗭ℱ\ufffaﾐ䗧℄\ufffbﾌ").intern(), m2297("䗆℈￦ﾛ䗡ℓ\uffd8ﾐ䗫ℍￛﾚ䗶℗￡ﾜ䗡⅁￡ﾌ䖤℅￭ﾌ䗰ℓ\uffe7ﾆ䖤⅀ﾨ").intern());
    }
}
