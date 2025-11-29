package com.bytedance.sdk.openadsdk.f.b;

import com.bytedance.sdk.openadsdk.f.a.b;
import com.pgl.sys.ces.out.ISdkLite;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LogUploaderImplEmpty.java */
/* loaded from: classes.dex */
public class e implements a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile e f3072a;

    private e() {
    }

    public static e c() {
        if (f3072a == null) {
            synchronized (e.class) {
                if (f3072a == null) {
                    f3072a = new e();
                }
            }
        }
        return f3072a;
    }

    /* renamed from: ًًًًٌٌَََُِِِِْٕٖٜٟٟٗ٘ٙٞٓ٘ٔ٘ٛٚٔٚٝ٘ٔٞٓٙٝٚ  reason: not valid java name and contains not printable characters */
    private static String m2075(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 595));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63031));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53554));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍَُّّْْٜٟٟٕٖٜٜٖٖٟٚٔٙٙ٘ٔٙٞٗٔ٘ٞٔٞٓٗٞ٘ٗ  reason: not valid java name and contains not printable characters */
    private static int m2076(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-263527523);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a() {
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a(b bVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a(b bVar, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void b() {
    }
}
