package com.bytedance.sdk.openadsdk.c;

import a.b.a.g0;
import com.bytedance.sdk.openadsdk.f.b.c;
import com.bytedance.sdk.openadsdk.multipro.c.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: StatsDispatcher4MultiProcess.java */
/* loaded from: classes.dex */
public class m extends b<c.a> {

    /* renamed from: a  reason: collision with root package name */
    private AtomicBoolean f1754a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private boolean f1755b;

    public m(boolean z) {
        this.f1755b = true;
        this.f1755b = z;
    }

    /* renamed from: ًًًٌٍٍٍٍٍٍُُِّّٕٕٖٜٙ٘ٛٛٔٞٚ٘ٙٚٛٓٔٞ٘ٙٗٗٙٓٚ  reason: not valid java name and contains not printable characters */
    private static int m1129(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 454814185;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍَُِِِْٖٖٜٜٖٕٕٜٜٟٖٕٙٝ٘ٔٙٗٞ٘ٚٓٞٓٓٚٙٓ  reason: not valid java name and contains not printable characters */
    private static String m1130(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49176));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28164));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50470));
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
        if (!this.f1754a.getAndSet(true)) {
            a.a(this.f1755b);
        }
    }

    public void a(@g0 c.a aVar) {
        if (this.f1754a.get()) {
            a.a(aVar.a(), this.f1755b);
        }
    }
}
