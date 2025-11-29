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
import com.bytedance.sdk.openadsdk.multipro.b;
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

/* compiled from: RewardVideoCache.java */
/* loaded from: classes.dex */
public class f {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static volatile f f2598a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f2599b;

    /* renamed from: c  reason: collision with root package name */
    private final i f2600c;

    /* renamed from: d  reason: collision with root package name */
    private Map<k, Long> f2601d = Collections.synchronizedMap(new HashMap());

    /* compiled from: RewardVideoCache.java */
    /* loaded from: classes.dex */
    interface a<T> {
        /* renamed from: ًٌٌٌٍٍََََّّٖٖٖٜٜٕٕٔٓٗٙٗٞٚٓٔٙٝٚٚ٘ٔٗٓ٘٘ٓٙ  reason: not valid java name and contains not printable characters */
        private static String m1739(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46538));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 39305));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32706));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍََُُُِّّْْٕٜٕٕٜٖٜٖٕٛٞٓٚٔٞٛٓٚٓٝٔٙٝٞٚٞٝ  reason: not valid java name and contains not printable characters */
        private static int m1740(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2116169030;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(boolean z, T t);
    }

    private f(Context context) {
        this.f2599b = context == null ? n.a() : StubApp.getOrigApplicationContext(context.getApplicationContext());
        this.f2600c = new i(this.f2599b, m1732("ꕲ里鉖ﾍꕤ燐鉨ﾍꕥ阮鉿ﾖꕥ識鉦").intern());
    }

    /* renamed from: ًًٌٌٌٍٍََََُِِّّّّٖٜٖٖٜٔٗٝٔٔٛ٘ٔٔٞٗٞ٘٘ٚٞٛ  reason: not valid java name and contains not printable characters */
    private static int m1731(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-95123918);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٌٌٌٍٍَُِِِّْٜٟٖٕٜٖٖٟٕٕٓٞ٘ٔٝ٘ٗٚٛ٘ٗ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m1732(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42241));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63897));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 37385));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @h0
    public AdSlot b(String str) {
        return this.f2600c.e(str);
    }

    public k c(String str) {
        k a2;
        long b2 = this.f2600c.b(str);
        boolean c2 = this.f2600c.c(str);
        if (!(System.currentTimeMillis() - b2 < 10800000) || c2) {
            return null;
        }
        try {
            String a3 = this.f2600c.a(str);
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
        this.f2600c.b(adSlot);
    }

    public void a(String str) {
        this.f2600c.d(str);
    }

    @h0
    public AdSlot b() {
        return this.f2600c.a();
    }

    public void a() {
        File file;
        File[] listFiles;
        File file2;
        File[] listFiles2;
        try {
            int i2 = Build.VERSION.SDK_INT;
            String intern = m1732("ꕲ隣鉨ﾍꕤ什鉖ﾏꕳ識鉯ﾌ").intern();
            if (i2 >= 24) {
                file2 = new File(this.f2599b.getDataDir(), intern);
            } else {
                file2 = new File(this.f2599b.getDatabasePath(m1732("ꔰ").intern()).getParentFile().getParentFile(), intern);
            }
            if (file2.exists() && file2.isDirectory() && (listFiles2 = file2.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.f.1
                /* renamed from: ًًٌٌٍٍََُُُِِِِّّٕٜٖٕٟٜٔٓٞ٘ٓٝٙٔ٘ٞٙٓٝ٘ٛٞٚ  reason: not valid java name and contains not printable characters */
                private static String m1733(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 58913));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 4514));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 52136));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًٌٌٌٌَُُُِّّْٖٖٕٞٙٞٛٝٙٙٝٚٞٗٝ٘ٗ٘ٔ٘ٓٝٗٗٚ  reason: not valid java name and contains not printable characters */
                private static int m1734(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ 1513583896;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    if (file3 != null) {
                        return file3.getName().contains(m1733("\ue652ᇒ쯷ﾍ\ue644ᇕ쯉ﾍ\ue645ᇽ쯞ﾖ\ue645ᇇ쯇").intern());
                    }
                    return false;
                }
            })) != null) {
                for (File file3 : listFiles2) {
                    try {
                        String replace = file3.getName().replace(m1732("ꔯ李鉤ﾓ").intern(), "");
                        if (Build.VERSION.SDK_INT >= 24) {
                            this.f2599b.deleteSharedPreferences(replace);
                        } else {
                            this.f2599b.getSharedPreferences(replace, 0).edit().clear().apply();
                            com.bytedance.sdk.openadsdk.utils.k.c(file3);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            if ((m1732("ꕬ臨鉼ﾑꕵ識鉭").intern().equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) && this.f2599b.getExternalCacheDir() != null) {
                file = this.f2599b.getExternalCacheDir();
            } else {
                file = this.f2599b.getCacheDir();
            }
            if (file != null && file.exists() && file.isDirectory() && (listFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.f.2
                /* renamed from: ًًًًٌٌٌٍٍََُُُِِِّٜٕٟٕٟٕٔٔٓٙٙٔٚٓٞٛٝٞٛٞ٘ٓ  reason: not valid java name and contains not printable characters */
                private static String m1735(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 31825));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 65417));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 40807));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٍٍٍََُُُِِِِّْْٜٖٕٖٜٟٜٖٚٞٚٛٝٔٝٙٙٙٛٛٙٗ  reason: not valid java name and contains not printable characters */
                private static int m1736(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ (-1160188156);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.io.FileFilter
                public boolean accept(File file4) {
                    if (file4 != null) {
                        return file4.getName().contains(m1735("簣￬鼐ﾞ簣￭鼸ﾉ簸￭鼂ﾐ簎￪鼆ﾜ簹￬").intern());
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
                this.f2600c.a(adSlot.getCodeId(), kVar.X().toString());
            } catch (Throwable unused) {
            }
        }
    }

    public void a(AdSlot adSlot) {
        this.f2600c.a(adSlot);
    }

    public static f a(Context context) {
        if (f2598a == null) {
            synchronized (f.class) {
                if (f2598a == null) {
                    f2598a = new f(context);
                }
            }
        }
        return f2598a;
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
        File a2 = a(this.f2599b, a(String.valueOf(str3), b.b()), str2);
        if (a2 == null || !a2.exists() || !a2.isFile()) {
            return null;
        }
        return a2.getAbsolutePath();
    }

    private String a(String str, boolean z) {
        String intern = m1732("ꔮ").intern();
        if (z) {
            return m1732("ꕳ識鉾ﾞꕳ什鉖ﾉꕨ什鉬ﾐꕞ狀鉨ﾜꕩ識鉖").intern() + str + intern;
        }
        return m1732("ꔮ匿鉬ﾈꕠ匿鉭ﾠꕷ藺鉭ﾚꕮ阮鉪ﾞꕢ隣鉬ﾠ").intern() + str + intern;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, k kVar, long j2, @h0 p pVar) {
        d.c.b.a.f.a aVar;
        Long remove = this.f2601d.remove(kVar);
        long elapsedRealtime = remove == null ? 0L : SystemClock.elapsedRealtime() - remove.longValue();
        String intern = z ? m1732("ꕭ臨鉨ﾛꕞ璘鉠ﾛꕤ臨鉖ﾌꕴ狀鉪ﾚꕲ離").intern() : m1732("ꕭ臨鉨ﾛꕞ璘鉠ﾛꕤ臨鉖ﾚꕳ匿鉦ﾍ").intern();
        String str = null;
        if (!z && pVar != null && (aVar = pVar.f7464c) != null) {
            str = aVar.getMessage();
        }
        d.m(this.f2599b, kVar, m1732("ꕳ識鉾ﾞꕳ什鉬ﾛꕞ璘鉠ﾛꕤ臨").intern(), intern, af.a(z, kVar, elapsedRealtime, j2, str));
    }

    public void a(final k kVar, final a<Object> aVar) {
        this.f2601d.put(kVar, Long.valueOf(SystemClock.elapsedRealtime()));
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
        String a2 = a(String.valueOf(d2), b.b());
        s.e(m1732("ꕶ泥鉣").intern(), m1732("ꕳ藺鉽ﾶꕥ念").intern() + d2 + m1732("ꔭ狀鉨ﾜꕩ識鉍ﾖꕳ柳鉨ﾋꕩ捻").intern() + a2);
        final File a3 = a(this.f2599b, a2, j2);
        e.a(this.f2599b).a(g2, new b.AbstractC0187b() { // from class: com.bytedance.sdk.openadsdk.core.video.rewardvideo.f.3
            /* renamed from: ًًًٌٍٍَََُِِّٖٟٟٜ٘٘ٓٓٞٙٞ٘ٔٝٓ٘ٚٙٓٓٙٓٞٞٝٚٝ  reason: not valid java name and contains not printable characters */
            private static String m1737(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 32722));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 38199));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 54448));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٍٍٍٍََِّّّْْْٟٕٕٕٜٟٜٟٜٓٝٛٓٙٙٓٗ٘ٛٙٛٚٓ  reason: not valid java name and contains not printable characters */
            private static int m1738(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-246117450);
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
                    s.e(m1737("羀镒퓇ﾞ羠镓퓦ﾖ羶镒퓟ﾼ羳镔퓘ﾚ").intern(), m1737("羶镖퓄ﾞ羡镃퓟ﾍ羷镰퓕ﾋ翲镃퓘ﾍ羽镀풐ﾶ羝镲퓈ﾜ羷镇퓄ﾖ羽镙풐ￅ翲").intern() + e2.toString());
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
                f.this.a(false, kVar, pVar == null ? -2L : pVar.f7468g, pVar);
            }

            @Override // d.c.b.a.b.b.AbstractC0187b
            public void a(String str, File file) {
                if (file != null) {
                    f.this.a(file);
                }
            }

            @Override // d.c.b.a.e.p.a
            public void a(p<File> pVar) {
                if (pVar == null || pVar.f7462a == null) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.a(false, null);
                    }
                    f.this.a(false, kVar, pVar == null ? -3L : pVar.f7468g, pVar);
                    return;
                }
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.a(true, null);
                }
                f.this.a(true, kVar, 0L, pVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        try {
            h.b().o().a(file);
        } catch (IOException e2) {
            s.e(m1732("ꕓ識鉾ﾞꕳ什鉟ﾖꕥ識鉦ﾼꕠ狀鉡ﾚ").intern(), m1732("ꕵ匿鉠ﾒꕇ藺鉥ﾚꕂ笠鉪ﾗꕤ惡鉀ﾰꕄ李鉪ﾚꕱ吝鉠ﾐꕯ念").intern() + e2.toString());
        }
    }

    private File a(Context context, String str, String str2) {
        return com.bytedance.sdk.openadsdk.utils.k.a(context, com.bytedance.sdk.openadsdk.multipro.b.b(), str, str2);
    }
}
