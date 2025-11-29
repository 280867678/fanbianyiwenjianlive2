package com.bytedance.sdk.openadsdk.core.h;

import android.os.Environment;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.aj;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.t;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.b.b;
import d.c.b.a.e.m;
import d.c.b.a.e.p;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: PlayableCache.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile a f2184a;

    /* renamed from: b  reason: collision with root package name */
    private String f2185b;

    /* renamed from: c  reason: collision with root package name */
    private Executor f2186c = Executors.newFixedThreadPool(2);

    /* renamed from: d  reason: collision with root package name */
    private Map<k, C0061a> f2187d = Collections.synchronizedMap(new HashMap());

    /* renamed from: e  reason: collision with root package name */
    private Map<String, JSONObject> f2188e = Collections.synchronizedMap(new HashMap());

    /* renamed from: f  reason: collision with root package name */
    private AtomicBoolean f2189f = new AtomicBoolean(false);

    /* renamed from: g  reason: collision with root package name */
    private Set<String> f2190g = Collections.synchronizedSet(new HashSet());

    /* compiled from: PlayableCache.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0061a {

        /* renamed from: a  reason: collision with root package name */
        long f2200a;

        /* renamed from: b  reason: collision with root package name */
        long f2201b;

        /* renamed from: c  reason: collision with root package name */
        long f2202c;

        /* renamed from: d  reason: collision with root package name */
        long f2203d;

        private C0061a() {
        }

        /* renamed from: ًٌٌٍٍَُُِّّّٜٟٜٕٕٜٖٟٟٓٚٛٝٞٞٗٛٚٝ٘ٔٓٓٞٙٛٗٚ  reason: not valid java name and contains not printable characters */
        private static int m1387(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 725335119;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌٍَُُُُِِّّّّْْٕٜٖٖٕٗٚٓٓٙٔٗٓٛٚٙٝٙٛٗٗ  reason: not valid java name and contains not printable characters */
        private static String m1388(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 19721));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37484));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 34472));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public long a() {
            return this.f2201b - this.f2200a;
        }

        public long b() {
            return this.f2203d - this.f2202c;
        }

        public C0061a c(long j2) {
            this.f2202c = j2;
            return this;
        }

        public C0061a d(long j2) {
            this.f2203d = j2;
            return this;
        }

        public C0061a a(long j2) {
            this.f2200a = j2;
            return this;
        }

        public C0061a b(long j2) {
            this.f2201b = j2;
            return this;
        }
    }

    private a() {
    }

    /* renamed from: ًًٌَُِِِِِْْْٕٜٖٖٖٕٖٕٜٕٟٝٗٚٚٗٙٙٛ٘ٚ٘ٙٚٔ٘ٔ  reason: not valid java name and contains not printable characters */
    private static String m1379(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 39653));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43937));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 51909));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌَُُُُِِِِّْْْْٖٕٕٖٜٜٜٖٓٓٙٞٙٝٓٚٗٓٝ٘ٞٓ  reason: not valid java name and contains not printable characters */
    private static int m1380(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1657655238;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private boolean c(File file) {
        String[] list;
        if (file == null || !file.isDirectory() || (list = file.list()) == null || list.length <= 0) {
            return false;
        }
        return Arrays.asList(list).contains(m1379("验ꯏ쪡ﾚ骝\uab8f쪭ﾋ骈ꯍ").intern());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d() {
        File file;
        if (TextUtils.isEmpty(this.f2185b)) {
            try {
                if ((m1379("骈ꯎ쪰ﾑ骑ꯄ쪡").intern().equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) && n.a().getExternalCacheDir() != null) {
                    file = n.a().getExternalCacheDir();
                } else {
                    file = n.a().getCacheDir();
                }
                File file2 = new File(file, m1379("骕ꯍ쪤ﾆ骄ꯃ쪩ﾚ").intern());
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                this.f2185b = file2.getAbsolutePath();
            } catch (Throwable th) {
                s.e(m1379("骵ꯍ쪤ﾆ骄ꯃ쪩ﾚ骦ꯀ쪦ﾗ骀").intern(), m1379("验ꯏ쪬ﾋ髅ꯓ쪪ﾐ骑\uab81쪵ﾞ骑ꯉ쫥ﾚ骗ꯓ쪪ﾍ髟\uab81").intern() + th);
            }
        }
        return this.f2185b;
    }

    public void b() {
        if (!this.f2189f.get()) {
            this.f2186c.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.h.a.1
                /* renamed from: ًًًٌٍُُِّّْْْٖٖٜٜٟٖٖٔٔٞٞ٘ٙٓٚٝٓٝٚ٘ٓٙٗٚٝ٘ٗ  reason: not valid java name and contains not printable characters */
                private static int m1381(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-397787379);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ٌٍٍَُِّْْْٜٜٜٕٜٙٛٝٓٗٞٔٞ٘٘ٔ٘ٞٝٞٔٙٗٝٞٓٔٙٓٙ  reason: not valid java name and contains not printable characters */
                private static String m1382(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 58597));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 26019));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 55749));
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
                    File[] listFiles;
                    try {
                        String c2 = a.this.c();
                        if (!TextUtils.isEmpty(c2)) {
                            File file = new File(c2);
                            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                                for (File file2 : listFiles) {
                                    try {
                                        a.this.a(new File(file2, m1382("\ue491旗\ud99aﾐ\ue495旆\ud9abﾠ\ue484旇\ud99aﾌ\ue481旈\ud99aﾜ\ue48d旆\ud9a6ﾔ\ue4ba旑\ud9a0ﾌ\ue4cb旇\ud9a4ﾋ").intern()), true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                    a.this.f2189f.set(true);
                }
            });
        }
    }

    public static a a() {
        if (f2184a == null) {
            synchronized (a.class) {
                if (f2184a == null) {
                    f2184a = new a();
                }
            }
        }
        return f2184a;
    }

    public void b(final k kVar) {
        if (kVar == null || kVar.t() == null || TextUtils.isEmpty(kVar.t().i())) {
            b.a(n.a(), kVar, -701, (String) null);
            return;
        }
        final String i2 = kVar.t().i();
        if (!this.f2190g.contains(i2)) {
            this.f2187d.put(kVar, new C0061a().a(System.currentTimeMillis()));
            b.a(n.a(), kVar);
            final String a2 = j.a(i2);
            final File file = new File(c(), a2);
            if (c(file)) {
                b.a(n.a(), kVar, -702, (String) null);
                b(file);
                this.f2187d.remove(kVar);
                return;
            }
            try {
                com.bytedance.sdk.openadsdk.utils.k.c(file);
            } catch (Throwable unused) {
            }
            this.f2190g.add(i2);
            e.a(n.a()).a(i2, new b.AbstractC0187b() { // from class: com.bytedance.sdk.openadsdk.core.h.a.2
                /* renamed from: ًٍََُُُُِّّّْٕٖٕٖٖٟٕٕٟٜٕٜٓٞٗٝٔٝٚٞ٘ٛٙٛٞٞ٘  reason: not valid java name and contains not printable characters */
                private static String m1383(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 59282));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 35148));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 1236));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٍََََُُُُُِّْْٜٟٕٜٟٖٜٕٕٟٜٗٗٔٚٗٓٛٛ٘ٓٓٛ  reason: not valid java name and contains not printable characters */
                private static int m1384(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ (-394959343);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // d.c.b.a.b.b.AbstractC0187b
                public File a(String str) {
                    return null;
                }

                @Override // d.c.b.a.b.c.a
                public void a(long j2, long j3) {
                }

                @Override // d.c.b.a.e.p.a
                public void a(final p<File> pVar) {
                    a.this.f2190g.remove(i2);
                    final C0061a aVar = (C0061a) a.this.f2187d.remove(kVar);
                    if (aVar != null) {
                        aVar.b(System.currentTimeMillis());
                    }
                    if (pVar == null || pVar.f7462a == null) {
                        int i3 = -700;
                        if (pVar != null) {
                            long j2 = pVar.f7468g;
                            if (j2 != 0) {
                                i3 = Long.valueOf(j2).intValue();
                            }
                        }
                        b.a(n.a(), kVar, i3, (String) null);
                        return;
                    }
                    a.this.f2186c.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.h.a.2.1
                        /* renamed from: ًًًًًٌٍٍَََََُِّّْْٟٟٟٟٖٜٕٖٟٟٟٟٖٟ٘ٗٛٛٝٓٛ  reason: not valid java name and contains not printable characters */
                        private static String m1385(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i4 = 0; i4 < charArray.length; i4++) {
                                switch (i4 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i4] ^ 23023));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i4] ^ 35066));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i4] ^ 56002));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i4] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًًٌٌٌٍٍٍٍََُِِّّٖٟٟٜٟٝٔٔٙٗٗٙٓٔٚٓٛٙ٘ٚ٘ٗٗ  reason: not valid java name and contains not printable characters */
                        private static int m1386(int i4) {
                            int[] iArr = new int[4];
                            iArr[3] = (i4 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i4 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i4 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i4 & ISdkLite.REGION_UNSET;
                            for (int i5 = 0; i5 < iArr.length; i5++) {
                                iArr[i5] = iArr[i5] ^ 426395713;
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            long j3;
                            try {
                                if (aVar != null) {
                                    aVar.c(System.currentTimeMillis());
                                }
                                aj.a(((File) pVar.f7462a).getAbsolutePath(), a.this.c());
                                if (aVar != null) {
                                    aVar.d(System.currentTimeMillis());
                                }
                                long j4 = 0;
                                if (aVar != null) {
                                    j4 = aVar.a();
                                    j3 = aVar.b();
                                } else {
                                    j3 = 0;
                                }
                                b.a(n.a(), kVar, j4, j3);
                                a.this.a(file);
                                try {
                                    a.this.a(new File(file, m1385("妛袎\uda9dﾐ妟袟\udaacﾠ妎袞\uda9dﾌ妋袑\uda9dﾜ妇袟\udaa1ﾔ妰袈\udaa7ﾌ姁袞\udaa3ﾋ").intern()), true);
                                } catch (Throwable unused2) {
                                }
                            } catch (Throwable th) {
                                s.c(m1385("妿袖\udaa3ﾆ妎袘\udaaeﾚ妬袛\udaa1ﾗ妊").intern(), m1385("妚袔\udab8ﾖ妟裚\udaa7ﾍ妝袕\udab0ￅ姏").intern(), th);
                                b.a(n.a(), kVar, -704, th.getMessage());
                            }
                            try {
                                ((File) pVar.f7462a).delete();
                            } catch (Throwable unused3) {
                            }
                        }
                    });
                }

                @Override // d.c.b.a.b.b.AbstractC0187b
                public void a(String str, File file2) {
                }

                @Override // d.c.b.a.b.b.AbstractC0187b
                public File b(String str) {
                    String d2 = a.this.d();
                    return new File(d2, a2 + m1383("\ue7bc褶ҽﾏ").intern());
                }

                @Override // d.c.b.a.e.p.a
                public void b(p<File> pVar) {
                    m mVar;
                    int i3;
                    a.this.f2190g.remove(i2);
                    a.this.f2187d.remove(kVar);
                    int i4 = -700;
                    String str = null;
                    if (pVar != null) {
                        long j2 = pVar.f7468g;
                        if (j2 != 0) {
                            i4 = Long.valueOf(j2).intValue();
                        } else {
                            d.c.b.a.f.a aVar = pVar.f7464c;
                            if (!(aVar == null || (mVar = aVar.f7477a) == null || (i3 = mVar.f7445a) == 0)) {
                                i4 = i3;
                            }
                        }
                        d.c.b.a.f.a aVar2 = pVar.f7464c;
                        if (aVar2 != null) {
                            str = aVar2.getMessage();
                        }
                    }
                    b.a(n.a(), kVar, i4, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        File file = new File(d(), m1379("骂ꯀ쪨ﾚ骖").intern());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public boolean a(k kVar) {
        if (!(!this.f2189f.get() || kVar == null || kVar.t() == null || kVar.t().i() == null)) {
            try {
                String a2 = j.a(kVar.t().i());
                if (this.f2188e.get(a2) == null) {
                    return false;
                }
                return c(new File(c(), a2));
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(File file, boolean z) {
        byte[] d2;
        if (file == null) {
            return null;
        }
        try {
            if (!file.exists() || !file.isFile() || !file.canRead() || (d2 = com.bytedance.sdk.openadsdk.utils.k.d(file)) == null || d2.length <= 0) {
                return null;
            }
            String b2 = com.bytedance.sdk.openadsdk.core.a.b(new String(d2), com.bytedance.sdk.openadsdk.core.b.d());
            if (TextUtils.isEmpty(b2)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(b2);
            if (z && jSONObject.length() > 0) {
                this.f2188e.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    private void b(File file) {
        try {
            if (file.exists()) {
                long currentTimeMillis = System.currentTimeMillis();
                if (!file.setLastModified(currentTimeMillis)) {
                    file.renameTo(file);
                    if (file.lastModified() < currentTimeMillis) {
                        String intern = m1379("骵ꯍ쪤ﾆ骄ꯃ쪩ﾚ骦ꯀ쪦ﾗ骀").intern();
                        s.d(intern, m1379("骩ꯀ쪶ﾋ髅ꯌ쪪ﾛ验ꯇ쪬ﾚ骁\uab81쪡ﾞ骑ꯄ쫥").intern() + new Date(file.lastModified()) + m1379("髅ꯈ쪶\uffdf骋ꯎ쪱\uffdf骖ꯄ쪱\uffdf骃ꯎ쪷\uffdf骃ꯈ쪩ﾚ髅").intern() + file.getAbsolutePath());
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public WebResourceResponse a(String str, String str2, String str3) {
        try {
        } catch (Throwable th) {
            s.c(m1379("骵ꯍ쪤ﾆ骄ꯃ쪩ﾚ骦ꯀ쪦ﾗ骀").intern(), m1379("骕ꯍ쪤ﾆ骄ꯃ쪩ﾚ髅ꯈ쪫ﾋ骀ꯓ쪦ﾚ骕ꯕ쫥ﾚ骗ꯓ쪪ﾍ髟\uab81").intern(), th);
        }
        if (!this.f2189f.get() || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return null;
        }
        try {
            if (str3.startsWith(m1379("骍ꯕ쪱ﾏ").intern()) && str3.contains(m1379("髚").intern())) {
                str3 = str3.split(m1379("骹\uab9e").intern())[0];
                if (str3.endsWith(m1379("髊").intern())) {
                    str3 = str3.substring(0, str3.length() - 1);
                }
            }
        } catch (Throwable unused) {
        }
        String a2 = t.a(n.a(), str3);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        String a3 = j.a(str);
        if (TextUtils.isEmpty(a3)) {
            return null;
        }
        File file = new File(c(), a3);
        if (c(file)) {
            String a4 = a(str2);
            if (TextUtils.isEmpty(a4)) {
                return null;
            }
            String replace = str3.replace(a4, "");
            if (TextUtils.isEmpty(replace)) {
                return null;
            }
            File file2 = new File(file, replace);
            if (a(a3, replace, file2)) {
                return new WebResourceResponse(a2, m1379("骐ꯕ쪣ￒ髝").intern(), new FileInputStream(file2));
            }
        }
        return null;
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(m1379("骹\uab9e").intern());
        String intern = m1379("验ꯏ쪡ﾚ骝\uab8f쪭ﾋ骈ꯍ").intern();
        if (split != null && split.length == 2) {
            if (split[0] != null && split[0].endsWith(m1379("髊").intern())) {
                str = str.substring(0, split.length - 1);
            }
            if (split[0] != null && split[0].endsWith(intern)) {
                str = split[0];
            }
        }
        return str.replace(intern, "");
    }

    private boolean a(String str, String str2, File file) {
        JSONObject jSONObject;
        String optString;
        return (file == null || !file.exists() || (jSONObject = this.f2188e.get(str)) == null || (optString = jSONObject.optString(str2)) == null || !optString.equalsIgnoreCase(j.a(file))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        b(file);
        try {
            h.b().p().a(file);
        } catch (Throwable unused) {
        }
    }
}
