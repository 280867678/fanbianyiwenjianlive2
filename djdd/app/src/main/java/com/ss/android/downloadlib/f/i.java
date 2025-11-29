package com.ss.android.downloadlib.f;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.WeakReference;

/* compiled from: WeakHandler.java */
/* loaded from: classes.dex */
public class i extends Handler {

    /* renamed from: a  reason: collision with root package name */
    WeakReference<a> f5744a;

    /* compiled from: WeakHandler.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًٌٌٍٍََََُُِّّٟٖٟٖٟٖٕٖٖٚٞٓٝٞ٘ٛٞٓ٘ٗٚٔٝٚ  reason: not valid java name and contains not printable characters */
        private static int m4862(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2027468373);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍُُِِّّٕٖٕٕٖٜٟٖٟٖٖٜٛٔٚٓٚٙٚٝٓٞٔ٘ٚٗٗٝ  reason: not valid java name and contains not printable characters */
        private static String m4863(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46650));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40320));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32784));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(Message message);
    }

    public i(Looper looper, a aVar) {
        super(looper);
        this.f5744a = new WeakReference<>(aVar);
    }

    /* renamed from: ًًًٌٍُِِّّْٕٟٜٟٖٜٜٟٕٜٖٕٜٙٙٔٓٛٗٚٚٚٓ٘ٙٞٔٞٓ  reason: not valid java name and contains not printable characters */
    private static int m4860(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1835381886);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٌٍٍٍَُّْْْْْٕٜٟٜٖٜٕٙٙٛٝٚٔ٘ٛٙٓٛ٘ٝٗٗ  reason: not valid java name and contains not printable characters */
    private static String m4861(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57232));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41007));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16251));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar = this.f5744a.get();
        if (aVar != null && message != null) {
            aVar.a(message);
        }
    }
}
