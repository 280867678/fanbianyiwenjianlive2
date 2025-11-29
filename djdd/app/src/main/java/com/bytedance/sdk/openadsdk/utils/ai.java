package com.bytedance.sdk.openadsdk.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.WeakReference;

/* compiled from: WeakHandler.java */
/* loaded from: classes.dex */
public class ai extends Handler {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<a> f3495a;

    /* compiled from: WeakHandler.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًًٌٍٍََُِِْٖٕٟٖٕٜٖٟٖٕٖٟٖٖٟ٘ٗٔٝٙٓ٘ٝ٘ٔٚٝ  reason: not valid java name and contains not printable characters */
        private static String m2433(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54491));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11842));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 13752));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌٍََََُُّّْْْْْٕٖٟٕٕٟٞٔٓٗٔٞٓٔٛ٘ٛٝٙٙ  reason: not valid java name and contains not printable characters */
        private static int m2434(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-803477781);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(Message message);
    }

    public ai(a aVar) {
        this.f3495a = new WeakReference<>(aVar);
    }

    /* renamed from: ًًٍٍٍٍَُُِِّّْْٖٖٕٜٕٜٜٖٖٜٕٟٛٙٗٓٚٛ٘٘ٗٙٛٝٗ  reason: not valid java name and contains not printable characters */
    private static String m2431(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42229));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19237));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15916));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌَََِِّّّْْْٜٖٕٖٕٜٕٕٓٔٙٔٚٙٔٚٛ٘٘ٓٙٝٝٓٔ  reason: not valid java name and contains not printable characters */
    private static int m2432(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2132290995);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar = this.f3495a.get();
        if (aVar != null && message != null) {
            aVar.a(message);
        }
    }

    public ai(Looper looper, a aVar) {
        super(looper);
        this.f3495a = new WeakReference<>(aVar);
    }
}
