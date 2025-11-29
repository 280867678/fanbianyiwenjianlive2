package com.yanzhenjie.permission.o.b;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.g;
import com.yanzhenjie.permission.h;
import com.yanzhenjie.permission.p.d;

/* compiled from: BaseRequest.java */
/* loaded from: classes.dex */
abstract class a implements f {

    /* renamed from: a  reason: collision with root package name */
    private d f6215a;

    /* renamed from: b  reason: collision with root package name */
    private g<Void> f6216b = new C0161a();

    /* renamed from: c  reason: collision with root package name */
    private com.yanzhenjie.permission.a<Void> f6217c;

    /* renamed from: d  reason: collision with root package name */
    private com.yanzhenjie.permission.a<Void> f6218d;

    /* compiled from: BaseRequest.java */
    /* renamed from: com.yanzhenjie.permission.o.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0161a implements g<Void> {
        C0161a() {
        }

        /* renamed from: ًًًٍٍََُِِّّّّّْْٕٜٟٟٖٜٖٕٜٕٛٞٛٔٝ٘ٗٚٚٙٝ٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m5580(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-149581919);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌَُُُِْْْٖٕٖٕٟٜٟٜٖٜٖٕٜ٘ٗٞٗٔٔٞ٘ٗٙٚٛٞٔٗ  reason: not valid java name and contains not printable characters */
        private static String m5581(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24972));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 12741));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33950));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(Context context, Void r2, h hVar) {
            hVar.V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(d dVar) {
        this.f6215a = dVar;
    }

    /* renamed from: ًًًٌٌٌٌٍَََُِِّّّّْْْٖٜٖٕٞٗٔٝ٘ٞٚٗٚٝ٘ٗٙٓٝ  reason: not valid java name and contains not printable characters */
    private static int m5578(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2050685808);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٍٍَُِّّّّْْْٖٕٖٟٕٟٕٟٖٞٙٗٗ٘ٚٗٛٗٗٔٗٝ٘  reason: not valid java name and contains not printable characters */
    private static String m5579(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 27832));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14661));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36567));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.o.b.f
    public final f a(g<Void> gVar) {
        this.f6216b = gVar;
        return this;
    }

    @Override // com.yanzhenjie.permission.o.b.f
    public final f b(com.yanzhenjie.permission.a<Void> aVar) {
        this.f6218d = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        com.yanzhenjie.permission.a<Void> aVar = this.f6217c;
        if (aVar != null) {
            aVar.a(null);
        }
    }

    @Override // com.yanzhenjie.permission.o.b.f
    public final f a(com.yanzhenjie.permission.a<Void> aVar) {
        this.f6217c = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        com.yanzhenjie.permission.a<Void> aVar = this.f6218d;
        if (aVar != null) {
            aVar.a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(h hVar) {
        this.f6216b.a(this.f6215a.f(), null, hVar);
    }
}
