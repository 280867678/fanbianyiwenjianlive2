package com.bytedance.embedapplog.b;

import android.content.Context;
import com.ali.auth.third.core.model.Constants;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.d.a;
import com.bytedance.embedapplog.d.b;
import com.bytedance.embedapplog.util.h;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* loaded from: classes.dex */
class i extends c {

    /* renamed from: f  reason: collision with root package name */
    static final long[] f1349f = {t.T_MS_MINUTE, t.T_MS_MINUTE, t.T_MS_MINUTE, 120000, 120000, 120000, 180000, 180000};

    /* renamed from: g  reason: collision with root package name */
    static final long[] f1350g = {180000, 180000, 360000, 360000, 540000, 540000};

    /* renamed from: h  reason: collision with root package name */
    private static final long[] f1351h = {Constants.mBusyControlThreshold, Constants.mBusyControlThreshold, 20000, 20000, t.T_MS_MINUTE, 6000, 180000, 180000, 540000, 540000};

    /* renamed from: d  reason: collision with root package name */
    private com.bytedance.embedapplog.c.i f1352d;

    /* renamed from: e  reason: collision with root package name */
    private k f1353e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(Context context, com.bytedance.embedapplog.c.i iVar, k kVar) {
        super(context);
        this.f1352d = iVar;
        this.f1353e = kVar;
    }

    /* renamed from: ًًٌٍُُُُّّْْٕٕٕٜٕٜٟٕٖٕٜٟٖٞٚٚ٘ٓٛٚ٘ٔٓٙٓ٘ٝٙ  reason: not valid java name and contains not printable characters */
    private static String m611(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37560));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 45442));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46562));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٍٍٍٍٍُُِّْْْٖٖٕٟٞٚٓٝٔٛٞٞٝٗٝٞٓٗٙٛٙٗ  reason: not valid java name and contains not printable characters */
    private static int m612(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 413246372;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.embedapplog.b.c
    boolean a() {
        return true;
    }

    @Override // com.bytedance.embedapplog.b.c
    long b() {
        return this.f1352d.p() + (this.f1353e.c() ? 21600000 : 43200000);
    }

    @Override // com.bytedance.embedapplog.b.c
    long[] c() {
        int o = this.f1352d.o();
        if (o == 0) {
            return f1351h;
        }
        if (o == 1) {
            return f1350g;
        }
        if (o == 2) {
            return f1349f;
        }
        h.a(null);
        return f1350g;
    }

    @Override // com.bytedance.embedapplog.b.c
    boolean d() {
        JSONObject jSONObject = new JSONObject();
        JSONObject a2 = this.f1352d.a();
        if (a2 != null) {
            jSONObject.put(m611("鋕뇣떅ﾖ鋛뇝떖ﾞ鋟").intern(), m611("鋋뇱떽ﾞ鋈뇲떽ﾓ鋗뇥").intern());
            jSONObject.put(m611("鋐뇧떃ﾛ鋝뇰").intern(), a2);
            jSONObject.put(m611("鋧뇥떇ﾑ鋧뇶떋ﾒ鋝").intern(), System.currentTimeMillis());
            JSONObject a3 = a.a(b.a(this.f1325a, this.f1352d.a(), a.a().getRegisterUri(), true, AppLog.getIAppParam()), jSONObject);
            if (a3 == null) {
                return false;
            }
            return this.f1352d.a(a3, a3.optString(m611("鋜뇧떔ﾖ鋛뇧떽ﾖ鋜").intern(), ""), a3.optString(m611("鋑뇬떑ﾋ鋙뇮떎ﾠ鋑뇦").intern(), ""), a3.optString(m611("鋋뇱떋ﾛ").intern(), ""));
        }
        h.a(null);
        return false;
    }

    @Override // com.bytedance.embedapplog.b.c
    String e() {
        return m611("鋊").intern();
    }
}
