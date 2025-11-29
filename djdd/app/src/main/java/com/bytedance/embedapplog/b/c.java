package com.bytedance.embedapplog.b;

import android.content.Context;
import com.bytedance.embedapplog.util.d;
import com.bytedance.embedapplog.util.h;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
abstract class c {

    /* renamed from: a  reason: collision with root package name */
    final Context f1325a;

    /* renamed from: b  reason: collision with root package name */
    private int f1326b = 0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f1327c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context) {
        this.f1325a = context;
    }

    /* renamed from: ًٌٍٍٍٍَُُُِّّّّْٖٕٖٜٟٟٟٗٔ٘٘ٗٞٓٞٔٗٓٓٗٝٔٓٔ  reason: not valid java name and contains not printable characters */
    private static int m599(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-344357222);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍٍََُُُِِِِّّّْْٜٜٚٔٔٝٛٛٚٚٔٔٚٛٗٗٓٓٚٔٓٞٓ  reason: not valid java name and contains not printable characters */
    private static String m600(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19332));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61228));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52827));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    abstract boolean a();

    abstract long b();

    abstract long[] c();

    abstract boolean d();

    abstract String e();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        this.f1327c = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        return this.f1327c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long h() {
        boolean z;
        long j2;
        if (!(!a() || d.a(this.f1325a))) {
            return t.T_MS_MINUTE;
        }
        long b2 = b();
        long currentTimeMillis = System.currentTimeMillis();
        if (b2 > 1000 + currentTimeMillis) {
            return b2 - currentTimeMillis;
        }
        try {
            z = d();
        } catch (Exception e2) {
            h.a(e2);
            z = false;
        }
        if (z) {
            this.f1326b = 0;
            j2 = b() - System.currentTimeMillis();
        } else {
            long[] c2 = c();
            int i2 = this.f1326b;
            this.f1326b = i2 + 1;
            j2 = c2[i2 % c2.length];
        }
        h.d(e() + m600("䮤\uef5b츴ﾍ䯯\uef49츿ￅ").intern() + z + m600("䮤").intern() + j2, null);
        return j2;
    }
}
