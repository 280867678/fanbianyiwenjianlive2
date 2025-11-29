package com.bytedance.sdk.openadsdk.core.i;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.c;
import com.bytedance.sdk.openadsdk.utils.d;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.k;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.v;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.b.f;
import d.c.b.a.e.p;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* compiled from: SdkSettingsHelper.java */
/* loaded from: classes.dex */
public class i implements Runnable {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: e  reason: collision with root package name */
    private static volatile i f2261e;

    /* renamed from: a  reason: collision with root package name */
    private final e f2264a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f2265b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f2266c;

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicLong f2260d = new AtomicLong(0);

    /* renamed from: f  reason: collision with root package name */
    private static boolean f2262f = true;

    /* renamed from: g  reason: collision with root package name */
    private static volatile boolean f2263g = false;

    /* compiled from: SdkSettingsHelper.java */
    /* loaded from: classes.dex */
    private class a extends BroadcastReceiver {
        private a() {
        }

        /* renamed from: ًًًًٍََُِْْْْٕٕٜٜٟٜٟٜٛٞٞٗٚٔٚٞٝٗٗٓٓٙٝٚٞٔٓ  reason: not valid java name and contains not printable characters */
        private static String m1425(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32108));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 61538));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62525));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍُُِّٕٜٜٕٖٟٖٞٛٛ٘ٙٔٗٙٛ٘ٗٚ٘ٙٛٗٛٛٚٙٛٝٝ  reason: not valid java name and contains not printable characters */
        private static int m1426(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-583044893);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                int intExtra = intent.getIntExtra(m1425("紎\uf03d\uf450ﾌ紋\uf03d\uf454ﾛ").intern(), -1);
                if (intExtra == 1) {
                    long longExtra = intent.getLongExtra(m1425("紎\uf03d\uf450ﾌ紋\uf03d\uf449ﾖ紁\uf007").intern(), -1L);
                    if (longExtra > 0) {
                        i.f2260d.set(longExtra);
                    }
                } else if (intExtra == 2) {
                    try {
                        if (i.this.f2264a != null) {
                            i.this.f2264a.a();
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    private i(e eVar) {
        this.f2264a = eVar == null ? n.h() : eVar;
        this.f2265b = n.a();
        this.f2266c = Executors.newSingleThreadExecutor();
        if (b.b()) {
            try {
                this.f2265b.registerReceiver(new a(), new IntentFilter(m1421("⻜禮ꂐ\uffd1⻝裂ꂉﾚ⻛隸ꂓﾜ⻚立ꂒﾏ⻚醴ꂜﾛ⻌尿ꂖ\uffd1⻌寮ꂉﾋ⻖醴ꂚﾭ⻚了ꂘﾖ⻉寮ꂏ").intern()));
            } catch (Throwable unused) {
            }
        }
    }

    public static void b() {
        if (n.a() != null) {
            try {
                Intent intent = new Intent();
                intent.setAction(m1421("⻜禮ꂐ\uffd1⻝裂ꂉﾚ⻛隸ꂓﾜ⻚立ꂒﾏ⻚醴ꂜﾛ⻌尿ꂖ\uffd1⻌寮ꂉﾋ⻖醴ꂚﾭ⻚了ꂘﾖ⻉寮ꂏ").intern());
                intent.putExtra(m1421("⻝閭ꂐﾌ⻘閭ꂔﾛ").intern(), 2);
                n.a().sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean d() {
        return f2263g;
    }

    private boolean g() {
        return TextUtils.isEmpty(h.b().d());
    }

    @g0
    private JSONObject h() {
        String intern = m1421("⺍立ꃊ\uffd1⺊立ꃉ").intern();
        JSONObject jSONObject = new JSONObject();
        try {
            c a2 = d.a(this.f2265b);
            if (a2 != null) {
                jSONObject.put(m1421("⻓隸ꂉﾖ⻋怜ꂙﾚ").intern(), a2.f3496a);
                jSONObject.put(m1421("⻓禮ꂓﾘ⻖玲ꂈﾛ⻚").intern(), a2.f3497b);
            }
        } catch (Exception unused) {
        }
        try {
            int i2 = 1;
            jSONObject.put(m1421("⻖囹").intern(), com.bytedance.sdk.openadsdk.utils.i.a(true));
            jSONObject.put(m1421("⻖領ꂘﾖ").intern(), com.bytedance.sdk.openadsdk.core.i.d(this.f2265b));
            jSONObject.put(m1421("⻐隸ꂔﾛ").intern(), v.a());
            jSONObject.put(m1421("⻒禮ꂙﾚ⻓").intern(), Build.MODEL);
            jSONObject.put(m1421("⻜禮ꂓﾑ⻠玲ꂄﾏ⻚").intern(), u.b(this.f2265b));
            jSONObject.put(m1421("⻐寧").intern(), 1);
            jSONObject.put(m1421("⻐寧ꂢﾉ⻚嶺ꂎﾖ⻐醴").intern(), String.valueOf(Build.VERSION.RELEASE));
            jSONObject.put(m1421("⻌尿ꂖﾠ⻉寮ꂏﾌ⻖禮ꂓ").intern(), intern);
            jSONObject.put(m1421("⻛禮ꂊﾑ⻓禮ꂜﾛ⻠寧ꂙﾔ⻠羚ꂘﾍ⻌聆ꂒﾑ").intern(), com.bytedance.sdk.openadsdk.downloadnew.a.a());
            jSONObject.put(m1421("⻏隸ꂞﾔ⻞料ꂘﾠ⻑隸ꂐﾚ").intern(), af.d());
            boolean d2 = af.d(this.f2265b, af.d());
            String intern2 = m1421("⻏禮ꂎﾖ⻋聆ꂒﾑ").intern();
            if (!d2) {
                i2 = 2;
            }
            jSONObject.put(intern2, i2);
            jSONObject.put(m1421("⻞囹ꂍﾠ⻉寮ꂏﾌ⻖禮ꂓ").intern(), af.f());
            jSONObject.put(m1421("⻉寮ꂓﾛ⻐嶺").intern(), Build.MANUFACTURER);
            jSONObject.put(m1421("⻞囹ꂍﾠ⻖尿").intern(), h.b().d());
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put(m1421("⻋寧").intern(), currentTimeMillis);
            String str = "";
            if (h.b().d() != null) {
                str = h.b().d().concat(String.valueOf(currentTimeMillis)).concat(intern);
            }
            jSONObject.put(m1421("⻍寮ꂌﾠ⻌聆ꂚﾑ").intern(), j.a(str));
            String intern3 = m1421("⻖寧ꂼﾏ⻏例ꂔﾜ⻞玲ꂔﾐ⻑烈ꂒﾍ⻚料ꂏﾐ⻊醴ꂙ").intern();
            s.c(intern3, m1421("⻞囹ꂍﾠ⻉寮ꂏﾌ⻖禮ꂓￅ").intern() + af.f() + m1421("톳羚ꂘﾑ⻛禮ꂏￅ").intern() + Build.MANUFACTURER);
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    /* renamed from: ًًٌٌٍٍٍٍَُُُِّْْٜٟٜٟٗٚٛٙٞٚٚ٘ٙٞٔٛٚٝٓٝٔٙ٘ٗ  reason: not valid java name and contains not printable characters */
    private static String m1421(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 11967));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63961));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41213));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍَََُِّّْٟٖٕٕٟٜٟٜٞٞٓٛٗٙٗٛٛٞٛٞٔٝٗٝٝٛٝ  reason: not valid java name and contains not printable characters */
    private static int m1422(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 765043146;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void c() {
        try {
            if (!g()) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - f2260d.get() >= 600000) {
                    f2260d.set(currentTimeMillis);
                    if (b.b()) {
                        a(currentTimeMillis);
                    }
                    this.f2266c.execute(this);
                }
            }
        } catch (Throwable th) {
            s.a(m1421("⻬尿ꂖﾬ⻚玲ꂉﾖ⻑料ꂎﾷ⻚例ꂍﾚ⻍").intern(), m1421("⻓禮ꂜﾛ⺟寧ꂙﾔ⺟寧ꂘﾋ⻋聆ꂓﾘ⻌粒ꂘﾍ⻍禮ꂏￅ⺟").intern(), th);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!u.a(this.f2265b)) {
            try {
                this.f2264a.a();
            } catch (Throwable unused) {
            }
        } else if (!g()) {
            new f(1, m1421("⻗玲ꂉﾏ⻌泥ꃒ\uffd0⻖寧ꃓﾌ⻑寧ꂎﾛ⻔立ꂞﾐ⻒臨ꂜﾏ⻖臨ꂜﾛ⺐怜ꂓﾖ⻐醴ꃒﾌ⻛零ꃒﾌ⻚玲ꂉﾖ⻑料ꂎ\uffd0").intern(), a(h()), new p.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.i.i.1
                /* renamed from: ًًًًًٌٌٌٍٍَُُُْٕٕٟٖٕٜٕٕٖٖٛٓٔٞ٘ٓٗ٘ٔٓٚٝٛٔٛ  reason: not valid java name and contains not printable characters */
                private static String m1423(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 1463));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 17390));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 54772));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٍٍَََُِِِّْْٜٖٟٕٕٖٕٜٕٕٓٔٝٛٛٓٓٛٓٚٞٞٝٚٓٔ  reason: not valid java name and contains not printable characters */
                private static int m1424(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-2073348486);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // d.c.b.a.e.p.a
                public void a(p<JSONObject> pVar) {
                    JSONObject jSONObject;
                    String str;
                    String intern = m1423("פ䎊햟ﾬג䎚햀ﾖי䎉햇ﾷג䎂햄ﾚׅ").intern();
                    if (pVar == null || (jSONObject = pVar.f7462a) == null) {
                        try {
                            i.this.f2264a.a();
                        } catch (Throwable unused2) {
                        }
                    } else {
                        int optInt = jSONObject.optInt(m1423("ה䎗햄ﾗג䎜").intern(), -1);
                        JSONObject jSONObject2 = pVar.f7462a;
                        JSONObject jSONObject3 = jSONObject2;
                        Map<String, String> map = null;
                        if (optInt == 1) {
                            str = com.bytedance.sdk.openadsdk.core.a.b(jSONObject2.optString(m1423("ך䎋햇ﾌז䎉햑").intern()), com.bytedance.sdk.openadsdk.core.b.a());
                            if (!TextUtils.isEmpty(str)) {
                                try {
                                    s.b(intern, m1423("ׄ䎋햀ﾋמ䎀햓\uffdfד䎏햀ﾞ֗䏔헔").intern() + str.toString());
                                    jSONObject3 = new JSONObject(str);
                                } catch (Throwable th) {
                                    s.a(intern, m1423("ׄ䎋햀ﾋמ䎀햓\uffdfד䎏햀ﾞ֗䎋햆ﾍט䎜헎\uffdf").intern(), th);
                                }
                            }
                        } else {
                            str = null;
                        }
                        try {
                            if (pVar.f7463b != null) {
                                map = pVar.f7463b.f7487h;
                            }
                            i.this.a(str, map);
                        } catch (Throwable unused3) {
                        }
                        try {
                            if (!i.f2263g) {
                                boolean unused4 = i.f2263g = true;
                            }
                            i.this.f2264a.a(jSONObject3);
                        } catch (Throwable unused5) {
                        }
                        com.bytedance.sdk.openadsdk.f.a.a().b();
                        if (b.b()) {
                            i.b();
                        }
                    }
                }

                @Override // d.c.b.a.e.p.a
                public void b(p<JSONObject> pVar) {
                    try {
                        i.this.f2264a.a();
                    } catch (Throwable unused2) {
                    }
                }
            }).setShouldCache(false).build(e.a(this.f2265b).d());
        }
    }

    public static i a(e eVar) {
        if (f2261e == null) {
            synchronized (i.class) {
                if (f2261e == null) {
                    f2261e = new i(eVar);
                }
            }
        }
        return f2261e;
    }

    public static void a() {
        File file;
        try {
            Context a2 = n.a();
            int i2 = Build.VERSION.SDK_INT;
            String intern = m1421("⻌鈴ꂜﾍ⻚尿ꂢﾏ⻍寮ꂛﾌ").intern();
            if (i2 >= 24) {
                file = new File(a2.getDataDir(), intern);
            } else {
                file = new File(a2.getDatabasePath(m1421("⺎").intern()).getParentFile().getParentFile(), intern);
            }
            File file2 = new File(file, m1421("⻋玲ꂢﾌ⻛零ꂢﾌ⻚玲ꂉﾖ⻑料ꂎ\uffd1⻇領ꂑ").intern());
            if (file2.exists() && file2.isFile()) {
                String replace = file2.getName().replace(m1421("⺑說ꂐﾓ").intern(), "");
                if (Build.VERSION.SDK_INT >= 24) {
                    a2.deleteSharedPreferences(replace);
                    return;
                }
                a2.getSharedPreferences(replace, 0).edit().clear().apply();
                k.c(file2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(long j2) {
        if (j2 > 0 && n.a() != null) {
            try {
                Intent intent = new Intent();
                intent.setAction(m1421("⻜禮ꂐ\uffd1⻝裂ꂉﾚ⻛隸ꂓﾜ⻚立ꂒﾏ⻚醴ꂜﾛ⻌尿ꂖ\uffd1⻌寮ꂉﾋ⻖醴ꂚﾭ⻚了ꂘﾖ⻉寮ꂏ").intern());
                intent.putExtra(m1421("⻝閭ꂐﾌ⻘閭ꂔﾛ").intern(), 1);
                intent.putExtra(m1421("⻝閭ꂐﾌ⻘閭ꂉﾖ⻒寮").intern(), j2);
                n.a().sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Map<String, String> map) {
        int i2 = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                int intValue = Integer.valueOf(map.get(m1421("⻞了ꂉﾖ⻉寮ꃐﾜ⻐醴ꂉﾍ⻐例").intern())).intValue();
                long longValue = Long.valueOf(map.get(m1421("⻋寧").intern())).longValue();
                String str2 = map.get(m1421("⻏寧ꂉ").intern());
                String a2 = com.bytedance.sdk.openadsdk.h.g.b.a(str + intValue + longValue);
                if (a2 != null) {
                    if (a2.equalsIgnoreCase(str2)) {
                        i2 = intValue;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        j.a(i2);
    }

    private JSONObject a(JSONObject jSONObject) {
        return f2262f ? af.a(jSONObject) : jSONObject;
    }
}
