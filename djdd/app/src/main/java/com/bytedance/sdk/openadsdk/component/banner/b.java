package com.bytedance.sdk.openadsdk.component.banner;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.b.d;
import d.c.b.a.e.p;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: BannerAdManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static volatile b f1760a;

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<Context> f1761b;

    /* renamed from: c  reason: collision with root package name */
    private final o f1762c = n.f();

    /* compiled from: BannerAdManager.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًٍٍََُُُِِِْْٟٜٜٜٟٖٕٕٕٜٞٛٙ٘ٚٓٗٚٛٚٞٓٓ٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m1149(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1290256571;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٍٍَََُُِِّّّْْٖٖٟٟٟٟٖٕٕٜٝٛٛ٘ٚٗ٘ٔٝٞٔٝٚٓٗ  reason: not valid java name and contains not printable characters */
        private static String m1150(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13249));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 22259));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36756));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void a(@g0 com.bytedance.sdk.openadsdk.component.banner.a aVar);
    }

    private b(Context context) {
        this.f1761b = new WeakReference<>(context);
    }

    private void b(Context context) {
        this.f1761b = new WeakReference<>(context);
    }

    /* renamed from: ًًٌَََََُُُُُُِِِّّْْْْٖٟٖٕٜٖٛٙٞٚٗٓٓٙٝ٘ٛ  reason: not valid java name and contains not printable characters */
    private static String m1139(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50549));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13244));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38789));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌََََُُِّٟٖٜٕٝ٘ٙ٘ٞٔٙٚٞٗٛٝٝٙٙٓٙٙٔٔٝٗ  reason: not valid java name and contains not printable characters */
    private static int m1140(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 329733854;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static b a(@g0 Context context) {
        if (f1760a == null) {
            synchronized (b.class) {
                if (f1760a == null) {
                    f1760a = new b(context);
                }
            }
        } else {
            f1760a.b(context);
        }
        return f1760a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@g0 AdSlot adSlot, final a aVar) {
        this.f1762c.a(adSlot, (l) null, 1, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.banner.b.1
            /* renamed from: ٌٍٍََُِِِّّّّٕٖٜٕٖٟٖٟٕٔ٘ٙٙٓٙٞٗٗٗٔٚٝٛٙٙٔٔ  reason: not valid java name and contains not printable characters */
            private static int m1141(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-247025354);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٍٍَِِّْْٜٖٕٟٜٕٖٝٝٓٞٚٔ٘ٚٙٞٚٓٓ٘ٓٓٓٗٚٔٞٞٓ  reason: not valid java name and contains not printable characters */
            private static String m1142(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 52752));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 41486));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 41545));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i2, String str) {
                s.b(m1142("칒ꉯꈧﾑ칵ꉼꈈﾛ칝ꉯꈧﾞ칷ꉫꈻ").intern(), str + m1142("츰ꈮ").intern() + i2);
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar2) {
                if (aVar2.c() != null && !aVar2.c().isEmpty()) {
                    k kVar = aVar2.c().get(0);
                    if (kVar.T()) {
                        b.this.a(kVar, aVar);
                        return;
                    }
                    s.b(m1142("칒ꉯꈧﾑ칵ꉼꈈﾛ칝ꉯꈧﾞ칷ꉫꈻ").intern(), m1142("칒ꉯꈧﾑ칵ꉼﰶ\uabb5䟳얞ﭸ狚츿ﱱ\uf603뇅둪").intern());
                    a aVar3 = aVar;
                    if (aVar3 != null) {
                        aVar3.a();
                    }
                }
            }
        });
    }

    public void a(@g0 final AdSlot adSlot, @g0 final TTAdNative.BannerAdListener bannerAdListener) {
        this.f1762c.a(adSlot, (l) null, 1, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.banner.b.2
            /* renamed from: ًًًٌٍٍٍُُُُِِِّّّّْْْٕٟٜٟٜٕٔٔ٘ٔٙٛٛٝٙٛٝٙٚ  reason: not valid java name and contains not printable characters */
            private static int m1143(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1485558304);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٍٍٍَُِّّْْْْْٜٜٕٖٖٕٜٗٔٛٚٗٝ٘ٝٞٓٞٓٙٛٝٓ٘ٚٚ  reason: not valid java name and contains not printable characters */
            private static String m1144(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 26896));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 5913));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 33343));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i2, String str) {
                bannerAdListener.onError(i2, str);
                s.b(m1144("楒\u1778艑ﾑ極ᝫ艾ﾛ楝\u1778艑ﾞ楷\u177c艍").intern(), str + m1144("椰").intern() + i2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(com.bytedance.sdk.openadsdk.core.e.a aVar) {
                List<k> c2 = aVar.c();
                String intern = m1144("楒\u1778艑ﾑ極ᝫ艾ﾛ楝\u1778艑ﾞ楷\u177c艍").intern();
                if (c2 == null || aVar.c().isEmpty()) {
                    s.b(intern, m1144("楒\u1778艑ﾑ極ᝫ\udc40\uabb5\ue0f3炉\udb0e狚椿䥦홵뇅፪").intern());
                    bannerAdListener.onError(-4, g.a(-4));
                    return;
                }
                k kVar = aVar.c().get(0);
                if (kVar.T()) {
                    b.this.a(kVar, new a() { // from class: com.bytedance.sdk.openadsdk.component.banner.b.2.1
                        /* renamed from: ٌٍٍَََُِِِِِّّْٕٖٜٕٖٕٝٚٝٗ٘ٓٗ٘ٞٚٗٔٞٙٗٝٞ٘ٓ  reason: not valid java name and contains not printable characters */
                        private static String m1145(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 37267));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 15682));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 19162));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًًًًٌٌٌٌٍَُِِِّّٟٜٜٖٖٕٟٜٞٗٗٗٓٞ٘ٙٝٗٙٛٚٛٚ  reason: not valid java name and contains not printable characters */
                        private static int m1146(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ (-1276460891);
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // com.bytedance.sdk.openadsdk.component.banner.b.a
                        public void a(@g0 com.bytedance.sdk.openadsdk.component.banner.a aVar2) {
                            if (b.this.f1761b.get() != null) {
                                bannerAdListener.onBannerAdLoad(new e((Context) b.this.f1761b.get(), aVar2, adSlot));
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.component.banner.b.a
                        public void a() {
                            bannerAdListener.onError(-5, g.a(-5));
                        }
                    });
                    return;
                }
                s.b(intern, m1144("楒\u1778艑ﾑ極ᝫ\udc40\uabb5\ue0f3炉\udb0e狚").intern());
                bannerAdListener.onError(-4, g.a(-4));
            }
        });
    }

    private Context a() {
        WeakReference<Context> weakReference = this.f1761b;
        return (weakReference == null || weakReference.get() == null) ? n.a() : this.f1761b.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(@g0 final k kVar, @h0 final a aVar) {
        e.a(a()).g().a(kVar.z().get(0).a(), new d.i() { // from class: com.bytedance.sdk.openadsdk.component.banner.b.3
            /* renamed from: ًٌٌٍٍُُُِِِِِّّّٟٟٟٟٟٕٞٗٓ٘٘ٗٗٛ٘ٗ٘ٝٗٙ٘ٝٚٗ  reason: not valid java name and contains not printable characters */
            private static int m1147(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 392993080;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٍٍُِْٖٖٕٜٙٗٗ٘ٞٞٞٚٚ٘ٔٝٞٛٞٛٔٔٙٛٔٓٚٞٓٝ  reason: not valid java name and contains not printable characters */
            private static String m1148(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 29153));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 54045));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 2852));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.c.b.a.b.d.i
            public void a() {
            }

            @Override // d.c.b.a.b.d.i
            public void a(d.h hVar, boolean z) {
                if (hVar == null || hVar.a() == null) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.a();
                        return;
                    }
                    return;
                }
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a(new com.bytedance.sdk.openadsdk.component.banner.a(hVar.a(), kVar));
                }
            }

            @Override // d.c.b.a.e.p.a
            public void a(p<Bitmap> pVar) {
            }

            @Override // d.c.b.a.b.d.i
            public void b() {
            }

            @Override // d.c.b.a.e.p.a
            public void b(p<Bitmap> pVar) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }
        });
    }
}
