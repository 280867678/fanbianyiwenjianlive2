package com.bytedance.sdk.openadsdk.h;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.h.b;
import com.bytedance.sdk.openadsdk.h.b.c;
import com.bytedance.sdk.openadsdk.h.i;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: Preloader.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: e  reason: collision with root package name */
    private static volatile d f3213e;

    /* renamed from: f  reason: collision with root package name */
    private volatile c f3218f;

    /* renamed from: g  reason: collision with root package name */
    private volatile com.bytedance.sdk.openadsdk.h.a.c f3219g;

    /* renamed from: h  reason: collision with root package name */
    private volatile com.bytedance.sdk.openadsdk.h.a.b f3220h;

    /* renamed from: k  reason: collision with root package name */
    private volatile c f3223k;
    private volatile c l;
    private volatile String m;
    private volatile boolean n;

    /* renamed from: a  reason: collision with root package name */
    private volatile int f3214a = 163840;

    /* renamed from: b  reason: collision with root package name */
    private final SparseArray<Map<String, com.bytedance.sdk.openadsdk.h.b>> f3215b = new SparseArray<>(2);

    /* renamed from: i  reason: collision with root package name */
    private final HashSet<a> f3221i = new HashSet<>();

    /* renamed from: j  reason: collision with root package name */
    private final b.AbstractC0073b f3222j = new b.AbstractC0073b() { // from class: com.bytedance.sdk.openadsdk.h.d.1
        /* renamed from: ًًًًٍَََِِّّّْْٖٖٜٟٟٕٟٟٜٗٗٔٓٞٔٔٗٓٛٗٓٗٙ٘ٙ  reason: not valid java name and contains not printable characters */
        private static int m2175(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 860443847;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍََُُُُِِْْْٜٕٟٕٖٖٖٖٕٕٗٚٚ٘ٛٙ٘ٔ٘٘٘ٛٓٙ  reason: not valid java name and contains not printable characters */
        private static String m2176(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52895));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52065));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24831));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.bytedance.sdk.openadsdk.h.b.AbstractC0073b
        public void a(com.bytedance.sdk.openadsdk.h.b bVar) {
            int f2 = bVar.f();
            synchronized (d.this.f3215b) {
                Map map = (Map) d.this.f3215b.get(f2);
                if (map != null) {
                    map.remove(bVar.f3157h);
                }
            }
            if (e.f3241c) {
                Log.d(m2176("컋쬠悸ﾠ컏쬳悰ﾧ컆쬾悯ﾍ컺쬍悐ﾞ컻쬄悍").intern(), m2176("컾쬇悋ﾚ컭쬤悇ﾚ컼쬔悋ﾚ캳쭁悔ﾚ컦쭛惟").intern() + bVar.f3157h);
            }
        }
    };

    /* renamed from: c  reason: collision with root package name */
    private final b<Runnable> f3216c = new b<>();

    /* renamed from: d  reason: collision with root package name */
    private final ExecutorService f3217d = a(this.f3216c);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Preloader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final boolean f3232a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f3233b;

        /* renamed from: c  reason: collision with root package name */
        final int f3234c;

        /* renamed from: d  reason: collision with root package name */
        final String f3235d;

        /* renamed from: e  reason: collision with root package name */
        final Map<String, String> f3236e;

        /* renamed from: f  reason: collision with root package name */
        final String[] f3237f;

        a(boolean z, boolean z2, int i2, String str, Map<String, String> map, String[] strArr) {
            this.f3232a = z;
            this.f3233b = z2;
            this.f3234c = i2;
            this.f3235d = str;
            this.f3236e = map;
            this.f3237f = strArr;
        }

        /* renamed from: ًًٌٍٍَََََُُِّْْْْٕٜٟٖٕٟٕٜٔٙٔٙٗٛٗٚٓ٘ٛٝٞٛ  reason: not valid java name and contains not printable characters */
        private static String m2189(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 33293));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52104));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19335));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍٍٍََََُُُُِِّْٟٖٜٜٕٞٞٔٔٞٝٝٗٚٚٚٝٗٞٝ  reason: not valid java name and contains not printable characters */
        private static int m2190(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1792611686;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f3232a == aVar.f3232a && this.f3233b == aVar.f3233b && this.f3234c == aVar.f3234c) {
                return this.f3235d.equals(aVar.f3235d);
            }
            return false;
        }

        public int hashCode() {
            return ((((((this.f3232a ? 1 : 0) * 31) + (this.f3233b ? 1 : 0)) * 31) + this.f3234c) * 31) + this.f3235d.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Preloader.java */
    /* loaded from: classes.dex */
    public static final class b<T> extends LinkedBlockingDeque<T> {

        /* renamed from: a  reason: collision with root package name */
        private ThreadPoolExecutor f3238a;

        private b() {
        }

        /* renamed from: ًٌٍٍََََُِِّّْْْْْٖٕٜٟٕٟٜٟٕٛٓٓٛ٘ٗٔٛٗٞٔ٘ٞ  reason: not valid java name and contains not printable characters */
        private static String m2191(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18929));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46019));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 53027));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌٍٍٍٍٍََِِِّّٜٖٕٖٖٖٛٛٗٓٝٔٗٛٛٙ٘ٛ٘٘ٙٚ  reason: not valid java name and contains not printable characters */
        private static int m2192(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 35054248;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(ThreadPoolExecutor threadPoolExecutor) {
            synchronized (this) {
                if (this.f3238a != null) {
                    throw new IllegalStateException(m2191("䦨뎬콖\uffdf䦒뎢콍\uffdf䦞뎭콏ﾆ䧑뎠콂ﾓ䦝돣콐ﾚ䦅뎆콛ﾚ䦒뎶콗ﾐ䦃돫켊\uffdf䦞뎭콀ﾚ䧐").intern());
                } else if (threadPoolExecutor != null) {
                    this.f3238a = threadPoolExecutor;
                } else {
                    throw new NullPointerException(m2191("䦔뎻콆ﾜ䦄뎷콌ﾍ䧑뎢콑ﾘ䦄뎮콆ﾑ䦅돣콀ﾞ䦟돤콗\uffdf䦓뎦켃ﾑ䦄뎯콏\uffde").intern());
                }
            }
        }

        @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
        public boolean offer(T t) {
            synchronized (this) {
                int poolSize = this.f3238a.getPoolSize();
                int activeCount = this.f3238a.getActiveCount();
                int maximumPoolSize = this.f3238a.getMaximumPoolSize();
                if (activeCount < poolSize || poolSize >= maximumPoolSize) {
                    return offerFirst(t);
                }
                if (e.f3241c) {
                    Log.i(m2191("䦥뎂콤ﾠ䦡뎑콬ﾧ䦨뎜콷ﾫ").intern(), m2191("䦒뎱콆ﾞ䦅뎦켃ﾑ䦔뎴켃ﾏ䦃뎦콏ﾐ䦐뎧콆ﾍ䧑뎷콋ﾍ䦔뎢콇").intern());
                }
                return false;
            }
        }
    }

    private d() {
        this.f3216c.a((ThreadPoolExecutor) this.f3217d);
        this.f3215b.put(0, new HashMap());
        this.f3215b.put(1, new HashMap());
    }

    public static d c() {
        if (f3213e == null) {
            synchronized (d.class) {
                if (f3213e == null) {
                    f3213e = new d();
                }
            }
        }
        return f3213e;
    }

    public void d() {
        com.bytedance.sdk.openadsdk.h.g.d.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.d.3
            /* renamed from: ًًٌٌٌٌٌَََُُِِْْْْْٜٟٕٜٖٓٓٗٝٞٞٞ٘٘ٚ٘ٓٝٝٔٓ  reason: not valid java name and contains not printable characters */
            private static int m2179(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 906120008;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٍٍَََُُِِّْْٟٕٜٟٕٜٖٓٙٙٝٛٚٓٓٞٝٙٝٓٓٛٗٗٗ  reason: not valid java name and contains not printable characters */
            private static String m2180(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 38669));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 55294));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 43844));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                ArrayList<com.bytedance.sdk.openadsdk.h.b> arrayList = new ArrayList();
                synchronized (d.this.f3215b) {
                    int size = d.this.f3215b.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Map map = (Map) d.this.f3215b.get(d.this.f3215b.keyAt(i2));
                        if (map != null) {
                            arrayList.addAll(map.values());
                            map.clear();
                        }
                    }
                    d.this.f3216c.clear();
                }
                for (com.bytedance.sdk.openadsdk.h.b bVar : arrayList) {
                    bVar.a();
                    if (e.f3241c) {
                        Log.w(m2180("静ힿꬃﾠ靝\ud7acꬋﾧ靔힡ꬔﾍ靨힒ꬫﾞ革힛\uab36").intern(), m2180("靝힌ꬡﾓ面힟ꬠﾫ靬힍\uab2fￅ霭").intern() + bVar + m2180("霡ퟞ\uab27ﾞ靣힝ꬡﾓ靨힚\uab65\uffde霬").intern());
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bytedance.sdk.openadsdk.h.a.c cVar) {
        this.f3219g = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c b() {
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(c cVar) {
        this.f3218f = cVar;
    }

    public void a(int i2) {
        if (i2 > 0) {
            this.f3214a = i2;
        }
        if (e.f3241c) {
            Log.i("TAG_PROXY_Preloader", "MaxPreloadSize: " + i2);
        }
    }

    public synchronized void a(long j2, long j3, long j4) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c a() {
        return this.f3223k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z, String str) {
        this.m = str;
        this.n = z;
        if (e.f3241c) {
            Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, " + str);
        }
        HashSet hashSet = null;
        HashSet hashSet2 = null;
        com.bytedance.sdk.openadsdk.h.b bVar = null;
        if (str == null) {
            synchronized (this.f3221i) {
                if (!this.f3221i.isEmpty()) {
                    hashSet2 = new HashSet(this.f3221i);
                    this.f3221i.clear();
                }
            }
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    a(aVar.f3232a, aVar.f3233b, aVar.f3234c, aVar.f3235d, aVar.f3236e, aVar.f3237f);
                    if (e.f3241c) {
                        Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, resume preload: " + aVar.f3235d);
                    }
                }
                return;
            }
            return;
        }
        int i2 = e.f3246h;
        if (i2 == 3 || i2 == 2) {
            synchronized (this.f3215b) {
                int size = this.f3215b.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Map<String, com.bytedance.sdk.openadsdk.h.b> map = this.f3215b.get(this.f3215b.keyAt(i3));
                    if (map != null) {
                        Collection<com.bytedance.sdk.openadsdk.h.b> values = map.values();
                        if (values != null && !values.isEmpty()) {
                            if (hashSet == null) {
                                hashSet = new HashSet();
                            }
                            hashSet.addAll(values);
                        }
                        map.clear();
                    }
                }
            }
            if (!(hashSet == null || hashSet.isEmpty())) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    com.bytedance.sdk.openadsdk.h.b bVar2 = (com.bytedance.sdk.openadsdk.h.b) it2.next();
                    bVar2.a();
                    if (e.f3241c) {
                        Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, cancel preload: " + bVar2.f3156g);
                    }
                }
                if (i2 == 3) {
                    synchronized (this.f3221i) {
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            a aVar2 = (a) ((com.bytedance.sdk.openadsdk.h.b) it3.next()).n;
                            if (aVar2 != null) {
                                this.f3221i.add(aVar2);
                            }
                        }
                    }
                }
            }
        } else if (i2 == 1) {
            synchronized (this.f3215b) {
                Map<String, com.bytedance.sdk.openadsdk.h.b> map2 = this.f3215b.get(com.bytedance.sdk.openadsdk.h.b.b.a(z));
                if (map2 != null) {
                    bVar = map2.remove(str);
                }
            }
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public void a(boolean z, boolean z2, int i2, String str, String... strArr) {
        a(z, z2, i2, str, null, strArr);
    }

    public void a(boolean z, boolean z2, int i2, String str, Map<String, String> map, String... strArr) {
        com.bytedance.sdk.openadsdk.h.a.a aVar;
        if (e.f3241c) {
            Log.d("TAG_PROXY_Preloader", "preload start ！！！！");
        }
        if (z) {
            aVar = this.f3220h;
        } else {
            aVar = this.f3219g;
        }
        c cVar = this.f3218f;
        if (aVar == null || cVar == null) {
            if (e.f3241c) {
                Log.e("TAG_PROXY_Preloader", "cache or videoProxyDB null in Preloader!!!");
            }
        } else if (!TextUtils.isEmpty(str) && strArr != null && strArr.length > 0) {
            int i3 = i2 <= 0 ? this.f3214a : i2;
            String a2 = z2 ? str : com.bytedance.sdk.openadsdk.h.g.b.a(str);
            File d2 = aVar.d(a2);
            if (d2 == null || d2.length() < i3) {
                if (!f.a().a(com.bytedance.sdk.openadsdk.h.b.b.a(z), a2)) {
                    synchronized (this.f3215b) {
                        Map<String, com.bytedance.sdk.openadsdk.h.b> map2 = this.f3215b.get(z ? 1 : 0);
                        if (!map2.containsKey(a2)) {
                            a aVar2 = new a(z, z2, i3, str, map, strArr);
                            String str2 = this.m;
                            if (str2 != null) {
                                int i4 = e.f3246h;
                                if (i4 == 3) {
                                    synchronized (this.f3221i) {
                                        this.f3221i.add(aVar2);
                                    }
                                    if (e.f3241c) {
                                        Log.w("TAG_PROXY_Preloader", "cancel preload: " + str + ", add to pending queue");
                                    }
                                    return;
                                } else if (i4 == 2) {
                                    if (e.f3241c) {
                                        Log.w("TAG_PROXY_Preloader", "cancel preload: " + str);
                                    }
                                    return;
                                } else if (i4 == 1 && this.n == z && str2.equals(a2)) {
                                    if (e.f3241c) {
                                        Log.w("TAG_PROXY_Preloader", "cancel preload: " + str + ", it is playing");
                                    }
                                    return;
                                }
                            }
                            ArrayList arrayList = null;
                            List<i.b> a3 = com.bytedance.sdk.openadsdk.h.g.d.a(com.bytedance.sdk.openadsdk.h.g.d.a(map));
                            if (a3 != null) {
                                arrayList = new ArrayList(a3.size());
                                int size = a3.size();
                                for (int i5 = 0; i5 < size; i5++) {
                                    i.b bVar = a3.get(i5);
                                    if (bVar != null) {
                                        arrayList.add(new i.b(bVar.f3327a, bVar.f3328b));
                                    }
                                }
                            }
                            com.bytedance.sdk.openadsdk.h.b a4 = new b.a().a(aVar).a(cVar).a(str).b(a2).a(new l(com.bytedance.sdk.openadsdk.h.g.d.a(strArr))).a((List<i.b>) arrayList).a(i3).a(this.f3222j).a(aVar2).a();
                            map2.put(a2, a4);
                            this.f3217d.execute(a4);
                        }
                    }
                } else if (e.f3241c) {
                    Log.w("TAG_PROXY_Preloader", "has running proxy task, skip preload for key: " + str);
                }
            } else if (e.f3241c) {
                Log.i("TAG_PROXY_Preloader", "no need preload, file size: " + d2.length() + ", need preload size: " + i3);
            }
        }
    }

    public void a(String str) {
        a(false, false, str);
    }

    public void a(final boolean z, final boolean z2, final String str) {
        if (!TextUtils.isEmpty(str)) {
            com.bytedance.sdk.openadsdk.h.g.d.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.d.2
                /* renamed from: ًًًًًٍٍََُُُِِّّّّْْْٕٕٜٜٞٙٙٞٚٛٓٞ٘ٝٞٓٞٝٔ  reason: not valid java name and contains not printable characters */
                private static int m2177(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1016226734;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٌٌٌٌٍَُِِِِّّْْٖٜٜٕٕٜٖٙٚٛٓٔ٘ٙ٘ٛٗ٘ٓٔٝٛ  reason: not valid java name and contains not printable characters */
                private static String m2178(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 42550));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 33545));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 61552));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.h.b bVar;
                    synchronized (d.this.f3215b) {
                        Map map = (Map) d.this.f3215b.get(com.bytedance.sdk.openadsdk.h.b.b.a(z));
                        if (map != null) {
                            bVar = (com.bytedance.sdk.openadsdk.h.b) map.remove(z2 ? str : com.bytedance.sdk.openadsdk.h.g.b.a(str));
                        } else {
                            bVar = null;
                        }
                    }
                    if (bVar != null) {
                        bVar.a();
                    }
                }
            });
        }
    }

    private static ExecutorService a(final b<Runnable> bVar) {
        int a2 = com.bytedance.sdk.openadsdk.h.g.d.a();
        return new ThreadPoolExecutor(0, a2 < 1 ? 1 : a2 > 4 ? 4 : a2, 60L, TimeUnit.SECONDS, bVar, new ThreadFactory() { // from class: com.bytedance.sdk.openadsdk.h.d.4
            /* renamed from: ٌٍٍََُُِِّّْْْٟٖٟٟٟٕٖٜٞٝٙٝٞٚٞٞٙ٘ٞٗٚٝٚٞ٘ٞ  reason: not valid java name and contains not printable characters */
            private static String m2181(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 9726));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 40963));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 49279));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٌٍٍٍَُُِِّّْْٕٕٟٕٕٕٟٙٝٚٓٚٙٚٓٛٝٗٗٔٓ٘  reason: not valid java name and contains not printable characters */
            private static int m2182(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1877906385;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable) { // from class: com.bytedance.sdk.openadsdk.h.d.4.1
                    /* renamed from: ًٌٌٍٍٍُُّْٜٟٜٟٕٕٖٕٕ٘ٔٚٔٚٞٚٓٓٙٙٞٗٛٔٛٛٛٛٝٔ  reason: not valid java name and contains not printable characters */
                    private static int m2183(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ (-1284143919);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ًًًًًٌٌٍٍَِِِِِّْٟٜٖٕٜٖٖٜٜٞٛٙٗٛ٘ٚٔٗٓٝٝٝٚ  reason: not valid java name and contains not printable characters */
                    private static String m2184(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 54762));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 14654));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 35700));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            Process.setThreadPriority(10);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        super.run();
                    }
                };
                thread.setName(m2181("█ꁪ쀛ﾚ░ꀮ쀏ﾍ▛ꁯ쀐ﾞ▚ꀮ").intern() + thread.getId());
                thread.setDaemon(true);
                if (e.f3241c) {
                    Log.i(m2181("▪ꁂ쀸ﾠ▮ꁑ쀰ﾧ▧ꁜ쀯ﾍ▛ꁯ쀐ﾞ▚ꁦ쀍").intern(), m2181("▐ꁦ쀈\uffdf▎ꁱ쀚ﾓ░ꁢ쀛\uffdf▊ꁫ쀚ﾞ▚ꀹ쁟").intern() + thread.getName());
                }
                return thread;
            }
        }, new RejectedExecutionHandler() { // from class: com.bytedance.sdk.openadsdk.h.d.5
            /* renamed from: ًًٌٌٌٌَُُُِّّّّْٟٖٜٖٜٝٛٝٙٗٓٝٚٙٝٛٝٛٞٚ٘ٓٝٔ  reason: not valid java name and contains not printable characters */
            private static String m2185(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 28492));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 2814));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 43043));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًًٌَِّّْْٕٕٟٜٜٖٜٜٕٛ٘ٚٓٙٚٛٓٔٔٓٔٚ٘ٔٔٓ٘٘  reason: not valid java name and contains not printable characters */
            private static int m2186(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 535339413;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                try {
                    b.this.offerFirst(runnable);
                    if (e.f3241c) {
                        Log.i(m2185("漘િꡤﾠ漜બꡬﾧ漕ડ꡷ﾫ").intern(), m2185("漸ટꡐﾔ潬ઌꡆﾕ漩ઝꡗﾚ漨\u0adeꡊﾑ潬\u0a8eꡑﾚ漠ઑꡂﾛ漩ઌꠏ\uffdf漼ઋꡗ\uffdf漪ગꡑﾌ漸\u0adfꠂ\uffde").intern());
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }
}
