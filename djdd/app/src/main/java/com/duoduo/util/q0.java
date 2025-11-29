package com.duoduo.util;

import android.app.Activity;
import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.wxapi.WXPayEntryActivity;
import com.tencent.mm.sdk.modelbiz.OpenWebview;
import com.tencent.mm.sdk.modelpay.PayReq;
import com.tencent.mm.sdk.openapi.IWXAPI;
import com.tencent.mm.sdk.openapi.WXAPIFactory;
import org.json.JSONObject;

/* compiled from: WxUtils.java */
/* loaded from: classes.dex */
public class q0 {

    /* renamed from: b  reason: collision with root package name */
    private static q0 f4967b;

    /* renamed from: a  reason: collision with root package name */
    private IWXAPI f4968a;

    private q0(IWXAPI iwxapi) {
        this.f4968a = null;
        this.f4968a = iwxapi;
    }

    public static q0 a(Activity activity) {
        String intern = m4064("\u31ee虼\uf104ﾚㆮ虧\uf101\uffc8ㆨ虥\uf153\uffc8ㇺ蘼\uf100ﾞㇼ虧").intern();
        IWXAPI iwxapi = null;
        try {
            iwxapi = WXAPIFactory.createWXAPI(activity, intern);
            iwxapi.registerApp(intern);
        } catch (Exception unused) {
        }
        f4967b = new q0(iwxapi);
        return f4967b;
    }

    /* renamed from: ًٌٌٍََُُِِِّْٜٖٖٖٟٖٜٞٛ٘ٔٝٛٔ٘ٔٞٚٞٛٝ٘ٙٔٗٞٞ  reason: not valid java name and contains not printable characters */
    private static int m4063(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-132591763);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍٍََُُِِْْٟٟٖٖٕٟ٘ٝٗٝٗ٘ٙٞٝٓ٘ٓٓٔٙٓٝٙٙ  reason: not valid java name and contains not printable characters */
    private static String m4064(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12697));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34308));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61749));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void b(String str) {
        if (!k0.e(str)) {
            a(m4064("ㇱ虰\uf141ﾏ\u31ea蘾\uf11a\uffd0ㇸ虴\uf15c\uffd1ㇴ虧\uf15d\uffd1\u31ee虡\uf15cﾇㇰ虪\uf11bﾎ\u31e8蘪\uf156ﾐㇴ蘫\uf145ﾞ\u31e9虥\uf14c\uffd0ㇼ虪\uf141ﾍ\u31ec虷\uf141ﾈㇼ虦\uf10a").intern() + str);
        }
    }

    public boolean a() {
        IWXAPI iwxapi = this.f4968a;
        if (iwxapi == null) {
            return false;
        }
        try {
            if (iwxapi.isWXAppInstalled()) {
                return this.f4968a.isWXAppSupportAPI();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public void a(JSONObject jSONObject, boolean z) {
        String intern = m4064("㇖虴\uf150ﾑ㇉虥\uf14c\uffdf㇜虶\uf147ﾐ\u31eb").intern();
        String intern2 = m4064("㇎虼\uf160ﾋㇰ虨\uf146").intern();
        if (this.f4968a != null && jSONObject != null) {
            try {
                PayReq payReq = new PayReq();
                payReq.appId = m4064("\u31ee虼\uf104ﾚㆮ虧\uf101\uffc8ㆨ虥\uf153\uffc8ㇺ蘼\uf100ﾞㇼ虧").intern();
                payReq.partnerId = s.a(jSONObject, m4064("㇉虥\uf147ﾋㇷ虡\uf147ﾶㇽ").intern(), "");
                payReq.prepayId = s.a(jSONObject, m4064("㇉虶\uf150ﾏㇸ虽\uf17cﾛ").intern(), "");
                payReq.packageValue = s.a(jSONObject, m4064("㇉虥\uf156ﾔㇸ虣\uf150").intern(), m4064("㇊虭\uf152ﾑㆤ虓\uf16dﾯㇸ虽").intern());
                payReq.nonceStr = s.a(jSONObject, m4064("㇗虫\uf15bﾜㇼ虷\uf141ﾍ").intern(), "");
                payReq.timeStamp = s.a(jSONObject, m4064("㇍虭\uf158ﾚ\u31ea虰\uf154ﾒ\u31e9").intern(), "");
                payReq.sign = s.a(jSONObject, m4064("㇊虭\uf152ﾑ").intern(), "");
                WXPayEntryActivity.TRADE_ID = s.a(jSONObject, m4064("㇖虭\uf151").intern(), 0);
                WXPayEntryActivity.IS_USER = z;
                boolean sendReq = this.f4968a.sendReq(payReq);
                a.b(intern2, intern + sendReq);
            } catch (Exception e2) {
                e2.printStackTrace();
                a.b(intern2, intern);
            }
        }
    }

    public void a(String str) {
        if (this.f4968a != null) {
            try {
                OpenWebview.Req req = new OpenWebview.Req();
                req.url = str;
                this.f4968a.sendReq(req);
            } catch (Exception unused) {
            }
        }
    }
}
