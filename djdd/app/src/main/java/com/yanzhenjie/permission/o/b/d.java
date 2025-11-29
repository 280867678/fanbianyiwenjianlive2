package com.yanzhenjie.permission.o.b;

import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.bridge.a;
import com.yanzhenjie.permission.h;

/* compiled from: MWriteRequest.java */
/* loaded from: classes.dex */
public class d extends a implements h, a.AbstractC0153a {

    /* renamed from: e  reason: collision with root package name */
    private com.yanzhenjie.permission.p.d f6220e;

    public d(com.yanzhenjie.permission.p.d dVar) {
        super(dVar);
        this.f6220e = dVar;
    }

    /* renamed from: ًٌٌٍٍَََُُِِِّّّْْْْْْٟٖٟٕٜٜٙٞٓ٘٘ٝٔٚٞ٘ٛٝ  reason: not valid java name and contains not printable characters */
    private static int m5586(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-364303881);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌََُِِِِّّْٖٖٕٟٖٖٖٟٖٛٓٝٛٞٛٛ٘ٚٗٓٔٝ٘ٙ٘ٓٗٝ  reason: not valid java name and contains not printable characters */
    private static String m5587(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31603));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7386));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8494));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.h
    public void V() {
        a aVar = new a(this.f6220e);
        aVar.a(8);
        aVar.a(this);
        com.yanzhenjie.permission.bridge.d.a().a(aVar);
    }

    @Override // com.yanzhenjie.permission.bridge.a.AbstractC0153a
    public void a() {
        if (this.f6220e.e()) {
            c();
        } else {
            b();
        }
    }

    @Override // com.yanzhenjie.permission.h
    public void cancel() {
        b();
    }

    @Override // com.yanzhenjie.permission.o.b.f
    public void start() {
        if (this.f6220e.e()) {
            c();
        } else {
            a(this);
        }
    }
}
