package com.ss.android.downloadlib;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.SparseArray;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b;
import com.ss.android.downloadlib.f.g;
import com.ss.android.downloadlib.f.h;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.downloader.k;
import com.stub.StubApp;
import d.k.a.a.a.d.c;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DownloadComponentManager.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final ThreadPoolExecutor f5715a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadComponentManager.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        /* renamed from: ًًًٌٌٍٍٍٍَُِِِِِّّّٖٜٟٖٔٛٚٗٞٓٞٞٙٝٔٛٚ٘ٗ٘ٓ  reason: not valid java name and contains not printable characters */
        private static String m4814(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 57712));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 65220));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31498));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍََُُِّّّْْٖٜٜٟٖٝٗٔٝٞٙٗٔٛ٘٘ٝٞٓٚٝٛٙ٘ٞٓ  reason: not valid java name and contains not printable characters */
        private static int m4815(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-976659317);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            k p;
            synchronized (e.class) {
                try {
                    for (String str : new String[]{m4814("\ue103ﺴ筕ﾞ\ue114ﺛ筮ﾐ\ue107ﺪ筦ﾐ\ue111ﺠ筕ﾚ\ue106ﺡ筤ﾋ").intern(), m4814("\ue103ﺴ筕ﾛ\ue11fﺳ筤ﾓ\ue11fﺥ筮ﾠ\ue116ﺭ筤ﾖ\ue103ﺬ筕ﾜ\ue111ﺧ筢ﾚ").intern(), m4814("\ue103ﺴ筕ﾛ\ue115ﺨ筫ﾆ\ue12fﺫ筺ﾚ\ue102ﺥ签ﾖ\ue11fﺪ筕ﾖ\ue11eﺢ筥").intern(), m4814("\ue103ﺴ筕ﾋ\ue104ﺠ筥ﾈ\ue11eﺨ筥ﾞ\ue114ﺡ筸ﾠ\ue11dﺠ笿").intern(), m4814("\ue103ﺴ筕ﾑ\ue111ﺩ筯ﾠ\ue119ﺪ筹ﾋ\ue111ﺨ筦ﾚ\ue114ﺛ筫ﾏ\ue100").intern(), m4814("\ue11dﺭ筹ﾜ\ue12fﺧ筥ﾑ\ue116ﺭ筭").intern(), m4814("\ue103ﺴ筕ﾞ\ue114ﺛ筣ﾑ\ue103ﺰ筫ﾓ\ue11cﺛ筨ﾞ\ue113ﺯ筕ﾛ\ue119ﺥ筦ﾐ\ue117").intern(), m4814("\ue103ﺴ筕ﾞ\ue100ﺴ筮ﾐ\ue107ﺪ筦ﾐ\ue111ﺠ筯ﾍ").intern()}) {
                        SharedPreferences sharedPreferences = b.r.a().getSharedPreferences(str, 0);
                        if (sharedPreferences != null) {
                            sharedPreferences.edit().clear().apply();
                        }
                    }
                    p = com.ss.android.socialbase.downloader.downloader.b.p();
                } catch (Throwable unused) {
                }
                if (p instanceof com.ss.android.socialbase.downloader.impls.d) {
                    SparseArray<com.ss.android.socialbase.downloader.f.c> a2 = ((com.ss.android.socialbase.downloader.impls.d) p).a().a();
                    for (int size = a2.size() - 1; size >= 0; size--) {
                        com.ss.android.socialbase.downloader.f.c cVar = a2.get(a2.keyAt(size));
                        if (cVar != null) {
                            f.a(b.r.a()).i(cVar.q0());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadComponentManager.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private static e f5717a = new e(null);

        /* renamed from: ًًٌِّّّّْْْْٜٜٕٕٖٖٖٕٕٜٜٛٚٞٞ٘ٞٔٝٞٓٗٛٔ٘ٚٙٔ  reason: not valid java name and contains not printable characters */
        private static int m4816(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1862091247;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٍََُُُُِِّّْْْْْٟٕٜٕٜٛٚٔٝ٘ٝٔٓٙ٘ٞ٘ٝٔٛٔٛٞ  reason: not valid java name and contains not printable characters */
        private static String m4817(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 16090));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37536));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43663));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: NewDownloadCompletedEventDispatcher.java */
    /* loaded from: classes.dex */
    public class d implements d.g {

        /* renamed from: a  reason: collision with root package name */
        private Context f5721a;

        public d(Context context) {
            this.f5721a = StubApp.getOrigApplicationContext(context.getApplicationContext());
        }

        private void b(Context context, String str) {
            b.f.a().a(str);
        }

        /* renamed from: ًًٌٌٍٍٍٍَِِِّّّّّْٟٖٟٕٕٜٙٔٙٚٔٓٝٝ٘ٛٗٚٞٙٔ٘  reason: not valid java name and contains not printable characters */
        private static int m4820(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 945064618;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍٍََََِْْٜٟٕٜٖٟٜٜٜٛٗٗٓٝٔٝٛٞٞٛٛٞ٘ٔٙٔ  reason: not valid java name and contains not printable characters */
        private static String m4821(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 331));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60919));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 22727));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.ss.android.socialbase.appdownloader.d.g
        public void a(Context context, String str) {
            com.ss.android.downloadlib.f.b.a(new a(context, str), new Void[0]);
            b(context, str);
        }

        @Override // com.ss.android.socialbase.appdownloader.d.g
        public void a(int i2, int i3, String str, int i4, long j2) {
            Context context = this.f5721a;
            if (context != null) {
                try {
                    com.ss.android.socialbase.downloader.f.c g2 = f.a(context).g(i2);
                    if (!(g2 == null || g2.A0() == 0)) {
                        com.ss.android.downloadlib.b$h.b a2 = com.ss.android.downloadlib.f.c.a(g2);
                        switch (i3) {
                            case 1:
                                if (a2.a() > 0) {
                                    com.ss.android.downloadlib.b.a(g2, a2.a());
                                    com.ss.android.downloadlib.b.a().a(a2.a(), str);
                                    com.ss.android.downloadlib.b a3 = com.ss.android.downloadlib.b.a();
                                    a3.a(g2.u0() + File.separator + g2.r0(), a2.a());
                                    c.b().a(Long.valueOf(a2.a()), str);
                                    if (!TextUtils.isEmpty(a2.c())) {
                                        if (a2.d()) {
                                            com.ss.android.downloadlib.b$e.a.a().a(g2.q0(), a2.a(), a2.b(), str, g2.s0(), a2.c(), g2.x0());
                                        }
                                        b.g.b().a(g2.q0(), a2.a(), a2.b(), str, g2.s0(), a2.c(), g2.x0());
                                        com.ss.android.downloadlib.b$k.a.a(g2, a2.a(), a2.c(), str);
                                    }
                                }
                                i.a().a(g2, str);
                                return;
                            case 2:
                                if (a2.a() > 0) {
                                    b.q.a(m4821("į\ued98墰ﾑħ\ued98墦ﾛĔ\ued99墨ﾋĢ\ued91墮ﾜĪ\ued9e墨ﾑ").intern(), m4821("Ĩ\ued9b墮ﾜĠ\ueda8墨ﾏĮ\ued99").intern(), true, a2.a(), a2.c(), a2.b(), 1, false);
                                    return;
                                }
                                return;
                            case 3:
                                if (a2.a() > 0) {
                                    b.q.a(m4821("į\ued98墰ﾑħ\ued98墦ﾛĔ\ued99墨ﾋĢ\ued91墮ﾜĪ\ued9e墨ﾑ").intern(), m4821("Ĩ\ued9b墮ﾜĠ\ueda8墮ﾑĸ\ued83墦ﾓħ").intern(), true, a2.a(), a2.c(), a2.b(), 1, false);
                                    com.ss.android.downloadlib.b.a().a(a2, m4821("į\ued98墰ﾑħ\ued98墦ﾛĔ\ued99墨ﾋĢ\ued91墮ﾜĪ\ued9e墨ﾑ").intern(), m4821("Ģ\ued99墴ﾋĪ\ued9b墫ﾠļ\ued9e墩ﾛĤ\ued80墘ﾌģ\ued98墰").intern());
                                    return;
                                }
                                return;
                            case 4:
                                b.f.a().a(str, a2.a());
                                b.f.a().a(context, str);
                                com.ss.android.downloadlib.b$e.a.a().b(str);
                                return;
                            case 5:
                                if (a2.a() > 0) {
                                    b.q.a(m4821("į\ued98墰ﾑħ\ued98墦ﾛĔ\ued99墨ﾋĢ\ued91墮ﾜĪ\ued9e墨ﾑ").intern(), m4821("Ĩ\ued9b墮ﾜĠ\ueda8墷ﾞľ\ued84墢").intern(), true, a2.a(), a2.c(), a2.b(), 1, false);
                                    return;
                                }
                                return;
                            case 6:
                                if (a2.a() > 0) {
                                    b.q.a(m4821("į\ued98墰ﾑħ\ued98墦ﾛĔ\ued99墨ﾋĢ\ued91墮ﾜĪ\ued9e墨ﾑ").intern(), m4821("Ĩ\ued9b墮ﾜĠ\ueda8墤ﾐĥ\ued83墮ﾑľ\ued92").intern(), true, a2.a(), a2.c(), a2.b(), 1, false);
                                    return;
                                }
                                return;
                            case 7:
                                if (a2.a() > 0) {
                                    b.q.a(m4821("į\ued98墰ﾑħ\ued98墦ﾛĔ\ued99墨ﾋĢ\ued91墮ﾜĪ\ued9e墨ﾑ").intern(), m4821("Ĩ\ued9b墮ﾜĠ\ueda8墮ﾋĮ\ued9a").intern(), true, a2.a(), a2.c(), a2.b(), 1, false);
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        /* compiled from: NewDownloadCompletedEventDispatcher.java */
        /* loaded from: classes.dex */
        class a extends AsyncTask<Void, Void, com.ss.android.socialbase.downloader.f.c> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Context f5722a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5723b;

            a(Context context, String str) {
                this.f5722a = context;
                this.f5723b = str;
            }

            private void b(com.ss.android.socialbase.downloader.f.c cVar) {
                com.ss.android.downloadlib.b$h.b a2 = com.ss.android.downloadlib.f.c.a(cVar);
                if (a2 != null) {
                    c.b().a(Long.valueOf(a2.a()));
                }
            }

            /* renamed from: ًًًٌِِِّّّْْٜٖٜٖٕٟٟٕٖٟٕٝٙٝٞٚٛٝٗٔ٘ٙٔٚٓٞٔٛ  reason: not valid java name and contains not printable characters */
            private static String m4822(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 29293));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 55781));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 39469));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًٌٌٍََََُُِِِّّْْٟٖٕٟٜٔٔٛٓٛٗٝٔ٘٘ٓٔٙٚٙ  reason: not valid java name and contains not printable characters */
            private static int m4823(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1630180877);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public com.ss.android.socialbase.downloader.f.c doInBackground(Void... voidArr) {
                List<com.ss.android.socialbase.downloader.f.c> a2;
                if (this.f5722a != null && !TextUtils.isEmpty(this.f5723b) && (a2 = f.a(d.this.f5721a).a(m4822("爌\ud995驝ﾓ爄\ud986驌ﾋ爄\ud98a驃\uffd0爛\ud98b驉\uffd1爌\ud98b驉ﾍ爂\ud98c驉\uffd1爝\ud984驎ﾔ爌\ud982驈ￒ爌\ud997驎ﾗ爄\ud993驈").intern())) != null && !a2.isEmpty()) {
                    for (com.ss.android.socialbase.downloader.f.c cVar : a2) {
                        if (cVar != null && a(cVar, this.f5723b)) {
                            d.this.a(cVar.q0(), 4, this.f5723b, -3, cVar.W());
                            com.ss.android.socialbase.downloader.notification.b.a().a(cVar.q0());
                            i.a().b(cVar, this.f5723b);
                            if (!TextUtils.isEmpty(cVar.J0()) && !this.f5723b.equals(cVar.J0())) {
                                d.this.a(cVar.q0(), this.f5723b, cVar.J0());
                            }
                            b(cVar);
                            b.j.c.b(cVar);
                            return cVar;
                        }
                    }
                }
                return null;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void onPostExecute(com.ss.android.socialbase.downloader.f.c cVar) {
                super.onPostExecute(cVar);
                if (cVar == null) {
                    i.a().b(null, this.f5723b);
                } else {
                    b.g.b().a(this.f5723b);
                }
            }

            private boolean a(com.ss.android.socialbase.downloader.f.c cVar, String str) {
                if (str.equals(cVar.J0())) {
                    return true;
                }
                if (!TextUtils.isEmpty(cVar.r0())) {
                    Context context = this.f5722a;
                    if (h.a(context, cVar.u0() + File.separator + cVar.r0(), str)) {
                        return true;
                    }
                }
                com.ss.android.downloadlib.b$h.b a2 = com.ss.android.downloadlib.f.c.a(cVar);
                return a2 != null && c.b().b(Long.valueOf(a2.a()), this.f5723b);
            }
        }

        @Override // com.ss.android.socialbase.appdownloader.d.g
        public boolean a(int i2, boolean z) {
            if (b.r.l() != null) {
                return b.r.l().a(z);
            }
            return false;
        }

        @Override // com.ss.android.socialbase.appdownloader.d.g
        public void a(com.ss.android.socialbase.downloader.f.c cVar) {
            if (cVar != null) {
                i.a().a(cVar);
                try {
                    String I0 = cVar.I0();
                    long j2 = 0;
                    if (!TextUtils.isEmpty(I0)) {
                        j2 = h.a(new JSONObject(I0), m4821("Į\ued8f墳ﾍĪ").intern());
                    }
                    com.ss.android.downloadlib.b.a().a(j2, 1012, (String) null, cVar.W(), cVar);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.ss.android.socialbase.appdownloader.d.g
        public void a(int i2, int i3, String str, String str2, String str3) {
            com.ss.android.socialbase.downloader.f.c g2;
            Context context = this.f5721a;
            if (context != null && (g2 = f.a(context).g(i2)) != null && g2.A0() == -3) {
                long a2 = b.q.a(g2);
                if (a2 > 0) {
                    com.ss.android.downloadlib.b.a().a(a2, 1);
                }
                b.j.b().a(this.f5721a, g2);
            }
        }

        @Override // com.ss.android.socialbase.appdownloader.d.g
        public boolean a() {
            return b.j.b().a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i2, String str, String str2) {
            Context context = this.f5721a;
            if (context != null) {
                try {
                    com.ss.android.socialbase.downloader.f.c g2 = f.a(context).g(i2);
                    if (!(g2 == null || g2.A0() == 0)) {
                        com.ss.android.downloadlib.b$h.b a2 = com.ss.android.downloadlib.f.c.a(g2);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(m4821("Ļ\ued96墤ﾔĪ\ued90墢ﾠĥ\ued96墪ﾚ").intern(), str);
                        jSONObject.put(m4821("Ģ\ued99墷ﾊĿ\ueda8墷ﾞĨ\ued9c墦ﾘĮ\ueda8墩ﾞĦ\ued92").intern(), str2);
                        b.q.a(b.r.m(), m4821("į\ued92墢ﾏħ\ued9e墩ﾔĔ\ued9e墩ﾌĿ\ued96墫ﾓĮ\ued93墘ﾏĪ\ued94墬ﾞĬ\ued92墘ﾑĪ\ued9a墢ﾠĦ\ued96墳ﾜģ\ueda8墡ﾞĢ\ued9b").intern(), true, a2.a(), a2.c(), a2.b(), jSONObject, 2, false);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* compiled from: NewDownloadDepend.java */
    /* renamed from: com.ss.android.downloadlib.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0134e extends d.C0139d {

        /* renamed from: a  reason: collision with root package name */
        private static String f5725a = "e$e";

        /* compiled from: NewDownloadDepend.java */
        /* renamed from: com.ss.android.downloadlib.e$e$a */
        /* loaded from: classes.dex */
        class a implements d.l {

            /* renamed from: a  reason: collision with root package name */
            private c.b f5726a;

            /* renamed from: b  reason: collision with root package name */
            private DialogInterface.OnClickListener f5727b;

            /* renamed from: c  reason: collision with root package name */
            private DialogInterface.OnClickListener f5728c;

            /* renamed from: d  reason: collision with root package name */
            private DialogInterface.OnCancelListener f5729d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Context f5730e;

            /* compiled from: NewDownloadDepend.java */
            /* renamed from: com.ss.android.downloadlib.e$e$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0135a implements c.AbstractC0284c {
                C0135a() {
                }

                /* renamed from: ًًًًًٌٌٌٍََُِِِّْٜٜٜٟٜٟٜٟٟٕٟ٘ٓٗٚٞٙ٘ٝٛٞٗٞ  reason: not valid java name and contains not printable characters */
                private static int m4828(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-32838629);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٌٌٍُِِِّّْْٟٕٕٜٕٟٜ٘ٛٛٓٙٚٓٝٛٔٔٙٓٝٓٗٝٗٙٙٓ  reason: not valid java name and contains not printable characters */
                private static String m4829(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 8706));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 1640));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 26738));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // d.k.a.a.a.d.c.AbstractC0284c
                public void a(DialogInterface dialogInterface) {
                    if (a.this.f5729d != null && dialogInterface != null) {
                        a.this.f5729d.onCancel(dialogInterface);
                    }
                }

                @Override // d.k.a.a.a.d.c.AbstractC0284c
                public void b(DialogInterface dialogInterface) {
                    if (a.this.f5728c != null) {
                        a.this.f5728c.onClick(dialogInterface, -2);
                    }
                }

                @Override // d.k.a.a.a.d.c.AbstractC0284c
                public void c(DialogInterface dialogInterface) {
                    if (a.this.f5727b != null) {
                        a.this.f5727b.onClick(dialogInterface, -1);
                    }
                }
            }

            a(Context context) {
                this.f5730e = context;
                this.f5726a = new c.b(this.f5730e);
            }

            /* renamed from: ًًًًٌٌٌٍَُْْْٕٟٕٕٖٖٕٟٕٟٕ٘ٙٛٛ٘ٗ٘ٙ٘ٛٝٛٚٚٙ٘  reason: not valid java name and contains not printable characters */
            private static String m4826(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 33994));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 41033));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 8995));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٍََََُِِِّّْٜٟٖٖٟٖٞٝٓٞٚٔ٘ٔٔٚٝٝٚٞٞٗٔٙ  reason: not valid java name and contains not printable characters */
            private static int m4827(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1199480166;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.ss.android.socialbase.appdownloader.d.l
            public d.l a(int i2) {
                this.f5726a.a(this.f5730e.getResources().getString(i2));
                return this;
            }

            @Override // com.ss.android.socialbase.appdownloader.d.l
            public d.l b(int i2, DialogInterface.OnClickListener onClickListener) {
                this.f5726a.c(this.f5730e.getResources().getString(i2));
                this.f5727b = onClickListener;
                return this;
            }

            @Override // com.ss.android.socialbase.appdownloader.d.l
            public d.l a(String str) {
                this.f5726a.b(str);
                return this;
            }

            @Override // com.ss.android.socialbase.appdownloader.d.l
            public d.l a(int i2, DialogInterface.OnClickListener onClickListener) {
                this.f5726a.d(this.f5730e.getResources().getString(i2));
                this.f5728c = onClickListener;
                return this;
            }

            @Override // com.ss.android.socialbase.appdownloader.d.l
            public d.l a(DialogInterface.OnCancelListener onCancelListener) {
                this.f5729d = onCancelListener;
                return this;
            }

            @Override // com.ss.android.socialbase.appdownloader.d.l
            public d.k a() {
                this.f5726a.a(new C0135a());
                g.a(C0134e.f5725a, m4826("蒭ꀬ⍗ﾫ蒢ꀬ⍎ﾚ蒮ꀈ⍏ﾚ蒸ꀽ⍧ﾓ蒭ꀋ⍖ﾖ蒦ꀭ⍆ﾍ").intern(), null);
                this.f5726a.a(3);
                return new b(b.r.d().b(this.f5726a.a()));
            }
        }

        /* compiled from: NewDownloadDepend.java */
        /* renamed from: com.ss.android.downloadlib.e$e$b */
        /* loaded from: classes.dex */
        private static class b implements d.k {

            /* renamed from: a  reason: collision with root package name */
            private Dialog f5733a;

            public b(Dialog dialog) {
                if (dialog != null) {
                    this.f5733a = dialog;
                    a();
                }
            }

            /* renamed from: ًٍَُِّّّّّْٖٜٟٕٖٖٟٟٕٔٛٚٓٚٓٞ٘٘ٝٝٓٞٞٔٗٔٝٛٙ  reason: not valid java name and contains not printable characters */
            private static String m4830(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 1302));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 36521));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 44881));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٍٍٍٍََُُِِّّْْْْٖٟٟٟٟٖٟٟٜٖٚٝٗٛٚٝٔٗٛٓٛٗ  reason: not valid java name and contains not printable characters */
            private static int m4831(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-553363872);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.ss.android.socialbase.appdownloader.d.k
            public void a() {
                Dialog dialog = this.f5733a;
                if (dialog != null) {
                    dialog.show();
                }
            }

            @Override // com.ss.android.socialbase.appdownloader.d.k
            public boolean b() {
                Dialog dialog = this.f5733a;
                if (dialog != null) {
                    return dialog.isShowing();
                }
                return false;
            }
        }

        /* renamed from: ًٌٍَُِِِِّّْْٜٟٕٖٟٟٗٚٚٚٞٗٛٚٛٛٛٛٛٛٝٝٚٓٗٛ٘  reason: not valid java name and contains not printable characters */
        private static int m4824(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-837334484);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌَُُُُِْٖٟٕٜٟٖٜٖٟ٘ٞٓٛٚٞٗٔٞٓٙٙٞٝٝٛٝٞٞ  reason: not valid java name and contains not printable characters */
        private static String m4825(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6984));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46137));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56680));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.ss.android.socialbase.appdownloader.d.C0139d, com.ss.android.socialbase.appdownloader.d.f
        public d.l a(Context context) {
            return new a(context);
        }

        @Override // com.ss.android.socialbase.appdownloader.d.C0139d, com.ss.android.socialbase.appdownloader.d.f
        public boolean a() {
            return true;
        }

        @Override // com.ss.android.socialbase.appdownloader.d.C0139d
        public boolean b() {
            return h.a();
        }
    }

    /* synthetic */ e(a aVar) {
        this();
    }

    public static e c() {
        return b.f5717a;
    }

    /* renamed from: ًٌٌٌٍُُُُِّّْْْٟٖٟٖٟٕٜٚٞٞٛٗٞٙٚٗٞٚٞٔٛٞٛٝٗ  reason: not valid java name and contains not printable characters */
    private static String m4812(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57406));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35426));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19329));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٍٍَََُُُِِِِْْٟٕٜٖٖٕٞٚٚٞ٘ٚٔٔٞٓٓٗٞٝٙٙٓٓٙ  reason: not valid java name and contains not printable characters */
    private static int m4813(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1097796504;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(Runnable runnable) {
        try {
            this.f5715a.submit(runnable);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void b() {
        a(new a());
    }

    private e() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        this.f5715a = new ThreadPoolExecutor(0, m4813(-412653721), 30L, timeUnit, synchronousQueue, new d.k.a.d.a.h.a(j.class.getName() + m4812("\ue013訶䯩ﾍ\ue05b訃䯥ﾯ\ue051訍䯭").intern()));
    }

    public ThreadPoolExecutor a() {
        return this.f5715a;
    }

    /* compiled from: DownloadCacheManager.java */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: c  reason: collision with root package name */
        private static volatile c f5718c;

        /* renamed from: b  reason: collision with root package name */
        private final Map<Long, com.ss.android.downloadlib.b$h.c> f5720b = new ConcurrentHashMap();

        /* renamed from: a  reason: collision with root package name */
        private SharedPreferences f5719a = b.r.a().getSharedPreferences(m4819("\uf7df庮抴ﾛ\uf7c3庩抅ﾓ\uf7c3庿抏ﾠ\uf7ca康抅ﾖ\uf7df庶抴ﾜ\uf7cd庽抃ﾚ").intern(), 0);

        private c() {
            c();
        }

        public static c b() {
            if (f5718c == null) {
                synchronized (c.class) {
                    if (f5718c == null) {
                        f5718c = new c();
                    }
                }
            }
            return f5718c;
        }

        private void c() {
            String string = this.f5719a.getString(m4819("\uf7c7庻抒ﾠ\uf7c8庱抜ﾑ\uf7c0庱把ﾛ\uf7f3庸抂ﾑ\uf7c5庭抃").intern(), "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i2);
                        if (jSONObject != null) {
                            com.ss.android.downloadlib.b$h.c cVar = new com.ss.android.downloadlib.b$h.c();
                            cVar.a(jSONObject);
                            this.f5720b.put(cVar.c(), cVar);
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        /* renamed from: ًًًًٌٌُِِِِِّّّّّٖٕٕٟٖٟ٘ٚ٘ٚ٘ٗٝٙٛٓٝٔ٘ٙٝٞٞ  reason: not valid java name and contains not printable characters */
        private static int m4818(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1867795452);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍَُِِِِّّٜٟٜٕٕ٘ٔٔٔٓٚٓٚٞٚٗٓٝٛٝٙٓٗ٘ٗ  reason: not valid java name and contains not printable characters */
        private static String m4819(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 63404));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24286));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25323));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(Long l, String str) {
            com.ss.android.downloadlib.b$h.c cVar = this.f5720b.get(l);
            if (cVar == null) {
                cVar = new com.ss.android.downloadlib.b$h.c(l, str);
            } else {
                cVar.a(str);
            }
            this.f5720b.put(l, cVar);
            a();
        }

        public void a() {
            if (this.f5720b != null) {
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry<Long, com.ss.android.downloadlib.b$h.c> entry : this.f5720b.entrySet()) {
                    try {
                        jSONArray.put(entry.getValue().a());
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
                this.f5719a.edit().putString(m4819("\uf7c7庻抒ﾠ\uf7c8庱抜ﾑ\uf7c0庱把ﾛ\uf7f3庸抂ﾑ\uf7c5庭抃").intern(), jSONArray.toString()).apply();
            }
        }

        public boolean b(Long l, String str) {
            com.ss.android.downloadlib.b$h.c cVar = this.f5720b.get(l);
            return cVar != null && TextUtils.equals(str, cVar.b());
        }

        public void a(Long l) {
            Map<Long, com.ss.android.downloadlib.b$h.c> map = this.f5720b;
            if (map != null) {
                map.remove(l);
            }
        }
    }
}
