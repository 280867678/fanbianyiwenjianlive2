package com.ss.android.socialbase.downloader.impls;

import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.b;
import d.k.a.d.a.g.c;
import d.k.a.d.a.g.d;
import g.c0;
import g.e;
import g.e0;
import g.z;
import java.io.IOException;
import java.util.List;

/* compiled from: DefaultDownloadHeadHttpService.java */
/* loaded from: classes.dex */
public class f implements d {

    /* compiled from: DefaultDownloadHeadHttpService.java */
    /* loaded from: classes.dex */
    class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e0 f6010a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f6011b;

        a(e0 e0Var, e eVar) {
            this.f6010a = e0Var;
            this.f6011b = eVar;
        }

        /* renamed from: ًٌٌٌََِِِّّّّّْْْٟٟٟٜٜٜٜٖٗٗٓٔٚٝٓ٘ٚٙٔٝٙٚٔ  reason: not valid java name and contains not printable characters */
        private static int m5108(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 705846752;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍٍُُُِّْْْٟٟٖٜٜٞٓٛٓٛ٘٘ٞٝٚ٘ٝٓ٘ٚٛٔٔٚٝٝ  reason: not valid java name and contains not printable characters */
        private static String m5109(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 43979));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21917));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8546));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.k.a.d.a.g.c
        public String a(String str) {
            return this.f6010a.e(str);
        }

        @Override // d.k.a.d.a.g.c
        public int b() throws IOException {
            return this.f6010a.D();
        }

        @Override // d.k.a.d.a.g.c
        public void c() {
            e eVar = this.f6011b;
            if (eVar != null && !eVar.Y()) {
                this.f6011b.cancel();
            }
        }
    }

    /* renamed from: ًٌٌٍٍََُُِّْٜٖٟٟٕٕٕٝٚٔٚٝٓ٘ٛٞٗٔ٘ٞٚٓٞٝٞٛ٘ٔ  reason: not valid java name and contains not printable characters */
    private static String m5106(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22655));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60457));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58912));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍََِِْْْٕٟٟٞٛٗٗٞٓٚٔٓٗٞٓٙٙٛٚٝٝٚٙٚ٘ٓٛٙٛٞٔ  reason: not valid java name and contains not printable characters */
    private static int m5107(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1945894378);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // d.k.a.d.a.g.d
    public c a(String str, List<com.ss.android.socialbase.downloader.f.e> list) throws IOException {
        z n = b.n();
        if (n != null) {
            c0.a d2 = new c0.a().b(str).d();
            if (list != null && list.size() > 0) {
                for (com.ss.android.socialbase.downloader.f.e eVar : list) {
                    d2.a(eVar.a(), d.k.a.d.a.i.d.e(eVar.b()));
                }
            }
            e a2 = n.a(d2.a());
            e0 V = a2.V();
            if (V != null) {
                return new a(V, a2);
            }
            throw new IOException(m5106("堜\uec48\ue64e\uffd8堋\uec09\ue647ﾚ堋\uec09\ue652ﾚ堌\uec59\ue64fﾑ堌\uec4c").intern());
        }
        throw new IOException(m5106("堜\uec48\ue64e\uffd8堋\uec09\ue647ﾚ堋\uec09\ue648ﾋ堋\uec59\ue663ﾓ堖\uec4c\ue64eﾋ").intern());
    }
}
