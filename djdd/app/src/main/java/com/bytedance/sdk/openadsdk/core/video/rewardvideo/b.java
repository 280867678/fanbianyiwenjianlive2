package com.bytedance.sdk.openadsdk.core.video.rewardvideo;

import a.b.a.h0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.r;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import d.c.b.a.b.b;
import d.c.b.a.e.p;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullScreenVideoCache.java */
/* loaded from: classes.dex */
public class b {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static volatile b f2567a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f2568b;

    /* renamed from: c  reason: collision with root package name */
    private final i f2569c;

    /* renamed from: d  reason: collision with root package name */
    private Map<k, Long> f2570d = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FullScreenVideoCache.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        /* renamed from: ًٌٌٌٍٍٍَُِّْْٖٟٟٖٜٖٜٙٝٙٔٞٙٚٝٞٚٝٙٗٞٗٚ٘ٓٛٔ  reason: not valid java name and contains not printable characters */
        private static int m1713(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1609382829);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٍٍٍََُُُِِّْْٟٕٕٟٜٟٟٛٚٙٚٞٗٗٚٗٙ٘ٝٔٔٛٛٚ  reason: not valid java name and contains not printable characters */
        private static String m1714(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58319));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44109));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 22362));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(boolean z, T t);
    }

    private b(Context context) {
        this.f2568b = context == null ? n.a() : StubApp.getOrigApplicationContext(context.getApplicationContext());
        this.f2569c = new i(this.f2568b, m1705("Ⳓ\ue6e6廚ﾙⳔ\ue6fa廩ﾠⳒ\ue6f5廷ﾚⳄ\ue6f8廚ﾉⳈ\ue6f2廠ﾐ").intern());
    }

    /* renamed from: ًًٍٍَُُِٟٟٕٖٖٟٜٕٖٕٔٓٝٗٙ٘ٚٓٛٙٛٓٚٙٙٗٓٛٝٓٔٗ  reason: not valid java name and contains not printable characters */
    private static String m1705(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 11425));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 59030));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 24197));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌَُُُِّْْْٖٕٟٖٜٟٕٜٟٚٓٞٔٝٚٛٞٛٓٗ٘ٝٝٓٝٙٓٞٞ  reason: not valid java name and contains not printable characters */
    private static int m1706(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1222084172;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @h0
    public AdSlot b(String str) {
        return this.f2569c.e(str);
    }

    public k c(String str) {
        k a2;
        long b2 = this.f2569c.b(str);
        boolean c2 = this.f2569c.c(str);
        if (!(System.currentTimeMillis() - b2 < 10800000) || c2) {
            return null;
        }
        try {
            String a3 = this.f2569c.a(str);
            if (TextUtils.isEmpty(a3) || (a2 = c.a(new JSONObject(a3))) == null || a2.t() == null) {
                return null;
            }
            r t = a2.t();
            if (!TextUtils.isEmpty(a(t.g(), t.j(), str))) {
                return a2;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public void b(AdSlot adSlot) {
        this.f2569c.b(adSlot);
    }

    public void a(String str) {
        this.f2569c.d(str);
    }

    @h0
    public AdSlot b() {
        return this.f2569c.a();
    }

    public void a() {
        File file;
        File[] listFiles;
        File file2;
        File[] listFiles2;
        try {
            int i2 = Build.VERSION.SDK_INT;
            String intern = m1705("Ⳓ\ue6fe廤ﾍⳄ\ue6f2廚ﾏⳓ\ue6f3廣ﾌ").intern();
            if (i2 >= 24) {
                file2 = new File(this.f2568b.getDataDir(), intern);
            } else {
                file2 = new File(this.f2568b.getDatabasePath(m1705("Ⲑ").intern()).getParentFile().getParentFile(), intern);
            }
            if (file2.exists() && file2.isDirectory() && (listFiles2 = file2.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.b.1
                /* renamed from: ًٌٌٌٍُُِِّْْٕٖٟٖٖٕٖٜٕ٘ٗ٘ٛٚٗٝٛٛٙٙ٘ٙٗٓٔٛٞٗ  reason: not valid java name and contains not printable characters */
                private static String m1707(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 32384));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 25703));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 33121));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٌٌٌٍٍٍُُُِِّْْْٟٟٜٜٟٜٔٔٞٝٔٚٚٞٚٛٗٔٛٛٝٛٝٓ  reason: not valid java name and contains not printable characters */
                private static int m1708(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ (-1674450531);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    if (file3 != null) {
                        return file3.getName().contains(m1707("绳搗脾ﾙ绵搋脍ﾠ绳搄脓ﾚ绥搉脾ﾉ绩搃脄ﾐ").intern());
                    }
                    return false;
                }
            })) != null) {
                for (File file3 : listFiles2) {
                    try {
                        String replace = file3.getName().replace(m1705("ⲏ\ue6ee廨ﾓ").intern(), "");
                        if (Build.VERSION.SDK_INT >= 24) {
                            this.f2568b.deleteSharedPreferences(replace);
                        } else {
                            this.f2568b.getSharedPreferences(replace, 0).edit().clear().apply();
                            com.bytedance.sdk.openadsdk.utils.k.c(file3);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            if ((m1705("Ⳍ\ue6f9廰ﾑⳕ\ue6f3廡").intern().equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) && this.f2568b.getExternalCacheDir() != null) {
                file = this.f2568b.getExternalCacheDir();
            } else {
                file = this.f2568b.getCacheDir();
            }
            if (file != null && file.exists() && file.isDirectory() && (listFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.b.2
                /* renamed from: ًًٌََُُُُِِّٟٕٖٖٟٜٜٖٖٞٞٝٛ٘ٝٗٓٛٞٞٚٗٝٗٚٚ٘ٓ  reason: not valid java name and contains not printable characters */
                private static int m1709(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ 335585853;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًًٌٍََُِِِّّْْٕٟٕٖٟٕٙٔٞٙٓٔٚٛٔٞٔٔ٘ٓٞٞ٘٘  reason: not valid java name and contains not printable characters */
                private static String m1710(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 59467));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 54756));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 21066));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.io.FileFilter
                public boolean accept(File file4) {
                    if (file4 != null) {
                        return file4.getName().contains(m1710("\ue82d햑刦ﾓ\ue814햗利ﾍ\ue82e햁判ﾠ\ue83d햍刮ﾚ\ue824햻利ﾞ\ue828햌刯").intern());
                    }
                    return false;
                }
            })) != null && listFiles.length > 0) {
                for (File file4 : listFiles) {
                    try {
                        com.bytedance.sdk.openadsdk.utils.k.c(file4);
                    } catch (Throwable unused3) {
                    }
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void a(AdSlot adSlot, k kVar) {
        a(adSlot);
        if (kVar != null) {
            try {
                this.f2569c.a(adSlot.getCodeId(), kVar.X().toString());
            } catch (Throwable unused) {
            }
        }
    }

    public void a(AdSlot adSlot) {
        this.f2569c.a(adSlot);
    }

    public static b a(Context context) {
        if (f2567a == null) {
            synchronized (b.class) {
                if (f2567a == null) {
                    f2567a = new b(context);
                }
            }
        }
        return f2567a;
    }

    public String a(k kVar) {
        if (kVar == null || kVar.t() == null || TextUtils.isEmpty(kVar.t().g())) {
            return null;
        }
        return a(kVar.t().g(), kVar.t().j(), String.valueOf(af.d(kVar.J())));
    }

    public String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = j.a(str);
        }
        File a2 = a(this.f2568b, a(String.valueOf(str3), com.bytedance.sdk.openadsdk.multipro.b.b()), str2);
        if (a2 == null || !a2.exists() || !a2.isFile()) {
            return null;
        }
        return a2.getAbsolutePath();
    }

    private String a(String str, boolean z) {
        String intern = m1705("Ⲏ").intern();
        if (z) {
            return m1705("ⳇ\ue6e3廩ﾓ⳾\ue6e5廦ﾍⳄ\ue6f3廫ﾠⳗ\ue6ff廡ﾚⳎ\ue6c9廦ﾞⳂ\ue6fe廠ﾠ").intern() + str + intern;
        }
        return m1705("Ⲏ\ue6f0廰ﾓⳍ\ue6c9延ﾜⳓ\ue6f3廠ﾑ⳾\ue6e0廬ﾛⳄ\ue6f9廚ﾜⳀ\ue6f5廭ﾚ⳾").intern() + str + intern;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, k kVar, long j2, @h0 p pVar) {
        d.c.b.a.f.a aVar;
        Long remove = this.f2570d.remove(kVar);
        long elapsedRealtime = remove == null ? 0L : SystemClock.elapsedRealtime() - remove.longValue();
        String intern = z ? m1705("ⳍ\ue6f9廤ﾛ⳾\ue6e0廬ﾛⳄ\ue6f9廚ﾌⳔ\ue6f5廦ﾚⳒ\ue6e5").intern() : m1705("ⳍ\ue6f9廤ﾛ⳾\ue6e0廬ﾛⳄ\ue6f9廚ﾚⳓ\ue6e4廪ﾍ").intern();
        String str = null;
        if (!z && pVar != null && (aVar = pVar.f7464c) != null) {
            str = aVar.getMessage();
        }
        d.m(this.f2568b, kVar, m1705("ⳇ\ue6e3廩ﾓⳒ\ue6f5廷ﾚⳄ\ue6f8廚ﾖⳏ\ue6e2廠ﾍⳒ\ue6e2廬ﾋⳈ\ue6f7廩ﾠⳀ\ue6f2").intern(), intern, af.a(z, kVar, elapsedRealtime, j2, str));
    }

    public void a(final k kVar, final a<Object> aVar) {
        this.f2570d.put(kVar, Long.valueOf(SystemClock.elapsedRealtime()));
        if (kVar == null || kVar.t() == null || TextUtils.isEmpty(kVar.t().g())) {
            if (aVar != null) {
                aVar.a(false, null);
            }
            a(false, kVar, -1L, null);
            return;
        }
        String g2 = kVar.t().g();
        final String j2 = kVar.t().j();
        if (TextUtils.isEmpty(j2)) {
            j2 = j.a(g2);
        }
        int d2 = af.d(kVar.J());
        String a2 = a(String.valueOf(d2), com.bytedance.sdk.openadsdk.multipro.b.b());
        s.e(m1705("⳧\ue6e3廩ﾓⳲ\ue6f5廷ﾚⳄ\ue6f8廓ﾖⳅ\ue6f3廪ﾼⳀ\ue6f5廭ﾚ").intern(), m1705("ⳓ\ue6ff廱ﾶⳅ\ue6ac").intern() + d2 + m1705("ⲍ\ue6f5廤ﾜⳉ\ue6f3廁ﾖⳓ\ue6c6廤ﾋⳉ\ue6ab").intern() + a2);
        final File a3 = a(this.f2568b, a2, j2);
        e.a(this.f2568b).a(g2, new b.AbstractC0187b() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.b.3
            /* renamed from: ًٌٌٌٍٍَََُُِِْْٜٜٕٜٖٜٜٙٙٝٛٚٔٞٗٚٔٚٞ٘ٙٔٝٛٔ  reason: not valid java name and contains not printable characters */
            private static String m1711(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 15568));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 12486));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 13591));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٍَِِِّّّْْْٜٜٖٜٜٖٕٜٖٕٔٞٙٗٞٙٓٓٙٔٞٞٛٙ  reason: not valid java name and contains not printable characters */
            private static int m1712(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1350638590);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.c.b.a.b.b.AbstractC0187b
            public File a(String str) {
                try {
                    File parentFile = a3.getParentFile();
                    if (parentFile == null || !parentFile.exists()) {
                        return null;
                    }
                    return h.b().o().a(j2, parentFile);
                } catch (IOException e2) {
                    s.e(m1711("㲖コ㕻ﾓ㲃ゥ㕥ﾚ㲵エ㕁ﾖ㲴ィ㕸ﾼ㲱ゥ㕿ﾚ").intern(), m1711("㲴ェ㕣ﾞ㲣ゲ㕸ﾍ㲵め㕲ﾋ㳰ゲ㕿ﾍ㲿ケ㔷ﾶ㲟ゃ㕯ﾜ㲵ザ㕣ﾖ㲿エ㔷ￅ㳰").intern() + e2.toString());
                    return null;
                }
            }

            @Override // d.c.b.a.b.c.a
            public void a(long j3, long j4) {
            }

            @Override // d.c.b.a.b.b.AbstractC0187b
            public File b(String str) {
                return a3;
            }

            @Override // d.c.b.a.e.p.a
            public void b(p<File> pVar) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(false, null);
                }
                b.this.a(false, kVar, pVar == null ? -2L : pVar.f7468g, pVar);
            }

            @Override // d.c.b.a.b.b.AbstractC0187b
            public void a(String str, File file) {
                if (file != null) {
                    b.this.a(file);
                }
            }

            @Override // d.c.b.a.e.p.a
            public void a(p<File> pVar) {
                if (pVar == null || pVar.f7462a == null) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.a(false, null);
                    }
                    b.this.a(false, kVar, pVar == null ? -3L : pVar.f7468g, pVar);
                    return;
                }
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a(true, null);
                }
                b.this.a(true, kVar, 0L, pVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        try {
            h.b().o().a(file);
        } catch (IOException e2) {
            s.e(m1705("⳧\ue6e3廩ﾓⳲ\ue6f5廷ﾚⳄ\ue6f8廓ﾖⳅ\ue6f3廪ﾼⳀ\ue6f5廭ﾚ").intern(), m1705("ⳕ\ue6e4廬ﾒ⳧\ue6ff廩ﾚⳢ\ue6f7廦ﾗⳄ\ue6b6廌ﾰⳤ\ue6ee廦ﾚⳑ\ue6e2廬ﾐⳏ\ue6ac").intern() + e2.toString());
        }
    }

    private File a(Context context, String str, String str2) {
        return com.bytedance.sdk.openadsdk.utils.k.a(context, com.bytedance.sdk.openadsdk.multipro.b.b(), str, str2);
    }
}
