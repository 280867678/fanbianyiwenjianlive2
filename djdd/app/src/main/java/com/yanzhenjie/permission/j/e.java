package com.yanzhenjie.permission.j;

import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.bridge.a;
import com.yanzhenjie.permission.h;
import com.yanzhenjie.permission.p.d;

/* compiled from: ORequest.java */
/* loaded from: classes.dex */
class e extends a implements h, a.AbstractC0153a {

    /* renamed from: f  reason: collision with root package name */
    private d f6162f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(d dVar) {
        super(dVar);
        this.f6162f = dVar;
    }

    /* renamed from: ًًًًًٌٌٍٍََُُُُّّٕٟٜٖٜٚٙ٘ٞٔٛٚ٘ٗٓٚ٘ٙٙٔٗٚٓ  reason: not valid java name and contains not printable characters */
    private static String m5482(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 47039));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5480));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54083));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٍٍَُِِّّْٕٜٜٕٜٖٙٞ٘ٓٙٓٙٚٔٔٙٞٝٓٔٝٙٔٓ  reason: not valid java name and contains not printable characters */
    private static int m5483(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1054660936;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.h
    public void V() {
        a aVar = new a(this.f6162f);
        aVar.a(3);
        aVar.a(this);
        com.yanzhenjie.permission.bridge.d.a().a(aVar);
    }

    @Override // com.yanzhenjie.permission.bridge.a.AbstractC0153a
    public void a() {
        if (this.f6162f.d()) {
            c();
            d();
            return;
        }
        b();
    }

    @Override // com.yanzhenjie.permission.h
    public void cancel() {
        b();
    }

    @Override // com.yanzhenjie.permission.j.b
    public void start() {
        if (this.f6162f.d()) {
            c();
            d();
            return;
        }
        a(this);
    }
}
