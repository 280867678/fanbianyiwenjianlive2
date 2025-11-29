package com.ss.android.socialbase.downloader.impls;

import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.b;
import d.k.a.d.a.g.e;
import d.k.a.d.a.g.f;
import d.k.a.d.a.i.d;
import g.c0;
import g.e0;
import g.f0;
import g.z;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.GZIPInputStream;

/* compiled from: DefaultDownloadHttpService.java */
/* loaded from: classes.dex */
public class g implements f {

    /* compiled from: DefaultDownloadHttpService.java */
    /* loaded from: classes.dex */
    class a implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InputStream f6013a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e0 f6014b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g.e f6015c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ f0 f6016d;

        a(InputStream inputStream, e0 e0Var, g.e eVar, f0 f0Var) {
            this.f6013a = inputStream;
            this.f6014b = e0Var;
            this.f6015c = eVar;
            this.f6016d = f0Var;
        }

        /* renamed from: ًًًٌَََُِّّّْٜٕٖٟٟٟٖٕٖٟٕٗٙٔٗٛٞ٘ٝٗٔ٘ٞٛٚٝ٘  reason: not valid java name and contains not printable characters */
        private static int m5112(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-417275988);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍَُُُِِِِّّْْٟٖٖٕٕٜٜ٘ٝٗٝٞٔٗٞٓ٘٘ٗٛٝٓٗ  reason: not valid java name and contains not printable characters */
        private static String m5113(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 30134));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18239));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 63468));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.k.a.d.a.g.e
        public InputStream a() throws IOException {
            return this.f6013a;
        }

        @Override // d.k.a.d.a.g.c
        public int b() throws IOException {
            return this.f6014b.D();
        }

        @Override // d.k.a.d.a.g.c
        public void c() {
            g.e eVar = this.f6015c;
            if (eVar != null && !eVar.Y()) {
                this.f6015c.cancel();
            }
        }

        @Override // d.k.a.d.a.g.e
        public void d() {
            try {
                if (this.f6016d != null) {
                    this.f6016d.close();
                }
                if (this.f6015c != null && !this.f6015c.Y()) {
                    this.f6015c.cancel();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // d.k.a.d.a.g.c
        public String a(String str) {
            return this.f6014b.e(str);
        }
    }

    /* renamed from: ٌٌٌٌٌٌٍَََُُّّّْْٖٕٕٟٞٔٗٙٝٔ٘ٗ٘ٝٞٙٞٛٙ٘٘ٞٓ  reason: not valid java name and contains not printable characters */
    private static int m5110(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1954276917);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍََِِْْٜٖٖٖٟٟٖٟٕٓٙٝٞ٘ٙٗ٘ٚٔ٘ٚٚٗ٘ٓٛٓٞ  reason: not valid java name and contains not printable characters */
    private static String m5111(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22676));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31380));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 55873));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.k.a.d.a.g.f
    public e a(int i2, String str, List<com.ss.android.socialbase.downloader.f.e> list) throws IOException {
        z n = b.n();
        if (n != null) {
            c0.a b2 = new c0.a().b(str);
            if (list != null && list.size() > 0) {
                for (com.ss.android.socialbase.downloader.f.e eVar : list) {
                    b2.a(eVar.a(), d.e(eVar.b()));
                }
            }
            g.e a2 = n.a(b2.a());
            e0 V = a2.V();
            if (V != null) {
                f0 z = V.z();
                if (z == null) {
                    return null;
                }
                InputStream z2 = z.z();
                String e2 = V.e(m5111("壗竻\uda2fﾋ壱竺\uda35ￒ壑竺\uda22ﾐ声竽\uda2fﾘ").intern());
                return new a((e2 == null || !m5111("壳竮\uda28ﾏ").intern().equalsIgnoreCase(e2) || (z2 instanceof GZIPInputStream)) ? z2 : new GZIPInputStream(z2), V, a2, z);
            }
            throw new IOException(m5111("壷竵\uda2f\uffd8壠窴\uda26ﾚ壠窴\uda33ﾚ壧竤\uda2eﾑ壧竱").intern());
        }
        throw new IOException(m5111("壷竵\uda2f\uffd8壠窴\uda26ﾚ壠窴\uda29ﾋ壠竤\uda02ﾓ壽竱\uda2fﾋ").intern());
    }
}
