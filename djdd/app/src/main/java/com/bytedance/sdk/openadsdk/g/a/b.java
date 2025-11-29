package com.bytedance.sdk.openadsdk.g.a;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.g.a.a;
import com.bytedance.sdk.openadsdk.g.a.c;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.e.o;
import d.c.b.a.e.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: GifLoader.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final o f3083a;

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f3084b = Executors.newCachedThreadPool();

    /* renamed from: c  reason: collision with root package name */
    private final Handler f3085c = new Handler(Looper.getMainLooper());

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, d> f3086d = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifLoader.java */
    /* loaded from: classes.dex */
    public static class a implements AbstractC0072b {
        a() {
        }

        /* renamed from: ًٌٌٍٍٍٍٍٍٍٍَُِِِّّْْْٟٟٕٕٕٟٟٔٙ٘ٔٛٗٞٚٚٛٗٓ  reason: not valid java name and contains not printable characters */
        private static String m2093(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54484));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 39391));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 14080));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍٍََِٜٕٕٖٟٖٜٟٜٙٗ٘ٞٚٗ٘ٚٛٓٚٞٙٗٗٚ٘ٝٙٝ٘  reason: not valid java name and contains not printable characters */
        private static int m2094(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-899438667);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.g.a.b.AbstractC0072b
        public void a() {
        }

        @Override // com.bytedance.sdk.openadsdk.g.a.b.AbstractC0072b
        public void a(c cVar) {
        }

        @Override // com.bytedance.sdk.openadsdk.g.a.b.AbstractC0072b
        public void a(String str, byte[] bArr) {
        }

        @Override // com.bytedance.sdk.openadsdk.g.a.b.AbstractC0072b
        public void b(c cVar) {
        }
    }

    /* compiled from: GifLoader.java */
    /* renamed from: com.bytedance.sdk.openadsdk.g.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0072b {
        /* renamed from: ًًًٌٌٍٍٍَُِِِّْٖٕٕٕٕٖٟٖٕٞٗٛٛٝٗٔ٘ٗٔٞ٘ٔٙ٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m2095(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 197777186;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٌٍٍٍََُْٜٟٕٞٝ٘ٗ٘ٔ٘ٝٛٛٛٙٙٔٗٔٓٔٗ٘ٝٔٗٗٗٛ  reason: not valid java name and contains not printable characters */
        private static String m2096(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 53375));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35878));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 30474));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void a(c cVar);

        void a(String str, byte[] bArr);

        void b(c cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifLoader.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        com.bytedance.sdk.openadsdk.g.a.c f3108a;

        /* renamed from: b  reason: collision with root package name */
        p f3109b;

        /* renamed from: c  reason: collision with root package name */
        List<AbstractC0072b> f3110c = Collections.synchronizedList(new ArrayList());

        /* renamed from: d  reason: collision with root package name */
        d.c.b.a.f.a f3111d;

        /* renamed from: e  reason: collision with root package name */
        byte[] f3112e;

        public d(com.bytedance.sdk.openadsdk.g.a.c cVar, AbstractC0072b bVar) {
            this.f3108a = cVar;
            a(bVar);
        }

        /* renamed from: ًٌٌٌٍَُُِِْْْْْْٕٕٜٜٜٓٙٚٛٝٔٙٛٔٔٞٓٞٞٗ٘ٞٙ٘  reason: not valid java name and contains not printable characters */
        private static String m2099(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59842));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57861));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 514));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٌُِْْٜٕٖٜٖٕٙٓٝٚٚٚٛٓٝٗٛٛٓٔٓٗٗٞٓٚٞ٘ٗ  reason: not valid java name and contains not printable characters */
        private static int m2100(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-844804918);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(AbstractC0072b bVar) {
            if (bVar != null) {
                this.f3110c.add(bVar);
            }
        }

        boolean a() {
            return this.f3111d == null && this.f3112e != null;
        }
    }

    public b(o oVar) {
        this.f3083a = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final String str, final AbstractC0072b bVar, int i2, int i3, ImageView.ScaleType scaleType) {
        byte[] bArr;
        String a2 = com.bytedance.sdk.openadsdk.g.a.a.a().a(str, i2, i3, scaleType);
        final a.C0071a b2 = com.bytedance.sdk.openadsdk.g.a.a.a().b(a2);
        if (b2 == null || (bArr = b2.f3082a) == null) {
            d dVar = this.f3086d.get(a2);
            if (dVar != null) {
                dVar.a(bVar);
                return;
            }
            com.bytedance.sdk.openadsdk.g.a.c a3 = a(str, i2, i3, scaleType, a2);
            d dVar2 = new d(a3, bVar);
            this.f3083a.a(a3);
            this.f3086d.put(a2, dVar2);
            return;
        }
        final c cVar = new c(bArr, bVar, a2, str);
        this.f3085c.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.g.a.b.3
            /* renamed from: ًًٌٌٌٌٍٍٍَّْْْٟٖٜٕٟٜٕٟٝ٘ٞٝٝٓٙٓٔٛ٘ٞٙٞٔٔٙٙ  reason: not valid java name and contains not printable characters */
            private static String m2089(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i4 = 0; i4 < charArray.length; i4++) {
                    switch (i4 % 4) {
                        case 0:
                            sb.append((char) (charArray[i4] ^ 51639));
                            break;
                        case 1:
                            sb.append((char) (charArray[i4] ^ 19519));
                            break;
                        case 2:
                            sb.append((char) (charArray[i4] ^ 21410));
                            break;
                        default:
                            sb.append((char) (charArray[i4] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٌٍٍٍََََُُِٜٕٜٟٝٔٞٓٞٔٞٗٗ٘ٝٗٙٞٙٙٔٝٚٓٛٞ  reason: not valid java name and contains not printable characters */
            private static int m2090(int i4) {
                int[] iArr = new int[4];
                iArr[3] = (i4 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i4 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i4 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i4 & ISdkLite.REGION_UNSET;
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    iArr[i5] = iArr[i5] ^ 1728541575;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC0072b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(str, b2.f3082a);
                }
                AbstractC0072b bVar3 = bVar;
                if (bVar3 != null) {
                    bVar3.a(cVar);
                }
            }
        });
    }

    /* renamed from: ًًٍٍَُُُُِِّّْْْٜٟٕٕٟٝٛٔٓٔٗٓٔٞٝٙٗٝٚٙٛٚٗٝ  reason: not valid java name and contains not printable characters */
    private static int m2083(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1905895239;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍََِِّّّّْْْٖٜٕٕٟٖٟٖٝٔٛٝٔٚٓٝٝٛ٘ٙٛٔٔ  reason: not valid java name and contains not printable characters */
    private static String m2084(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5031));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 52873));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57006));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(String str, AbstractC0072b bVar, int i2, int i3) {
        a(str, bVar, i2, i3, ImageView.ScaleType.CENTER_INSIDE);
    }

    public void a(final String str, final AbstractC0072b bVar, final int i2, final int i3, final ImageView.ScaleType scaleType) {
        if (bVar != null) {
            this.f3085c.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.g.a.b.1
                /* renamed from: ًًًًٌٌٍََُِّّْْْْْٕٟٟٜٖٔٓٓٔٞٓٝٗٞٛٞٞٞٝٔٞٞ  reason: not valid java name and contains not printable characters */
                private static String m2085(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i4 = 0; i4 < charArray.length; i4++) {
                        switch (i4 % 4) {
                            case 0:
                                sb.append((char) (charArray[i4] ^ 26721));
                                break;
                            case 1:
                                sb.append((char) (charArray[i4] ^ 49413));
                                break;
                            case 2:
                                sb.append((char) (charArray[i4] ^ 60956));
                                break;
                            default:
                                sb.append((char) (charArray[i4] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٌٌٌٍٍٍٍٍَََِِِّْْٜٜٟٜٖٕٕٖٗٓٙٗ٘ٚٔٗٓٝٓ٘ٗ٘  reason: not valid java name and contains not printable characters */
                private static int m2086(int i4) {
                    int[] iArr = new int[4];
                    iArr[3] = (i4 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i4 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i4 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i4 & ISdkLite.REGION_UNSET;
                    for (int i5 = 0; i5 < iArr.length; i5++) {
                        iArr[i5] = iArr[i5] ^ 1731348689;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    AbstractC0072b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.a();
                    }
                }
            });
        }
        this.f3084b.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.g.a.b.2
            /* renamed from: ًٌٍََِِِْْٕٕٜٕ٘ٝٛٗٚٝٓٔٝٓٗٝٛٝٓٓٝٗٙٓٚٚٞٛٛٛ  reason: not valid java name and contains not printable characters */
            private static int m2087(int i4) {
                int[] iArr = new int[4];
                iArr[3] = (i4 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i4 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i4 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i4 & ISdkLite.REGION_UNSET;
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    iArr[i5] = iArr[i5] ^ (-1708319928);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٌٍٍٍَُُُُّّّْْٖٟٟٚ٘٘ٔٙٞٞ٘٘ٙ٘ٙٓٓٓٞٗٗ  reason: not valid java name and contains not printable characters */
            private static String m2088(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i4 = 0; i4 < charArray.length; i4++) {
                    switch (i4 % 4) {
                        case 0:
                            sb.append((char) (charArray[i4] ^ 30614));
                            break;
                        case 1:
                            sb.append((char) (charArray[i4] ^ 15607));
                            break;
                        case 2:
                            sb.append((char) (charArray[i4] ^ 52518));
                            break;
                        default:
                            sb.append((char) (charArray[i4] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.b(str, bVar, i2, i3, scaleType);
            }
        });
    }

    /* compiled from: GifLoader.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f3103a;

        /* renamed from: b  reason: collision with root package name */
        private final AbstractC0072b f3104b;

        /* renamed from: c  reason: collision with root package name */
        private final String f3105c;

        /* renamed from: d  reason: collision with root package name */
        private final String f3106d;

        /* renamed from: e  reason: collision with root package name */
        private final d.c.b.a.f.a f3107e;

        public c(byte[] bArr, AbstractC0072b bVar, String str, String str2) {
            this.f3103a = bArr;
            this.f3104b = bVar;
            this.f3105c = str;
            this.f3106d = str2;
            this.f3107e = null;
        }

        /* renamed from: ًًًٌٌٍٍََُِّّّّْْٟٟٜٟٜٜٟٚ٘ٗٓٛٗٛٞٙٞٔٛٔٛٝٞ  reason: not valid java name and contains not printable characters */
        private static int m2097(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 847567889;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍٍٍٍَُِِّْْٟٕٖٜٜٟٖٟٜٖٜٛٗٔ٘ٗ٘ٝ٘ٙٗٗ٘ٞٓٔ  reason: not valid java name and contains not printable characters */
        private static String m2098(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 29751));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43594));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31164));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public c(d.c.b.a.f.a aVar, AbstractC0072b bVar, String str, String str2) {
            this.f3107e = aVar;
            this.f3104b = bVar;
            this.f3105c = str;
            this.f3106d = str2;
            this.f3103a = null;
        }
    }

    private com.bytedance.sdk.openadsdk.g.a.c a(final String str, int i2, int i3, ImageView.ScaleType scaleType, final String str2) {
        return new com.bytedance.sdk.openadsdk.g.a.c(str, new c.a() { // from class: com.bytedance.sdk.openadsdk.g.a.b.4
            /* renamed from: ًًٌٌٍٍٍٍََُُُِِِّْْٖٕٜٕٖٜٟٞٙٞٞٗٞٗٛٚٚٙٞٚٗ  reason: not valid java name and contains not printable characters */
            private static int m2091(int i4) {
                int[] iArr = new int[4];
                iArr[3] = (i4 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i4 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i4 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i4 & ISdkLite.REGION_UNSET;
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    iArr[i5] = iArr[i5] ^ 1567146429;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٌٍٍَِِِّّْْْْْٟٖٟٕٖٜٖٟٖٕٜٟ٘ٗٓٝٝٓٚٛٔ  reason: not valid java name and contains not printable characters */
            private static String m2092(String str3) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str3.toCharArray();
                for (int i4 = 0; i4 < charArray.length; i4++) {
                    switch (i4 % 4) {
                        case 0:
                            sb.append((char) (charArray[i4] ^ 4625));
                            break;
                        case 1:
                            sb.append((char) (charArray[i4] ^ 49023));
                            break;
                        case 2:
                            sb.append((char) (charArray[i4] ^ 4494));
                            break;
                        default:
                            sb.append((char) (charArray[i4] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.g.a.c.a
            public void a(String str3, byte[] bArr) {
                d dVar = (d) b.this.f3086d.get(str2);
                if (dVar != null) {
                    for (AbstractC0072b bVar : dVar.f3110c) {
                        if (bVar != null) {
                            bVar.a(str3, bArr);
                        }
                    }
                }
            }

            @Override // d.c.b.a.e.p.a
            public void b(p<byte[]> pVar) {
                d dVar = (d) b.this.f3086d.remove(str2);
                if (dVar != null) {
                    dVar.f3109b = pVar;
                    dVar.f3111d = pVar.f7464c;
                    b.this.a(str2, str, dVar);
                }
            }

            @Override // d.c.b.a.e.p.a
            public void a(p<byte[]> pVar) {
                d dVar = (d) b.this.f3086d.remove(str2);
                if (dVar != null) {
                    dVar.f3109b = pVar;
                    dVar.f3112e = pVar.f7462a;
                    b.this.a(str2, str, dVar);
                }
            }
        }, i2, i3, scaleType, Bitmap.Config.RGB_565);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, d dVar) {
        if (dVar != null) {
            boolean a2 = dVar.a();
            List<AbstractC0072b> list = dVar.f3110c;
            if (list != null) {
                for (AbstractC0072b bVar : list) {
                    if (bVar != null) {
                        if (a2) {
                            bVar.a(new c(dVar.f3112e, bVar, str, str2));
                        } else {
                            bVar.b(new c(dVar.f3111d, bVar, str, str2));
                        }
                    }
                }
                dVar.f3110c.clear();
            }
        }
    }

    public static a a() {
        return new a();
    }
}
