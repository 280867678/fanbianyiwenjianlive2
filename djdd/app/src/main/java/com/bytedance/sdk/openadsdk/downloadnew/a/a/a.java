package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.h;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.WeakReference;

/* compiled from: LibAppStatus.java */
/* loaded from: classes.dex */
public class a implements d.k.a.a.a.a.a {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f2947a;

    public a(Context context) {
        this.f2947a = new WeakReference<>(context);
    }

    /* renamed from: ًٌٌٌٍَُُُِِِّّّّْْٟٕٟٜٕٛٚٗٙٗٙٛٚٓٝٝ٘ٔٔٛٝٗ  reason: not valid java name and contains not printable characters */
    private static int m1961(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1990204524;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٌٍٍٍََََُُِّْْٟٟٟٟٜٛٗٝٝٚٗٚٔٛٓ٘٘ٓٝٓ  reason: not valid java name and contains not printable characters */
    private static String m1962(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 11381));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49411));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 626));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.k.a.a.a.a.a
    public boolean a() {
        return h.b().a();
    }
}
