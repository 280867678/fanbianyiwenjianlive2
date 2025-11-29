package com.yanzhenjie.permission.bridge;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: RequestManager.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    private static d f6127b;

    /* renamed from: a  reason: collision with root package name */
    private final BlockingQueue<a> f6128a = new LinkedBlockingQueue();

    private d() {
        new c(this.f6128a).start();
    }

    public static d a() {
        if (f6127b == null) {
            synchronized (d.class) {
                if (f6127b == null) {
                    f6127b = new d();
                }
            }
        }
        return f6127b;
    }

    /* renamed from: ًًًًًًٌٌٌٍٍٍَََِِْْٖٜٙٚ٘٘ٞٗٙٚٙٙ٘ٔٝٔٓٓٔٔٙ  reason: not valid java name and contains not printable characters */
    private static String m5382(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 32434));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64489));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 51093));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌٌٍََِِّّّّّّْٜٟٖٖٕٞٔٛٗٞٔٔٗٓٚٓٙٞٞٓ  reason: not valid java name and contains not printable characters */
    private static int m5383(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1201035630);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(a aVar) {
        this.f6128a.add(aVar);
    }
}
