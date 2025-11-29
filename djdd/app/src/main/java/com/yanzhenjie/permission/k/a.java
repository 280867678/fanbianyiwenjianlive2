package com.yanzhenjie.permission.k;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.g;
import com.yanzhenjie.permission.h;
import com.yanzhenjie.permission.p.d;

/* compiled from: BaseRequest.java */
/* loaded from: classes.dex */
abstract class a implements g {

    /* renamed from: a  reason: collision with root package name */
    private d f6163a;

    /* renamed from: b  reason: collision with root package name */
    private g<Void> f6164b = new C0156a();

    /* renamed from: c  reason: collision with root package name */
    private com.yanzhenjie.permission.a<Void> f6165c;

    /* renamed from: d  reason: collision with root package name */
    private com.yanzhenjie.permission.a<Void> f6166d;

    /* compiled from: BaseRequest.java */
    /* renamed from: com.yanzhenjie.permission.k.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0156a implements g<Void> {
        C0156a() {
        }

        /* renamed from: ًًٍٍَِِّّّّْٜٟٜٖٟٜٕٕٔٗٛٔٓٞٙٛٓٚٞٙٝٝٝٞٚٔٗٛ  reason: not valid java name and contains not printable characters */
        private static String m5488(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 2131));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5572));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 30919));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌََُُِِِّْْٟٕٜٖٕٟٖٕٖٕٖٚٚٛٝٓٚٔٛٞٙٞٗٔٚ  reason: not valid java name and contains not printable characters */
        private static int m5489(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1090591492);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(Context context, Void r2, h hVar) {
            hVar.V();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(d dVar) {
        this.f6163a = dVar;
    }

    /* renamed from: ًًًًًٌٍٍٍََََُُُُُّّٟٜٟٟٖٜٙٙ٘ٝٔٝٛٔٓٗٙٙٓٙ  reason: not valid java name and contains not printable characters */
    private static int m5486(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1623128616;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍََََُّّّٟٕٜٜٕٖٜٟٟٜٖٖٖٚٚٔٚٚٞٛٗٓٙ٘ٙٝ  reason: not valid java name and contains not printable characters */
    private static String m5487(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 11014));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34973));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57701));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.k.g
    public final g a(g<Void> gVar) {
        this.f6164b = gVar;
        return this;
    }

    @Override // com.yanzhenjie.permission.k.g
    public final g b(com.yanzhenjie.permission.a<Void> aVar) {
        this.f6166d = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        com.yanzhenjie.permission.a<Void> aVar = this.f6165c;
        if (aVar != null) {
            aVar.a(null);
        }
    }

    @Override // com.yanzhenjie.permission.k.g
    public final g a(com.yanzhenjie.permission.a<Void> aVar) {
        this.f6165c = aVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        com.yanzhenjie.permission.a<Void> aVar = this.f6166d;
        if (aVar != null) {
            aVar.a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(h hVar) {
        this.f6164b.a(this.f6163a.f(), null, hVar);
    }
}
