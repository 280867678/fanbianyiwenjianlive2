package com.bytedance.sdk.openadsdk.c;

import a.b.a.g0;
import com.bytedance.sdk.openadsdk.multipro.c.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: AdEventDispatcher4MultiProcess.java */
/* loaded from: classes.dex */
public class c extends b<a> {

    /* renamed from: a  reason: collision with root package name */
    private AtomicBoolean f1704a = new AtomicBoolean(false);

    /* renamed from: ًًٌٍَُُِِِّْٟٖٖٕٞٞٝٚٞٝٔٔٙٓٞٛ٘ٓٔٓٛ٘ٓٚ٘ٞٝٔ  reason: not valid java name and contains not printable characters */
    private static int m1095(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1185740388);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌَََُُُِِِِّْْْْْٟٟٖٜٞٞٝٚٗٓٙٚٚٝٚٙٞٞ  reason: not valid java name and contains not printable characters */
    private static String m1096(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61041));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44218));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34568));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.c.b
    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.c.b
    public void a() {
        if (!this.f1704a.getAndSet(true)) {
            a.c();
        }
    }

    public void a(@g0 a aVar) {
        if (this.f1704a.get()) {
            a.a(aVar.a());
        }
    }
}
