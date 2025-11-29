package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import a.b.a.g0;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTDownloadEventLogger;
import com.bytedance.sdk.openadsdk.core.e.f;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.a.a.a.d;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LibEventLogger.java */
/* loaded from: classes.dex */
public class b implements d {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f2948a;

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f2949b = Executors.newCachedThreadPool();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LibEventLogger.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final d.k.a.a.a.d.d f2950a;

        /* renamed from: b  reason: collision with root package name */
        private com.bytedance.sdk.openadsdk.downloadnew.a.b.a f2951b;

        /* renamed from: c  reason: collision with root package name */
        private k f2952c;

        private a(d.k.a.a.a.d.d dVar) {
            this.f2950a = dVar;
            d.k.a.a.a.d.d dVar2 = this.f2950a;
            if (dVar2 != null && dVar2.d() != null) {
                String optString = this.f2950a.d().optString(m1966("樀踀轺ﾚ標踐轗ﾞ樾踀轄ﾋ樀").intern());
                if (!TextUtils.isEmpty(optString)) {
                    try {
                        this.f2951b = com.bytedance.sdk.openadsdk.downloadnew.a.b.a.a(new JSONObject(optString).optJSONObject(m1966("樎踔轀ﾑ樾踅轁ﾠ樒踀轎ﾠ樅踋轒ﾑ樍踋轄ﾛ樾踁轝ﾋ樓踅").intern()));
                        this.f2951b.b(this.f2950a.b());
                        if (this.f2951b != null) {
                            this.f2952c = this.f2951b.f3019a;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }

        public static a a(d.k.a.a.a.d.d dVar) {
            return new a(dVar);
        }

        private boolean b() {
            com.bytedance.sdk.openadsdk.core.e.b H;
            try {
                if (a() != null && this.f2952c != null && this.f2952c.h() && this.f2952c.v() == 4) {
                    f I = this.f2952c.I();
                    if ((I == null || TextUtils.isEmpty(I.a())) && (H = this.f2952c.H()) != null && !TextUtils.isEmpty(H.d())) {
                        af.a(a(), H.d());
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (Throwable unused) {
                return false;
            }
        }

        /* renamed from: ًًٌٌٌٌٌٍٍُُُّّْٕٖٜٜٟٖٟٕٖٞٚٚٔ٘٘ٙٝٓٙٓٞٓ٘ٝٔ  reason: not valid java name and contains not printable characters */
        private static int m1965(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1544470526;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍَِّّْْٟٜٕٜٕٖٕٜٖٕٜٞ٘ٝٗٛٞٛٙٙٓٛٝٓٞٙٚٝٚ  reason: not valid java name and contains not printable characters */
        private static String m1966(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27233));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36452));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36645));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ca A[Catch: all -> 0x039b, TryCatch #0 {all -> 0x039b, blocks: (B:2:0x0000, B:5:0x0005, B:7:0x000f, B:9:0x0019, B:10:0x001d, B:13:0x0031, B:16:0x0055, B:23:0x006f, B:26:0x0080, B:29:0x0088, B:37:0x00a2, B:38:0x00b6, B:39:0x00ca, B:41:0x00de, B:43:0x00f4, B:45:0x010a, B:47:0x0114, B:49:0x0118, B:51:0x011c, B:53:0x0128, B:56:0x0136, B:58:0x0146, B:59:0x0150, B:61:0x0155, B:64:0x0169, B:67:0x017c, B:70:0x018f, B:73:0x01a2, B:76:0x01b6, B:79:0x01c9, B:82:0x01db, B:85:0x01ed, B:88:0x01f5, B:91:0x0208, B:94:0x021a, B:97:0x022d, B:101:0x023f, B:103:0x0244, B:104:0x0255, B:105:0x0266, B:106:0x0277, B:107:0x0288, B:108:0x0299, B:109:0x02aa, B:112:0x02bc, B:113:0x02cf, B:115:0x02ed, B:116:0x0302, B:117:0x0313, B:120:0x0325, B:122:0x0345, B:123:0x0356, B:124:0x0366, B:125:0x0376, B:126:0x0386), top: B:131:0x0000 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 1032
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.downloadnew.a.a.b.a.run():void");
        }

        private Context a() {
            return n.a();
        }

        private boolean a(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (!m1966("樄踉轇ﾚ樅踁轁ﾠ樀踀").intern().equals(this.f2950a.a())) {
                    if (!m1966("樅踖轄ﾈ樾踅轁").intern().equals(this.f2950a.a())) {
                        if (!m1966("樅踖轄ﾈ樾踅轁ﾠ樍踅轋ﾛ樈踊轂ﾏ樀踃轀").intern().equals(this.f2950a.a())) {
                            if (!m1966("樃踅轋ﾑ樄踖轺ﾞ樅").intern().equals(this.f2950a.a())) {
                                if (!m1966("樃踅轋ﾑ樄踖轺ﾜ樀踈轉").intern().equals(this.f2950a.a())) {
                                    if (!m1966("樃踅轋ﾑ樄踖轺ﾞ樅踻轉ﾞ樏踀轌ﾑ樆踔轄ﾘ樄").intern().equals(this.f2950a.a())) {
                                        if (!m1966("樇踁轀ﾛ樾踇轄ﾓ樍").intern().equals(this.f2950a.a())) {
                                            if (!m1966("樄踉轇ﾚ樅踁轁ﾠ樀踀轺ﾓ樀踊轁ﾖ樏踃轕ﾞ樆踁").intern().equals(this.f2950a.a())) {
                                                if (!m1966("樈踊轑ﾚ樓踅轆ﾋ樈踋轋").intern().equals(this.f2950a.a())) {
                                                    if (!m1966("樈踊轑ﾚ樓踅轆ﾋ樈踋轋ﾠ樂踅轉ﾓ").intern().equals(this.f2950a.a())) {
                                                        if (!m1966("樈踊轑ﾚ樓踅轆ﾋ樈踋轋ﾠ樍踅轋ﾛ樈踊轂ﾏ樀踃轀").intern().equals(this.f2950a.a())) {
                                                            if (!m1966("樒踈轌ﾛ樄踻轇ﾞ樏踊轀ﾍ樾踅轁").intern().equals(this.f2950a.a())) {
                                                                if (!m1966("樒踔轉ﾞ樒踌轺ﾞ樅").intern().equals(this.f2950a.a())) {
                                                                    if (!m1966("樇踑轉ﾓ樒踇轗ﾚ樄踊轺ﾖ樏踐轀ﾍ樒踐轌ﾋ樈踅轉ﾠ樀踀").intern().equals(this.f2950a.a())) {
                                                                        if (!m1966("樒踔轉ﾞ樒踌轺ﾞ樅踻轉ﾞ樏踀轌ﾑ樆踔轄ﾘ樄").intern().equals(this.f2950a.a())) {
                                                                            if (!m1966("樓踁轒ﾞ樓踀轀ﾛ樾踒轌ﾛ樄踋").intern().equals(this.f2950a.a())) {
                                                                                if (!m1966("樓踁轒ﾞ樓踀轀ﾛ樾踒轌ﾛ樄踋轺ﾓ樀踊轁ﾖ樏踃轕ﾞ樆踁").intern().equals(this.f2950a.a())) {
                                                                                    if (!m1966("樎踔轀ﾑ樀踀轺ﾌ樅踏轺ﾛ樎踓轋ﾓ樎踅轁ﾠ樂踋轈ﾏ樍踁轑ﾚ樾踐轄ﾘ").intern().equals(this.f2950a.a())) {
                                                                                        if (m1966("樅踋轒ﾑ樍踋轄ﾛ樾踊轊ﾋ樈踂轌ﾜ樀踍轊ﾑ").intern().equals(this.f2950a.a())) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            }
            return false;
        }
    }

    public b(Context context) {
        this.f2948a = new WeakReference<>(context);
    }

    private void d(d.k.a.a.a.d.d dVar) {
        if (dVar != null) {
            this.f2949b.execute(a.a(dVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject e(d.k.a.a.a.d.d dVar) {
        JSONObject d2;
        if (dVar == null || (d2 = dVar.d()) == null) {
            return null;
        }
        String optString = d2.optString(m1963("ღ\uf8cc町ﾚჿ\uf8dc甗ﾞი\uf8cc甄ﾋღ").intern());
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        try {
            return new JSONObject(optString);
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private boolean f(d.k.a.a.a.d.d dVar) {
        dVar.c();
        if (dVar == null) {
            return false;
        }
        String dVar2 = dVar.toString();
        if (!TextUtils.isEmpty(dVar2)) {
            return dVar2.contains(m1963("შ\uf8d8甀ﾑი\uf8c9甁ﾠჴ\uf8cc甎ﾠუ\uf8c7甒ﾑძ\uf8c7甄ﾛი\uf8cd甝ﾋჵ\uf8c9").intern());
        }
        return false;
    }

    /* renamed from: ًًٌٌٌٍَُُُِِّّّْْْْٕٕٕٕٕٟٙٙٙٛٚٛٙٔ٘ٛٔٝٝٞٛ  reason: not valid java name and contains not printable characters */
    private static String m1963(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4231));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63656));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30053));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍََََُُِِّّْٜٜٕٜٕٜ٘ٔٓٓٞٚٝٗٔٝٞٛٛٔٚ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m1964(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1184323352);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // d.k.a.a.a.a.d
    public void a(@g0 d.k.a.a.a.d.d dVar) {
        s.b(m1963("\u10cb\uf8c1甇ﾺჱ\uf8cd甋ﾋ\u10cb\uf8c7甂ﾘტ\uf8da").intern(), m1963("შ\uf8c6申ￌჂ\uf8de甀ﾑჳ\uf892畅").intern() + String.valueOf(dVar));
        a(dVar, true);
    }

    @Override // d.k.a.a.a.a.d
    public void b(@g0 d.k.a.a.a.d.d dVar) {
        s.b(m1963("\u10cb\uf8c1甇ﾺჱ\uf8cd甋ﾋ\u10cb\uf8c7甂ﾘტ\uf8da").intern(), m1963("შ\uf8c6甠ﾉტ\uf8c6甑ￅႧ").intern() + String.valueOf(dVar));
        a(dVar, false);
        d(dVar);
    }

    private void a(d.k.a.a.a.d.d dVar, boolean z) {
        TTDownloadEventLogger l = h.b().l();
        if (l != null && dVar != null) {
            if (l.shouldFilterOpenSdkLog() && f(dVar)) {
                return;
            }
            if (z) {
                l.onV3Event(dVar);
            } else {
                l.onEvent(dVar);
            }
        }
    }
}
