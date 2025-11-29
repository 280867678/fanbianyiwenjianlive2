package com.bytedance.sdk.openadsdk.core.i;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.v;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.b.f;
import d.c.b.a.e.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ApplistHelper.java */
/* loaded from: classes.dex */
public class b implements Runnable {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static volatile b f2226a;

    /* renamed from: e  reason: collision with root package name */
    private AtomicBoolean f2230e = new AtomicBoolean(false);

    /* renamed from: f  reason: collision with root package name */
    private boolean f2231f = false;

    /* renamed from: g  reason: collision with root package name */
    private Comparator<JSONObject> f2232g = new Comparator<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.i.b.1
        /* renamed from: ًًٌٌٍََُُُِِّْٟٖٖٕٟٟٕٞٞٓٛٝٚ٘ٗٚٝٛ٘ٝٝٝٛٚٗٔ  reason: not valid java name and contains not printable characters */
        private static String m1397(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61321));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47039));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56546));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍٍٍٍَُِّْْٖٕٖٕٔٙٓٚٝٓ٘ٓٗٞٚٔٝٞٗٚٛٚٝٔٗ  reason: not valid java name and contains not printable characters */
        private static int m1398(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-197660414);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public int compare(JSONObject jSONObject, JSONObject jSONObject2) {
            String intern = m1397("\ueff9럞\udc81ﾔ\uefe8럘\udc87ﾠ\uefe7럞\udc8fﾚ").intern();
            return jSONObject.optString(intern).compareTo(jSONObject2.optString(intern));
        }
    };

    /* renamed from: b  reason: collision with root package name */
    private final Context f2227b = n.a();

    /* renamed from: c  reason: collision with root package name */
    private ExecutorService f2228c = Executors.newSingleThreadExecutor();

    /* renamed from: d  reason: collision with root package name */
    private final a f2229d = new a(this.f2227b);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ApplistHelper.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.i.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0062b {
        static String a(String str) {
            byte[] bytes = str.getBytes();
            for (int i2 = 0; i2 < bytes.length; i2++) {
                bytes[i2] = (byte) (bytes[i2] - 3);
            }
            return new String(bytes);
        }

        /* renamed from: ًًًًٌٌٌََِِّّْْْْْْٕٖٕٟٕٟٔٝٞ٘ٞٗٓٓٚٙٗٛٚٛٙ  reason: not valid java name and contains not printable characters */
        private static int m1403(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1391038600;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍََِِِّْْْْٖٖٜٟٜٞٚٞٛٚٗ٘ٔٓٗٔٓٞٝٙٓٞٚٙٗٚ  reason: not valid java name and contains not printable characters */
        private static String m1404(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 22967));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18690));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 22558));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    private b() {
    }

    /* renamed from: ٌٍٍٍََُُِِّْْٖٕٖٟٕٖٕٙٗٓٞٞٚٙٝ٘ٓٗٝٓٝٓٓ٘ٙٔٔ  reason: not valid java name and contains not printable characters */
    private static int m1395(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 927493646;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍٍٍٍَُُُُِِّٕٕٜٖٖٕٕٞٔٚٝٛ٘ٔٓٛٛٔٚٚ٘ٓ٘  reason: not valid java name and contains not printable characters */
    private static String m1396(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28249));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8996));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53721));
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
        String intern = m1396("渘⍔톩ﾓ渰⍗톭ﾷ渼⍈톩ﾚ渫").intern();
        if (!u.a(this.f2227b)) {
            this.f2230e.set(false);
            return;
        }
        try {
            boolean c2 = this.f2229d.c();
            if (c2) {
                long currentTimeMillis = System.currentTimeMillis();
                List<JSONObject> b2 = b(this.f2227b);
                s.b(intern, m1396("渾⍁톭\uffdf渽⍑톫ﾞ渭⍍톶ﾑ湣⌄").intern() + (System.currentTimeMillis() - currentTimeMillis));
                a(b2, c2);
            } else {
                this.f2230e.set(false);
            }
        } catch (Throwable th) {
            this.f2230e.set(false);
            s.c(intern, m1396("測⍔통ﾐ游⍀퇹ﾌ渽⍏퇹ﾍ測⍊톷ﾞ渻⍈톼\uffdf渼⍖톫ﾐ渫⌞퇹").intern(), th);
        }
    }

    public static b a() {
        if (f2226a == null) {
            synchronized (b.class) {
                if (f2226a == null) {
                    f2226a = new b();
                }
            }
        }
        return f2226a;
    }

    public void b() {
        this.f2231f = n.h().H() && h.b().c().alist();
        if (i.d() && !this.f2230e.get()) {
            this.f2230e.set(true);
            try {
                if (this.f2228c.isShutdown() || this.f2228c.isTerminated()) {
                    this.f2228c = Executors.newSingleThreadExecutor();
                }
                this.f2228c.execute(this);
            } catch (Throwable th) {
                s.a(m1396("渘⍔톩ﾓ渰⍗톭ﾷ渼⍈톩ﾚ渫").intern(), m1396("測⍔통ﾐ游⍀퇹ﾌ渽⍏퇹ﾞ温⍔통ﾖ渪⍐퇹ﾚ渫⍖톶ﾍ湣⌄").intern(), th);
                this.f2230e.set(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ApplistHelper.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: b  reason: collision with root package name */
        private final SharedPreferences f2238b;

        a(Context context) {
            this.f2238b = context.getSharedPreferences(m1402("㶥\ue9bc⩃ﾌ㶡\ue997⩽ﾏ㶡\ue997⩰ﾖ㶢\ue9bc").intern(), 0);
        }

        /* renamed from: ٌٌٌٌٌٍٍُُُِِٜٟٕٖٖٟٕٕٔٔ٘ٚٓٚٞٗٝٛٙٔٝٔٞٞٛٛٙٛ  reason: not valid java name and contains not printable characters */
        private static int m1401(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-968506171);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٍٍٍَِّْْٕٖٕٕٜٖٟٕٗٙ٘ٙٚٔٚٚٝٔٛٛٝٞٙٗٙٓ  reason: not valid java name and contains not printable characters */
        private static String m1402(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15825));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59848));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10780));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
                String intern = m1402("㶾\ue9a4⩸ﾠ㶰\ue9b8⩬ﾠ㶽\ue9a1⩯ﾋ").intern();
                if (b2) {
                    com.bytedance.sdk.openadsdk.multipro.d.a.a(m1402("㶥\ue9bc⩃ﾌ㶡\ue997⩽ﾏ㶡\ue997⩰ﾖ㶢\ue9bc").intern(), intern, str);
                } else {
                    this.f2238b.edit().putString(intern, str).apply();
                }
            }
        }

        String b() {
            boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
            String intern = m1402("㶾\ue9a4⩸ﾠ㶰\ue9b8⩬ﾠ㶽\ue9a1⩯ﾋ").intern();
            if (b2) {
                return com.bytedance.sdk.openadsdk.multipro.d.a.b(m1402("㶥\ue9bc⩃ﾌ㶡\ue997⩽ﾏ㶡\ue997⩰ﾖ㶢\ue9bc").intern(), intern, "");
            }
            return this.f2238b.getString(intern, "");
        }

        boolean c() {
            long j2;
            boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
            String intern = m1402("㶵\ue9a9⩥ﾠ㶤\ue9b8⩸ﾞ㶥\ue9ad⩃ﾋ㶸\ue9a5⩹").intern();
            if (b2) {
                j2 = com.bytedance.sdk.openadsdk.multipro.d.a.a(m1402("㶥\ue9bc⩃ﾌ㶡\ue997⩽ﾏ㶡\ue997⩰ﾖ㶢\ue9bc").intern(), intern, 0L);
            } else {
                j2 = this.f2238b.getLong(intern, 0L);
            }
            return !a(j2, System.currentTimeMillis());
        }

        void a() {
            boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
            String intern = m1402("㶵\ue9a9⩥ﾠ㶤\ue9b8⩸ﾞ㶥\ue9ad⩃ﾋ㶸\ue9a5⩹").intern();
            if (b2) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a(m1402("㶥\ue9bc⩃ﾌ㶡\ue997⩽ﾏ㶡\ue997⩰ﾖ㶢\ue9bc").intern(), intern, Long.valueOf(System.currentTimeMillis()));
                return;
            }
            this.f2238b.edit().putLong(intern, System.currentTimeMillis()).apply();
        }

        private boolean a(long j2, long j3) {
            long j4 = j3 - j2;
            return j4 < t.T_MS_DAY && j4 > -86400000 && a(j2) == a(j3);
        }

        private long a(long j2) {
            return (j2 + TimeZone.getDefault().getOffset(j2)) / t.T_MS_DAY;
        }
    }

    public List<String> a(Context context) {
        List list;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(com.bytedance.sdk.openadsdk.core.a.b(C0062b.a(m1396("測⍐톊ﾣ渐⍎톡\uffd1湣⍙톶ﾵ渜⍒톰ﾥ湢⍕퇠ﾦ渡⌟톮ﾍ温⍬톜ﾻ渊⍋톩ﾣ湮⍌톊ﾲ渣⍌퇯ﾨ渮⍙토ﾙ渿⍬톤ﾄ湥⍭톂ﾩ渴⍒톈ﾳ渏⍂톅ﾸ湭⍔톩ￇ渾⍀토ﾵ渽⍊톽ﾎ湮⍽톭ﾥ湷⍈톑ﾵ渿⍐퇥ﾈ渼⍉톮ﾩ測⍿톕ﾃ湬⍷톾ﾢ湷⍾톄ﾥ渫⌗톁ﾂ渢⌞톝ﾈ渎⍽톎ﾖ渮⍈퇮ﾃ渰⍽톷ﾇ渿⍜톩ﾺ渄⍖톰ￃ湪⍂톅\uffd1渭⌟톍ￍ渤⌒톱\uffc8渑⌟퇷ￋ渱⍡퇮ﾄ渡⌓톿ﾴ渽⍕톂ￋ渒⍗톯ﾨ渀⍕톉ￋ渝⍯톜ￌ渎⍵톕ﾺ渡⌘퇮ﾷ渳⍏톈ﾎ渮⍱톁ﾭ渤⍵톏ﾨ湫⍳톳ﾙ").intern()), com.bytedance.sdk.openadsdk.core.b.a()));
            Object invoke = ae.a(jSONObject.optString(m1396("渺⍊").intern()), jSONObject.optString(m1396("渴⌕").intern()), new Class[0]).invoke(context, new Object[0]);
            String optString = jSONObject.optString(m1396("温⍊").intern());
            Object invoke2 = ae.a(optString, jSONObject.optString(m1396("渴⌖").intern()), Integer.TYPE).invoke(invoke, Integer.valueOf(jSONObject.optInt(m1396("渿").intern())));
            if ((invoke2 instanceof List) && (list = (List) invoke2) != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof PackageInfo) {
                        PackageInfo packageInfo = (PackageInfo) obj;
                        String intern = m1396("測⍊톲ﾑ渶⍓톷").intern();
                        if (packageInfo.applicationInfo != null) {
                            try {
                                CharSequence charSequence = (CharSequence) ae.a(optString, m1396("渾⍁톭ﾾ温⍔통ﾖ渺⍅톭ﾖ渶⍊톕ﾞ渻⍁통").intern(), ApplicationInfo.class).invoke(invoke, packageInfo.applicationInfo);
                                if (!TextUtils.isEmpty(charSequence)) {
                                    intern = charSequence.toString();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        if (a(packageInfo) != 1) {
                            arrayList.add(intern + m1396("湣").intern() + packageInfo.packageName);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            s.a(m1396("渘⍔톩ﾓ渰⍗톭ﾷ渼⍈톩ﾚ渫").intern(), m1396("渵⍋톸ﾛ渘⍔톩ﾌ湹⍁톫ﾍ渶⍖퇫ￅ湹").intern(), th);
        }
        return arrayList;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:39|17|18|(3:35|20|(6:22|33|24|(1:26)|27|43))|23|33|24|(0)|27|43) */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011b A[Catch: all -> 0x011d, TRY_LEAVE, TryCatch #0 {all -> 0x011d, blocks: (B:24:0x00ee, B:26:0x011b), top: B:33:0x00ee }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<org.json.JSONObject> b(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.i.b.b(android.content.Context):java.util.List");
    }

    private int a(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null || (applicationInfo.flags & 1) == 1) {
            return 1;
        }
        if (String.valueOf(packageInfo.firstInstallTime).endsWith(m1396("湩⌔퇩").intern())) {
            return 2;
        }
        return 1 & packageInfo.applicationInfo.flags;
    }

    private boolean a(List<JSONObject> list) {
        String intern = m1396("渵⍅톪ﾋ渆⍑톩ﾛ游⍐톼ﾠ渭⍍톴ﾚ").intern();
        String intern2 = m1396("温⍅톺ﾔ游⍃톼ﾠ渷⍅톴ﾚ").intern();
        String intern3 = m1396("渘⍔톩ﾓ渰⍗톭ﾷ渼⍈톩ﾚ渫").intern();
        if (list == null || list.isEmpty()) {
            s.b(intern3, m1396("渰⍗퇹ﾞ温⍔퇹ﾜ渱⍅톷ﾘ渼⌄톭ﾍ測⍁퇨").intern());
            return false;
        }
        Collections.sort(list, this.f2232g);
        String b2 = com.bytedance.sdk.openadsdk.core.a.b(this.f2229d.b(), com.bytedance.sdk.openadsdk.core.b.a());
        if (TextUtils.isEmpty(b2)) {
            s.b(intern3, m1396("渰⍗퇹ﾞ温⍔퇹ﾜ渱⍅톷ﾘ渼⌄톭ﾍ測⍁퇫").intern());
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(b2);
            int length = jSONArray.length();
            if (length == list.size()) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < length; i2++) {
                    arrayList.add(jSONArray.getJSONObject(i2));
                }
                Collections.sort(arrayList, this.f2232g);
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObject = list.get(i3);
                    JSONObject jSONObject2 = (JSONObject) arrayList.get(i3);
                    String optString = jSONObject.optString(intern2);
                    String optString2 = jSONObject.optString(intern);
                    if (optString != null && optString2 != null && optString.equals(jSONObject2.optString(intern2)) && optString2.equals(jSONObject2.optString(intern))) {
                    }
                    s.b(intern3, m1396("渰⍗퇹ﾞ温⍔퇹ﾜ渱⍅톷ﾘ渼⌄톭ﾍ測⍁퇪").intern());
                    return true;
                }
                s.b(intern3, m1396("渰⍗퇹ﾞ温⍔퇹ﾜ渱⍅톷ﾘ渼⌄톿ﾞ渵⍗톼").intern());
                return false;
            }
            s.b(intern3, m1396("渰⍗퇹ﾞ温⍔퇹ﾜ渱⍅톷ﾘ渼⌄톭ﾍ測⍁퇭").intern());
            return true;
        } catch (Throwable th) {
            s.c(intern3, m1396("渰⍗퇹ﾞ温⍔퇹ﾜ渱⍅톷ﾘ渼⌄톼ﾍ渫⍋톫ￅ湹").intern(), th);
            return true;
        }
    }

    private void a(final List<JSONObject> list, final boolean z) throws JSONException {
        String d2 = i.d(this.f2227b);
        String intern = m1396("渘⍔톩ﾓ渰⍗톭ﾷ渼⍈톩ﾚ渫").intern();
        if (d2 == null && i.c(this.f2227b) == null && i.a(this.f2227b) == null && v.a() == null) {
            this.f2230e.set(false);
            s.b(intern, m1396("渫⍁톸ﾓ湹⍑톩ﾓ渶⍅톽\uffdf渼⍖톫ﾐ渫⌕").intern());
            return;
        }
        boolean a2 = a(list);
        List<String> F = n.h().F();
        List<String> G = n.h().G();
        if (a2 || ((F != null && !F.isEmpty()) || (G != null && !G.isEmpty()))) {
            JSONObject a3 = a(a2 ? list : new ArrayList<>(), F, G);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m1396("渺⍝톩ﾗ渼⍖").intern(), 1);
            jSONObject.put(m1396("渴⍁톪ﾌ游⍃톼").intern(), com.bytedance.sdk.openadsdk.core.a.a(a3.toString(), com.bytedance.sdk.openadsdk.core.b.a()));
            StringBuilder sb = new StringBuilder();
            sb.append(m1396("温⍅톫ﾞ渴⌞").intern());
            sb.append(list == null ? 0 : list.size());
            s.b(intern, sb.toString());
            new f(1, m1396("渱⍐톭ﾏ渪⌞퇶\uffd0渰⍗퇷ﾌ渷⍗톪ﾛ渲⌊톺ﾐ渴⌋톸ﾏ渰⌋톸ﾛ湶⍑톷ﾖ渶⍊퇶ﾌ渽⍏퇶ﾊ温⍈톶ﾞ渽⌋톸ﾏ温⍻톰ﾑ渿⍋퇶").intern(), jSONObject, new p.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.i.b.2
                /* renamed from: ًًًٌٍُُُِِِّّّْْْٜٖٖٜٟٟٜٟٜٓٗٞٔٗٔ٘ٛٙٝٝٔٓٝ  reason: not valid java name and contains not printable characters */
                private static int m1399(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-359510079);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًٌٌٌٌٌٌٍَََََِّّْْْٜٖٕٖٜٖٕٖٝٗٞ٘ٝٗٔٗٛٞٓ  reason: not valid java name and contains not printable characters */
                private static String m1400(String str) {
                    StringBuilder sb2 = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb2.append((char) (charArray[i2] ^ 55353));
                                break;
                            case 1:
                                sb2.append((char) (charArray[i2] ^ 20390));
                                break;
                            case 2:
                                sb2.append((char) (charArray[i2] ^ 51513));
                                break;
                            default:
                                sb2.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb2.toString();
                }

                @Override // d.c.b.a.e.p.a
                public void a(p<JSONObject> pVar) {
                    String intern2 = m1400("\ud878俖쥉ﾓ\ud850俕쥍ﾷ\ud85c俊쥉ﾚ\ud84b").intern();
                    s.b(intern2, m1400("\ud84b促쥘ﾓ\ud819俓쥉ﾓ\ud856俇쥝\uffdf\ud84b促쥊ﾏ\ud856俈쥊ﾚ").intern());
                    if (pVar != null && pVar.a()) {
                        JSONObject jSONObject2 = pVar.f7462a;
                        if (jSONObject2 != null) {
                            if (m1400("\ud80b侖줉ￏ\ud809").intern().equals(jSONObject2.optString(m1400("\ud84a俒쥘ﾋ\ud84c俕").intern()))) {
                                if (z) {
                                    b.this.f2229d.a();
                                }
                                b.this.f2229d.a(com.bytedance.sdk.openadsdk.core.a.a(new JSONArray((Collection) list).toString(), com.bytedance.sdk.openadsdk.core.b.a()));
                                s.b(intern2, m1400("\ud878俶쥩\uffdf\ud875俏쥊ﾋ\ud819俓쥉ﾓ\ud856俇쥝\uffdf\ud84a俓쥚ﾜ\ud85c俕쥊\uffdf\ud818來").intern() + pVar.f7466e);
                            }
                        }
                        s.b(intern2, m1400("\ud878俶쥩\uffdf\ud875俏쥊ﾋ\ud819俓쥉ﾓ\ud856俇쥝\uffdf\ud85f俇쥐ﾓ\ud85c係줙\uffde").intern());
                    }
                    b.this.f2230e.set(false);
                }

                @Override // d.c.b.a.e.p.a
                public void b(p<JSONObject> pVar) {
                    if (pVar != null) {
                        s.c(m1400("\ud878俖쥉ﾓ\ud850俕쥍ﾷ\ud85c俊쥉ﾚ\ud84b").intern(), m1400("\ud84c俖쥕ﾐ\ud858係줙ﾙ\ud858俏쥕ﾚ\ud85d侜줙ﾜ\ud856係쥜ￂ").intern() + pVar.f7468g, pVar.f7464c);
                    }
                    b.this.f2230e.set(false);
                }
            }).setResponseOnMain(false).setShouldCache(false).build(e.a(this.f2227b).d());
            return;
        }
        this.f2230e.set(false);
        s.b(intern, m1396("渫⍁톸ﾓ湹⍑톩ﾓ渶⍅톽\uffdf渼⍖톫ﾐ渫⌖").intern());
    }

    @g0
    private JSONObject a(List<JSONObject> list, List<String> list2, List<String> list3) {
        JSONObject jSONObject = new JSONObject();
        int i2 = -1;
        try {
            Object obj = "";
            if (!TextUtils.isEmpty(i.d(this.f2227b))) {
                obj = i.d(this.f2227b);
                i2 = 1;
            }
            if (i2 < 0 && !TextUtils.isEmpty(v.a())) {
                i2 = 4;
                obj = v.a();
            }
            if (i2 < 0) {
                i2 = 3;
                obj = i.c(this.f2227b);
            }
            JSONArray jSONArray = new JSONArray();
            for (JSONObject jSONObject2 : list) {
                jSONArray.put(jSONObject2.optString(m1396("温⍅톺ﾔ游⍃톼ﾠ渷⍅톴ﾚ").intern()));
            }
            jSONObject.put(m1396("游⍔톩ﾠ渵⍍톪ﾋ").intern(), jSONArray);
            jSONObject.put(m1396("游⍔톩ﾠ渰⍊톿ﾐ").intern(), new JSONArray((Collection) list));
            jSONObject.put(m1396("渭⍍톴ﾚ渪⍐톸ﾒ温").intern(), System.currentTimeMillis());
            jSONObject.put(m1396("渽⍁톯ﾖ渺⍁톆ﾖ渽").intern(), obj);
            jSONObject.put(m1396("渽⍍톽").intern(), i.a(this.f2227b));
            jSONObject.put(m1396("渶⍗톆ﾉ渼⍖톪ﾖ渶⍊").intern(), Build.VERSION.RELEASE);
            jSONObject.put(m1396("渽⍁톯ﾖ渺⍁톆ﾏ渵⍅톭ﾙ渶⍖톴").intern(), m1396("游⍊톽ﾍ渶⍍톽").intern());
            jSONObject.put(m1396("渽⍁톯ﾖ渺⍁톆ﾒ渶⍀톼ﾓ").intern(), Build.MODEL);
            jSONObject.put(m1396("游⍔톩ﾠ渰⍀").intern(), h.b().d());
            jSONObject.put(m1396("游⍔톩ﾠ渵⍍톪ﾋ渆⍐토ﾏ渼").intern(), 1);
            jSONObject.put(m1396("渪⍀톲ﾠ港⍁톫ﾌ渰⍋톷").intern(), m1396("湫⌊퇮\uffd1湬⌊퇭").intern());
            jSONObject.put(m1396("渽⍁톯ﾖ渺⍁톆ﾖ渽⍻톭ﾆ温⍁").intern(), i2);
            if (list2 != null && !list2.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                JSONArray jSONArray3 = new JSONArray();
                for (String str : list2) {
                    if (!TextUtils.isEmpty(str)) {
                        if (af.c(n.a(), str)) {
                            jSONArray2.put(str);
                        } else {
                            jSONArray3.put(str);
                        }
                    }
                }
                jSONObject.put(m1396("渱⍅톯ﾚ渆⍅톩ﾏ渵⍍톪ﾋ").intern(), jSONArray2);
                jSONObject.put(m1396("渷⍋톆ﾞ温⍔통ﾖ渪⍐").intern(), jSONArray3);
            }
            if (list3 != null && !list3.isEmpty()) {
                JSONArray jSONArray4 = new JSONArray();
                JSONArray jSONArray5 = new JSONArray();
                for (String str2 : list3) {
                    if (!TextUtils.isEmpty(str2)) {
                        Uri parse = Uri.parse(str2);
                        Intent intent = new Intent(m1396("游⍊톽ﾍ渶⍍톽\uffd1渰⍊톭ﾚ渷⍐퇷ﾞ渺⍐톰ﾐ渷⌊톏ﾶ渜⍳").intern());
                        intent.setData(parse);
                        if (af.a(n.a(), intent)) {
                            jSONArray4.put(str2);
                        } else {
                            jSONArray5.put(str2);
                        }
                    }
                }
                jSONObject.put(m1396("渪⍇톱ﾚ渴⍁톆ﾌ測⍇톺ﾚ渪⍗톆ﾓ渰⍗톭").intern(), jSONArray4);
                jSONObject.put(m1396("渪⍇톱ﾚ渴⍁톆ﾙ游⍍통ﾠ渵⍍톪ﾋ").intern(), jSONArray5);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
