package com.bytedance.sdk.openadsdk.multipro.c;

import a.b.a.g0;
import a.b.a.h0;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.c.f;
import com.bytedance.sdk.openadsdk.c.g;
import com.bytedance.sdk.openadsdk.c.l;
import com.bytedance.sdk.openadsdk.c.o;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.f.b.c;
import com.bytedance.sdk.openadsdk.i.g;
import com.bytedance.sdk.openadsdk.multipro.e;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: AdEventProviderImpl.java */
/* loaded from: classes.dex */
public class a implements com.bytedance.sdk.openadsdk.multipro.a {

    /* renamed from: a  reason: collision with root package name */
    private Context f3448a;

    /* compiled from: AdEventProviderImpl.java */
    /* renamed from: com.bytedance.sdk.openadsdk.multipro.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0077a implements com.bytedance.sdk.openadsdk.f.a.b {

        /* renamed from: a  reason: collision with root package name */
        JSONObject f3449a;

        private C0077a(String str) {
            try {
                this.f3449a = new JSONObject(str);
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static C0077a b(String str) {
            return new C0077a(str);
        }

        /* renamed from: ًًًٌََُِّّّْْْٟٜٕٕٜٕٜٜٚٛٓٞٓٗ٘ٓٚٙٛٛٚٗٙٝٛٗ  reason: not valid java name and contains not printable characters */
        private static int m2377(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1434660003);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍَُِّّّّّْْٟٟٖٕٖٔٞٝٞٓٙٝٙٔٛٗٗٞٝٛٛٔٝٚ  reason: not valid java name and contains not printable characters */
        private static String m2378(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 36580));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54344));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 17081));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.bytedance.sdk.openadsdk.f.a.b
        public JSONObject a() {
            return this.f3449a;
        }
    }

    /* compiled from: AdEventProviderImpl.java */
    /* loaded from: classes.dex */
    private static class c {

        /* renamed from: a  reason: collision with root package name */
        private static volatile com.bytedance.sdk.openadsdk.f.b.c f3453a;

        public static com.bytedance.sdk.openadsdk.f.b.c a() {
            if (f3453a == null) {
                synchronized (com.bytedance.sdk.openadsdk.f.b.c.class) {
                    if (f3453a == null) {
                        f3453a = new com.bytedance.sdk.openadsdk.f.b.c();
                    }
                }
            }
            return f3453a;
        }

        /* renamed from: ًًًٌٍٍٍٍََُُِّّّّْٕٕٜٖٕٕٕٜٕٛ٘ٞٞٞٚٛٝٚٙٝٛٝ  reason: not valid java name and contains not printable characters */
        private static String m2383(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46346));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44136));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60892));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٍُُُِّّّّّّْٜٖٖٖٖٕٟٕٕٖٕٓٚٚٙٝٔ٘ٓٓٚٝ٘ٗٞ  reason: not valid java name and contains not printable characters */
        private static int m2384(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2029968520;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: AdEventProviderImpl.java */
    /* loaded from: classes.dex */
    private static class d {

        /* renamed from: a  reason: collision with root package name */
        private static volatile com.bytedance.sdk.openadsdk.i.a f3454a;

        public static com.bytedance.sdk.openadsdk.i.a a() {
            if (f3454a == null) {
                synchronized (com.bytedance.sdk.openadsdk.i.a.class) {
                    if (f3454a == null) {
                        f3454a = new com.bytedance.sdk.openadsdk.i.b(n.a(), new g(n.a()));
                    }
                }
            }
            return f3454a;
        }

        /* renamed from: ًًٌٌَُُُُِّّٕٖٜٖٟٜٜٟ٘ٓٚٗٚٞٝٗٚٚٓٓ٘ٙ٘ٝٝٛٚٗ  reason: not valid java name and contains not printable characters */
        private static String m2385(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 16251));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38684));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45470));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍٍَََُُّّْٖٜٟٚٗٝٝٙٗٞٙٓٝ٘ٙ٘ٝٗٔٔٓٞٙ٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m2386(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 799388736;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    public static void a(boolean z) {
        if (n.a() != null) {
            try {
                ContentResolver e2 = e();
                if (e2 != null) {
                    e2.getType(Uri.parse(f() + m2375("\uf1d2᳗솦ﾬ\uf1ca᳙솵ﾊ\uf1cdᳫ솵ﾞ\uf1cc\u1ccc").intern() + (m2375("\uf181᳑솲ﾭ\uf1db᳙솭ﾫ\uf1d7᳕솤ￂ").intern() + String.valueOf(z))));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                ContentResolver e2 = e();
                if (e2 != null) {
                    e2.getType(Uri.parse(f() + m2375("\uf1ca\u1cca솠ﾜ\uf1d5\u1cfe솠ﾖ\uf1d2᳝솥").intern() + m2375("\uf181᳜솨ﾛ\uf183").intern() + String.valueOf(str)));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void c() {
        if (n.a() != null) {
            try {
                ContentResolver e2 = e();
                if (e2 != null) {
                    e2.getType(Uri.parse(f() + m2375("\uf1df᳜솄ﾉ\uf1db᳖솵ﾬ\uf1ca᳙솳ﾋ").intern()));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void d() {
        try {
            ContentResolver e2 = e();
            if (e2 != null) {
                e2.getType(Uri.parse(f() + m2375("\uf1d2᳗솦ﾬ\uf1ca᳙솵ﾊ\uf1cdᳱ솯ﾖ\uf1ca").intern()));
            }
        } catch (Throwable unused) {
        }
    }

    private static ContentResolver e() {
        try {
            if (n.a() != null) {
                return n.a().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String f() {
        StringBuilder sb = new StringBuilder();
        sb.append(e.f3460b);
        String intern = m2375("\uf191").intern();
        sb.append(intern);
        sb.append(m2375("\uf1ca᳧솤ﾉ\uf1db᳖솵ﾠ\uf1df᳜솞ﾚ\uf1c8᳝솯ﾋ").intern());
        sb.append(intern);
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍَُُُِّّْٟٜٖٜٜٖٖٕٕٟ٘٘ٚٙٞٔٛٚٚٝٙ٘ٚٙٛٙ  reason: not valid java name and contains not printable characters */
    private static String m2375(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61886));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7352));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49601));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌََُُُُُّّّّْْٖٜٕٖٗٔٓ٘ٛٓٔٚٗٗٔٗٙٝٛٓٙٚٓٔ  reason: not valid java name and contains not printable characters */
    private static int m2376(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-703596312);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(@g0 Uri uri, @h0 ContentValues contentValues, @h0 String str, @h0 String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(@g0 Uri uri, @h0 String str, @h0 String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Cursor a(@g0 Uri uri, @h0 String[] strArr, @h0 String str, @h0 String[] strArr2, @h0 String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Uri a(@g0 Uri uri, @h0 ContentValues contentValues) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    @g0
    public String a() {
        return m2375("\uf1ca᳧솤ﾉ\uf1db᳖솵ﾠ\uf1df᳜솞ﾚ\uf1c8᳝솯ﾋ").intern();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void b() {
    }

    public static void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                ContentResolver e2 = e();
                if (e2 != null) {
                    String a2 = com.bytedance.sdk.openadsdk.multipro.c.a(str);
                    e2.getType(Uri.parse(f() + m2375("\uf1d2᳗솦ﾬ\uf1ca᳙솵ﾊ\uf1cd᳭솱ﾓ\uf1d1᳙솥").intern() + m2375("\uf181᳝솷ﾚ\uf1d0\u1ccc쇼").intern() + a2));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            String intern = m2375("\uf1ff᳜솄ﾉ\uf1db᳖솵ﾯ\uf1cc᳗솷ﾖ\uf1da᳝솳ﾶ\uf1d3\u1cc8솭").intern();
            s.b(intern, m2375("\uf1da᳑솲ﾏ\uf1df\u1ccc솢ﾗ\uf19e᳝솷ﾚ\uf1d0\u1ccc").intern());
            try {
                ContentResolver e2 = e();
                if (e2 != null) {
                    String a2 = com.bytedance.sdk.openadsdk.multipro.c.a(str);
                    e2.getType(Uri.parse(f() + m2375("\uf1df᳜솄ﾉ\uf1db᳖솵ﾻ\uf1d7\u1ccb솱ﾞ\uf1ca᳛솩").intern() + m2375("\uf181᳝솷ﾚ\uf1d0\u1ccc쇼").intern() + a2));
                }
            } catch (Throwable th) {
                s.e(intern, m2375("\uf1da᳑솲ﾏ\uf1df\u1ccc솢ﾗ\uf19e᳝솷ﾚ\uf1d0\u1ccc쇡ﾫ\uf1d6\u1cca솮ﾈ\uf1df᳚솭ﾚ\uf184").intern() + th.toString());
            }
        }
    }

    /* compiled from: AdEventProviderImpl.java */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private static volatile com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.c.a> f3450a;

        /* renamed from: b  reason: collision with root package name */
        private static volatile com.bytedance.sdk.openadsdk.c.b<c.a> f3451b;

        /* renamed from: c  reason: collision with root package name */
        private static volatile com.bytedance.sdk.openadsdk.c.b<c.a> f3452c;

        static com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.c.a> a() {
            if (f3450a == null) {
                synchronized (n.class) {
                    if (f3450a == null) {
                        f3450a = new com.bytedance.sdk.openadsdk.c.b<>(new f(n.a()), n.f(), g.b.a(), d());
                    }
                }
            }
            return f3450a;
        }

        public static com.bytedance.sdk.openadsdk.c.b<c.a> b() {
            if (f3452c == null) {
                synchronized (n.class) {
                    if (f3452c == null) {
                        f3452c = a(m2379("\ue708츲믦ﾛ\ue723츤믬ﾠ\ue71e츧믳ﾜ\ue714츙믴ﾋ\ue71d츲믴").intern(), m2379("\ue73d츢믔ﾋ\ue71d츲믴ﾺ\ue70a츣믩ﾋ\ue73e츧믳ﾜ\ue714츒믯ﾍ\ue719츧믣").intern(), false);
                    }
                }
            }
            return f3452c;
        }

        public static com.bytedance.sdk.openadsdk.c.b<c.a> c() {
            if (f3451b == null) {
                synchronized (n.class) {
                    if (f3451b == null) {
                        f3451b = a(m2379("\ue708츲믦ﾛ\ue723츤믬ﾠ\ue70f츲믦ﾋ\ue70f").intern(), m2379("\ue73d츢믔ﾋ\ue71d츲믴ﾺ\ue70a츣믩ﾋ\ue728츮믵ﾚ\ue71d츢").intern(), true);
                    }
                }
            }
            return f3451b;
        }

        private static g.a d() {
            return new g.a() { // from class: com.bytedance.sdk.openadsdk.multipro.c.a.b.1
                /* renamed from: ًٌٌٌٌٍٍََْٟٖٖٜٜٟٟٕٜٜٔٚٝٔ٘ٚٚٓٓٗ٘ٝٙٙ٘ٓ٘ٙٛٗ  reason: not valid java name and contains not printable characters */
                private static String m2381(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 64125));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 51257));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 19445));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌٌٍَََُُّّْْْْْٖٟٟٖٜٕٖٖٞٗٓٛٙٗٔٙٝٛٗٗ٘ٚٚٔ٘  reason: not valid java name and contains not printable characters */
                private static int m2382(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1853024821);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.c.g.a
                public boolean a() {
                    return u.a(n.a());
                }
            };
        }

        /* renamed from: ًًًٌٍٍََََِّْْْٕٖٖٟٖٙٞٔٓٚٓٞٛٚٗٞٝٞٔٝ٘ٝٔٗٙ  reason: not valid java name and contains not printable characters */
        private static String m2379(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59260));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52806));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 48007));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٌٍٍٍُُُُُِِِّّْْْْٖٕٕ٘ٝٚ٘٘ٝٚٔٔٝٔٞ٘ٗٝ  reason: not valid java name and contains not printable characters */
        private static int m2380(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 26676623;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public static com.bytedance.sdk.openadsdk.c.b<c.a> a(String str, String str2, boolean z) {
            com.bytedance.sdk.openadsdk.c.e eVar;
            g.b bVar;
            if (z) {
                eVar = new com.bytedance.sdk.openadsdk.c.n(n.a());
                bVar = g.b.a();
            } else {
                bVar = g.b.b();
                eVar = new l(n.a());
            }
            g.a d2 = d();
            return new com.bytedance.sdk.openadsdk.c.b<>(eVar, null, bVar, d2, new o(str, str2, eVar, null, bVar, d2));
        }
    }

    public static void a(String str, List<String> list, boolean z) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            try {
                StringBuilder sb = new StringBuilder();
                for (String str2 : list) {
                    sb.append(com.bytedance.sdk.openadsdk.multipro.c.a(str2));
                    sb.append(m2375("\uf192").intern());
                }
                String a2 = com.bytedance.sdk.openadsdk.multipro.c.a(sb.toString());
                String str3 = m2375("\uf181᳜솨ﾛ\uf183").intern() + String.valueOf(str) + m2375("\uf198\u1ccc솳ﾞ\uf1dd᳓쇼").intern() + String.valueOf(a2) + m2375("\uf198\u1cca솤ﾏ\uf1d2᳙솢ﾚ\uf183").intern() + String.valueOf(z);
                ContentResolver e2 = e();
                if (e2 != null) {
                    e2.getType(Uri.parse(f() + m2375("\uf1ca\u1cca솠ﾜ\uf1d5᳭솳ﾓ").intern() + str3));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            try {
                ContentResolver e2 = e();
                if (e2 != null) {
                    e2.getType(Uri.parse(f() + m2375("\uf1d2᳗솦ﾬ\uf1ca᳙솵ﾊ\uf1cd\u1cfc솨ﾌ\uf1ce᳙솵ﾜ\uf1d6").intern() + (m2375("\uf181᳝솷ﾚ\uf1d0\u1ccc쇼").intern() + com.bytedance.sdk.openadsdk.multipro.c.a(str) + m2375("\uf198᳑솲ﾭ\uf1db᳙솭ﾫ\uf1d7᳕솤ￂ").intern() + String.valueOf(z))));
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void a(Context context) {
        this.f3448a = context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public String a(@g0 Uri uri) {
        String queryParameter;
        String str = uri.getPath().split(m2375("\uf191").intern())[2];
        boolean equals = m2375("\uf1df᳜솄ﾉ\uf1db᳖솵ﾬ\uf1ca᳙솳ﾋ").intern().equals(str);
        String intern = m2375("\uf1ff᳜솄ﾉ\uf1db᳖솵ﾯ\uf1cc᳗솷ﾖ\uf1da᳝솳ﾶ\uf1d3\u1cc8솭").intern();
        if (equals) {
            s.b(intern, m2375("\uf183\u1c85쇼ￂ\uf1df᳜쇡ﾚ\uf1c8᳝솯ﾋ\uf19e᳞솴ﾑ\uf1dd\u1ccc솨ﾐ\uf1d0\u1c98솶ﾖ\uf1d2᳔쇡ﾝ\uf1db\u1c98솲ﾋ\uf1df\u1cca솵ￂ\uf183\u1c85쇼").intern());
            b.a().a();
        } else {
            boolean equals2 = m2375("\uf1d2᳗솦ﾬ\uf1ca᳙솵ﾊ\uf1cdᳫ솵ﾞ\uf1cc\u1ccc").intern().equals(str);
            String intern2 = m2375("\uf1d7\u1ccb솓ﾚ\uf1df᳔솕ﾖ\uf1d3᳝").intern();
            if (equals2) {
                s.b(intern, m2375("\uf183\u1c85쇼ￂ\uf1d2᳗솦\uffdf\uf1cd\u1ccc솠ﾋ\uf1cd\u1c98솧ﾊ\uf1d0᳛솵ﾖ\uf1d1᳖쇡ﾈ\uf1d7᳔솭\uffdf\uf1dc᳝쇡ﾌ\uf1ca᳙솳ﾋ\uf183\u1c85쇼ￂ").intern());
                if (Boolean.valueOf(uri.getQueryParameter(intern2)).booleanValue()) {
                    b.c().a();
                } else {
                    b.b().a();
                }
            } else {
                boolean equals3 = m2375("\uf1df᳜솄ﾉ\uf1db᳖솵ﾻ\uf1d7\u1ccb솱ﾞ\uf1ca᳛솩").intern().equals(str);
                String intern3 = m2375("\uf1db\u1cce솤ﾑ\uf1ca").intern();
                if (equals3) {
                    s.b(intern, m2375("\uf1da᳑솲ﾏ\uf1df\u1ccc솢ﾗ\uf19e\u1cfe솔ﾱ\uf1e1\u1cf9솅ﾠ\uf1fbᳮ솄ﾱ\uf1ea᳧솅ﾶ\uf1ed᳨솀ﾫ\uf1fdᳰ").intern());
                    com.bytedance.sdk.openadsdk.c.a a2 = com.bytedance.sdk.openadsdk.c.a.a(com.bytedance.sdk.openadsdk.multipro.c.b(uri.getQueryParameter(intern3)));
                    if (a2 != null) {
                        b.a().a(a2);
                    }
                } else if (m2375("\uf1d2᳗솦ﾬ\uf1ca᳙솵ﾊ\uf1cd\u1cfc솨ﾌ\uf1ce᳙솵ﾜ\uf1d6").intern().equals(str)) {
                    Boolean valueOf = Boolean.valueOf(uri.getQueryParameter(intern2));
                    c.a a3 = c.a.a(com.bytedance.sdk.openadsdk.multipro.c.b(uri.getQueryParameter(intern3)));
                    if (a3 == null) {
                        return null;
                    }
                    if (valueOf.booleanValue()) {
                        b.c().a(a3);
                    } else {
                        b.b().a(a3);
                    }
                } else {
                    boolean equals4 = m2375("\uf1ca\u1cca솠ﾜ\uf1d5᳭솳ﾓ").intern().equals(str);
                    String intern4 = m2375("\uf1da᳑솥").intern();
                    if (equals4) {
                        try {
                            String queryParameter2 = uri.getQueryParameter(intern4);
                            boolean booleanValue = Boolean.valueOf(uri.getQueryParameter(m2375("\uf1cc᳝솱ﾓ\uf1df᳛솤").intern())).booleanValue();
                            String[] split = com.bytedance.sdk.openadsdk.multipro.c.b(uri.getQueryParameter(m2375("\uf1ca\u1cca솠ﾜ\uf1d5").intern())).split(m2375("\uf192").intern());
                            if (split.length > 0) {
                                ArrayList arrayList = new ArrayList();
                                for (String str2 : split) {
                                    String b2 = com.bytedance.sdk.openadsdk.multipro.c.b(str2);
                                    if (!TextUtils.isEmpty(b2)) {
                                        arrayList.add(b2);
                                    }
                                }
                                d.a().a(queryParameter2, arrayList, booleanValue);
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (m2375("\uf1ca\u1cca솠ﾜ\uf1d5\u1cfe솠ﾖ\uf1d2᳝솥").intern().equals(str)) {
                        d.a().a(uri.getQueryParameter(intern4));
                        s.b(intern, m2375("\uf1ca\u1cca솠ﾜ\uf1d5\u1c98솧ﾞ\uf1d7᳔솤ﾛ\uf184\u1c98").intern() + String.valueOf(queryParameter));
                    } else if (m2375("\uf1d2᳗솦ﾬ\uf1ca᳙솵ﾊ\uf1cdᳱ솯ﾖ\uf1ca").intern().equals(str)) {
                        c.a().a();
                    } else if (m2375("\uf1d2᳗솦ﾬ\uf1ca᳙솵ﾊ\uf1cd᳭솱ﾓ\uf1d1᳙솥").intern().equals(str)) {
                        String b3 = com.bytedance.sdk.openadsdk.multipro.c.b(uri.getQueryParameter(intern3));
                        if (!TextUtils.isEmpty(b3)) {
                            c.a().a(C0077a.b(b3));
                        }
                    }
                }
            }
        }
        return null;
    }
}
