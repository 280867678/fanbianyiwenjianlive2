package com.yanzhenjie.permission.i;

import android.content.Context;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* compiled from: StrictChecker.java */
/* loaded from: classes.dex */
public final class v implements l {
    private static boolean b(Context context) throws Throwable {
        return new f(context).test();
    }

    private static boolean c(Context context) throws Throwable {
        return new j(context).test();
    }

    private static boolean d(Context context) throws Throwable {
        return new k(context).test();
    }

    private static boolean e(Context context) throws Throwable {
        return new b(context).test();
    }

    private static boolean f(Context context) throws Throwable {
        return new d(context).test();
    }

    private static boolean g(Context context) throws Throwable {
        return new g(context).test();
    }

    private static boolean h(Context context) throws Throwable {
        return new n(context).test();
    }

    private static boolean i(Context context) throws Throwable {
        return new r(context).test();
    }

    private static boolean j(Context context) throws Throwable {
        return new o(context).test();
    }

    private static boolean k(Context context) throws Throwable {
        return new p(context).test();
    }

    private static boolean l(Context context) throws Throwable {
        return new q(context).test();
    }

    private static boolean m(Context context) throws Throwable {
        return new c(context).test();
    }

    private static boolean n(Context context) throws Throwable {
        return new e(context).test();
    }

    private static boolean o(Context context) throws Throwable {
        return new h(context.getContentResolver()).test();
    }

    /* renamed from: ًًًًًٌٌٌٍََُُُُِّْْْٜٖٕٟٖٛٔ٘ٓ٘ٗٝٙٗٛٗٔٙٙ٘  reason: not valid java name and contains not printable characters */
    private static String m5470(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56827));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29800));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47265));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍٍَِِِِِِّّٜٕٜٕٕٜٖٜٝٔٞٝٔٚٔٔٞٚٞٛٗٗٞٝٛ  reason: not valid java name and contains not printable characters */
    private static int m5471(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1478050637;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.i.l
    public boolean a(Context context, String... strArr) {
        if (Build.VERSION.SDK_INT < 21) {
            return true;
        }
        for (String str : strArr) {
            if (!a(context, str)) {
                return false;
            }
        }
        return true;
    }

    private static boolean b() throws Throwable {
        return new u().test();
    }

    @Override // com.yanzhenjie.permission.i.l
    public boolean a(Context context, List<String> list) {
        if (Build.VERSION.SDK_INT < 21) {
            return true;
        }
        for (String str : list) {
            if (!a(context, str)) {
                return false;
            }
        }
        return true;
    }

    private boolean a(Context context, String str) {
        char c2 = 65535;
        try {
            switch (str.hashCode()) {
                case -2062386608:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾭ\uddbe琩룥ﾠ\udda8琥룲").intern())) {
                        c2 = 19;
                        break;
                    }
                    break;
                case -1928411001:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾭ\uddbe琩룥ﾠ\uddb8琩룭ﾺ\uddb5琬룠ﾭ").intern())) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1921431796:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾭ\uddbe琩룥ﾠ\uddb8琩룭ﾳ\udda4琤룮ﾸ").intern())) {
                        c2 = 11;
                        break;
                    }
                    break;
                case -1888586689:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾾ\uddb8琫룤ﾬ\udda8琷룧ﾶ\uddb5琭룾ﾳ\uddb4琫룠ﾫ\uddb2琧룯").intern())) {
                        c2 = 7;
                        break;
                    }
                    break;
                case -1479758289:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾭ\uddbe琫룤ﾶ\uddad琭룾ﾨ\uddba琸룾ﾯ\uddae琻룩").intern())) {
                        c2 = 20;
                        break;
                    }
                    break;
                case -1238066820:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾽ\uddb4琬룸ﾠ\udda8琭룯ﾬ\uddb4琺룲").intern())) {
                        c2 = 16;
                        break;
                    }
                    break;
                case -895679497:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾭ\uddbe琫룤ﾶ\uddad琭룾ﾲ\uddb6琻").intern())) {
                        c2 = 18;
                        break;
                    }
                    break;
                case -895673731:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾭ\uddbe琫룤ﾶ\uddad琭룾ﾬ\uddb6琻").intern())) {
                        c2 = 21;
                        break;
                    }
                    break;
                case -406040016:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾭ\uddbe琩룥ﾠ\uddbe琰룵ﾺ\udda9琦룠ﾳ\udda4琻룵ﾰ\udda9琩룦ﾺ").intern())) {
                        c2 = 22;
                        break;
                    }
                    break;
                case -63024214:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾾ\uddb8琫룤ﾬ\udda8琷룢ﾰ\uddba琺룲ﾺ\udda4琤룮ﾼ\uddba琼루ﾰ\uddb5").intern())) {
                        c2 = 6;
                        break;
                    }
                    break;
                case -5573545:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾭ\uddbe琩룥ﾠ\uddab琠룮ﾱ\uddbe琷룲ﾫ\uddba琼룤").intern())) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case 52602690:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾬ\uddbe琦룥ﾠ\udda8琥룲").intern())) {
                        c2 = 17;
                        break;
                    }
                    break;
                case 112197485:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾼ\uddba琤룭ﾠ\uddab琠룮ﾱ\uddbe").intern())) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case 214526995:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾨ\udda9琡룵ﾺ\udda4琫룮ﾱ\uddaf琩룢ﾫ\udda8").intern())) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 463403621:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾼ\uddba琥룤ﾭ\uddba").intern())) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 603653886:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾨ\udda9琡룵ﾺ\udda4琫룠ﾳ\uddbe琦룥ﾾ\udda9").intern())) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 610633091:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾨ\udda9琡룵ﾺ\udda4琫룠ﾳ\uddb7琷룭ﾰ\uddbc").intern())) {
                        c2 = '\f';
                        break;
                    }
                    break;
                case 784519842:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾪ\udda8琭룾ﾬ\uddb2琸").intern())) {
                        c2 = 14;
                        break;
                    }
                    break;
                case 952819282:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾯ\udda9琧룢ﾺ\udda8琻룾ﾰ\uddae琼룦ﾰ\uddb2琦룦ﾠ\uddb8琩룭ﾳ\udda8").intern())) {
                        c2 = 15;
                        break;
                    }
                    break;
                case 1271781903:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾸ\uddbe琼룾ﾾ\uddb8琫룮ﾪ\uddb5琼룲").intern())) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1365911975:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾨ\udda9琡룵ﾺ\udda4琭룹ﾫ\uddbe琺룯ﾾ\uddb7琷룲ﾫ\uddb4琺룠ﾸ\uddbe").intern())) {
                        c2 = 23;
                        break;
                    }
                    break;
                case 1831139720:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾭ\uddbe琫룮ﾭ\uddbf琷룠ﾪ\uddbf琡룮").intern())) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1977429404:
                    if (str.equals(m5470("\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8b琍룓ﾒ\udd92琛룒ﾖ\udd94理뢏ﾭ\uddbe琩룥ﾠ\uddb8琧룯ﾫ\uddba琫룵ﾬ").intern())) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 2133799037:
                    if (str.equals(m5470("\udd98琇료\uffd1\udd9a理룅ﾍ\udd94琁룅\uffd1\udd8d琇룈ﾜ\udd9e琅룀ﾖ\udd97瑆룑ﾚ\udd89琅룈ﾌ\udd88琁룎ﾑ\uddd5琩룥ﾻ\udda4琾룮ﾶ\uddb8琭룬ﾾ\uddb2琤").intern())) {
                        c2 = '\r';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    return e(context);
                case 1:
                    return m(context);
                case 2:
                    return b(context);
                case 3:
                    return g(context);
                case 4:
                    return o(context);
                case 5:
                    return true;
                case 6:
                    return c(context);
                case 7:
                    return d(context);
                case '\b':
                    return j(context);
                case '\t':
                    return h(context);
                case '\n':
                    return true;
                case 11:
                    return f(context);
                case '\f':
                    return n(context);
                case '\r':
                    return a(context);
                case 14:
                    return l(context);
                case 15:
                    return true;
                case 16:
                    return k(context);
                case 17:
                case 18:
                    return true;
                case 19:
                    return i(context);
                case 20:
                case 21:
                    return true;
                case 22:
                    return a();
                case 23:
                    return b();
                default:
                    return true;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean a(Context context) throws Throwable {
        return new a(context).test();
    }

    private static boolean a() throws Throwable {
        return new t().test();
    }
}
