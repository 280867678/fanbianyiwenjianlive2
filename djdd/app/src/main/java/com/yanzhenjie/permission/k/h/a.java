package com.yanzhenjie.permission.k.h;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.g;
import com.yanzhenjie.permission.h;
import com.yanzhenjie.permission.p.d;

/* compiled from: BaseRequest.java */
/* loaded from: classes.dex */
abstract class a implements f {

    /* renamed from: a  reason: collision with root package name */
    private d f6173a;

    /* renamed from: b  reason: collision with root package name */
    private g<Void> f6174b = new C0157a();

    /* renamed from: c  reason: collision with root package name */
    private com.yanzhenjie.permission.a<Void> f6175c;

    /* renamed from: d  reason: collision with root package name */
    private com.yanzhenjie.permission.a<Void> f6176d;

    /* compiled from: BaseRequest.java */
    /* renamed from: com.yanzhenjie.permission.k.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0157a implements g<Void> {
        C0157a() {
        }

        /* renamed from: ًٌٍٍٍََُِِْْٜٜٖٜٜٖٕٖٞٔٗٔٛ٘ٓٗٛٔٚٗٞٛٗٔٙٞ٘ٙ  reason: not valid java name and contains not printable characters */
        private static String m5508(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10676));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 61129));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 57982));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٍََّّٖٟٟٖٖٟٕٖٗٛٛٔٚ٘ٛٔ٘ٛٔٝٚٗ٘٘ٞ٘ٞ٘ٝٛٓٔ  reason: not valid java name and contains not printable characters */
        private static int m5509(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 118074100;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(Context context, Void r2, h hVar) {
            hVar.V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(d dVar) {
        this.f6173a = dVar;
    }

    /* renamed from: ًًًًٌٌٍََُُِِّّْٖٟٕٕٖٟٖٖٜٜٖٙٞٝ٘ٚٛٙٓٞٗٗٛٙ  reason: not valid java name and contains not printable characters */
    private static int m5506(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-557093169);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍَُِِِِّّّّّّْٟٟٖٜٕٟٕٟٖٜٖٖٞٛٛٗٞٔٛٗ٘  reason: not valid java name and contains not printable characters */
    private static String m5507(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41987));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16538));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44914));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.k.h.f
    public final f a(g<Void> gVar) {
        this.f6174b = gVar;
        return this;
    }

    @Override // com.yanzhenjie.permission.k.h.f
    public final f b(com.yanzhenjie.permission.a<Void> aVar) {
        this.f6176d = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        com.yanzhenjie.permission.a<Void> aVar = this.f6175c;
        if (aVar != null) {
            aVar.a(null);
        }
    }

    @Override // com.yanzhenjie.permission.k.h.f
    public final f a(com.yanzhenjie.permission.a<Void> aVar) {
        this.f6175c = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        com.yanzhenjie.permission.a<Void> aVar = this.f6176d;
        if (aVar != null) {
            aVar.a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(h hVar) {
        this.f6174b.a(this.f6173a.f(), null, hVar);
    }
}
